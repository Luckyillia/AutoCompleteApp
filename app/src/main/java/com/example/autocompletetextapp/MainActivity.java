package com.example.autocompletetextapp;

import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteCountry, autoCompleteCountry2, autoCompleteImie;
    private MultiAutoCompleteTextView multiAutoCompleteImiona;
    private Button btnConfirm, btnConfirm2, btnConfirm3, btnConfirm4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteCountry = findViewById(R.id.autoCompleteCountry);
        btnConfirm = findViewById(R.id.btnConfirm);

        autoCompleteCountry2 = findViewById(R.id.autoCompleteCountry2);
        btnConfirm2 = findViewById(R.id.btnConfirm2);

        autoCompleteImie = findViewById(R.id.autoCompleteImie);
        btnConfirm3 = findViewById(R.id.btnConfirm3);

        multiAutoCompleteImiona = findViewById(R.id.multiAutoCompleteImie);
        btnConfirm4 = findViewById(R.id.btnConfirm4);


        // 1. Pobranie listy podpowiedzi z zasobów strings.xml
        String[] countries = getResources().getStringArray(R.array.countries_array);
        String[] countries2 = {"Polska",
                "Niemcy",
                "Czechy",
                "Słowacja",
                "Francja",
                "Hiszpania",
                "Włochy",
                "Wielka Brytania"};

        String[] imiona = getResources().getStringArray(R.array.imiona_array);

        // 2. Stworzenie ArrayAdapter
        // simple_dropdown_item_1line to layout zaprojektowany specjalnie
        // pod listy rozwijane AutoCompleteTextView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, countries);

        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, countries2);

        ArrayAdapter<String> adapterImion = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, imiona);


        // 3. Podłączenie adaptera do AutoCompleteTextView
        autoCompleteCountry.setAdapter(adapter);
        autoCompleteCountry2.setAdapter(adapter2);
        autoCompleteImie.setAdapter(adapterImion);
        multiAutoCompleteImiona.setAdapter(adapterImion);
        // CommaTokenizer sprawia, że po przecinku podpowiedzi pojawiają się od nowa
        multiAutoCompleteImiona.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());

        // Obsługa przycisku do potwierdzenia wyboru
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCountry = autoCompleteCountry.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnConfirm2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCountry = autoCompleteCountry2.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnConfirm3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedImie = autoCompleteImie.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedImie,
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnConfirm4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedImie = multiAutoCompleteImiona.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedImie,
                        Toast.LENGTH_SHORT).show();
            }
        });

        multiAutoCompleteImiona.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view,
                                            int position, long id) {
                        String selected = parent.getItemAtPosition(position).toString();
                        Toast.makeText(MainActivity.this,
                                "Wybrano z listy: " + selected,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}