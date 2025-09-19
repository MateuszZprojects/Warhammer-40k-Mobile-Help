package com.mz.projektwh40k;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

import androidx.recyclerview.widget.RecyclerView;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private List<String> mData;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;

    // dane są przekazywane do konstruktora
    MyRecyclerViewAdapter(Context context, List<String> data) {
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
    }

    // w razie potrzeby wypełnia układ wiersza xml
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.recyclerview_row, parent, false);

        return new ViewHolder(view);
    }

    // wiąże dane z TextView w każdym wierszu
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        String animal = mData.get(position);
        holder.myTextView.setText(animal);
    }

    // całkowita liczba wierszy
    @Override
    public int getItemCount() {
        return mData.size();
    }

    // przechowuje i przetwarza widoki po ich przewinięciu poza ekran
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView myTextView;

        ViewHolder(View itemView) {
            super(itemView);
            myTextView = itemView.findViewById(R.id.textView);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }

    }

    // wygodna metoda uzyskiwania danych w pozycji kliknięcia
    String getItem(int id) {
        return mData.get(id);
    }

    // umożliwia przechwytywanie zdarzeń związanych z kliknięciami
    void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }



    // działanie nadrzędne wdroży tę metodę, aby reagować na zdarzenia związane z kliknięciem
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }

}
