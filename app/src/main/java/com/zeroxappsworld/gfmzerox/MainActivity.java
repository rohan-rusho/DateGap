package com.zeroxappsworld.gfmzerox;

import android.app.DatePickerDialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView textDateA, textDateB, textDateGapResult;
    private AppCompatButton btnPickDateA, btnPickDateB, btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private Calendar calendarA, calendarB;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textDateA = findViewById(R.id.textDateA);
        textDateB = findViewById(R.id.textDateB);
        btnPickDateA = findViewById(R.id.btnPickDateA);
        btnPickDateB = findViewById(R.id.btnPickDateB);
        btnCalculate = findViewById(R.id.btnCalculateDateGap);
        btnCopy = findViewById(R.id.btnCopyDateGap);
        btnShare = findViewById(R.id.btnShareDateGap);
        btnReset = findViewById(R.id.btnResetDateGap);
        resultCard = findViewById(R.id.resultCardDateGap);
        textDateGapResult = findViewById(R.id.textDateGapResult);

        // Initialize calendars with today
        calendarA = Calendar.getInstance();
        calendarB = Calendar.getInstance();

        textDateA.setText("Pick Date A");
        textDateB.setText("Pick Date B");
        resultCard.setVisibility(View.VISIBLE);
        textDateGapResult.setText("Days difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnPickDateA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(true);
            }
        });

        btnPickDateB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(false);
            }
        });

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDateGap();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void showDatePicker(final boolean isA) {
        Calendar cal = isA ? calendarA : calendarB;
        DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            cal.set(year, month, dayOfMonth, 0, 0, 0);
            String dateString = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
            if (isA)
                textDateA.setText("Date A: " + dateString);
            else
                textDateB.setText("Date B: " + dateString);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void calculateDateGap() {
        long millisA = calendarA.getTimeInMillis();
        long millisB = calendarB.getTimeInMillis();
        long diffMillis = Math.abs(millisA - millisB);
        long diffDays = diffMillis / (1000 * 60 * 60 * 24);

        resultText = String.format("Days difference: %d", diffDays);
        textDateGapResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DateGap Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        calendarA = Calendar.getInstance();
        calendarB = Calendar.getInstance();
        textDateA.setText("Pick Date A");
        textDateB.setText("Pick Date B");
        resultText = "";
        textDateGapResult.setText("Days difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}