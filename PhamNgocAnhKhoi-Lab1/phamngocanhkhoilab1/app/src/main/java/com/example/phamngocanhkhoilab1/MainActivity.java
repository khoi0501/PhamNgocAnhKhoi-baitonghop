package com.example.phamngocanhkhoilab1;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtNumber1;
    private EditText edtNumber2;
    private TextView tvResult;
    private Button btnAdd;
    private Button btnSub;
    private Button btnMul;
    private Button btnDiv;
    private Button btnMod;
    private Button btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initControls();
        bindEvents();
    }

    private void initControls() {
        edtNumber1 = findViewById(R.id.edtNumber1);
        edtNumber2 = findViewById(R.id.edtNumber2);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnMod = findViewById(R.id.btnMod);
        btnClear = findViewById(R.id.btnClear);
    }

    private void bindEvents() {
        View.OnClickListener opListener = v -> {
            int id = v.getId();
            if (id == R.id.btnAdd) {
                performOperation(Operation.ADD);
            } else if (id == R.id.btnSub) {
                performOperation(Operation.SUB);
            } else if (id == R.id.btnMul) {
                performOperation(Operation.MUL);
            } else if (id == R.id.btnDiv) {
                performOperation(Operation.DIV);
            } else if (id == R.id.btnMod) {
                performOperation(Operation.MOD);
            }
        };

        btnAdd.setOnClickListener(opListener);
        btnSub.setOnClickListener(opListener);
        btnMul.setOnClickListener(opListener);
        btnDiv.setOnClickListener(opListener);
        btnMod.setOnClickListener(opListener);

        btnClear.setOnClickListener(v -> {
            edtNumber1.setText("");
            edtNumber2.setText("");
            tvResult.setText(getString(R.string.result_default));
        });
    }

    private void performOperation(Operation operation) {
        String s1 = edtNumber1.getText().toString().trim();
        String s2 = edtNumber2.getText().toString().trim();

        if (TextUtils.isEmpty(s1) || TextUtils.isEmpty(s2)) {
            tvResult.setText(getString(R.string.result_default) + getString(R.string.error_empty));
            return;
        }

        try {
            double a = Double.parseDouble(s1);
            double b = Double.parseDouble(s2);
            double result;
            String opSymbol;

            switch (operation) {
                case ADD:
                    result = a + b;
                    opSymbol = "+";
                    break;
                case SUB:
                    result = a - b;
                    opSymbol = "-";
                    break;
                case MUL:
                    result = a * b;
                    opSymbol = "×";
                    break;
                case DIV:
                    if (b == 0.0d) {
                        tvResult.setText(getString(R.string.result_default) + getString(R.string.error_div_zero));
                        return;
                    }
                    result = a / b;
                    opSymbol = "÷";
                    break;
                case MOD:
                    if (b == 0.0d) {
                        tvResult.setText(getString(R.string.result_default) + getString(R.string.error_mod_zero));
                        return;
                    }
                    result = a % b;
                    opSymbol = "%";
                    break;
                default:
                    result = 0d;
                    opSymbol = "";
            }

            String expression = formatNumber(s1) + " " + opSymbol + " " + formatNumber(s2) + " = " + trimTrailingZeros(result);
            tvResult.setText(getString(R.string.result_default) + expression);
        } catch (NumberFormatException ex) {
            tvResult.setText(getString(R.string.result_default) + getString(R.string.error_empty));
        }
    }

    private enum Operation {
        ADD, SUB, MUL, DIV, MOD
    }

    private String trimTrailingZeros(double value) {
        String s = String.valueOf(value);
        if (s.contains(".")) {
            // remove trailing zeros and optional dot
            s = s.replaceAll("\\.0+$", "").replaceAll("(\\.\\d*?)0+$", "$1");
        }
        return s;
    }

    private String formatNumber(String raw) {
        try {
            double v = Double.parseDouble(raw);
            return trimTrailingZeros(v);
        } catch (Exception e) {
            return raw;
        }
    }
}