package com.example.camnorths;

import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.card.MaterialCardView;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private boolean isZoomed = false;
    private MapPhotoView photoView;
    private FrameLayout photoContainer;

    private ImageButton btnToggleMenu, btnSettings, btnMap, btnProfile;
    private LinearLayout leftMenu;

    private TextView textYear;
    private ImageButton arrowLeft, arrowRight;

    private final float[][] markerData = {
            {0.13f, 0.48f}, {0.25f, 0.38f}, {0.44f, 0.40f}, {0.46f, 0.52f},
            {0.60f, 0.42f}, {0.73f, 0.46f}, {0.88f, 0.56f}, {0.79f, 0.53f},
            {0.76f, 0.50f}, {0.81f, 0.64f}, {0.69f, 0.56f}, {0.67f, 0.62f}
    };

    private float[] currentMarker = null;
    private boolean isMenuVisible = true;

    private final int defaultPin = R.drawable.location_pin;
    private final int selectedPin = R.drawable.locbut_selected;

    private final String[] decades = {
            "1570-1579", //0
            "1700-1709", //1
            "1750-1759",//2
            "1820-1829", //3
            "1840-1849",//4
            "1850-1859",//5
            "1860-1869", //6
            "1880-1889", //7
            "1890-1899",//8
            "1990-1909",//9
            "1910-1919", //10
            "1920-1929",//11
            "1930-1939", //12
            "1940-1949", //13
            "1970-1979",//14
            "1980-1989"//15
    };
    private int currentDecadeIndex = 0;

    private final int[][] markerActiveDecades = {
            {},      // Marker 0 → Sta. Elena (1570-1599)
            {},         // Marker 1 → Capalonga (1600-1619)
            {0,7},      // Marker 2 → Jose Panganiban (1570, 1620-1639)
            {8,13},            // Marker 3 → Labo (1640-1649)
            {0,1,2},         // Marker 4 → Paracale (1650-1669)
            {10,12},       // Marker 5 → Vinzons (1670-1689)
            {},           // Marker 6 → San Vicente (1690-1699)
            {14,15},           // Marker 7 → San Lorenzo Ruiz (1700-1709)
            {8,9,13},           // Marker 8 → Mercedes (1980-1989)
            {13,},   // Marker 9 → Daet (1570-1609)
            {},      // Marker 10 → Talisay (1620-1649)
            {8,13}      // Marker 11 → Basud (1650-1679)
    };

    private static class MarkerInfo {
        String[] titles;
        int[] mapImages;
        String[] descriptions;

        MarkerInfo(String[] titles, int[] mapImages, String[] descriptions) {
            this.titles = titles;
            this.mapImages = mapImages;
            this.descriptions = descriptions;
        }
    }

    private MarkerInfo[] markerInfos = new MarkerInfo[markerData.length];

    // Bottom sheet
    private MaterialCardView infoSheet;
    private BottomSheetBehavior<MaterialCardView> bottomSheetBehavior;
    private TextView infoText, infoDescription;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        photoView = findViewById(R.id.photoView);
        photoContainer = findViewById(R.id.photoContainer);

        setupNavBar();
        setupYearSelector();
        setupBackButton();
        setupMarkerInfos();
        setupBottomSheet();

        photoView.setImageResource(R.drawable.mainmap);
        addMarkers();

        photoView.setOnPhotoTapListener((view, x, y) -> {
            RectF displayRect = photoView.getDisplayRect();
            if (displayRect == null) return;

            float touchX = x * view.getWidth();
            float touchY = y * view.getHeight();

            float normalizedX = (touchX - displayRect.left) / displayRect.width();
            float normalizedY = (touchY - displayRect.top) / displayRect.height();

            float pinSizePx = photoView.getMarkerSizePx();
            float radiusX = pinSizePx / displayRect.width();
            float radiusY = pinSizePx / displayRect.height();

            boolean tappedOnPin = false;

            for (int i = 0; i < markerData.length; i++) {
                if (!isMarkerVisibleInCurrentDecade(i)) continue;
                float[] marker = markerData[i];
                if (Math.abs(normalizedX - marker[0]) < radiusX &&
                        Math.abs(normalizedY - marker[1]) < radiusY) {
                    float centerX = displayRect.left + marker[0] * displayRect.width();
                    float centerY = displayRect.top + marker[1] * displayRect.height();
                    handleMarkerTap(marker, centerX, centerY);
                    tappedOnPin = true;
                    break;
                }
            }

            if (!tappedOnPin && isZoomed) {
                resetView();
            }
        });
    }

    private void setupBottomSheet() {
        infoSheet = findViewById(R.id.infoSheet);
        bottomSheetBehavior = BottomSheetBehavior.from(infoSheet);
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_HIDDEN);

        infoText = findViewById(R.id.infoText);
        infoDescription = findViewById(R.id.infoDescription);

    }

    private void setupNavBar() {
        leftMenu = findViewById(R.id.leftMenu);
        btnToggleMenu = findViewById(R.id.btnToggleMenu);
        btnSettings = findViewById(R.id.btnSettings);
        btnMap = findViewById(R.id.btnMap);
        btnProfile = findViewById(R.id.btnProfile);


        btnToggleMenu.setOnClickListener(v -> {
            float hiddenPosition = -leftMenu.getWidth() + dpToPx(48);
            float targetX = isMenuVisible ? hiddenPosition : 0f;
            float targetAlpha = isMenuVisible ? 0.6f : 1f;

            leftMenu.animate()
                    .translationX(targetX)
                    .alpha(targetAlpha)
                    .setInterpolator(new DecelerateInterpolator())
                    .setDuration(350)
                    .start();

            isMenuVisible = !isMenuVisible;
        });

        btnSettings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
        btnMap.setOnClickListener(v -> resetView());
        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));

    }

    private void setupYearSelector() {
        textYear = findViewById(R.id.textYear);
        arrowLeft = findViewById(R.id.arrowLeft);
        arrowRight = findViewById(R.id.arrowRight);

        textYear.setText(decades[currentDecadeIndex]);

        arrowLeft.setOnClickListener(v -> {
            currentDecadeIndex = (currentDecadeIndex - 1 + decades.length) % decades.length;
            textYear.setText(decades[currentDecadeIndex]);
            addMarkers();
        });

        arrowRight.setOnClickListener(v -> {
            currentDecadeIndex = (currentDecadeIndex + 1) % decades.length;
            textYear.setText(decades[currentDecadeIndex]);
            addMarkers();
        });
    }

    private void setupMarkerInfos() {
        for (int i = 0; i < markerData.length; i++) {
            String[] titles = new String[decades.length];
            int[] mapImages = new int[decades.length];
            String[] descriptions = new String[decades.length];

            // Initialize all decades with defaults
            for (int j = 0; j < decades.length; j++) {
                titles[j] = "Marker " + i + " (" + decades[j] + ")";
                descriptions[j] = ""; // Empty by default
                switch (i) {
                    case 0: mapImages[j] = R.drawable.elem; break;
                    case 1: mapImages[j] = R.drawable.cm; break;
                    case 2: mapImages[j] = R.drawable.jm; break;
                    case 3: mapImages[j] = R.drawable.lm; break;
                    case 4: mapImages[j] = R.drawable.pma; break;
                    case 5: mapImages[j] = R.drawable.vm; break;
                    case 6: mapImages[j] = R.drawable.sm; break;
                    case 7: mapImages[j] = R.drawable.rum; break;
                    case 8: mapImages[j] = R.drawable.mm; break;
                    case 9: mapImages[j] = R.drawable.dm; break;
                    case 10: mapImages[j] = R.drawable.tm; break;
                    case 11: mapImages[j] = R.drawable.bm; break;
                    default: mapImages[j] = R.drawable.mainmap; break;
                }
            }

            // Set custom titles and descriptions for active decades
            switch (i) {
                case 0: // Sta. Elena → no active decades
                    break;

                case 1: // Capalonga → no active decades
                    break;

                case 2: // Jose Panganiban → {0,7}
                    titles[0] = "Jose Panganiban (1570-1579)";
                    descriptions[0] = "Juan de Salcedo’s Expedition to Paracale & Mambulao:\n" +
                            "\n" +
                            "\n" +
                            "Salcedo, at about 22 years old, sent by Legazpi, penetrated southwards from Manila, exploring the rich gold mines in towns such as Paracale and Mambulao after reports from indigenous people. He split his forces into groups for different routes. One group encountered resistance in the village of Majayjay (Laguna) under Datu Gat Pulo. Salcedo’s interest in the area was largely driven by the gold deposits (“place of diggers”) in Paracale, leading to early Spanish awareness of Camarines Norte’s mineral wealth..";

                    titles[7] = "Jose Panganiban (1880-1889)";
                    descriptions[7] = "Jose Maria Panganiban Joins La Solidaridad in Spain:\n" +
                            "\n" +
                            "\n" +
                            "Panganiban joined La Solidaridad in Spain, working alongside reformists like Marcelo H. del Pilar and Graciano López Jaena. He used his linguistic skills to translate key texts and write persuasive essays that exposed the abuses of Spanish colonial rule. His work helped build international awareness of the Filipino struggle for justice and equality..";

                    titles[8] = "Jose Panganiban (1880-1889)";
                    descriptions[8] = "Death of Jose Maria Panganiban in Barcelona:\n" +
                            "\n" +
                            "\n" +
                            "Panganiban died of tuberculosis in Barcelona. Despite his young age, his contributions to the reform movement were profound. His remains were later repatriated to the Philippines, and he was honored as one of the intellectual heroes of the revolution. His hometown was renamed Jose Panganiban in his memory..";
                    break;

                case 3: // Labo → {13}

                    titles[8] = "Labo (1940-1949)";
                    descriptions[8] = "The Daet Revolt:\n" +
                            "\n" +
                            "\n" +
                            "The Daet Revolt, led by Ildefonso Moreno and local Katipuneros, erupted in response to Spanish oppression. Armed clashes occurred in Daet, Basud, Talisay, and Labo. The rebels targeted Spanish garrisons and government buildings, successfully driving out colonial forces. This uprising was one of the earliest and most organized revolts in the Bicol region, demonstrating the province’s commitment to independence..";


                    titles[13] = "Labo (1940-1949)";
                    descriptions[13] = "Add historical info for Labo 1940-1949.";
                    break;

                case 4: // Paracale → {0,1,2}
                    titles[0] = "Paracale (1570-1579)";
                    descriptions[0] = "Spanish Expansion and Encomienda Integration in Camarines Norte:\n" +
                            "\n" +
                            "\n" +
                            "Spanish missionaries and administrators expanded settlements across Camarines Norte. The region was absorbed into the larger colonial province of Ambos Camarines, governed from Caceres. Religious conversion efforts intensified, with friars establishing churches and schools. Indigenous communities were gradually integrated into the encomienda system, which demanded tribute and labor in exchange for protection and religious instruction..";

                    titles[1] = "Paracale (1700-1709)";
                    descriptions[1] = "Add historical info for Paracale 1700-1709.";

                    titles[2] = "Paracale (1750-1759)";
                    descriptions[2] = "Add historical info for Paracale 1750-1759.";
                    break;

                case 5: // Vinzons → {10,12}
                    titles[10] = "Vinzons (1920-1929)";
                    descriptions[10] = "Add historical info for Vinzons 1920-1929.";

                    titles[12] = "Vinzons (1930-1939)";
                    descriptions[12] = "Birth of Wenceslao Q. Vinzons in Indan (now Vinzons):\n" +
                            "\n" +
                            "\n" +
                            "Wenceslao Q. Vinzons was born in Indan (now Vinzons). A brilliant student and orator, he later became a lawyer and youth leader. Vinzons was known for his eloquence and deep patriotism, which he expressed through speeches and writings. His early life was marked by academic excellence and a growing commitment to national service.";
                    break;

                case 6: // San Vicente → no active decades
                    break;

                case 7: // San Lorenzo Ruiz → {14,15}
                    titles[14] = "San Lorenzo Ruiz (1970-1979)";
                    descriptions[14] = "Add historical info for San Lorenzo Ruiz 1970-1979.";

                    titles[15] = "San Lorenzo Ruiz (1980-1989)";
                    descriptions[15] = "Add historical info for San Lorenzo Ruiz 1980-1989.";
                    break;

                case 8: // Mercedes → {8,9,13}
                    titles[8] = "Mercedes (1930-1939)";
                    descriptions[8] = "The Daet Revolt:\n" +
                            "\n" +
                            "\n" +
                            "The Daet Revolt, led by Ildefonso Moreno and local Katipuneros, erupted in response to Spanish oppression. Armed clashes occurred in Daet, Basud, Talisay, and Labo. The rebels targeted Spanish garrisons and government buildings, successfully driving out colonial forces. This uprising was one of the earliest and most organized revolts in the Bicol region, demonstrating the province’s commitment to independence..";

                    titles[9] = "Mercedes (1940-1949)";
                    descriptions[9] = "Add historical info for Mercedes 1940-1949.";

                    titles[13] = "Mercedes (1940-1949)";
                    descriptions[13] = "Add historical info for Mercedes 1940-1949.";
                    break;

                case 9: // Daet → {13}
                    titles[13] = "Daet (1940-1949)";
                    descriptions[13] = "Add historical info for Daet 1940-1949.";
                    break;

                case 10:
                    titles[8] = "Mercedes (1930-1939)";
                    descriptions[8] = "Add historical info for Mercedes 1930-1939.";
                    break;

                case 11: // Basud → {8,13}
                    titles[8] = "Basud (1930-1939)";
                    descriptions[8] = "Add historical info for Basud 1930-1939.";

                    titles[13] = "Basud (1940-1949)";
                    descriptions[13] = "Add historical info for Basud 1940-1949.";
                    break;
            }

            markerInfos[i] = new MarkerInfo(titles, mapImages, descriptions);
        }
    }



    private void handleMarkerTap(float[] marker, float touchX, float touchY) {
        int markerIndex = -1;
        for (int i = 0; i < markerData.length; i++) {
            if (Arrays.equals(markerData[i], marker)) {
                markerIndex = i;
                break;
            }
        }
        if (markerIndex == -1) return;

        MarkerInfo info = markerInfos[markerIndex];
        int mapResId = info.mapImages[currentDecadeIndex];

        photoView.setImageResource(mapResId);
        currentMarker = marker;
        highlightSelectedMarker(marker);

        // Show bottom sheet info
        infoText.setText(info.titles[currentDecadeIndex]);
        infoDescription.setText(info.descriptions[currentDecadeIndex]);
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);

        // Zoom
        if (!isZoomed) {
            smoothZoom(2.5f, touchX, touchY);
            isZoomed = true;
        }
    }

    private void addMarkers() {
        photoView.clearMarkers();
        for (int i = 0; i < markerData.length; i++) {
            if (isMarkerVisibleInCurrentDecade(i)) {
                photoView.addMarker(markerData[i][0], markerData[i][1], defaultPin);
            }
        }
    }

    private boolean isMarkerVisibleInCurrentDecade(int markerIndex) {
        for (int decadeIndex : markerActiveDecades[markerIndex]) {
            if (decadeIndex == currentDecadeIndex) return true;
        }
        return false;
    }

    private void highlightSelectedMarker(float[] marker) {
        photoView.clearMarkers();
        for (int i = 0; i < markerData.length; i++) {
            if (isMarkerVisibleInCurrentDecade(i)) {
                photoView.addMarker(markerData[i][0], markerData[i][1],
                        Arrays.equals(markerData[i], marker) ? selectedPin : defaultPin);
            }
        }
    }

    private void resetView() {
        isZoomed = false;
        currentMarker = null;
        photoView.setImageResource(R.drawable.mainmap);
        addMarkers();
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_HIDDEN);
    }

    private void smoothZoom(float targetScale, float focusX, float focusY) {
        float startScale = photoView.getScale();
        final long duration = 300;
        final long startTime = System.currentTimeMillis();

        photoView.post(new Runnable() {
            @Override
            public void run() {
                long now = System.currentTimeMillis();
                float t = Math.min(1f, (float) (now - startTime) / duration);
                float interpolated = startScale + t * (targetScale - startScale);
                photoView.setScale(interpolated, focusX, focusY, false);
                if (t < 1f) photoView.post(this);
            }
        });
    }

    private void setupBackButton() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isZoomed) {
                    smoothZoom(1f, photoView.getWidth() / 2f, photoView.getHeight() / 2f);
                    resetView();
                } else {
                    finish();
                }
            }
        });
    }

    private int dpToPx(int dp) {
        float scale = getResources().getDisplayMetrics().density;
        return (int) (dp * scale + 0.5f);
    }
}
