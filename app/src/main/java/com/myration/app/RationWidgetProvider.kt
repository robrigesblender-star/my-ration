package com.myration.app
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
class RationWidgetProvider:AppWidgetProvider(){
 override fun onUpdate(c:Context,m:AppWidgetManager,ids:IntArray){ids.forEach{updateOne(c,m,it)}}
 companion object{
 fun refresh(c:Context){val m=AppWidgetManager.getInstance(c);val ids=m.getAppWidgetIds(ComponentName(c,RationWidgetProvider::class.java));ids.forEach{updateOne(c,m,it)}}
 private fun updateOne(c:Context,m:AppWidgetManager,id:Int){
 val v=RemoteViews(c.packageName,R.layout.ration_widget);val k=RationStore.calories(c)
 v.setTextViewText(R.id.widgetCalories,"$k ккал");v.setTextViewText(R.id.widgetTarget,"из ${RationStore.target()} ккал")
 v.setProgressBar(R.id.widgetProgress,RationStore.target(),k.coerceAtMost(RationStore.target()),false)
 v.setTextViewText(R.id.widgetMacros,"Б ${RationStore.protein(c)} г   Ж ${RationStore.fat(c)} г   У ${RationStore.carbs(c)} г")
 val i=Intent(c,MainActivity::class.java);val p=PendingIntent.getActivity(c,0,i,PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
 v.setOnClickPendingIntent(R.id.widgetCalories,p);v.setOnClickPendingIntent(R.id.widgetMacros,p);m.updateAppWidget(id,v)
 }
 }
}