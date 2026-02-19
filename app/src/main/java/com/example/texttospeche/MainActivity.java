package com.example.texttospeche;

import static android.widget.Toast.LENGTH_SHORT;

import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText edText;
    Button button,button1;
    TextToSpeech textToSpeech;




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


        edText = findViewById(R.id.edText);
        button = findViewById(R.id.button);
        button1 = findViewById(R.id.button1);

        textToSpeech = new TextToSpeech(MainActivity.this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int i) {

            }
        });


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edText.getText().toString().length()>0){
                    textToSpeech.speak(""+edText.getText().toString(),TextToSpeech.QUEUE_FLUSH,null,null);
                }else {
                    edText.setError("Input A Text");
                }




            }
        });





        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Are You Sure")
                        .setMessage("Okay")
                        .setCancelable(false)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {


                            }
                        })

                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Toast.makeText(MainActivity.this,"Thanks", LENGTH_SHORT).show();


                            }
                        })
                        .show();







            }
        });







    }

    @Override
    public void onBackPressed() {
         //super.onBackPressed();

        new AlertDialog.Builder(MainActivity.this)
                .setTitle("Confirm Exit !!")
                .setMessage("Do you Relly want to exit")
                .setIcon(R.drawable.alert)
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                        dialogInterface.dismiss();

                    }
                })


                .setPositiveButton("Yes Exit", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                        dialogInterface.dismiss();
                        finishAndRemoveTask();
                        Toast.makeText(MainActivity.this,"Successfully Exit", LENGTH_SHORT).show();

                    }

                    private void finishAndRemoveTask() {
                    }
                })
                .show();



    }




}