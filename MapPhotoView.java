package com.example.camnorths;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

import com.github.chrisbanes.photoview.PhotoView;

import java.util.ArrayList;
import java.util.List;

public class MapPhotoView extends PhotoView {

    private static class Marker {
        float x, y; // normalized 0..1
        Bitmap bitmap;
        Marker(float x, float y, Bitmap bitmap) { this.x = x; this.y = y; this.bitmap = bitmap; }
    }

    private final List<Marker> markers = new ArrayList<>();
    private Context context;
    private int markerSizePx = 64; // default pin size in pixels

    public MapPhotoView(Context context) { super(context); this.context = context; }
    public MapPhotoView(Context context, @Nullable AttributeSet attrs) { super(context, attrs); this.context = context; }

    /** Add a pin marker */
    public void addMarker(float x, float y, @DrawableRes int resId) {
        Bitmap original = BitmapFactory.decodeResource(context.getResources(), resId);
        Bitmap scaled = Bitmap.createScaledBitmap(original, markerSizePx, markerSizePx, true);
        markers.add(new Marker(x, y, scaled));
        invalidate();
    }

    public void clearMarkers() {
        for (Marker marker : markers) {
            if (marker.bitmap != null && !marker.bitmap.isRecycled()) marker.bitmap.recycle();
        }
        markers.clear();
        invalidate();
    }

    public void setMarkerSizePx(int sizePx) { this.markerSizePx = sizePx; }
    public int getMarkerSizePx() { return markerSizePx; }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getDrawable() == null || markers.isEmpty()) return;

        RectF displayRect = getDisplayRect();
        if (displayRect == null) return;

        float imgLeft = displayRect.left;
        float imgTop = displayRect.top;
        float imgWidth = displayRect.width();
        float imgHeight = displayRect.height();

        for (Marker marker : markers) {
            if (marker.bitmap == null || marker.bitmap.isRecycled()) continue;

            float drawX = imgLeft + marker.x * imgWidth;
            float drawY = imgTop + marker.y * imgHeight;

            // Center horizontally, tip at bottom
            canvas.drawBitmap(marker.bitmap, drawX - markerSizePx / 2f, drawY - markerSizePx, null);
        }
    }
}
