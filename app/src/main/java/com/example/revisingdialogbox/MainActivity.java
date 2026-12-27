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

                builder.setTitle("Fruits");

                builder.setItems(fruits, (dialog, which) -> {

                    switch (which) {
                        case 0:
                            Toast.makeText(MainActivity.this, "Red", Toast.LENGTH_SHORT).show();
                            break;

                        case 1:
                            Toast.makeText(MainActivity.this, "yellow", Toast.LENGTH_SHORT).show();
                            break;

                        case 2:
                            Toast.makeText(MainActivity.this, "Orange", Toast.LENGTH_SHORT).show();
                            break;

                        case 3:
                            Toast.makeText(MainActivity.this, "Combination of yellow,red and slightly orange", Toast.LENGTH_SHORT).show();
                            break;

                        default:
                            Toast.makeText(MainActivity.this, "No color", Toast.LENGTH_SHORT).show();
                            break;
                    }
                });
                builder.show();
            }
        });
    }}


