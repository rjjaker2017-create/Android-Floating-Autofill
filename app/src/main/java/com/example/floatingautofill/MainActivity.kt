package com.example.floatingautofill

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {

    private val prefs by lazy {
        getSharedPreferences("profile", Context.MODE_PRIVATE)
    }

    private lateinit var first: EditText
    private lateinit var last: EditText
    private lateinit var phone: EditText
    private lateinit var dob: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(25, 25, 25, 25)
        }

        layout.addView(TextView(this).apply {
            text = "PERSONAL AUTOFILL"
            textSize = 25f
        })

        first = createField(layout, "First Name", "first")
        last = createField(layout, "Last Name", "last")
        phone = createField(layout, "Phone Number", "phone")
        dob = createField(layout, "Date of Birth", "dob")

        layout.addView(Button(this).apply {
            text = "SAVE DETAILS"
            setOnClickListener {
                prefs.edit()
                    .putString("first", first.text.toString())
                    .putString("last", last.text.toString())
                    .putString("phone", phone.text.toString())
                    .putString("dob", dob.text.toString())
                    .apply()

                Toast.makeText(
                    this@MainActivity,
                    "Details Saved!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })

        setContentView(
            ScrollView(this).apply {
                addView(layout)
            }
        )
    }

    private fun createField(
        layout: LinearLayout,
        title: String,
        key: String
    ): EditText {

        layout.addView(TextView(this).apply {
            text = title
            textSize = 16f
        })

        val input = EditText(this).apply {
            setSingleLine(true)
            setText(prefs.getString(key, ""))
        }

        layout.addView(input)

        layout.addView(Button(this).apply {
            text = "COPY $title"

            setOnClickListener {
                val clipboard =
                    getSystemService(CLIPBOARD_SERVICE)
                            as ClipboardManager

                clipboard.setPrimaryClip(
                    ClipData.newPlainText(
                        title,
                        input.text.toString()
                    )
                )

                Toast.makeText(
                    this@MainActivity,
                    "Copied!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })

        return input
    }
}
