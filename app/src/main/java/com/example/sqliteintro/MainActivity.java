package com.example.sqliteintro;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etText;
    private Spinner spinnerComments;
    private TextView tvComment;
    private Button btnCreate, btnView, btnDelete;

    private MyOpenHelper dbHelper;
    private ArrayList<Comment> commentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etName = findViewById(R.id.etName);
        etText = findViewById(R.id.etText);
        spinnerComments = findViewById(R.id.spinnerComments);
        tvComment = findViewById(R.id.tvComment);

        btnCreate = findViewById(R.id.btnCreate);
        btnView = findViewById(R.id.btnView);
        btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new MyOpenHelper(this);

        btnCreate.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String text = etText.getText().toString().trim();

            if (name.isEmpty() || text.isEmpty()) {
                Toast.makeText(this, "Fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.insertComment(name, text);

            etName.setText("");
            etText.setText("");

            loadComments();
        });

        btnView.setOnClickListener(v -> {

            if (spinnerComments.getSelectedItem() == null) {
                return;
            }

            Comment selected = (Comment) spinnerComments.getSelectedItem();
            tvComment.setText(selected.getText());
        });

        btnDelete.setOnClickListener(v -> {

            if (spinnerComments.getSelectedItem() == null) {
                return;
            }

            Comment selected = (Comment) spinnerComments.getSelectedItem();
            dbHelper.deleteComment(selected.getId());

            tvComment.setText("");
            loadComments();
        });

        loadComments();

    }

    private void loadComments() {
        commentList = dbHelper.getAllComments();

        ArrayAdapter<Comment> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                commentList
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerComments.setAdapter(adapter);
    }


}