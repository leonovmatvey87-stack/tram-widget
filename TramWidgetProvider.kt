package com.example.tramv

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TramWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.tram_widget)
            views.setTextViewText(R.id.updated, "Макет • обновлено " +
                SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()))
            manager.updateAppWidget(id, views)
        }
    }
}
