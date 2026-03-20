package com.example.raptaptap;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int nrOfClicks = 0;
    TextView ClickText, TimeLeftText, HighscoreText;
    CountDownTimer timer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        ClickText = findViewById(R.id.ClickNumberText);
        TimeLeftText = findViewById(R.id.TimeText);
        HighscoreText = findViewById(R.id.HighscoreText);

        SharedPreferences data = getPreferences(Context.MODE_PRIVATE);
        int savedHighScore = data.getInt("highscore", 0);
        HighscoreText.setText("Current Highscore: " + savedHighScore);


        timer = new CountDownTimer(15*1000, 100) {
            @Override
            public void onFinish() {
                TimeLeftText.setText("Time Left: 00:00");

                SharedPreferences data = getPreferences(Context.MODE_PRIVATE);
                int savedHighScore = data.getInt("highscore", 0);

                if(nrOfClicks > savedHighScore){
                    HighscoreText.setText("Current Highscore: " + nrOfClicks);
                    SharedPreferences.Editor dataEdit = data.edit();
                    dataEdit.putInt("highscore", nrOfClicks);
                    dataEdit.apply();
                    //TODO Gör en top 5 leaderboard istället
                }
            }

            @Override
            public void onTick(long millisUntilFinished) {
                int seconds = (int)millisUntilFinished/1000;
                int millis = (int)millisUntilFinished-seconds*1000;
                TimeLeftText.setText("Time Left: " + seconds + ":" + millis);
            }
        };
    }

    public void OnStartTimeClick(View view){
        nrOfClicks = 0;
        ClickText.setText(String.valueOf(nrOfClicks));
        timer.start();
    }

    public void OnGameButtonClick(View view){
        nrOfClicks++;
        ClickText.setText(String.valueOf(nrOfClicks));
    }
}