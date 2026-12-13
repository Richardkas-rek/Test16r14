package com.example.test16r14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultsActivity extends AppCompatActivity
            implements AdapterView.OnItemSelectedListener {

        Spinner spNumbers;
        TextView tvInfo;
        Button btnBack;

        int start, step, base;
        int[] numbers = new int[20];

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_results);

            spNumbers = findViewById(R.id.spNumbers);
            tvInfo = findViewById(R.id.tvInfo);
            btnBack = findViewById(R.id.btnBack);

            Intent intent = getIntent();

            start = intent.getIntExtra("start", 0);
            step = intent.getIntExtra("step", 1);
            base = intent.getIntExtra("base", 10);

            String[] items = new String[20];

            for (int i = 0; i < 20; i++) {
                numbers[i] = start + i * step;
                items[i] = Integer.toString(numbers[i], base).toUpperCase();
            }

            ArrayAdapter<String> adp = new ArrayAdapter<String>(
                    this,
                    android.R.layout.simple_spinner_item,
                    items
            );

            adp.setDropDownViewResource(
                    android.R.layout.simple_spinner_dropdown_item
            );

            spNumbers.setAdapter(adp);
            spNumbers.setOnItemSelectedListener(this);

            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int pos, long rowid) {

            int number = numbers[pos];

            String decimal = Integer.toString(number, 10);
            String binary = Integer.toString(number, 2);
            String hexadecimal = Integer.toString(number, 16).toUpperCase();

            String parity;

            if (number % 2 == 0) {
                parity = "Even";
            } else {
                parity = "Odd";
            }

            int bits = Integer.bitCount(number);

            String info =
                    "DEC: " + decimal +
                            "\nBIN: " + binary +
                            "\nHEX: " + hexadecimal +
                            "\n\nParity: " + parity +
                            "\nNumber of 1 bits: " + bits;

            tvInfo.setText(info);
        }

        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {

        }
    }

