package com.examples.roiclock;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInvestment, editTextMonthlyProfit;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textROIClockResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextInvestment = findViewById(R.id.editTextInvestment);
        editTextMonthlyProfit = findViewById(R.id.editTextMonthlyProfit);
        btnCalc = findViewById(R.id.btnCalculateROIClock);
        btnCopy = findViewById(R.id.btnCopyROIClock);
        btnShare = findViewById(R.id.btnShareROIClock);
        btnReset = findViewById(R.id.btnResetROIClock);
        resultCard = findViewById(R.id.resultCardROIClock);
        textROIClockResult = findViewById(R.id.textROIClockResult);

        resultCard.setVisibility(View.VISIBLE);
        textROIClockResult.setText("Months to recover will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMonths();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateMonths() {
        String investStr = editTextInvestment.getText().toString().trim();
        String profitStr = editTextMonthlyProfit.getText().toString().trim();

        if (investStr.isEmpty() || profitStr.isEmpty()) {
            Toast.makeText(this, "Enter both investment and monthly profit.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double investment = Double.parseDouble(investStr);
            double monthly = Double.parseDouble(profitStr);

            if (investment <= 0 || monthly <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double result = investment / monthly;
            int months = (int) Math.ceil(result);
            resultText = "Months to recover: " + months;

            textROIClockResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ROIClock Result", resultText);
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
        editTextInvestment.setText("");
        editTextMonthlyProfit.setText("");
        resultText = "";
        textROIClockResult.setText("Months to recover will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}