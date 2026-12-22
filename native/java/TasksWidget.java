package com.mmm.moneymanager;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class TasksWidget extends AppWidgetProvider {
  @Override
  public void onUpdate(Context context, AppWidgetManager mgr, int[] ids) {
    for (int id : ids) {
      RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_tasks);
      Intent intent = new Intent(context, MainActivity.class);
      intent.putExtra("openTab", "tasks");
      PendingIntent pi = PendingIntent.getActivity(context, 2, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
      int n = context.getSharedPreferences("mmm_widget", Context.MODE_PRIVATE).getInt("tasks", 0);
        views.setTextViewText(R.id.widget_tasks_val, n + " open task" + (n == 1 ? "" : "s"));
        views.setOnClickPendingIntent(R.id.widget_root, pi);
      mgr.updateAppWidget(id, views);
    }
  }
}
