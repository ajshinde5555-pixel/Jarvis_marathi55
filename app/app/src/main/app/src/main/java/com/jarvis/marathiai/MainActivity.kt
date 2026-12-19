package com.jarvis.marathiai

import android.app.Activity
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.content.Intent
import android.widget.*
import android.graphics.Color
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var status: TextView
    private lateinit var speech: SpeechRecognizer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)
        speech = SpeechRecognizer.createSpeechRecognizer(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = 17
        layout.setPadding(25, 40, 25, 40)
        layout.setBackgroundColor(Color.rgb(5, 12, 30))

        val title = TextView(this)
        title.text = "J.A.R.V.I.S"
        title.textSize = 38f
        title.setTextColor(Color.CYAN)
        title.gravity = 17

        status = TextView(this)
        status.text = "नमस्कार! मी JARVIS आहे."
        status.textSize = 20f
        status.setTextColor(Color.WHITE)
        status.gravity = 17

        val button = Button(this)
        button.text = "🎙 SPEAK TO JARVIS"

        button.setOnClickListener {
            listen()
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }

    private fun listen() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE,
            "mr-IN"
        )
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )

        try {
            startActivityForResult(intent, 100)
        } catch (e: Exception) {
            status.text = "Voice service उपलब्ध नाही."
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val result = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val command = result?.firstOrNull() ?: ""
            status.text = command
            speak("तुमची आज्ञा मिळाली. $command")
        }
    }

    private fun speak(message: String) {
        tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "jarvis")
    }

    override fun onInit(statusCode: Int) {
        if (statusCode == TextToSpeech.SUCCESS) {
            tts.language = Locale("mr", "IN")
        }
    }

    override fun onDestroy() {
        tts.shutdown()
        speech.destroy()
        super.onDestroy()
    }
}
