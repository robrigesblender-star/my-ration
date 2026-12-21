package com.myration.app
import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
object RationStore {
 private const val PREFS="ration_data"
 private fun day()=SimpleDateFormat("yyyyMMdd",Locale.US).format(Date())
 private fun prefs(c:Context)=c.getSharedPreferences(PREFS,Context.MODE_PRIVATE)
 private fun key(n:String)="${day()}_$n"
 fun target()=2300
 fun calories(c:Context)=prefs(c).getInt(key("kcal"),0)
 fun protein(c:Context)=prefs(c).getInt(key("protein"),0)
 fun fat(c:Context)=prefs(c).getInt(key("fat"),0)
 fun carbs(c:Context)=prefs(c).getInt(key("carbs"),0)
 fun add(c:Context,k:Int,p:Int,f:Int,carb:Int){val e=prefs(c).edit()
 e.putInt(key("kcal"),calories(c)+k.coerceAtLeast(0)).putInt(key("protein"),protein(c)+p.coerceAtLeast(0))
 .putInt(key("fat"),fat(c)+f.coerceAtLeast(0)).putInt(key("carbs"),carbs(c)+carb.coerceAtLeast(0)).apply()}
 fun weight(c:Context)=prefs(c).getString("weight","")?:""
 fun saveWeight(c:Context,v:String){prefs(c).edit().putString("weight",v).apply()}
 fun reset(c:Context){prefs(c).edit().remove(key("kcal")).remove(key("protein")).remove(key("fat")).remove(key("carbs")).apply()}
}