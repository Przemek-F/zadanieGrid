package com.example.myapplication;

import android.os.Bundle;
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
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button losuj, mediana, dominanta, suma, max, min, srednia;
    TextView wynik;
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

        listView = findViewById(R.id.Listview);
        losuj.setOnClickListener(v -> {
            try {
                int ileLiczb = Integer.parseInt(ile.getText().toString());
                int min = Integer.parseInt(od.getText().toString());
                int max = Integer.parseInt(Do.getText().toString());

                if (ileLiczb <= 0) {
                    Toast.makeText(this, "Podaj liczbę większą od 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (min > max) {
                    Toast.makeText(this, "Wartość OD nie może być większa od DO", Toast.LENGTH_SHORT).show();
                    return;
                }
                ArrayList<Integer> liczby = new ArrayList<>();
                Random random = new Random();
                for (int i = 0; i < ileLiczb; i++) {
                    int liczba = random.nextInt(max - min + 1) + min;
                    liczby.add(liczba);
                }
                ArrayAdapter<Integer> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, liczby
                );
                listView.setAdapter(adapter);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Wypełnij wszystkie pola poprawnymi liczbami", Toast.LENGTH_SHORT).show();
            }
            });
    }
}