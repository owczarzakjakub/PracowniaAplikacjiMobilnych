package edu.kubaowcz.a2026_11_25;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        RadioGroup radioGroup = findViewById(R.id.radioGrp);
        Button checkPrice = findViewById(R.id.checkPrice);
        ImageView imageView = findViewById(R.id.imageView);
        TextView priceTv = findViewById(R.id.priceTv);
        TextView postalCodeTv = findViewById(R.id.postalCodeEv);
        Button submit = findViewById(R.id.Submit);

        checkPrice.setOnClickListener(v -> {
            int radioId = radioGroup.getCheckedRadioButtonId();
            if(radioId == R.id.Pocztowka){
                imageView.setImageResource(R.drawable.pocztowka);
                priceTv.setText("Cena: 1 zł");
            } else if (radioId == R.id.List) {
                imageView.setImageResource(R.drawable.list);
                priceTv.setText("Cena: 1.5 zł");
            } else if (radioId == R.id.Paczka) {
                imageView.setImageResource(R.drawable.paczka);
                priceTv.setText("Cena: 10 zł");
            }
        });
        
        submit.setOnClickListener(v -> {
            if (postalCodeTv.getText().toString().length() != 5){
                Toast.makeText(this, "Nieprawidlowa liczba cyfe w kodzie pocztowym", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(this, "Dane przesylki zostaly wprowadzone", Toast.LENGTH_SHORT).show();
            }
        });
    }
}