package com.example.floatingautofill
import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
class FloatingService:Service(){
 private var wm:WindowManager?=null; private var button:Button?=null
 override fun onCreate(){ super.onCreate(); wm=getSystemService(WINDOW_SERVICE) as WindowManager
  button=Button(this).apply { text="AUTO"; setOnClickListener { packageManager.getLaunchIntentForPackage(packageName)?.let { it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); startActivity(it) } } }
  val p=WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT).apply { gravity=Gravity.END or Gravity.CENTER_VERTICAL; x=10 }
  wm?.addView(button,p)
 }
 override fun onDestroy(){ button?.let{wm?.removeView(it)}; button=null; super.onDestroy() }
 override fun onBind(intent:Intent?):IBinder?=null
}
