package com.mmm.moneymanager;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "Widget")
public class WidgetPlugin extends Plugin {
  @PluginMethod
  public void update(PluginCall call) {
    Context c = getContext();
    c.getSharedPreferences("mmm_widget", Context.MODE_PRIVATE).edit()
      .putString("balance", call.getString("balance", ""))
      .putInt("tasks", call.getInt("tasks", 0))
      .apply();
    AppWidgetManager m = AppWidgetManager.getInstance(c);
    new BalanceWidget().onUpdate(c, m, m.getAppWidgetIds(new ComponentName(c, BalanceWidget.class)));
    new TasksWidget().onUpdate(c, m, m.getAppWidgetIds(new ComponentName(c, TasksWidget.class)));
    call.resolve();
  }

  @PluginMethod
  public void takeTab(PluginCall call) {
    Intent i = getActivity().getIntent();
    JSObject r = new JSObject();
    r.put("tab", i.getStringExtra("openTab"));
    i.removeExtra("openTab");
    call.resolve(r);
  }

  @Override
  protected void handleOnNewIntent(Intent intent) {
    super.handleOnNewIntent(intent);
    getActivity().setIntent(intent);
    notifyListeners("open", new JSObject());
  }
}
