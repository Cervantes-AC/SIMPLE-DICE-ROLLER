package com.example.simplediceroller;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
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
                int rollResult1 = rand.nextInt(6) + 1;
                int rollResult2 = rand.nextInt(6) + 1;

                TextView diceResult = findViewById(R.id.diceResult);
                ImageView img1 = findViewById(R.id.diceImage1);
//                ImageView img2 = findViewById(R.id.diceImage2);

                // Calculate sum of dice
                int sum = rollResult1 + rollResult2;

//                // Change background color based on odd/even
//                View rootLayout = findViewById(R.id.rootLayout);
//                if (sum % 2 == 0) {
//                    rootLayout.setBackgroundColor(
//                            getResources().getColor(android.R.color.holo_blue_light)
//                    );
//                } else {
//                    rootLayout.setBackgroundColor(
//                            getResources().getColor(android.R.color.holo_red_light)
//                    );
//                }

                // Update result text
                diceResult.setText("Result: " + rollResult1 + " + " + rollResult2 + " = " + sum);

                // roll animation
                Animation rollAnim = AnimationUtils.loadAnimation(MainActivity.this, R.anim.roll_animation);
                img1.startAnimation(rollAnim);
//                img2.startAnimation(rollAnim);

                // Update dice image
                setDiceImage(img1, rollResult1);
//                setDiceImage(img2, rollResult2);
            }
        });
    }

    private void setDiceImage(ImageView img, int rollResult) {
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
}
