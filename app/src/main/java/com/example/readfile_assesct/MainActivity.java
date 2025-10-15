package com.example.readfile_assesct;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
// import toast
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {
    // Khởi tạo
    Button btnOpenFile;
    TextView lblNoiDung;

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

        btnOpenFile = findViewById(R.id.btnOpenFile);
        lblNoiDung = findViewById(R.id.lblNoiDung);

        // Khởi tạo sự kiện onclick cho button
        btnOpenFile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DocFile();
                String noiDung = lblNoiDung.getText().toString();
                lblNoiDung.setText(noiDung);
            }
        });
    }

    private void DocFile() {
        try {
            InputStream inputStream = getAssets().open("myfile.txt");
            if (inputStream == null) {
                Toast.makeText(this, "Không thể đọc file!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder stringBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }

            reader.close();
            inputStream.close();

            String fileContent = stringBuilder.toString();
            lblNoiDung.setText(fileContent);


        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi khi đọc file: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }

    }
}
