package com.piero2607.juego_recycler_view;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<EvenModel> ListasEventos=new ArrayList<>();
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

        RecyclerView recyclerView = findViewById(R.id.juego_Recycler);
        filTheModels();
        AdaptadorEventos adaptador = new AdaptadorEventos(this, ListasEventos);
        recyclerView.setAdapter(adaptador);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void filTheModels(){
        String[] evenNames=getResources().getStringArray(R.array.historic_event_names);
        String[] evenDates=getResources().getStringArray(R.array.historic_event_date);
        String[] evenLocations=getResources().getStringArray(R.array.historic_event_location);
        for (int i = 0; i < evenNames.length; i++) {
            ListasEventos.add(new EvenModel(evenNames[i], evenDates[i], evenLocations[i]));
        }

    }
}