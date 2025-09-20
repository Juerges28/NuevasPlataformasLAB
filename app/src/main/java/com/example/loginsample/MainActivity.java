package com.example.loginsample;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    private EditText editName, editSurname, editEmail, editNumber, editBlood;
    private Button btnRegister, btnRead;

    private static final String FILE_NAME = "inscripciones.txt";
    private static final String TAG = "ConferenciaApp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editSurname = findViewById(R.id.editSurname);
        editEmail = findViewById(R.id.editEmail);
        editNumber = findViewById(R.id.editNumber);
        editBlood = findViewById(R.id.editBlood);

        btnRegister = findViewById(R.id.btnRegister);
        btnRead = findViewById(R.id.btnRead);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String datos = "Nombre: " + editName.getText().toString() + "\n" +
                        "Apellido: " + editSurname.getText().toString() + "\n" +
                        "Correo: " + editEmail.getText().toString() + "\n" +
                        "Teléfono: " + editNumber.getText().toString() + "\n" +
                        "Grupo sanguíneo: " + editBlood.getText().toString() + "\n\n";

                try {
                    FileOutputStream fos = openFileOutput(FILE_NAME, MODE_APPEND);
                    fos.write(datos.getBytes());
                    fos.close();
                    Log.d(TAG, "Datos guardados correctamente.");
                } catch (Exception e) {
                    Log.e(TAG, "Error al guardar", e);
                }
            }
        });

        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    FileInputStream fis = openFileInput(FILE_NAME);
                    BufferedReader br = new BufferedReader(new InputStreamReader(fis));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        sb.append(line).append("\n");
                    }
                    br.close();
                    fis.close();

                    Log.d(TAG, "Datos almacenados:\n" + sb.toString());
                } catch (Exception e) {
                    Log.e(TAG, "Error al leer archivo", e);
                }
            }
        });
    }
}
