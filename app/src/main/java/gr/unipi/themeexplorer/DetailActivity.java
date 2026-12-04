package gr.unipi.themeexplorer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        setSupportActionBar(topAppBar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageView imgTopic = findViewById(R.id.imgTopic);
        TextView txtWelcome = findViewById(R.id.txtWelcome);
        TextView txtTopicTitle = findViewById(R.id.txtTopicTitle);
        TextView txtTopicDescription = findViewById(R.id.txtTopicDescription);
        RatingBar ratingTopic = findViewById(R.id.ratingTopic);
        Button btnBack = findViewById(R.id.btnBack);

        int index = getIntent().getIntExtra("topic_index", 0);
        String visitor = getIntent().getStringExtra("visitor_name");
        if (visitor == null) {
            visitor = "";
        }

        String[] titles = getResources().getStringArray(R.array.topic_titles);
        String[] descriptions = getResources().getStringArray(R.array.topic_descriptions);
        int[] images = {R.drawable.topic_1, R.drawable.topic_2, R.drawable.topic_3};

        index = Math.max(0, Math.min(index, titles.length - 1));
        txtWelcome.setText(getString(R.string.welcome_name, visitor));
        txtTopicTitle.setText(titles[index]);
        txtTopicDescription.setText(descriptions[index]);
        imgTopic.setImageResource(images[index]);

        ratingTopic.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            if (fromUser) {
                Toast.makeText(this, getString(R.string.rating_toast, (int) rating),
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
