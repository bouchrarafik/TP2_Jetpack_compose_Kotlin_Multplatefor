package com.example.tp2;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LandscapeActivity extends AppCompatActivity {

    private TextView tvDisplay, tvExpression;
    private String currentInput = "";
    private double firstOperand = 0;
    private String operator = "";
    private boolean newInput = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landscape);
        tvDisplay    = findViewById(R.id.tv_display);
        tvExpression = findViewById(R.id.tv_expression);

        if (getIntent().hasExtra("currentInput")) {
            currentInput = getIntent().getStringExtra("currentInput");
            firstOperand = getIntent().getDoubleExtra("firstOperand", 0);
            operator     = getIntent().getStringExtra("operator");
            newInput     = getIntent().getBooleanExtra("newInput", false);
            tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
        }

        initBoutons();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            Intent i = new Intent(this, PortraitActivity.class);
            i.putExtra("currentInput", currentInput);
            i.putExtra("firstOperand", firstOperand);
            i.putExtra("operator", operator);
            i.putExtra("newInput", newInput);
            startActivity(i);
            finish();
        }
    }

    private void initBoutons() {
        int[] ids = {R.id.btn_0,R.id.btn_1,R.id.btn_2,R.id.btn_3,R.id.btn_4,
                     R.id.btn_5,R.id.btn_6,R.id.btn_7,R.id.btn_8,R.id.btn_9};
        String[] nums = {"0","1","2","3","4","5","6","7","8","9"};

        for (int i = 0; i < ids.length; i++) {
            final String n = nums[i];
            Button b = findViewById(ids[i]);
            if (b != null) b.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { saisirChiffre(n); }
            });
        }

        Button btnPlus  = findViewById(R.id.btn_plus);
        Button btnMoins = findViewById(R.id.btn_minus);
        Button btnMult  = findViewById(R.id.btn_multiply);
        Button btnDiv   = findViewById(R.id.btn_divide);
        Button btnEgal  = findViewById(R.id.btn_equals);
        Button btnC     = findViewById(R.id.btn_clear);
        Button btnPt    = findViewById(R.id.btn_decimal);
        Button btnPct   = findViewById(R.id.btn_percent);
        Button btnBack  = findViewById(R.id.btn_backspace);

        if (btnPlus  != null) btnPlus.setOnClickListener(v  -> operateur("+"));
        if (btnMoins != null) btnMoins.setOnClickListener(v -> operateur("-"));
        if (btnMult  != null) btnMult.setOnClickListener(v  -> operateur("×"));
        if (btnDiv   != null) btnDiv.setOnClickListener(v   -> operateur("÷"));
        if (btnEgal  != null) btnEgal.setOnClickListener(v  -> calculer());
        if (btnC     != null) btnC.setOnClickListener(v     -> effacer());
        if (btnPt    != null) btnPt.setOnClickListener(v    -> virgule());
        if (btnPct   != null) btnPct.setOnClickListener(v   -> pourcent());
        if (btnBack  != null) btnBack.setOnClickListener(v  -> supprDernier());
    }

    private void saisirChiffre(String c) {
        if (newInput) { currentInput = ""; newInput = false; }
        currentInput += c;
        tvDisplay.setText(currentInput);
        if (!operator.isEmpty())
            tvExpression.setText(firstOperand + " " + operator + " " + currentInput);
    }

    private void virgule() {
        if (newInput) { currentInput = "0"; newInput = false; }
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0";
            currentInput += ".";
            tvDisplay.setText(currentInput);
        }
    }

    private void pourcent() {
        if (!currentInput.isEmpty()) {
            double v = Double.parseDouble(currentInput) / 100.0;
            currentInput = (v == (long) v) ? String.valueOf((long) v) : String.valueOf(v);
            tvDisplay.setText(currentInput);
        }
    }

    private void supprDernier() {
        if (!currentInput.isEmpty()) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
        }
    }

    private void operateur(String op) {
        if (!currentInput.isEmpty()) {
            if (!operator.isEmpty() && !newInput) calculer();
            firstOperand = Double.parseDouble(currentInput);
            operator = op;
            newInput = true;
            tvExpression.setText(currentInput + " " + op);
        }
    }

    private void calculer() {
        if (currentInput.isEmpty() || operator.isEmpty()) return;
        double b = Double.parseDouble(currentInput);
        double r;
        switch (operator) {
            case "+": r = firstOperand + b; break;
            case "-": r = firstOperand - b; break;
            case "×": r = firstOperand * b; break;
            case "÷":
                if (b == 0) { tvDisplay.setText("Erreur: ÷0"); return; }
                r = firstOperand / b; break;
            default: return;
        }
        tvExpression.setText(firstOperand + " " + operator + " " + b + " =");
        currentInput = (r == (long) r) ? String.valueOf((long) r) : String.valueOf(r);
        tvDisplay.setText(currentInput);
        operator = ""; newInput = true;
    }

    private void effacer() {
        currentInput = ""; firstOperand = 0; operator = ""; newInput = false;
        tvDisplay.setText("0"); tvExpression.setText("");
    }
}
