package com.rotnaa.lesson6intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.setContentViewEdgeToEdge(this, R.layout.activity_second, R.id.main);

        TextView tvResult = findViewById(R.id.tvResult);
        EditText etReply = findViewById(R.id.etReply);
        Button btnSendBack = findViewById(R.id.btnSendBack);

        // Receive data sent from MainActivity (Task 2)
        String receivedData = getIntent().getStringExtra(MainActivity.EXTRA_DATA);
        if (receivedData != null && !receivedData.isEmpty()) {
            tvResult.setText(getString(R.string.received_data_format, receivedData));
        }

        // Send data back to MainActivity (Task 3)
        btnSendBack.setOnClickListener(v -> {
            String replyText = etReply.getText() == null ? "" : etReply.getText().toString().trim();
            Intent resultIntent = new Intent();
            resultIntent.putExtra(MainActivity.EXTRA_REPLY, replyText);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
