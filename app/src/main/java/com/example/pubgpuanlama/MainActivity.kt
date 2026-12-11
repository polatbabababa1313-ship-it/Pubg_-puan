package com.example.pubgpuanlama

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(18, 20, 28))
        layout.setPadding(24, 24, 24, 24)

        val title = TextView(this)
        title.text = "PUBG CANLI PUANLAMA"
        title.textSize = 25f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val info = TextView(this)
        info.text = "Canlı tablo okuyucu hazırlanıyor..."
        info.textSize = 17f
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(info)

        setContentView(layout)
    }
}
