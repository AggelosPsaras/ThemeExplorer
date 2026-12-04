package gr.unipi.themeexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private Spinner spnTopic;
    private Button btnOpen;
    private Button btnClear;
    private Button btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        setSupportActionBar(topAppBar);

        edtName = findViewById(R.id.edtName);
        spnTopic = findViewById(R.id.spnTopic);
        btnOpen = findViewById(R.id.btnOpen);
        btnClear = findViewById(R.id.btnClear);
        btnAbout = findViewById(R.id.btnAbout);

        btnOpen.setOnClickListener(v -> {
            String visitor = edtName.getText().toString().trim();
            if (visitor.isEmpty()) {
                edtName.setError(getString(R.string.name_required));
                return;
            }

            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("topic_index", spnTopic.getSelectedItemPosition());
            intent.putExtra("visitor_name", visitor);
            startActivity(intent);
        });

        btnClear.setOnClickListener(v -> {
            edtName.setText("");
            edtName.setError(null);
            spnTopic.setSelection(0);
            edtName.requestFocus();
        });

        btnAbout.setOnClickListener(v -> openAbout());
    }

    private void openAbout() {
        startActivity(new Intent(this, AboutActivity.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_instructions) {
            Toast.makeText(this, R.string.short_instructions, Toast.LENGTH_LONG).show();
            return true;
        }
        if (item.getItemId() == R.id.action_about) {
            openAbout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
