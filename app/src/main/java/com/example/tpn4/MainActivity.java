package com.example.tpn4;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 100, 50, 100);

        EditText edtCNE = new EditText(this);
        edtCNE.setHint("CNE");

        EditText edtPrenom = new EditText(this);
        edtPrenom.setHint("Prénom");

        EditText edtNom = new EditText(this);
        edtNom.setHint("Nom");

        EditText edtEmail = new EditText(this);
        edtEmail.setHint("Adresse email");

        Button btnAfficher = new Button(this);
        btnAfficher.setText("Afficher les informations");

        layout.addView(edtCNE);
        layout.addView(edtPrenom);
        layout.addView(edtNom);
        layout.addView(edtEmail);
        layout.addView(btnAfficher);

        setContentView(layout);

        btnAfficher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String cne = edtCNE.getText().toString();
                String prenom = edtPrenom.getText().toString();
                String nom = edtNom.getText().toString();
                String email = edtEmail.getText().toString();


                String message = "CNE: " + cne + "\n"
                        + "Prénom: " + prenom + "\n"
                        + "Nom: " + nom + "\n"
                        + "Email: " + email;


                Toast toast = Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG);
                toast.setGravity(Gravity.CENTER, 0, 0);
                toast.show();
            }
        });
    }
}