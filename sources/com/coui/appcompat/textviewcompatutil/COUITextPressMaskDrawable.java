package com.coui.appcompat.textviewcompatutil;

import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.coui.appcompat.roundRect.COUIRoundDrawable;

/* loaded from: classes5.dex */
public class COUITextPressMaskDrawable extends COUIRoundDrawable {
    @Override // com.coui.appcompat.roundRect.COUIRoundDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        setRadius(((float) Math.min(bounds.right - bounds.left, bounds.bottom - bounds.top)) / 2.0f);
        super.draw(canvas);
    }
}
