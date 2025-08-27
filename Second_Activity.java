package com.example.nameandage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Second_Activity extends AppCompatActivity {

    Button b2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        b2 = findViewById(R.id.Button2);

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Second_Activity.this, MainActivity.class);
                startActivity(intent);
            }
        });



        // Get the intent that started this activity
        Intent intent = getIntent();

        // Retrieve data passed from MainActivity
        String name = intent.getStringExtra("name_key");
        int age = intent.getIntExtra("age_key", 0);

        // Connect TextViews with layout
        TextView tvName = findViewById(R.id.tvName);
        TextView tvAge = findViewById(R.id.tvAge);

        // Set the values in TextViews
        tvName.setText("Name: " + name);
        tvAge.setText("Age: " + age);

    }
}
