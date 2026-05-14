package com.example.parcial2_haykelmartinez_1095303244;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay, tvExpression;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean shouldReset = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        tvExpression = findViewById(R.id.tvExpression);

        setupButtons();
    }

    private void anim(MaterialButton b) {
        b.animate().scaleX(0.88f).scaleY(0.88f).setDuration(70).withEndAction(() ->
                b.animate().scaleX(1f).scaleY(1f).setDuration(70).start()
        ).start();
    }

    private void setupButtons() {
        int[] ids = {R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,
                R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9};
        String[] nums = {"0","1","2","3","4","5","6","7","8","9"};

        for (int i = 0; i < ids.length; i++) {
            MaterialButton b = findViewById(ids[i]);
            String n = nums[i];
            b.setOnClickListener(v -> { anim(b); inputDigit(n); });
        }

        MaterialButton bDot = findViewById(R.id.btnDot);
        bDot.setOnClickListener(v -> { anim(bDot); inputDot(); });

        MaterialButton bAC = findViewById(R.id.btnAC);
        bAC.setOnClickListener(v -> { anim(bAC); clear(); });

        MaterialButton bPM = findViewById(R.id.btnPlusMinus);
        bPM.setOnClickListener(v -> { anim(bPM); toggleSign(); });

        MaterialButton bPct = findViewById(R.id.btnPercent);
        bPct.setOnClickListener(v -> { anim(bPct); percent(); });

        MaterialButton bDiv = findViewById(R.id.btnDiv);
        bDiv.setOnClickListener(v -> { anim(bDiv); setOp("÷"); });

        MaterialButton bMul = findViewById(R.id.btnMul);
        bMul.setOnClickListener(v -> { anim(bMul); setOp("×"); });

        MaterialButton bSub = findViewById(R.id.btnSub);
        bSub.setOnClickListener(v -> { anim(bSub); setOp("−"); });

        MaterialButton bAdd = findViewById(R.id.btnAdd);
        bAdd.setOnClickListener(v -> { anim(bAdd); setOp("+"); });

        MaterialButton bEq = findViewById(R.id.btnEquals);
        bEq.setOnClickListener(v -> { anim(bEq); calculate(); });
    }

    private void inputDigit(String d) {
        if (shouldReset || currentInput.equals("0")) {
            currentInput = d;
            shouldReset = false;
        } else {
            if (currentInput.length() < 9) currentInput += d;
        }
        updateDisplay();
    }

    private void inputDot() {
        if (shouldReset) { currentInput = "0."; shouldReset = false; }
        else if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0";
            currentInput += ".";
        }
        updateDisplay();
    }

    private void clear() {
        currentInput = ""; operator = ""; firstNumber = 0; shouldReset = false;
        tvExpression.setText(""); tvDisplay.setText("0");
    }

    private void toggleSign() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            currentInput = currentInput.startsWith("-") ? currentInput.substring(1) : "-" + currentInput;
            updateDisplay();
        }
    }

    private void percent() {
        if (!currentInput.isEmpty()) {
            currentInput = fmt(Double.parseDouble(currentInput) / 100);
            updateDisplay();
        }
    }

    private void setOp(String op) {
        if (!currentInput.isEmpty()) {
            if (!operator.isEmpty() && !shouldReset) calculate();
            else firstNumber = Double.parseDouble(currentInput);
        }
        operator = op;
        tvExpression.setText(fmt(firstNumber) + " " + op);
        shouldReset = true;
    }

    private void calculate() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;
        double second = Double.parseDouble(currentInput);
        double result = 0;
        switch (operator) {
            case "+": result = firstNumber + second; break;
            case "−": result = firstNumber - second; break;
            case "×": result = firstNumber * second; break;
            case "÷":
                if (second == 0) {
                    tvDisplay.setText("Error"); tvExpression.setText("");
                    operator = ""; currentInput = ""; return;
                }
                result = firstNumber / second; break;
        }
        tvExpression.setText(fmt(firstNumber) + " " + operator + " " + fmt(second) + " =");
        firstNumber = result;
        currentInput = fmt(result);
        operator = ""; shouldReset = true;
        updateDisplay();
    }

    private String fmt(double v) {
        if (v == (long) v) return String.valueOf((long) v);
        return String.valueOf(Math.round(v * 1e8) / 1e8);
    }

    private void updateDisplay() {
        tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
        tvDisplay.animate().scaleX(0.96f).scaleY(0.96f).setDuration(50).withEndAction(() ->
                tvDisplay.animate().scaleX(1f).scaleY(1f).setDuration(50).start()
        ).start();
    }
}