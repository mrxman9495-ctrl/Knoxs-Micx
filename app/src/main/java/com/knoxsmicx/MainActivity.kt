package com.knoxsmicx

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

/** UI scaffold only. Shizuku AudioPolicy engine is not integrated yet. */
class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 16)
    private val blue = Color.rgb(0, 190, 255)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24, 28, 24, 20); setBackgroundColor(bg) }
        val brand = TextView(this).apply { text = "KNOX'S MIC'X"; textSize = 26f; setTextColor(blue); gravity = Gravity.CENTER; typeface = android.graphics.Typeface.DEFAULT_BOLD }
        root.addView(brand, LinearLayout.LayoutParams(-1, 70))
        val sub = TextView(this).apply { text = "MEME AUDIO  •  GAME MIC ROUTING"; textSize = 12f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER }
        root.addView(sub, LinearLayout.LayoutParams(-1, 38))
        val status = TextView(this).apply { text = "ENGINE NOT CONNECTED\nShizuku service integration pending"; textSize = 15f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; setPadding(10,28,10,28) }
        root.addView(status, LinearLayout.LayoutParams(-1, 120))
        val target = TextView(this).apply { text = "TARGET APP\nFree Fire / Free Fire MAX"; textSize = 16f; setTextColor(Color.WHITE); setPadding(18,18,18,18); setBackgroundColor(Color.rgb(22,27,38)) }
        root.addView(target, LinearLayout.LayoutParams(-1, 85))
        val start = Button(this).apply { text = "CONNECT ENGINE  •  START"; setTextColor(Color.BLACK); setBackgroundColor(blue); isAllCaps = false; setOnClickListener { status.text = "SETUP REQUIRED\nShizuku AudioPolicy engine not integrated yet" } }
        root.addView(start, LinearLayout.LayoutParams(-1, 60))
        val import = Button(this).apply { text = "＋  IMPORT MEME AUDIO"; isAllCaps = false; setOnClickListener { Toast.makeText(this@MainActivity, "Audio import will be added with the engine", Toast.LENGTH_SHORT).show() } }
        root.addView(import, LinearLayout.LayoutParams(-1, 56))
        val note = TextView(this).apply { text = "REAL MIC + MEME MIXER\nFloating controls • Play / Stop / Loop\n\nPrototype UI — routing is not active yet"; setTextColor(Color.GRAY); gravity = Gravity.CENTER; textSize = 13f; setPadding(8,24,8,8) }
        root.addView(note, LinearLayout.LayoutParams(-1, -2))
        setContentView(root)
    }
}