package com.fp25.juegohistoricalrecicler;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdapatadorPaEventos extends RecyclerView.Adapter<AdapatadorPaEventos.SostenedordeVistas> {

    Context contexto;

    ArrayList<EventModel> eventos;

    public AdapatadorPaEventos(Context contexto, ArrayList<EventModel> eventos) {
        this.contexto = contexto;
        this.eventos = eventos;
    }



    @NonNull
    @Override
    public AdapatadorPaEventos.SostenedordeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater= LayoutInflater.from(contexto);
        View view =inflater.inflate(R.layout.cv_row,parent,false);
        return new AdapatadorPaEventos.SostenedordeVistas(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapatadorPaEventos.SostenedordeVistas sostenedor, int position) {

        sostenedor.tvName.setText(eventos.get(position).getEventName());
        sostenedor.tvDate.setText(eventos.get(position).getEventDate());
        sostenedor.tvLocate.setText(eventos.get(position).getEventLocation());
    }

    @Override
    public int getItemCount() {
        return eventos.size();
    }


    public static class SostenedordeVistas extends RecyclerView.ViewHolder{

        TextView tvName,tvDate,tvLocate;

        public SostenedordeVistas(@NonNull View itemView) {
            super(itemView);
            tvName=itemView.findViewById(R.id.tvEvent);
            tvDate=itemView.findViewById(R.id.tvDate);
            tvLocate=itemView.findViewById(R.id.tvLocation);
        }
    }

}
