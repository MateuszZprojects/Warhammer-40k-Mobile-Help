package com.mz.projektwh40k;


import static com.mz.projektwh40k.MainActivity.*;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class RoundFragment extends Fragment {


    Button buttonNext;

    TextView textViewPhase;
    TextView textViewRound;
    TextView textViewPlayer;

    int round=1, phase=0;
    String[] phases = {"Command", "Move","Psyhic","Shooting","Charge","Fight", "Morales"};

    public RoundFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static RoundFragment newInstance(String param1, String param2) {
        RoundFragment fragment = new RoundFragment();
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
        View v = inflater.inflate(R.layout.round_fragment, container, false);
        buttonNext = (Button)v.findViewById(R.id.buttonNext);

        textViewPhase = (TextView)v.findViewById(R.id.textViewPhase);
        textViewRound = (TextView)v.findViewById(R.id.textViewRound);
        textViewPlayer = (TextView)v.findViewById(R.id.textViewPlayer);

        textViewPlayer.setText(player1);

        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                phase++;
                if(phase>6) {
                    phase = 0;
                    if (textViewPlayer.getText() == player1) textViewPlayer.setText(player2);
                    else {
                        textViewPlayer.setText(player1);
                        round++;

                    }
                }
                textViewPhase.setText(phases[phase]);
                textViewRound.setText(Integer.toString(round));
                if(round>5){
                    buttonNext.setEnabled(false);
                    textViewPhase.setText("KONIEC");
                    textViewRound.setText("KONIEC");
                    textViewPlayer.setText("KONIEC");
                }
            }
        });

        return v;
    }


}