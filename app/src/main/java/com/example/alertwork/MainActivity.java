package com.example.alertwork;

import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ConstraintLayout main;
    Button Button;
    AlertDialog.Builder adb;
    LayoutInflater inflater;
    View dialogView;

    // dialog views
    RadioGroup colorGroup;
    RadioButton redOption;
    RadioButton greenOption;
    RadioButton blueOption;
    Button okButton;
    Button cancelButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Button = findViewById(R.id.Button);
        main = findViewById(R.id.main);
    }

    public void onBtn(View view){
        start(view);
    }

    public void start(View view) {

        inflater = LayoutInflater.from(this);
        dialogView = inflater.inflate(R.layout.alert_dialog, null);

        // dialog views (use class variables, not new ones)
        colorGroup = dialogView.findViewById(R.id.colorGroup);
        redOption = dialogView.findViewById(R.id.redOption);
        greenOption = dialogView.findViewById(R.id.greenOption);
        blueOption = dialogView.findViewById(R.id.blueOption);
        okButton = dialogView.findViewById(R.id.okButton);
        cancelButton = dialogView.findViewById(R.id.cancelButton);

        adb = new AlertDialog.Builder(this);
        adb.setTitle("Color Picker");
        adb.setView(dialogView);

        AlertDialog dialog = adb.create();

        okButton.setOnClickListener(v -> {
            int checkedId = colorGroup.getCheckedRadioButtonId();

            if (checkedId == R.id.redOption) {
                main.setBackgroundColor(Color.RED);
            } else if (checkedId == R.id.greenOption) {
                main.setBackgroundColor(Color.GREEN);
            } else if (checkedId == R.id.blueOption) {
                main.setBackgroundColor(Color.BLUE);
            }
            dialog.dismiss();
        });

        cancelButton.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    }

