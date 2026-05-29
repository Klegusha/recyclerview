package com.example.recyclerview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RecyclerView.LayoutManager menedzer1;
    private ArrayList<Salatka> salatka;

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

        recyclerView = findViewById(R.id.widok1);
        salatka = zrobSalatke();
        menedzer1 = new GridLayoutManager(this, 1);
        recyclerView.setLayoutManager(menedzer1);
        Adapter1 adapter = new Adapter1(salatka);
        recyclerView.setAdapter(adapter);
    }

    private ArrayList<Salatka> zrobSalatke() {
        ArrayList<Salatka> salatka = new ArrayList<>();
        salatka.add(new Salatka(R.drawable.jajko, "Salatka z jajkiem"));
        salatka.add(new Salatka(R.drawable.caprese, "Sałatka z caprese"));
        salatka.add(new Salatka(R.drawable.krewetki, "Sałatka z krewetkami"));
        salatka.add(new Salatka(R.drawable.owocowa, "Sałatka z owocami"));
        salatka.add(new Salatka(R.drawable.salata1, "Marchewki"));
        salatka.add(new Salatka(R.drawable.salata2, "Łosos"));
        salatka.add(new Salatka(R.drawable.salata3, "Pesto"));
        return salatka;
    }

    public class Adapter1 extends RecyclerView.Adapter<Adapter1.ViewHolder> {
        private ArrayList<Salatka> s1;

        public Adapter1(ArrayList<Salatka> salatka1) {
            s1 = salatka1;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_salatki, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Salatka salata = s1.get(position);
            holder.obrazekSalatki.setImageResource(salata.obrazek);
            holder.nazwaSalatki.setText(salata.nazwa);
        }

        @Override
        public int getItemCount() {
            return s1.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            public ImageView obrazekSalatki;
            public TextView nazwaSalatki;

            public ViewHolder(View v) {
                super(v);
                obrazekSalatki = v.findViewById(R.id.obrazek1);
                nazwaSalatki = v.findViewById(R.id.nazwa);
            }
        }
    }
}
