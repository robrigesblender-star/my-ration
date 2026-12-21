package com.myration.app
import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.ViewGroup
import android.widget.*
class MainActivity:Activity(){
 private lateinit var summary:TextView
 private lateinit var macros:TextView
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
 val root=LinearLayout(this).apply{orientation=1;setPadding(22,28,22,24);setBackgroundColor(Color.rgb(15,28,22))}
 val scroll=ScrollView(this);val body=LinearLayout(this).apply{orientation=1};scroll.addView(body);root.addView(scroll,ViewGroup.LayoutParams(-1,-1))
 body.addView(label("МОЙ РАЦИОН",25,Color.WHITE,true));body.addView(label("Дневник питания · цель 2300 ккал",14,Color.LTGRAY))
 summary=label("",30,Color.rgb(101,217,154),true);body.addView(summary);macros=label("",15,Color.WHITE);body.addView(macros);refresh()
 body.addView(label("Добавить еду",20,Color.WHITE,true))
 val kcal=field("Калории, ккал");val protein=field("Белки, г");val fat=field("Жиры, г");val carbs=field("Углеводы, г")
 listOf(kcal,protein,fat,carbs).forEach{body.addView(it)}
 body.addView(Button(this).apply{text="Добавить";setOnClickListener{val k=kcal.text.toString().toIntOrNull()
 if(k==null||k<0)Toast.makeText(this@MainActivity,"Укажи калории числом",Toast.LENGTH_SHORT).show()
 else{RationStore.add(this@MainActivity,k,protein.text.toString().toIntOrNull()?:0,fat.text.toString().toIntOrNull()?:0,carbs.text.toString().toIntOrNull()?:0)
 listOf(kcal,protein,fat,carbs).forEach{it.text.clear()};refresh();RationWidgetProvider.refresh(this@MainActivity);Toast.makeText(this@MainActivity,"Добавлено",Toast.LENGTH_SHORT).show()}}})
 body.addView(label("Вес",20,Color.WHITE,true));val w=field("Текущий вес, кг");w.setText(RationStore.weight(this));body.addView(w)
 body.addView(Button(this).apply{text="Сохранить вес";setOnClickListener{val s=w.text.toString().trim().replace(',','.');if(s.toFloatOrNull()==null)Toast.makeText(this@MainActivity,"Введи вес числом",Toast.LENGTH_SHORT).show() else{RationStore.saveWeight(this@MainActivity,s);Toast.makeText(this@MainActivity,"Вес сохранён",Toast.LENGTH_SHORT).show()}}})
 body.addView(Button(this).apply{text="Сбросить сегодняшний рацион";setOnClickListener{RationStore.reset(this@MainActivity);refresh();RationWidgetProvider.refresh(this@MainActivity)}})
 setContentView(root)}
 override fun onResume(){super.onResume();if(::summary.isInitialized){refresh();RationWidgetProvider.refresh(this)}}
 private fun refresh(){val k=RationStore.calories(this);summary.text="$k / ${RationStore.target()} ккал";macros.text="Белки ${RationStore.protein(this)} г · Жиры ${RationStore.fat(this)} г · Углеводы ${RationStore.carbs(this)} г\nОсталось: ${(RationStore.target()-k).coerceAtLeast(0)} ккал"}
 private fun label(s:String,size:Int,color:Int,bold:Boolean=false)=TextView(this).apply{text=s;textSize=size.toFloat();setTextColor(color);if(bold)setTypeface(typeface,android.graphics.Typeface.BOLD);setPadding(0,8,0,8)}
 private fun field(h:String)=EditText(this).apply{hint=h;inputType=2;setSingleLine(true);setTextColor(Color.WHITE);setHintTextColor(Color.GRAY)}
}