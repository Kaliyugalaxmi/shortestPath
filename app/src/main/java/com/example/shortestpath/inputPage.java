package com.example.shortestpath;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class inputPage extends AppCompatActivity {

    private EditText sourceField, viaField, destinationField;
    private CheckBox checkUseGps;
    private Button findRouteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_input_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sourceField = findViewById(R.id.sourceField);
        viaField = findViewById(R.id.viaField);
        destinationField = findViewById(R.id.destinationField);
        checkUseGps = findViewById(R.id.checkUseGps);
        findRouteButton = findViewById(R.id.button);

        findRouteButton.setOnClickListener(v -> {
            String source = sourceField.getText().toString().trim();
            String via = viaField.getText().toString().trim();
            String dest = destinationField.getText().toString().trim();
            boolean useGps = checkUseGps.isChecked();

            if (!useGps && (source.isEmpty() || dest.isEmpty())) {
                Toast.makeText(this, "Enter start & destination, or tick GPS start.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dest.isEmpty()) {
                Toast.makeText(this, "Destination is required.", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(inputPage.this, MapActivity.class);
            intent.putExtra("startAddress", source);
            intent.putExtra("viaAddresses", via);   // e.g. "stop1, stop2"
            intent.putExtra("endAddress", dest);
            intent.putExtra("useGpsStart", useGps);
            startActivity(intent);
        });
    }
}
