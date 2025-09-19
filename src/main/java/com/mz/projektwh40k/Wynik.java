package com.mz.projektwh40k;

public class Wynik {

    private String player1_name;
    private String player2_name;
    private String player1_score;
    private String player2_score;
    private String time;

    public Wynik(String nazwa1, String nazwa2, String wynik1, String wynik2, String time) {
        super();
        this.player1_name=nazwa1;
        this.player2_name=nazwa2;
        this.player1_score=wynik1;
        this.player2_score=wynik2;
        this.time=time;
    }

    public String getPlayer1_name() {        return player1_name;    }
    public void setPlayer1_name(String player1_name) {        this.player1_name = player1_name;    }

    public String getPlayer2_name() {        return player2_name;    }
    public void setPlayer2_name(String player2_name) {        this.player2_name = player2_name;    }

    public String getPlayer1_score() {        return player1_score;    }
    public void setPlayer1_score(String player1_score) {        this.player1_score = player1_score;    }

    public String getPlayer2_score() {        return player2_score;    }
    public void setPlayer2_score(String player2_score) {        this.player2_score = player2_score;    }

    public String getTime() {        return time;    }
    public void setTime(String time) {        this.time = time;    }
}