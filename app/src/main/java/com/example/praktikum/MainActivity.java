package com.example.praktikum;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // modul 2 linierlayout
    //    @Override
    //    protected void onCreate(Bundle savedInstanceState) {
    //        super.onCreate(savedInstanceState);
    //        setContentView(R.layout.activity_main);
    //    }

    // relativelayout
    //    @Override
    //    protected void onCreate(Bundle savedInstanceState) {
    //        super.onCreate(savedInstanceState);
    //        setContentView(R.layout.relative_layout);
    //    }

    // gride view
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.gridview);
        GridView gridView = findViewById(R.id.grid_view);
        // Instance of ImageAdapter Class
        gridView.setAdapter(new ImageAdapter(this));

//        Tugas Modul 2
//        setContentView(R.layout.tugas_modul2);

        // TUGAS MODUL 3
        // setContentView(R.layout.tugas_modul3);


//        EditText usernameInput = findViewById(R.id.username_input);
//        EditText passwordInput = findViewById(R.id.password_input);
//        Button loginBtn = findViewById(R.id.login_btn);
//
//        loginBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String username = usernameInput.getText().toString().trim();
//                String password = passwordInput.getText().toString().trim();
//
//                if(username.isEmpty() || password.isEmpty()){
//                    Toast.makeText(MainActivity.this, "Username atau Password kosong!", Toast.LENGTH_SHORT).show();
//                } else if(username.equals("admin") && password.equals("12345")){
//                    Toast.makeText(MainActivity.this, "Login berhasil!", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(MainActivity.this, "Login gagal!", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
    }
}
