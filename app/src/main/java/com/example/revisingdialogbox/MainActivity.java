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
                 boolean []checked ={false,false,false,false};

                builder.setTitle("Fruits");

                builder.setMultiChoiceItems(fruits,checked,((dialog, which, isChecked) -> {
                    checked[which] = isChecked;
                }));
                builder.setPositiveButton("OK", (dialog, which) -> {

                    String fruit="";

                    for(int i=0;i<fruits.length;i++)
                    {
                        if(checked[i])
                        {
                            fruit += fruits[i] +" ";
                        }
                    }
                    if(fruit.isEmpty())
                    {
                        txt1.setText("Nothing Selected");
                    }
                    else {
                        txt1.setText(fruit);
                        dialog.dismiss();
                    }
                });

                builder.setNegativeButton("Cancel",(dialog,which)->{
                   dialog.dismiss();
                });
                builder.show();
            }
        });
    }}


