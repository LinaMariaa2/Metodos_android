package com.example.consumoapis.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.consumoapis.R;

public class MainActivity extends AppCompatActivity {

    Button btnMetGet, btnMetPost, btnMetPut, btnMetDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMetGet = findViewById(R.id.btnMetodoGet);
        btnMetPost = findViewById(R.id.btnMetodoPost);
        btnMetPut = findViewById(R.id.btnMetodoPut);
        btnMetDelete = findViewById(R.id.btnMetodoDelete);

        btnMetGet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivityGet.class);
                startActivity(intent);
            }
        });

        btnMetPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PostActivity.class);
                startActivity(intent);
            }
        });

        btnMetPut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PutActivity.class);
                startActivity(intent);
            }
        });

        btnMetDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DeleteActivity.class);
                startActivity(intent);
            }
        });



    }



}