package com.schooltime.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class SchoolWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id -> update(context, manager, id) }
    }
    companion object {
        fun update(context: Context, manager: AppWidgetManager, id: Int) {
            val now = Calendar.getInstance()
            val dayNum = now.get(Calendar.DAY_OF_WEEK)
            val weekday = when(dayNum) { Calendar.MONDAY -> 1; Calendar.TUESDAY -> 2; Calendar.WEDNESDAY -> 3; Calendar.THURSDAY -> 4; Calendar.FRIDAY -> 5; else -> 0 }
            val lessons = Schedule.lessons(weekday)
            val minute = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
            val fmt = SimpleDateFormat("HH:mm", Locale.getDefault())
            val current = lessons.firstOrNull {
                val s = it.start.substring(0,2).toInt()*60 + it.start.substring(3).toInt()
                val e = it.end.substring(0,2).toInt()*60 + it.end.substring(3).toInt()
                minute in s until e
            }
            val next = lessons.firstOrNull {
                it.start.substring(0,2).toInt()*60 + it.start.substring(3).toInt() > minute
            }
            val dayNames = arrayOf("", "ПОНЕДЕЛЬНИК","ВТОРНИК","СРЕДА","ЧЕТВЕРГ","ПЯТНИЦА")
            val views = RemoteViews(context.packageName, R.layout.widget_school)
            views.setTextViewText(R.id.day, "SCHOOLTIME • " + (dayNames.getOrNull(weekday) ?: "ВЫХОДНОЙ"))
            views.setTextViewText(R.id.clock, fmt.format(now.time))
            if (current != null) {
                val end = current.end.substring(0,2).toInt()*60 + current.end.substring(3).toInt()
                views.setTextViewText(R.id.current, "СЕЙЧАС: ${current.name}")
                views.setTextViewText(R.id.countdown, "До конца: ${end-minute} мин")
            } else {
                views.setTextViewText(R.id.current, if (weekday == 0) "СЕГОДНЯ ВЫХОДНОЙ" else "СЕЙЧАС ПЕРЕМЕНА")
                views.setTextViewText(R.id.countdown, " ")
            }
            views.setTextViewText(R.id.next, next?.let { "Далее: ${it.name} • ${it.start}" } ?: "Следующих уроков нет")
            manager.updateAppWidget(id, views)
        }
    }
}
