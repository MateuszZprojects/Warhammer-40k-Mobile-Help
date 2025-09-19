package com.mz.projektwh40k;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

public class Timer implements Runnable {
    Handler handler;
    public static boolean active=false;
    public static int sekundy =0;
    public static int minuty =0;
    public static int godziny =0;
    String sekundy_text="";
    String minuty_text="";
    String godziny_text="";
    String czas;
    Thread thread;

    Timer(Handler handler){
        this.handler=handler;
        thread=new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        while(true){
            while(active){
                sekundy++;
                if(sekundy==60){
                    minuty++;
                    sekundy=0;
                }
                if(minuty==60){
                    godziny++;
                    minuty=0;
                }
                if(sekundy<10){     sekundy_text="0"+sekundy;                   }
                else {              sekundy_text=Integer.toString(sekundy);     }

                if(minuty<10) {     minuty_text="0"+minuty;                     }
                else {              minuty_text=Integer.toString(minuty);       }

                if(godziny<10){     godziny_text="0"+godziny;                   }
                else{               godziny_text=Integer.toString(godziny);     }

                czas=godziny_text+":"+minuty_text+":"+sekundy_text;
                Message message = new Message();
                message.obj=czas;
                Bundle bundle = new Bundle();
                bundle.putString("Time", czas);
                message.setData(bundle);
                handler.sendMessage(message);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }


        }
    }
}



