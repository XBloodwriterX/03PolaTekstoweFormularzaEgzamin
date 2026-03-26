package com.example.myapplication;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView _feedbackView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        _feedbackView = findViewById(R.id.feedbackView);
        _feedbackView.setText("Autor: 00000000000");

//        findViewById(R.id.submitButton).setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//            }
//        });
    }

    public void onSubmit(View v) {
        _feedbackView.setText("Przycisk działa");
        EditText enterEmailAddress = findViewById(R.id.enterEmailAddress);
        if (!enterEmailAddress.getText().toString().contains("@")) {
            _feedbackView.setText("Nieprawidłowy adres e-mail");
            return;
        }
        if (this.<EditText>findViewById(R.id.enterPassword).getText().toString() != this.<EditText>findViewById(R.id.repeatPassword).getText().toString()) {
            _feedbackView.setText("Hasła się różnią");
            return;
        }
        _feedbackView.setText("Witaj "+enterEmailAddress.getText().toString());
        /*
         */
    }
}