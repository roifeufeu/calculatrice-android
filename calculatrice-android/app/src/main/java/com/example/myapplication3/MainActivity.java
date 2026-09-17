package com.example.myapplication3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvResultat;

    private String premierNombre = "";
    private String deuxiemeNombre = "";
    private String operateur = "";

    private boolean saisieDeuxiemeNombre = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResultat = findViewById(R.id.tvResultat);


        Button bt0 = findViewById(R.id.bt0);
        Button bt1 = findViewById(R.id.bt1);
        Button bt2 = findViewById(R.id.bt2);
        Button bt3 = findViewById(R.id.bt3);
        Button bt4 = findViewById(R.id.bt4);
        Button bt5 = findViewById(R.id.bt5);
        Button bt6 = findViewById(R.id.bt6);
        Button bt7 = findViewById(R.id.bt7);
        Button bt8 = findViewById(R.id.bt8);
        Button bt9 = findViewById(R.id.bt9);


        Button btAdd = findViewById(R.id.btAdd);
        Button btSub = findViewById(R.id.btSub);
        Button btMul = findViewById(R.id.btMul);
        Button btDiv = findViewById(R.id.btDiv);


        Button btC = findViewById(R.id.btC);
        Button btEgal = findViewById(R.id.btEgal);


        bt0.setOnClickListener(this);
        bt1.setOnClickListener(this);
        bt2.setOnClickListener(this);
        bt3.setOnClickListener(this);
        bt4.setOnClickListener(this);
        bt5.setOnClickListener(this);
        bt6.setOnClickListener(this);
        bt7.setOnClickListener(this);
        bt8.setOnClickListener(this);
        bt9.setOnClickListener(this);

        btAdd.setOnClickListener(this);
        btSub.setOnClickListener(this);
        btMul.setOnClickListener(this);
        btDiv.setOnClickListener(this);

        btC.setOnClickListener(this);
        btEgal.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.bt0) {
            ajouterChiffre("0");
        } else if (v.getId() == R.id.bt1) {
            ajouterChiffre("1");
        } else if (v.getId() == R.id.bt2) {
            ajouterChiffre("2");
        } else if (v.getId() == R.id.bt3) {
            ajouterChiffre("3");
        } else if (v.getId() == R.id.bt4) {
            ajouterChiffre("4");
        } else if (v.getId() == R.id.bt5) {
            ajouterChiffre("5");
        } else if (v.getId() == R.id.bt6) {
            ajouterChiffre("6");
        } else if (v.getId() == R.id.bt7) {
            ajouterChiffre("7");
        } else if (v.getId() == R.id.bt8) {
            ajouterChiffre("8");
        } else if (v.getId() == R.id.bt9) {
            ajouterChiffre("9");
        } else if (v.getId() == R.id.btAdd) {
            choisirOperateur("+");
        } else if (v.getId() == R.id.btSub) {
            choisirOperateur("-");
        } else if (v.getId() == R.id.btMul) {
            choisirOperateur("*");
        } else if (v.getId() == R.id.btDiv) {
            choisirOperateur("/");
        } else if (v.getId() == R.id.btC) {
            effacer();
        } else if (v.getId() == R.id.btEgal) {
            calculer();
        }
    }

    private void ajouterChiffre(String chiffre) {
        if (!saisieDeuxiemeNombre) {
            premierNombre = premierNombre + chiffre;
        } else {
            deuxiemeNombre = deuxiemeNombre + chiffre;
        }

        tvResultat.setText(premierNombre + operateur + deuxiemeNombre);
    }


    private void choisirOperateur(String op) {
        if (!premierNombre.equals("")) {
            operateur = op;
            saisieDeuxiemeNombre = true;

            tvResultat.setText(premierNombre + operateur);
        }
    }
    private void effacer() {
        premierNombre = "";
        deuxiemeNombre = "";
        operateur = "";
        saisieDeuxiemeNombre = false;
        tvResultat.setText("0");
    }

    private void calculer() {
        if (premierNombre.equals("") || deuxiemeNombre.equals("") || operateur.equals("")) {
            return;
        }

        double nb1 = Double.parseDouble(premierNombre);
        double nb2 = Double.parseDouble(deuxiemeNombre);
        double resultat = 0;

        if (operateur.equals("+")) {
            resultat = nb1 + nb2;
        } else if (operateur.equals("-")) {
            resultat = nb1 - nb2;
        } else if (operateur.equals("*")) {
            resultat = nb1 * nb2;
        } else if (operateur.equals("/")) {
            if (nb2 == 0) {
                tvResultat.setText("Erreur");
                return;
            }
            resultat = nb1 / nb2;
        }

        if (resultat == (int) resultat) {
            tvResultat.setText(String.valueOf((int) resultat));
            premierNombre = String.valueOf((int) resultat);
        } else {
            tvResultat.setText(String.valueOf(resultat));
            premierNombre = String.valueOf(resultat);
        }

        deuxiemeNombre = "";
        operateur = "";
        saisieDeuxiemeNombre = false;
    }
}