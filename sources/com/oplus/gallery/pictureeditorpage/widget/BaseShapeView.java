package com.oplus.gallery.pictureeditorpage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;

/* loaded from: classes10.dex */
public class BaseShapeView extends GestureRecognizerView {
    public BaseShapeView(Context context) {
        super(context);
    }

    public float getCenterX() {
        return 0.0f;
    }

    public float getCenterY() {
        return 0.0f;
    }

    public RectF getImageDrawingBound() {
        return null;
    }

    public float getRotatedAngle() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void c(int i) {
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
