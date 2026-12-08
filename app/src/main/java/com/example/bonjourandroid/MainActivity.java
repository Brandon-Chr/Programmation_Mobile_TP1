package com.example.bonjourandroid;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etPrenom;
    private TextView tvMessage;
    private TextView tvCompteur;
    private int compteur = 0;
    private static final String TAG = "CycleDeVie";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etPrenom = findViewById(R.id.etPrenom);
        tvMessage = findViewById(R.id.tvMessage);
        tvCompteur = findViewById(R.id.tvCompteur);
        Button btnSaluer = findViewById(R.id.btnSaluer);
        Button btnReset = findViewById(R.id.btnReset);

        btnSaluer.setOnClickListener(v -> saluer());

        btnReset.setOnClickListener(v -> {
            compteur = 0;
            tvMessage.setText("");
            etPrenom.setText("");
            afficherCompteur();
        });

        afficherCompteur();
        Log.d(TAG, "onCreate");
    }

    private void saluer() {
        String prenom = etPrenom.getText().toString().trim();
        if (prenom.isEmpty()) {
            Toast.makeText(this, R.string.erreur_prenom_vide, Toast.LENGTH_SHORT).show();
            return;
        }
        tvMessage.setText(getString(R.string.message_bonjour, prenom));
        compteur++;
        afficherCompteur();
    }

    private void afficherCompteur() {
        tvCompteur.setText(getString(R.string.compteur, compteur));
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }
}