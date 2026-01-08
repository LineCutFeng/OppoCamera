package com.oplus.decoder;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.tsb;

/* loaded from: classes7.dex */
public class Image {
    static {
        tsb.b("oplus_gifdecoder");
    }

    public static native boolean readBitmapFromStream(Bitmap bitmap, String str);

    public static native boolean saveBitmapAsBmp(Bitmap bitmap, String str);

    public static native boolean saveBitmapAsStream(Bitmap bitmap, String str);
}
