package com.example.kosci;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Button przyciskRzucaj;
    private Button przyciskResetuj;

    private ImageView[] obrazyKosci;

    private TextView wynikRzutu;

    private TextView wynikSumaryczny;

    private int sumaGry=0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        przyciskRzucaj = findViewById(R.id.przyciskRzucania);
        przyciskResetuj = findViewById(R.id.przyciskResetuj);

        obrazyKosci = new ImageView[5];
        obrazyKosci[0] = findViewById(R.id.imageView);
        obrazyKosci[1] = findViewById(R.id.imageView2);
        obrazyKosci[2] = findViewById(R.id.imageView3);
        obrazyKosci[3] = findViewById(R.id.imageView4);
        obrazyKosci[4] = findViewById(R.id.imageView5);

        wynikRzutu = findViewById(R.id.wynikRz);
        wynikSumaryczny = findViewById(R.id.wynikSuma);

        int[] obrazki = new int[]{
                R.drawable.question,
                R.drawable.k1,
                R.drawable.k2,
                R.drawable.k3,
                R.drawable.k4,
                R.drawable.k5,
                R.drawable.k6
        };

        przyciskRzucaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int[] rzuty = rzucWszystkimiKoscmi();
                        for(int i = 0 ; i < obrazyKosci.length ; i++){
                            obrazyKosci[i].setImageResource(obrazki[rzuty[i]]);
                        }
                        int suma = sumaKosci(rzuty);
                        wynikRzutu.setText("wynik to: " + suma);
                        sumaGry+=suma;
                        wynikSumaryczny.setText("wynik gry to: "+sumaGry);
                    }
                }
        );

        przyciskResetuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        sumaGry=0;
                        wynikRzutu.setText("wynik to: 0");
                        wynikSumaryczny.setText("wynik gry to: 0");
                        for(int i = 0 ; i < obrazyKosci.length ; i++){
                            obrazyKosci[i].setImageResource(obrazki[0]);
                        }
                    }
                }
        );

    }
    private int[] rzucWszystkimiKoscmi(){
        int[] rzuty = new int[5];
        Random random = new Random();
        for (int i = 0 ; i < rzuty.length ; i++){
            rzuty[i] = random.nextInt(6)+1;
        }
        return rzuty;
    }

    private int sumaKosci(int[] listaOczek){
        int suma=0;
        for(int i = 0 ; i < listaOczek.length ; i++){
            suma+=listaOczek[i];
        }
        return suma;
    }

}