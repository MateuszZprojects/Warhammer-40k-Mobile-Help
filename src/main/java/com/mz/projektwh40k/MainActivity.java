package com.mz.projektwh40k;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.logging.Logger;

public class MainActivity extends AppCompatActivity {

    Handler handler; // Obiekt handler służy do przekazywania wiadomości pomiędzy wątkami


    //zmienne
    public static String player1 = "player1_name";
    public static String player2 = "player2_name";
    public static String czas = "00:00:00";
    public static int p1score = 0;
    public static int p2score = 0;
    public static int editPlayer=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
     //   BazaDanych db = new BazaDanych(this);
      //  if(db.getRowCount()==0){            Wynik wynik2 = new Wynik("X","X","0","0","00:00:00");            db.dodajWynik(wynik2, 1);        }
        getSupportFragmentManager().beginTransaction().add(R.id.frame_score, new ScoreFragment()).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.frame_time, new TimeFragment()).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.frame_round, new RoundFragment()).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.frame_save, new SaveFragment()).commit();




    }
}