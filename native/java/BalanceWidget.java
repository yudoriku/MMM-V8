package com.mmm.moneymanager;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class BalanceWidget extends AppWidgetProvider {
  @Override
  public void onUpdate(Context context, AppWidgetManager mgr, int[] ids) {
    for (int id : ids) {
      RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_balance);
      Intent intent = new Intent(context, MainActivity.class);
      intent.putExtra("openTab", "overview");
      PendingIntent pi = PendingIntent.getActivity(context, 1, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
      views.setTextViewText(R.id.widget_balance_val, context.getSharedPreferences("mmm_widget", Context.MODE_PRIVATE).getString("balance", "Open MMM"));
        views.setOnClickPendingIntent(R.id.widget_root, pi);
      mgr.updateAppWidget(id, views);
    }
  }
}
