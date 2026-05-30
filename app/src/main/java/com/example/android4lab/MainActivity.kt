package com.example.android4lab

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var isIndicatorVisible = true;
    private var isCenterButtonActive = true;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var redButton: Button = findViewById(R.id.redButton)
        var blueButton: Button = findViewById(R.id.blueButton)
        var yellowButton: Button = findViewById(R.id.yellowButton)
        var greenButton: Button = findViewById(R.id.greenButton)
        var statusIndicator: View = findViewById(R.id.statusIndicator)
        var statusText: TextView = findViewById(R.id.statusText)
        var messageText: TextView = findViewById(R.id.messageText)

        redButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_red_dark))
            messageText.text="Активирован красный режим"
            messageText.setTextColor(getColor(android.R.color.holo_red_dark))
            Toast.makeText(this, "Красный активирован",Toast.LENGTH_SHORT).show()
        }

        blueButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_blue_dark))
            messageText.text="Активирован синий режим"
            messageText.setTextColor(getColor(android.R.color.holo_blue_dark))
            Toast.makeText(this, "Синий активирован",Toast.LENGTH_SHORT).show()
        }

        yellowButton.setOnClickListener {
            if(isCenterButtonActive){
                yellowButton.text = "Неактивно"
                yellowButton.backgroundTintList = getColorStateList(android.R.color.darker_gray)
                messageText.text = "Центральная кнопка деактивирована"
            }else{
                yellowButton.text = "Активно"
                yellowButton.backgroundTintList = getColorStateList(android.R.color.holo_orange_dark)
                messageText.text = "Центральная кнопка активирована"
            }
            isCenterButtonActive = !isCenterButtonActive
        }

        greenButton.setOnClickListener {
            if(isIndicatorVisible){
                statusIndicator.visibility = View.INVISIBLE
                statusText.text = "Статус: Скрыто"
                messageText.text = "Индикатор скрыт"
            }else{
                statusIndicator.visibility = View.VISIBLE
                statusText.text = "Статус: Виден"
                messageText.text = "Индикатор показан"
            }
            isIndicatorVisible = !isIndicatorVisible
        }
    }
}