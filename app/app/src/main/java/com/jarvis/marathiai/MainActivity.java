
package com.jarvis.marathiai;

import android.app.Activity;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.speech.RecognitionListener;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {

    TextView text;
    SpeechRecognizer speech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);

        text = new TextView(this);
        text.setText("नमस्कार! मी JARVIS आहे.");
        text.setTextSize(24);

        Button button = new Button(this);
        button.setText("बोलण्यासाठी क्लिक करा");

        layout.addView(text);
        layout.addView(button);

        setContentView(layout);

        speech = SpeechRecognizer.createSpeechRecognizer(this);

        button.setOnClickListener(v -> startListening());
    }

    void startListening() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "mr-IN");

        speech.startListening(intent);
    }
}
