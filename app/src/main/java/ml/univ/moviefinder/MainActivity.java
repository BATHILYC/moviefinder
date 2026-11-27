package ml.univ.moviefinder;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import ml.univ.moviefinder.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvMessage.setText(R.string.msg_welcome);

        binding.btnSearch.setOnClickListener(v -> {

            String titre = binding.etQuery.getText().toString().trim();

            // Message visible dans Logcat
            Log.d("MovieFinder", "Recherche : " + titre);

            if (titre.isEmpty()) {
                binding.tvMessage.setText(R.string.msg_empty);
                binding.etQuery.setError("Veuillez saisir un film");
            } else {
                binding.etQuery.setError(null);

                binding.tvMessage.setText(
                        getString(R.string.msg_searching, titre)
                );
            }
        });
    }
}