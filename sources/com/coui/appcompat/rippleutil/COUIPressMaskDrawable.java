package com.coui.appcompat.rippleutil;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import com.coui.appcompat.roundRect.COUIRoundDrawable;

/* loaded from: classes5.dex */
public class COUIPressMaskDrawable extends COUIRoundDrawable {
    private int mCornerRadius;

    public COUIPressMaskDrawable(int i) {
        this.mCornerRadius = i;
    }

    @Override // com.coui.appcompat.roundRect.COUIRoundDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        setRadius((float) this.mCornerRadius);
        super.draw(canvas);
    }
}
