package com.example.mrpotato;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.d("MrPotato", "Aplikasi MrPotato berhasil dibuka");
        CheckBox cbHat = findViewById(R.id.cbHat);
        ImageView imgHat = findViewById(R.id.imgHat);
        cbHat.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgHat.setVisibility(View.VISIBLE);
            } else {
                imgHat.setVisibility(View.INVISIBLE);
            }
        });
        CheckBox cbNose = findViewById(R.id.cbNose);
        ImageView imgNose = findViewById(R.id.imgNose);

        cbNose.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgNose.setVisibility(View.VISIBLE);
            } else {
                imgNose.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX TANGAN
        CheckBox cbArms = findViewById(R.id.cbArms);
        ImageView imgArms = findViewById(R.id.imgArms);

        cbArms.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgArms.setVisibility(View.VISIBLE);
            } else {
                imgArms.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX MATA
        CheckBox cbEyes = findViewById(R.id.cbEyes);
        ImageView imgEyes = findViewById(R.id.imgEyes);

        cbEyes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgEyes.setVisibility(View.VISIBLE);
            } else {
                imgEyes.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX KACAMATA
        CheckBox cbGlasses = findViewById(R.id.cbGlasses);
        ImageView imgGlasses = findViewById(R.id.imgGlasses);

        cbGlasses.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgGlasses.setVisibility(View.VISIBLE);
            } else {
                imgGlasses.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX ALIS
        CheckBox cbEyebrows = findViewById(R.id.cbEyebrows);
        ImageView imgEyebrows = findViewById(R.id.imgEyebrows);

        cbEyebrows.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgEyebrows.setVisibility(View.VISIBLE);
            } else {
                imgEyebrows.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX TELINGA
        CheckBox cbEars = findViewById(R.id.cbEars);
        ImageView imgEars = findViewById(R.id.imgEars);

        cbEars.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgEars.setVisibility(View.VISIBLE);
            } else {
                imgEars.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX MULUT
        CheckBox cbMouth = findViewById(R.id.cbMouth);
        ImageView imgMouth = findViewById(R.id.imgMouth);

        cbMouth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgMouth.setVisibility(View.VISIBLE);
            } else {
                imgMouth.setVisibility(View.INVISIBLE);
            }
        });


        // CHECKBOX KUMIS
        CheckBox cbMustache = findViewById(R.id.cbMustache);
        ImageView imgMustache = findViewById(R.id.imgMustache);

        cbMustache.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgMustache.setVisibility(View.VISIBLE);
            } else {
                imgMustache.setVisibility(View.INVISIBLE);
            }
        });

        // CHECKBOX SEPATU
        CheckBox cbShoes = findViewById(R.id.cbShoes);
        ImageView imgShoes = findViewById(R.id.imgShoes);

        cbShoes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imgShoes.setVisibility(View.VISIBLE);
            } else {
                imgShoes.setVisibility(View.INVISIBLE);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}