package com.example.revisingdialogbox;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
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
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        btn1 = findViewById(R.id.btn1);
        
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                
                builder.setTitle("Exit");
                builder.setMessage("Do you want to exit app");
                
                builder.setPositiveButton("Yes",(dialog,which)->{
                    Toast.makeText(MainActivity.this, "Exiting", Toast.LENGTH_SHORT).show();
                });
                
                builder.setNegativeButton("No",(dialog,which)->{
                    Toast.makeText(MainActivity.this, "Cancel", Toast.LENGTH_SHORT).show();
                });
                builder.show();
            }
        });
        

    }
}