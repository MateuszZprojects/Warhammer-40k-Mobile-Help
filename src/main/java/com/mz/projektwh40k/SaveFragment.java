package com.mz.projektwh40k;


import static com.mz.projektwh40k.MainActivity.*;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class SaveFragment extends Fragment {


    static Button buttonSave;
    Button buttonView;



    public SaveFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static SaveFragment newInstance(String param1, String param2) {
        SaveFragment fragment = new SaveFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.save_fragment, container, false);
        BazaDanych db = new BazaDanych(getActivity());

        buttonSave = (Button)v.findViewById(R.id.buttonSave);
        buttonView = (Button)v.findViewById(R.id.buttonView);

        buttonSave.setEnabled(false);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getActivity(),"Zapisano wynik",Toast.LENGTH_SHORT).show();
                Wynik wynik2 = new Wynik(player1.toString(),player2.toString() ,Integer.toString(p1score),Integer.toString(p2score),czas);
                db.dodajWynik(wynik2, 1);
            }
        });

        buttonView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), ScoreActivity.class);
                startActivity(intent);
            }
        });

        return v;
    }

    public static void buttonmode(boolean mode){
        if(mode==true) buttonSave.setEnabled(true);
        else buttonSave.setEnabled(false);
    }
}