package com.example.edumanager;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText usuario, clave;
    CheckBox recordar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usuario = findViewById(R.id.txtUsuario);
        clave = findViewById(R.id.txtClave);
        recordar = findViewById(R.id.chkRecordar);

        loadCredencialesSP();

        Log.e("OnCreate", "Lanzamiento 1");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.e("OnStart", "Lanzamiento 2");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.e("OnResume", "Lanzamiento 3");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.e("OnPause", "Lanzamiento 4");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.e("OnStop", "Lanzamiento 5");
    }

    //SharedPreference
    private void loadCredencialesSP() {
        SharedPreferences spLogin = getSharedPreferences("Credenciales", Context.MODE_PRIVATE);
        String infoUsuario = spLogin.getString("UsuarioSP", "");
        String infoClave = spLogin.getString("ClaveSP", "");
        boolean recordarSP = spLogin.getBoolean("Recordar", false);

        usuario.setText(infoUsuario);
        clave.setText(infoClave);
        recordar.setChecked(recordarSP);
    }

    private void guardarCredencialesSP(String usuario, String clave) {
        SharedPreferences spLogin = getSharedPreferences("Credenciales", Context.MODE_PRIVATE);
        SharedPreferences.Editor spLoginEdit = spLogin.edit();
        spLoginEdit.putString("UsuarioSP", usuario);
        spLoginEdit.putString("ClaveSP", clave);
        spLoginEdit.putBoolean("Recordar", true);
        spLoginEdit.commit();

    }

    public void iniciarSesion(View v) {
        String user = usuario.getText().toString().trim();
        String pass = clave.getText().toString().trim();

        if (
                (user.equals("emely") && pass.equals("1234")) ||
                        (user.equals("johan") && pass.equals("1234")) ||
                        (user.equals("heidy") && pass.equals("1234")) ||
                        (user.equals("bryan") && pass.equals("1234")) ||
                        (user.equals("eduardo") && pass.equals("1234"))
        ) {

            if (recordar.isChecked()) {
                guardarCredencialesSP(user, pass);
            }
            Toast.makeText(this, "Acceso Concedido", Toast.LENGTH_LONG).show();
            Intent rutaPrincipal = new Intent(this, MainActivity.class);
            startActivity(rutaPrincipal);

        } else {
            Toast.makeText(this, "Datos Incorrectos", Toast.LENGTH_LONG).show();
        }
    }
    public void registrarse(View v) {
        Intent rutaRegistrarse = new Intent(this, RegisterActivity.class);
        startActivity(rutaRegistrarse);
    }
}