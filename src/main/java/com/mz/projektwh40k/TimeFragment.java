package com.mz.projektwh40k;


import static com.mz.projektwh40k.MainActivity.*;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class TimeFragment extends Fragment {

    Handler handler; // Obiekt handler służy do przekazywania wiadomości pomiędzy wątkami
    TextView text_time;
    Button button_start;
    Button button_stop;
    Button button_reset;

    public TimeFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static TimeFragment newInstance(String param1, String param2) {
        TimeFragment fragment = new TimeFragment();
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
        View v = inflater.inflate(R.layout.time_fragment, container, false);
        text_time = (TextView)v.findViewById(R.id.time);
        button_start = (Button)v.findViewById(R.id.timerstart);
        button_stop = (Button)v.findViewById(R.id.timerstop);
        button_reset = (Button)v.findViewById(R.id.timerreset);

        handler = new Handler(Looper.myLooper()){
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                Bundle bundle = msg.getData();
                czas = bundle.getString("Time");

                if(bundle.get("Time")!=null){                    text_time.setText(czas);                }
            }
        };

        new Timer(handler);

        button_start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                button_stop.setEnabled(true);
                button_reset.setEnabled(false);
                button_start.setEnabled(false);
                SaveFragment.buttonmode(false);
                Toast.makeText(getActivity(),"Timer start",Toast.LENGTH_SHORT).show();
                Timer.active=true;
            }
        });

        button_stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                button_stop.setEnabled(false);
                button_start.setEnabled(true);
                button_reset.setEnabled(true);
                SaveFragment.buttonmode(true);
                Toast.makeText(getActivity(),"Timer stop",Toast.LENGTH_SHORT).show();
                Timer.active=false;
            }
        });

        button_reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                button_start.setEnabled(true);
                button_reset.setEnabled(false);
                SaveFragment.buttonmode(false);
                Toast.makeText(getActivity(),"Timer reset",Toast.LENGTH_SHORT).show();
                Timer.active=false;
                Timer.sekundy=0;
                Timer.minuty=0;
                Timer.godziny=0;
                text_time.setText("00:00:00");
            }
        });

        return v;
    }

}