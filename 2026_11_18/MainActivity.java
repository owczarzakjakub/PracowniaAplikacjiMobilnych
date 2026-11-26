package com.example.a2026_11_18;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import kotlin.text.UStringsKt;

public class MainActivity extends AppCompatActivity {

    String password = "";
    String chosenjob = "";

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
        EditText passLength = findViewById(R.id.lengthView);
        CheckBox lettersCheck = findViewById(R.id.lettersCheck);
        CheckBox digitsCehck = findViewById(R.id.digitsCheck);
        CheckBox specialCharsCheck = findViewById(R.id.specialCharsCheck);
        Button generatePassword = findViewById(R.id.generateButton);

        EditText nameView = findViewById(R.id.nameView);
        EditText lastnameView = findViewById(R.id.lastnameView);
        ListView listView = findViewById(R.id.listView);
        Button submit = findViewById(R.id.submit);


        String letters = "qwertyuioplkjhgfdsazxcvbnm";
        String greatLetters = letters.toUpperCase();
        String digits = "0123456789";
        String specialChars = "!@#$%^&*()_+-=";
        Random random = new Random();

        ArrayList<String> jobList = new ArrayList<String>();
        jobList.add("Kierownik");
        jobList.add("Starszy programista");
        jobList.add("Mlodszy programista");
        jobList.add("Tester");

        ArrayAdapter adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, jobList);

        listView.setAdapter(adapter);

        generatePassword.setOnClickListener(v -> {
            int length = Integer.parseInt(passLength.getText().toString());
            if (lettersCheck.isChecked()){
                password += greatLetters.charAt(random.nextInt(length - 1));
            }
            if (digitsCehck.isChecked()){
                password += digits.charAt(random.nextInt(length - 1));
            }
            if (specialCharsCheck.isChecked()){
                password += specialChars.charAt(random.nextInt(length - 1));
            }
            while(password.length() <= length){
                password += letters.charAt(random.nextInt(length - 1));
            }
            Toast.makeText(this, password, Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            chosenjob = parent.getItemAtPosition(position).toString();
        });

        submit.setOnClickListener(v -> {
            String name = nameView.getText().toString();
            String lastname = lastnameView.getText().toString();

            Toast.makeText(this, "Dane pracownika: " + name + " " + lastname + " " + chosenjob +", Hasło: " + password, Toast.LENGTH_SHORT).show();
        });
    }
}