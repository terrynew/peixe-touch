package br.com.terrynew.peixetouch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("PeixeTouch\n\n1. Ative o serviço nas configurações de acessibilidade.\n2. Volte ao Termux para testar o envio de coordenadas.\n3. Desative o serviço quando terminar.");
        title.setTextSize(18);
        layout.addView(title);

        Button settings = new Button(this);
        settings.setText("Abrir configurações de acessibilidade");
        settings.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        layout.addView(settings);

        TextView note = new TextView(this);
        note.setText("\nO aplicativo só executa toques após a ativação manual do serviço.");
        note.setTextSize(14);
        layout.addView(note);
        setContentView(layout);
    }
}
