package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button losuj, mediana, dominanta, suma, max, min, srednia;
    TextView wynikTXT;
    EditText ile, od, Do;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        losuj = findViewById(R.id.button4);
        mediana = findViewById(R.id.button15);
        dominanta = findViewById(R.id.button16);
        suma = findViewById(R.id.button17);
        max = findViewById(R.id.button18);
        min = findViewById(R.id.button19);
        srednia = findViewById(R.id.button20);
        ile = findViewById(R.id.editTextText);
        od = findViewById(R.id.editTextText2);
        Do = findViewById(R.id.editTextText3);
        wynikTXT = findViewById(R.id.textView);
        listView = findViewById(R.id.Listview);

        ArrayList<Integer> liczby = new ArrayList<>();

        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, liczby);

        losuj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                liczby.clear();
                int ileLiczb = Integer.parseInt(ile.getText().toString());
                int min = Integer.parseInt(od.getText().toString());
                int max = Integer.parseInt(Do.getText().toString());

                if (ileLiczb <= 0) {
                    Toast.makeText(MainActivity.this, "podaj liczbę większą od 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (min > max) {
                    Toast.makeText(MainActivity.this, "wartość OD nie może być większa od DO", Toast.LENGTH_SHORT).show();
                    return;
                }

                Random random = new Random();
                for (int i = 0; i < ileLiczb; i++) {
                    int liczba = random.nextInt(max - min + 1) + min;
                    liczby.add(liczba);
                }



                listView.setAdapter(adapter);
            }
        });

        mediana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ArrayList<Integer> posortowane = new ArrayList<>(liczby);
                Collections.sort(posortowane);

                double wynik;

                if (posortowane.size() % 2 != 0) {
                    wynik = posortowane.get(posortowane.size() / 2);
                } else {
                    int srodek1 = posortowane.get(posortowane.size() / 2 - 1);
                    int srodek2 = posortowane.get(posortowane.size() / 2);

                    wynik = (srodek1 + srodek2) / 2.0;
                }

               wynikTXT.setText("mediana: " + wynik);

            }
        });

        dominanta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (liczby.isEmpty()) {
                    Toast.makeText(MainActivity.this, "najpierw wylosuj liczby", Toast.LENGTH_SHORT).show();
                    return;
                }

                int najczestsza = liczby.get(0);
                int maxWystapien = 0;

                for (int i = 0; i < liczby.size(); i++) {
                    int aktualna = liczby.get(i);
                    int wystapienia = 0;

                    for (int j = 0; j < liczby.size(); j++) {
                        if (liczby.get(j) == aktualna) {
                            wystapienia++;
                        }
                    }

                    if (wystapienia > maxWystapien) {
                        maxWystapien = wystapienia;
                        najczestsza = aktualna;
                    }
                }

                if (maxWystapien == 1) {
                    wynikTXT.setText("brak dominanty");
                } else {
                    wynikTXT.setText("dominanta: " + najczestsza + " (występuje " + maxWystapien + " razy)");
                }
            }
        });

        suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int suma = 0;

                for(int i = 0; i < liczby.size() ;i++){
                    int liczba = liczby.get(i);
                    suma += liczba;
                }
                wynikTXT.setText("suma liczb z listy to: " + suma);
            }
        });

        max.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ArrayList<Integer> posortowane = new ArrayList<>(liczby);
                Collections.sort(posortowane);
                Collections.reverse(posortowane);

                int najwieksza = posortowane.get(0);

                wynikTXT.setText("najwieksza wartosc to " + najwieksza);
            }
        });

        min.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ArrayList<Integer> posortowane = new ArrayList<>(liczby);
                Collections.sort(posortowane);

                int najmniejsza = posortowane.get(0);

                wynikTXT.setText("najmniejsza wartosc to " + najmniejsza);
            }
        });
    }
}