package com.example.threaddescarga;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnIniciarDescarga;
    private ProgressBar progressBarDescarga;
    private TextView tvEstadoDescarga;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean estado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnIniciarDescarga = findViewById(R.id.btnIniciarDescarga);
        progressBarDescarga = findViewById(R.id.progressBarDescarga);
        tvEstadoDescarga = findViewById(R.id.tvEstadoDescarga);

        btnIniciarDescarga.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               if(estado) return;
               estado = true;
               progressBarDescarga.setProgress(0);
               tvEstadoDescarga.setText(R.string.tv_iniciando_descarga);
               Thread thread = new Thread() {
                   @Override
                   public void run() {
                       // super.run()
                       try {
                           for (int i = 1; i <= 100; i++) {
                               Thread.sleep(1000);
                               int progress = i;

                               /*// Actualiza la interfaz de usuario
                               progressBarDescarga.post (new Runnable() {
                               @Override public void run() {
                               progressBarDescarga.setProgress(progress);
                               tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                */

                               //Enviar actualización a la Ui con el handler
                               handler.post(new Runnable() {
                                   @Override
                                    public void run() {
                                       progressBarDescarga.setProgress(progress);
                                       tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                   }
                               });
                           }

                           // Cuando termina la descarga
                           handler.post(new Runnable () {
                               @Override
                               public void run() {
                                   tvEstadoDescarga.setText(R.string.tv_descarga_completada);
                                   progressBarDescarga.setProgress(100);
                                   estado=false;
                               }
                           });
                       } catch (InterruptedException e) {
                            e.printStackTrace();
                       }
                   }
               };
               thread.start();
           }
        });
    }
}