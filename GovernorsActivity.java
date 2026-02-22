package com.example.camnorths;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class GovernorsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_governors);

        ListView listView = findViewById(R.id.listGovernors);

        // 🟤 Add governors (most recent first) with years served
        List<PersonItem> governors = new ArrayList<>();
        governors.add(new PersonItem("RICARTE “DONG” PADILLA (2022–present)", R.drawable.rd));
        governors.add(new PersonItem("EDGARDO “EGAY” TALLADO (2010–2022)", R.drawable.et));
        governors.add(new PersonItem("JESUS O. TYPOCO JR. (2001–2010)", R.drawable.jj));
        governors.add(new PersonItem("EMANUEL B. PIMENTEL (1998–2001)", R.drawable.ep));
        governors.add(new PersonItem("ROY A. PADILLA JR. (1988–1998)", R.drawable.rj));
        governors.add(new PersonItem("ROY B. PADILLA (1986–1988)", R.drawable.rp));
        governors.add(new PersonItem("FERNANDO V. PAJARILLO (1978–1986)", R.drawable.fp));
        governors.add(new PersonItem("MARCIAL R. PIMENTEL (1972–1978)", R.drawable.mp));
        governors.add(new PersonItem("NICOLAS PARDO (1968–1971)", R.drawable.np));
        governors.add(new PersonItem("WENCESLAO G. VINZONS JR. (1963–1968)", R.drawable.wj));
        governors.add(new PersonItem("DOMINADOR ASI (1960–1963)", R.drawable.da));
        governors.add(new PersonItem("ESMERALDO T. ECO (1956–1959)", R.drawable.ee));
        governors.add(new PersonItem("WILFREDO PANOTES (1948–1955)", R.drawable.wp));
        governors.add(new PersonItem("REGINO GUINTO (1947–1948)", R.drawable.rg));
        governors.add(new PersonItem("FERNANDO A. SUZARA (1946–1947)", R.drawable.fs));
        governors.add(new PersonItem("BASILIO B. BAUTISTA (1941)", R.drawable.bb));
        governors.add(new PersonItem("WENCESLAO G. VINZONS (1937–1940)", R.drawable.wv));
        governors.add(new PersonItem("CARLOS R. BALCE (1928–1931)", R.drawable.cb));
        governors.add(new PersonItem("GABRIELA T. HERNANDEZ (1922–1925, 1931–1934)", R.drawable.gh));
        governors.add(new PersonItem("MIGUEL M. LUKBAN (1919–1922, 1925–1937)", R.drawable.ml));

        // 🟤 Set adapter
        PersonAdapter adapter = new PersonAdapter(this, governors);
        listView.setAdapter(adapter);

        // 🟤 Handle click
        listView.setOnItemClickListener((parent, view, position, id) -> {
            PersonItem selected = governors.get(position);

            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("title", selected.getName());
            intent.putExtra("description", "Information about " + selected.getName());
            intent.putExtra("imageRes", selected.getImageRes());
            startActivity(intent);
        });
    }
}
