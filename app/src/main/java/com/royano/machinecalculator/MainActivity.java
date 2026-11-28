package com.royano.machinecalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;

public class MainActivity extends Activity {
    private TextView display;
    private String current = "0";
    private double stored = 0;
    private String operator = "";
    private boolean fresh = true;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(18, 24, 32));
        getWindow().setNavigationBarColor(Color.rgb(18, 24, 32));
        buildUi();
    }

    private void buildUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(12), dp(8), dp(12), dp(8));
        root.setBackgroundColor(Color.rgb(18, 24, 32));

        TextView title = new TextView(this);
        title.setText("ماشین حساب");
        title.setTextColor(Color.WHITE);
        title.setTextSize(22);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(title, new LinearLayout.LayoutParams(-1, dp(48)));

        display = new TextView(this);
        display.setText("۰");
        display.setTextColor(Color.WHITE);
        display.setTextSize(42);
        display.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        display.setPadding(dp(8), 0, dp(8), 0);
        root.addView(display, new LinearLayout.LayoutParams(-1, 0, 1f));

        String[][] keys = {
            {"AC", "⌫", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"±", "0", ".", "="}
        };

        LinearLayout keypad = new LinearLayout(this);
        keypad.setOrientation(LinearLayout.VERTICAL);
        root.addView(keypad, new LinearLayout.LayoutParams(-1, 0, 5f));

        for (int r = 0; r < keys.length; r++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            keypad.addView(row, new LinearLayout.LayoutParams(-1, 0, 1f));

            for (int c = 0; c < keys[r].length; c++) {
                final String key = keys[r][c];
                Button b = new Button(this);
                b.setText(key);
                b.setTextSize(22);
                b.setAllCaps(false);
                b.setTextColor(Color.WHITE);
                b.setMinHeight(0);
                b.setMinimumHeight(0);
                b.setIncludeFontPadding(true);
                int bg = isOperator(key) ? Color.rgb(37, 119, 104) :
                    (key.equals("AC") || key.equals("⌫") || key.equals("%") || key.equals("±")
                        ? Color.rgb(67, 78, 91) : Color.rgb(37, 47, 60));
                b.setBackgroundTintList(ColorStateList.valueOf(bg));
                LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -1, 1f);
                p.setMargins(dp(4), dp(4), dp(4), dp(4));
                row.addView(b, p);
                b.setOnClickListener(v -> press(key));
            }
        }
        setContentView(root);
        updateDisplay();
    }

    private boolean isOperator(String s) {
        return s.equals("÷") || s.equals("×") || s.equals("−") || s.equals("+") || s.equals("=");
    }

    private void press(String key) {
        if (key.equals("AC")) { current = "0"; stored = 0; operator = ""; fresh = true; }
        else if (key.equals("⌫")) {
            if (!fresh && current.length() > 1) current = current.substring(0, current.length()-1);
            else current = "0";
        } else if (key.equals("±")) {
            if (!current.equals("0")) current = current.startsWith("-") ? current.substring(1) : "-" + current;
        } else if (key.equals("%")) {
            try { current = format(Double.parseDouble(current) / 100.0); } catch (Exception ignored) {}
        } else if (key.equals(".")) {
            if (fresh) { current = "0."; fresh = false; }
            else if (!current.contains(".")) current += ".";
        } else if (isOperator(key)) {
            if (key.equals("=")) calculate();
            else {
                if (!operator.isEmpty() && !fresh) calculate();
                try { stored = Double.parseDouble(current); } catch (Exception ignored) { stored = 0; }
                operator = key; fresh = true;
            }
        } else {
            if (fresh || current.equals("0")) current = key;
            else if (current.length() < 14) current += key;
            fresh = false;
        }
        updateDisplay();
    }

    private void calculate() {
        if (operator.isEmpty()) return;
        double a = stored, b;
        try { b = Double.parseDouble(current); } catch (Exception e) { b = 0; }
        switch (operator) {
            case "+": current = format(a + b); break;
            case "−": current = format(a - b); break;
            case "×": current = format(a * b); break;
            case "÷": current = b == 0 ? "خطا" : format(a / b); break;
        }
        operator = "";
        fresh = true;
    }

    private String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return "خطا";
        return new DecimalFormat("0.##########").format(value);
    }

    private void updateDisplay() {
        String s = current;
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') out.append((char)('۰' + ch - '0'));
            else if (ch == '.') out.append('٫');
            else if (ch == '-') out.append('−');
            else out.append(ch);
        }
        display.setText(out.toString());
    }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
}
