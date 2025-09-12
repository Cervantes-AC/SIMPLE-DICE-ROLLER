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
                // add value to the image
                int rollResult1 = rand.nextInt(6) + 1;
                int rollResult2 = rand.nextInt(6) + 1;

                TextView diceResult = findViewById(R.id.diceResult);
//                ImageView img1 = findViewById(R.id.diceImage1);
                ImageView img2 = findViewById(R.id.diceImage2);

                // Start roll animations
                Animation rollAnim = AnimationUtils.loadAnimation(MainActivity.this, R.anim.roll_animation);
//                img1.startAnimation(rollAnim);
//                img2.startAnimation(rollAnim);

                // Show results after animation
//                img1.postDelayed(() -> {
//                    diceResult.setText("Result: " + rollResult1 + " + " + rollResult2 + " = " + (rollResult1 + rollResult2));

//                    setDiceImage(img1, rollResult1);
                    setDiceImage(img2, rollResult2);
//                }, 500); // match animation duration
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
