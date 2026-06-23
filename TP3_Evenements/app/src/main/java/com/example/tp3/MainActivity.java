package com.example.tp3;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextMenu;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView tvLog, tvDate;
    private GestureDetector gestureDetector;
    private static final int SWIPE_MIN = 120, SWIPE_VEL = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLog  = findViewById(R.id.tv_log);
        tvDate = findViewById(R.id.tv_date);

        setupClick();
        setupTextChange();
        setupSpinner();
        setupSwipeTouch();
        setupContextMenu();
        setupDatePicker();
    }

    // ── 1 & 2 : onClick / onLongClick ───────────────────────────────
    private void setupClick() {
        Button btn = findViewById(R.id.btn_click);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toast("onClick !");
                log("onClick");
            }
        });

        btn.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                toast("onLongClick !");
                log("onLongClick");
                return true;
            }
        });
    }

    // ── 3 : TextChange ──────────────────────────────────────────────
    private void setupTextChange() {
        EditText et = findViewById(R.id.edit_text);
        et.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                toast("TextChange : \"" + s + "\"");
                log("TextChange : " + s);
            }
        });
    }

    // ── 4 : OnItemSelected (Spinner) ────────────────────────────────
    private void setupSpinner() {
        Spinner sp = findViewById(R.id.spinner);
        String[] items = {"Pomme", "Banane", "Orange", "Fraise", "Mangue"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp.setAdapter(adapter);

        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                toast("Spinner : " + p.getItemAtPosition(pos));
                log("Spinner : " + p.getItemAtPosition(pos));
            }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });
    }

    // ── 5 : Swipe gauche/droite + OnTouch ───────────────────────────
    private void setupSwipeTouch() {
        LinearLayout zone = findViewById(R.id.zone_geste);

        gestureDetector = new GestureDetector(this,
                new GestureDetector.SimpleOnGestureListener() {
                    @Override
                    public boolean onFling(MotionEvent e1, MotionEvent e2,
                                           float vX, float vY) {
                        if (e1 == null || e2 == null) return false;
                        float dX = e2.getX() - e1.getX();
                        float dY = e2.getY() - e1.getY();
                        if (Math.abs(dX) > Math.abs(dY)
                                && Math.abs(dX) > SWIPE_MIN
                                && Math.abs(vX) > SWIPE_VEL) {
                            if (dX > 0) { toast("Swipe DROITE →"); log("Swipe Droite"); }
                            else        { toast("Swipe GAUCHE ←"); log("Swipe Gauche"); }
                            return true;
                        }
                        return false;
                    }
                });

        zone.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent e) {
                gestureDetector.onTouchEvent(e);
                if (e.getAction() == MotionEvent.ACTION_DOWN) {
                    toast("OnTouch : ACTION_DOWN");
                    log("OnTouch ACTION_DOWN (" + (int)e.getX() + "," + (int)e.getY() + ")");
                }
                return true;
            }
        });
    }

    // ── 6 : Context Menu ────────────────────────────────────────────
    private void setupContextMenu() {
        TextView tv = findViewById(R.id.tv_context_menu);
        registerForContextMenu(tv);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        menu.setHeaderTitle("Choisir une action");
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if      (id == R.id.menu_copier)    { toast("Copier");    log("Context : Copier");    return true; }
        else if (id == R.id.menu_coller)    { toast("Coller");    log("Context : Coller");    return true; }
        else if (id == R.id.menu_supprimer) { toast("Supprimer"); log("Context : Supprimer"); return true; }
        return super.onContextItemSelected(item);
    }

    // ── 7 : DatePickerDialog (OnDateSet) ────────────────────────────
    private void setupDatePicker() {
        Button btn = findViewById(R.id.btn_date);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar cal = Calendar.getInstance();
                new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int y, int m, int d) {
                                String date = d + "/" + (m + 1) + "/" + y;
                                tvDate.setText("Date : " + date);
                                toast("OnDateSet : " + date);
                                log("DatePicker : " + date);
                            }
                        },
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                ).show();
            }
        });
    }

    // ── Utilitaires ─────────────────────────────────────────────────
    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    private void log(String evt) {
        String cur = tvLog.getText().toString();
        tvLog.setText(cur.equals(getString(R.string.log_initial))
                ? "• " + evt
                : cur + "\n• " + evt);
    }
}
