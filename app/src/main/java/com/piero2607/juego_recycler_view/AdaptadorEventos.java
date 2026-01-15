package com.piero2607.juego_recycler_view;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorEventos extends RecyclerView.Adapter<AdaptadorEventos.SostenDeVistas>{
    Context context;
    ArrayList<EvenModel> events;

    public AdaptadorEventos(Context context, ArrayList<EvenModel> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    public SostenDeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.tarjeta,parent,false);
        return new SostenDeVistas(view,this);
    }

    @Override
    public void onBindViewHolder(@NonNull AdaptadorEventos.SostenDeVistas sosten, int position) {
        EvenModel evento=events.get(position);
        sosten.tvName.setText(evento.evenName);
        sosten.tvDate.setText(evento.evenDate);
        sosten.tvLocation.setText(evento.evenLocation);

        if (evento.fallo){
            sosten.itemView.setAlpha(0.6f);
        }else{
            sosten.itemView.setAlpha(1f);
        }

    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public class SostenDeVistas extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvLocation;
        AdaptadorEventos adapter;
        public SostenDeVistas(@NonNull View itemView, AdaptadorEventos adapter) {
            super(itemView);
            this.adapter=adapter;
            tvName=itemView.findViewById(R.id.evenName);
            tvDate=itemView.findViewById(R.id.evenDate);
            tvLocation=itemView.findViewById(R.id.evenLocation);


            itemView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    LayoutInflater inflater=(LayoutInflater) itemView.getContext().getSystemService(itemView.getContext().LAYOUT_INFLATER_SERVICE);
                    View dialog=inflater.inflate(R.layout.alert_dialog,null);
                    EditText etRespuesta = dialog.findViewById(R.id.etRespuesta);
                    Button btnVerificar = dialog.findViewById(R.id.button);

                    AlertDialog alertDialog = new AlertDialog.Builder(itemView.getContext())
                            .setTitle(tvName.getText())
                            .setMessage("¿Introduce el año?")
                            .setView(dialog).create();

                    alertDialog.show();

                    btnVerificar.setOnClickListener(view ->{
                        String respuesta=etRespuesta.getText().toString().trim();
                        if (respuesta.isEmpty()){
                            etRespuesta.setError("Introduce un año");
                            return;
                        }
                        int posicion=getAdapterPosition();
                        if (posicion==RecyclerView.NO_POSITION)return;

                        EvenModel evento=adapter.events.get(posicion);
                        String fecha=evento.evenDate;
                        String anioCorrecto= fecha.replaceAll("[^0-9]", "");

                        if (respuesta.equals(anioCorrecto)){
                            Toast.makeText(inflater.getContext(),"CORRCTO FELIPE",Toast.LENGTH_SHORT).show();
                            adapter.events.remove(posicion);
                            adapter.notifyItemRemoved(posicion);
                            adapter.notifyItemRangeChanged(posicion, adapter.events.size());
                        }
                        else{
                            Toast.makeText(inflater.getContext(),"SIGUE INTENTANDO FELIPE",Toast.LENGTH_SHORT).show();
                            evento.fallo=true;
                            itemView.setAlpha(0.6f);

                        }
                        alertDialog.dismiss();


                    });


                }
            });
        }
    }
}
