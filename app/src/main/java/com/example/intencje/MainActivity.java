package com.example.intencje;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button nazwiskoBtn = findViewById(R.id.nazwiskoBtn);
        Button urlBtn = findViewById(R.id.urlBtn);
        Button geoBtn = findViewById(R.id.geoBtn);
        EditText urlText = findViewById(R.id.stronaHttp);
        EdgeToEdge.enable(this);
        nazwiskoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent (MainActivity.this, SecondActivity.class);
                startActivity(intent);

            }

        });
        urlBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(urlText.getText().toString()));
                startActivity(myIntent);
            }

        });
        geoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent (MainActivity.this, ThirdActivity.class);
                startActivity(intent);
            }

        });
    }
}