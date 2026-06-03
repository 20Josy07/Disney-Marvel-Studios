package com.josyam01.disney_marvelstudios.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.josyam01.disney_marvelstudios.databinding.ActivityRegisterBinding;
import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.etRegBirthdate.setOnClickListener(v -> showDatePicker());

        binding.btnRegister.setOnClickListener(v -> {
            String name = binding.etRegName.getText().toString().trim();
            String email = binding.etRegEmail.getText().toString().trim();
            String password = binding.etRegPassword.getText().toString().trim();
            String birthdate = binding.etRegBirthdate.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || birthdate.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Correo electrónico no válido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simulating API call to save user
            // In a real app, you would send this to your backend
            Toast.makeText(this, "Usuario registrado con éxito", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> 
                        binding.etRegBirthdate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }
}