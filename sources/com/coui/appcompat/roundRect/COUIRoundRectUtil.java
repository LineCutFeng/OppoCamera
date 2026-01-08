package com.coui.appcompat.roundRect;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.MainThread;

@MainThread
/* loaded from: classes5.dex */
public class COUIRoundRectUtil {
    private Path mPath;

    /* loaded from: classes5.dex */
    public static final class SInstanceHolder {
        static final COUIRoundRectUtil sInstance = new COUIRoundRectUtil();

        private SInstanceHolder() {
        }
    }

    public static COUIRoundRectUtil getInstance() {
        return SInstanceHolder.sInstance;
    }

    public Path getPath(Rect rect, float f) {
        return getPath(new RectF(rect), f);
    }

    private COUIRoundRectUtil() {
        this.mPath = new Path();
    }

    public Path getPath(RectF rectF, float f) {
        return COUIShapePath.getRoundRectPath(this.mPath, rectF, f);
    }

    public Path getPath(float f, float f2, float f3, float f4, float f5) {
        return getPath(new RectF(f, f2, f3, f4), f5);
    }

    public Path getPath(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, boolean z3, boolean z4) {
        return COUIShapePath.getRoundRectPath(this.mPath, new RectF(f, f2, f3, f4), f5, z, z2, z3, z4);
    }
}
