package com.rotnaa.lesson6intent;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_DATA = "extra_data";
    public static final String EXTRA_REPLY = "extra_reply";

    private EditText etInput;
    private TextView tvReturnResult;

    // Task 3: Launcher to receive data back from SecondActivity
    private final ActivityResultLauncher<Intent> secondActivityLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String reply = result.getData().getStringExtra(EXTRA_REPLY);
                    if (reply != null && !reply.isEmpty()) {
                        tvReturnResult.setText(getString(R.string.result_from_screen_2, reply));
                    } else {
                        tvReturnResult.setText(R.string.result_from_screen_2_empty);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.setContentViewEdgeToEdge(this, R.layout.activity_main, R.id.main);

        etInput = findViewById(R.id.etInput);
        tvReturnResult = findViewById(R.id.tvReturnResult);
        Button btnNoData = findViewById(R.id.btnNoData);
        Button btnSendData = findViewById(R.id.btnSendData);
        Button btnGetDataBack = findViewById(R.id.btnGetDataBack);
        Button btnOpenWeb = findViewById(R.id.btnOpenWeb);

        // 1. Go to SecondActivity (No Data)
        btnNoData.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        // 2. Go to SecondActivity (Send Data from Screen-1 to Screen-2)
        btnSendData.setOnClickListener(v -> startActivity(createSecondActivityIntentWithInput()));

        // 3. Open SecondActivity and get data back to Screen-1
        btnGetDataBack.setOnClickListener(v ->
                secondActivityLauncher.launch(createSecondActivityIntentWithInput()));

        // 4. Implicit Intent to open a webpage
        btnOpenWeb.setOnClickListener(v -> {
            String url = UiUtils.normalizeWebUrl(getTrimmedInput());
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.error_no_browser, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getTrimmedInput() {
        return etInput.getText() == null ? "" : etInput.getText().toString().trim();
    }

    private Intent createSecondActivityIntentWithInput() {
        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(EXTRA_DATA, getTrimmedInput());
        return intent;
    }
}
