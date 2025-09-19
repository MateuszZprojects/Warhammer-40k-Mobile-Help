package com.mz.projektwh40k;


import static com.mz.projektwh40k.MainActivity.*;

import android.app.Activity;
import android.content.Context;
import android.inputmethodservice.Keyboard;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ScoreFragment extends Fragment {

    boolean editmode=true;

    Button buttonGIVE5;
    Button buttonGIVE10;
    Button buttonGIVE15;

    Button buttonTAKE5;
    Button buttonTAKE10;
    Button buttonTAKE15;

    Button buttonPlayer1;
    Button buttonPlayer2;

    Button buttonEdit;

    EditText editTextPlayer1;
    EditText editTextPlayer2;

    TextView textViewPoints1;
    TextView textViewPoints2;

    public ScoreFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static ScoreFragment newInstance(String param1, String param2) {
        ScoreFragment fragment = new ScoreFragment();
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
        View v = inflater.inflate(R.layout.score_fragment, container, false);

        buttonGIVE5 = (Button)v.findViewById(R.id.buttonGIVE5);
        buttonGIVE10 = (Button)v.findViewById(R.id.buttonGIVE10);
        buttonGIVE15 = (Button)v.findViewById(R.id.buttonGIVE15);

        buttonTAKE5 = (Button)v.findViewById(R.id.buttonTAKE5);
        buttonTAKE10 = (Button)v.findViewById(R.id.buttonTAKE10);
        buttonTAKE15 = (Button)v.findViewById(R.id.buttonTAKE15);

        buttonPlayer1 = (Button)v.findViewById(R.id.buttonPlayer1);
        buttonPlayer2 = (Button)v.findViewById(R.id.buttonPlayer2);

        buttonEdit = (Button)v.findViewById(R.id.buttonEdit);

        editTextPlayer1 = (EditText)v.findViewById(R.id.editTextPlayer1);
        editTextPlayer2 = (EditText)v.findViewById(R.id.editTextPlayer2);

        textViewPoints1 = (TextView)v.findViewById(R.id.textViewPoints1);
        textViewPoints2 = (TextView)v.findViewById(R.id.textViewPoints2);

        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editmode==true){
                    Toast.makeText(getActivity(),"Tryb edycji - aktywny",Toast.LENGTH_SHORT).show();
                    editTextPlayer1.setBackgroundColor(0xFFeded18);
                    editTextPlayer2.setBackgroundColor(0xFFeded18);
                    textViewPoints1.setBackgroundColor(0xFFced1d6);
                    textViewPoints2.setBackgroundColor(0xFFced1d6);
                    editTextPlayer1.setFocusable(true);
                    editTextPlayer1.setFocusableInTouchMode(true);
                    editTextPlayer2.setFocusable(true);
                    editTextPlayer2.setFocusableInTouchMode(true);
                    buttonPlayer1.setEnabled(false);
                    buttonPlayer2.setEnabled(false);
                    buttonGIVE5.setEnabled(false);
                    buttonGIVE10.setEnabled(false);
                    buttonGIVE15.setEnabled(false);
                    buttonTAKE5.setEnabled(false);
                    buttonTAKE10.setEnabled(false);
                    buttonTAKE15.setEnabled(false);
                    editmode=false;
                    editPlayer=0;

                }
                else if(editmode==false) {
                    Toast.makeText(getActivity(),"Tryb edycji - nieaktywny",Toast.LENGTH_SHORT).show();
                    editTextPlayer1.setBackgroundColor(0xD0A5A4A4);
                    editTextPlayer2.setBackgroundColor(0xD0A5A4A4);
                    editTextPlayer1.setFocusable(false);
                    editTextPlayer1.setFocusableInTouchMode(false);
                    editTextPlayer2.setFocusable(false);
                    editTextPlayer2.setFocusableInTouchMode(false);
                    buttonPlayer1.setEnabled(true);
                    buttonPlayer2.setEnabled(true);
                    buttonGIVE5.setEnabled(true);
                    buttonGIVE10.setEnabled(true);
                    buttonGIVE15.setEnabled(true);
                    buttonTAKE5.setEnabled(true);
                    buttonTAKE10.setEnabled(true);
                    buttonTAKE15.setEnabled(true);
                    player1=editTextPlayer1.getText().toString();
                    player2=editTextPlayer2.getText().toString();
                    editmode=true;
                }
            }
        });

        buttonPlayer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { Toast.makeText(getActivity(),"Aktywny gracz: 1",Toast.LENGTH_SHORT).show(); editPlayer=1; textViewPoints1.setBackgroundColor(0xFFeded18);   textViewPoints2.setBackgroundColor(0xD0A5A4A4);}});

        buttonPlayer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { Toast.makeText(getActivity(),"Aktywny gracz: 2",Toast.LENGTH_SHORT).show(); editPlayer=2; textViewPoints2.setBackgroundColor(0xFFeded18);   textViewPoints1.setBackgroundColor(0xD0A5A4A4);}});

        buttonGIVE5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
               if(editPlayer==1){ p1score+=5; textViewPoints1.setText(Integer.toString(p1score));}
               if(editPlayer==2){ p2score+=5; textViewPoints2.setText(Integer.toString(p2score));}
                }        });

        buttonGIVE10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
                if(editPlayer==1){ p1score+=10; textViewPoints1.setText(Integer.toString(p1score));}
                if(editPlayer==2){ p2score+=10; textViewPoints2.setText(Integer.toString(p2score));}
            }        });

        buttonGIVE15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
                if(editPlayer==1){ p1score+=15; textViewPoints1.setText(Integer.toString(p1score));}
                if(editPlayer==2){ p2score+=15; textViewPoints2.setText(Integer.toString(p2score));}
            }        });

        buttonTAKE5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
                if(editPlayer==1){ p1score-=5; textViewPoints1.setText(Integer.toString(p1score));}
                if(editPlayer==2){ p2score-=5; textViewPoints2.setText(Integer.toString(p2score));}
            }        });

        buttonTAKE10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
                if(editPlayer==1){ p1score-=10; textViewPoints1.setText(Integer.toString(p1score));}
                if(editPlayer==2){ p2score-=10; textViewPoints2.setText(Integer.toString(p2score));}
            }        });

        buttonTAKE15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editPlayer==0) { Toast.makeText(getActivity(),"Nie wybrano gracza",Toast.LENGTH_SHORT).show();}
                if(editPlayer==1){ p1score-=15; textViewPoints1.setText(Integer.toString(p1score));}
                if(editPlayer==2){ p2score-=15; textViewPoints2.setText(Integer.toString(p2score));}
            }        });

        return v;
    }
}