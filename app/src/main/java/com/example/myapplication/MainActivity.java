
package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvFirstLabel, tvSecondLabel, tvDisplay;

    Spinner spinnerFirst, spinnerSecond;

    Button btn0, btn1, btn2, btn3;
    Button btn4, btn5, btn6, btn7;
    Button btn8, btn9, btnA, btnB;
    Button btnC, btnD, btnE, btnF;

    Button btnClear, btnConvert;

    Button[] hexButtons;

    int[] systemy = {
            2, 3, 4, 5, 6, 7, 8,
            9, 10, 11, 12, 13, 14, 15, 16
    };

    String[] systemyNazwy = {
            "BIN (2)", "System 3", "System 4",
            "System 5", "System 6", "System 7",
            "OCT (8)", "System 9", "DEC (10)",
            "System 11", "System 12", "System 13",
            "System 14", "System 15", "HEX (16)"
    };
    String wpisanaLiczba = ""

    private void ustawPrzyciski(int system) {
        for (int i = 0; i < hexButtons.length; i++) {
            hexButtons[i].setVisibility(
                    i < system ? View.VISIBLE : View.GONE
            );
        }
    }

    private void konwertuj() {
        try {
            int pozycjaPierwsza =
                    spinnerFirst.getSelectedItemPosition();

            int pozycjaDruga =
                    spinnerSecond.getSelectedItemPosition();

            int systemWejsciowy = systemy[pozycjaPierwsza];
            int systemWyjsciowy = systemy[pozycjaDruga];

            if (wpisanaLiczba.isEmpty()) {
                tvDisplay.setText("Wpisz liczbe!");
                return;
            }

            long liczba = Long.parseLong(
                    wpisanaLiczba,
                    systemWejsciowy
            );

            String wynik = Long.toString(
                    liczba,
                    systemWyjsciowy
            );

            wpisanaLiczba = wynik.toUpperCase();
            tvDisplay.setText(wpisanaLiczba);

        } catch (NumberFormatException e) {
            tvDisplay.setText("Bledna liczba!");
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvFirstLabel = findViewById(R.id.tvFirstLabel);
        tvSecondLabel = findViewById(R.id.tvSecondLabel);
        tvDisplay = findViewById(R.id.tvDisplay);

        spinnerFirst = findViewById(R.id.spinnerFirst);
        spinnerSecond = findViewById(R.id.spinnerSecond);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);

        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);

        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);

        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);
        btnE = findViewById(R.id.btnE);
        btnF = findViewById(R.id.btnF);

        btnClear = findViewById(R.id.btnClear);
        btnConvert = findViewById(R.id.btnConvert);

        hexButtons = new Button[]{
                btn0, btn1, btn2, btn3,
                btn4, btn5, btn6, btn7,
                btn8, btn9, btnA, btnB,
                btnC, btnD, btnE, btnF
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                systemyNazwy
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerFirst.setAdapter(adapter);
        spinnerSecond.setAdapter(adapter);

        spinnerFirst.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        ustawPrzyciski(systemy[position]);
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {
                    }
                }
        );

        for (int i = 0; i < hexButtons.length; i++) {

            final String cyfra =
                    Integer.toHexString(i).toUpperCase();

            hexButtons[i].setOnClickListener(v -> {
                wpisanaLiczba += cyfra;
                tvDisplay.setText(wpisanaLiczba);
            });
        }

        btnClear.setOnClickListener(v -> {
            wpisanaLiczba = "";
            tvDisplay.setText("");
        });

        btnConvert.setOnClickListener(v -> konwertuj());
    }
}
