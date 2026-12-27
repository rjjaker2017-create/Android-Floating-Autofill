package com.example.floatingautofill
import android.app.Activity
import android.content.*
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
 private val prefs by lazy { getSharedPreferences("profile", MODE_PRIVATE) }
 private lateinit var first: EditText; private lateinit var last: EditText
 private lateinit var phone: EditText; private lateinit var dob: EditText
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val box=LinearLayout(this).apply { orientation=1; setPadding(24,24,24,24) }
  box.addView(TextView(this).apply { text="Personal Floating Autofill"; textSize=23f })
  box.addView(TextView(this).apply { text="Save your own details. Use Copy to paste them into forms yourself." })
  first=makeField(box,"First name","first"); last=makeField(box,"Last name","last")
  phone=makeField(box,"Phone number","phone"); dob=makeField(box,"Date of birth (YYYY-MM-DD)","dob")
  box.addView(Button(this).apply { text="Save details"; setOnClickListener { save(); Toast.makeText(this@MainActivity,"Saved on this device",0).show() } })
  box.addView(Button(this).apply { text="Enable / start floating icon"; setOnClickListener {
   if(!Settings.canDrawOverlays(this@MainActivity)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:$packageName")))
   else { save(); startService(Intent(this@MainActivity,FloatingService::class.java)) }
  } })
  setContentView(ScrollView(this).apply { addView(box) })
 }
 private fun makeField(box:LinearLayout,label:String,key:String):EditText {
  box.addView(TextView(this).apply { text=label })
  val e=EditText(this).apply { setSingleLine(); setText(prefs.getString(key,"")) }; box.addView(e)
  box.addView(Button(this).apply { text="Copy $label"; setOnClickListener {
   val cb=getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
   cb.setPrimaryClip(ClipData.newPlainText(label,e.text.toString()))
   Toast.makeText(this@MainActivity,"Copied",0).show()
  } }); return e
 }
 private fun save(){ prefs.edit().putString("first",first.text.toString()).putString("last",last.text.toString()).putString("phone",phone.text.toString()).putString("dob",dob.text.toString()).apply() }
}
