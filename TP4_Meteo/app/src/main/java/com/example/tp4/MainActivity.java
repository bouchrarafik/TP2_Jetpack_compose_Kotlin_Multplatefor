package com.example.tp4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {



    private static final String API_URL =
            "https://api.openweathermap.org/data/2.5/forecast?q=%s&appid=YOUR_API_KEY&units=metric";


    private EditText      etVille;
    private ListView      listView;
    private ProgressBar   progressBar;
    private TextView      tvResultat;

    private List<MeteoItem>  liste;
    private MeteoListModel   adapter;
    private RequestQueue     queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etVille     = findViewById(R.id.et_ville);
        listView    = findViewById(R.id.list_view);
        progressBar = findViewById(R.id.progress_bar);
        tvResultat  = findViewById(R.id.tv_resultat);

        liste   = new ArrayList<>();
        adapter = new MeteoListModel(this, liste);
        listView.setAdapter(adapter);
        queue   = Volley.newRequestQueue(this);

        Button btnRechercher = findViewById(R.id.btn_rechercher);
        btnRechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ville = etVille.getText().toString().trim();
                if (ville.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Entrez une ville", Toast.LENGTH_SHORT).show();
                    return;
                }
                rechercherMeteo(ville);
            }
        });
    }

    private void rechercherMeteo(String ville) {
        progressBar.setVisibility(View.VISIBLE);
        tvResultat.setVisibility(View.GONE);
        liste.clear();
        adapter.notifyDataSetChanged();

        String url = String.format(API_URL, ville);

        StringRequest req = new StringRequest(Request.Method.GET, url,
            new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    progressBar.setVisibility(View.GONE);
                    parserJSON(response, ville);
                }
            },
            new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this,
                            "Erreur réseau", Toast.LENGTH_LONG).show();
                }
            });

        queue.add(req);
    }

    private void parserJSON(String json, String ville) {
        try {
            JSONObject root = new JSONObject(json);
            if (!root.optString("cod").equals("200")) {
                Toast.makeText(this, "Ville introuvable", Toast.LENGTH_SHORT).show();
                return;
            }

            JSONArray list = root.getJSONArray("list");

            for (int i = 0; i < list.length(); i++) {
                JSONObject entry   = list.getJSONObject(i);
                String     date    = entry.getString("dt_txt");

                JSONObject main    = entry.getJSONObject("main");
                double minK  = main.getDouble("temp_min");
                double maxK  = main.getDouble("temp_max");
                int    press = main.getInt("pressure");
                int    humid = main.getInt("humidity");

                String icone = entry.getJSONArray("weather")
                        .getJSONObject(0).getString("icon");

                liste.add(new MeteoItem(date, minK, maxK, press, humid, icone));
            }

            adapter.notifyDataSetChanged();
            tvResultat.setText("Prévisions : " + ville + " (" + liste.size() + " entrées)");
            tvResultat.setVisibility(View.VISIBLE);

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur JSON : " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }
}
