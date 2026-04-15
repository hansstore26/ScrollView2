package com.example.scrollview;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView btn1, btn2, btn3, btn4, btn5, btn6, btn7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);

        btn1.setOnClickListener(v ->
                Toast.makeText(this, "Kik Non Bulanan", Toast.LENGTH_SHORT).show());

        btn2.setOnClickListener(v ->
                Toast.makeText(this, "Klik Bulanan", Toast.LENGTH_SHORT).show());

        btn3.setOnClickListener(v ->
                Toast.makeText(this, "Kalender Di Bayar", Toast.LENGTH_SHORT).show());

        btn4.setOnClickListener(v ->
                Toast.makeText(this, "Kitab Di Bayar", Toast.LENGTH_SHORT).show());


        btn5.setOnClickListener(v ->
                Toast.makeText(this, "Kegiatan Ramadhan DI Bayar", Toast.LENGTH_SHORT).show());

        btn6.setOnClickListener(v ->
                Toast.makeText(this, "Masbro Di Bayar", Toast.LENGTH_SHORT).show());

        btn7.setOnClickListener(v ->
                Toast.makeText(this, "Ziarah Di Bayar", Toast.LENGTH_SHORT).show());
    }
}