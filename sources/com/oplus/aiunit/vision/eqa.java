package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Size;
import java.io.Closeable;

/* compiled from: IWatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public interface eqa extends Closeable {

    /* compiled from: IWatermarkFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ Bitmap a(eqa eqa, ColorSpace colorSpace, float f, int i) {
            if ((i & 2) != 0) {
                f = 1.0f;
            }
            return eqa.r4(colorSpace, f, null);
        }
    }

    void F8();

    t90 G3();

    jsn f8(Size size);

    Bitmap r4(ColorSpace colorSpace, float f, jsn jsn);
}
