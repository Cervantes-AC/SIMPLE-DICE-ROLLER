package com.example.simplediceroller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myButtonListenerMethod();
    }

    public void myButtonListenerMethod() {
        Button button = findViewById(R.id.rollButton);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                int rollResult = rand.nextInt(6) + 1;

                TextView diceResult = findViewById(R.id.diceResult);
                diceResult.setText(Integer.toString(rollResult));

                ImageView img = findViewById(R.id.diceImage);

                switch (rollResult) {
                    case 1:
                        img.setImageResource(R.drawable.dice_1);
                        break;
                    case 2:
                        img.setImageResource(R.drawable.dice_2);
                        break;
                    case 3:
                        img.setImageResource(R.drawable.dice_3);
                        break;
                    case 4:
                        img.setImageResource(R.drawable.dice_4);
                        break;
                    case 5:
                        img.setImageResource(R.drawable.dice_5);
                        break;
                    case 6:
                        img.setImageResource(R.drawable.dice_6);
                        break;
                }
            }
        });
    }
}
