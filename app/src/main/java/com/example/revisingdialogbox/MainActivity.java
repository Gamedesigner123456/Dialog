package com.example.revisingdialogbox;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.DialogInterface;

public class MainActivity extends AppCompatActivity {

    Button btn1;
    TextView txt1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btn1);
        txt1 = findViewById(R.id.txt1);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

                String[] fruits = {"Apple", "Banana", "Orange", "Mango"};
                final int [] selectedFruit = {0};

                builder.setTitle("Fruits");

                builder.setSingleChoiceItems(fruits,0,(dialog,which)->{
                   selectedFruit[0]=which;

                });
                builder.setPositiveButton("OK", (dialog, which) -> {
                    txt1.setText(fruits[selectedFruit[0]]);
                    dialog.dismiss();
                });
                builder.show();
            }
        });
    }}


