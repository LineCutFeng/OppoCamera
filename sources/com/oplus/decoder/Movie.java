package com.oplus.decoder;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.w85;
import java.io.InputStream;

/* loaded from: classes7.dex */
public class Movie {
    private static final String TAG = "Movie";
    private Bitmap mBitmap;
    private int mHeightLimit;
    private final long mNativeMovie;
    private int mWidthLimit;

    static {
        tsb.b("oplus_gifdecoder");
    }

    private Movie(long j) {
        if (j != 0) {
            this.mNativeMovie = j;
            this.mWidthLimit = -1;
            this.mHeightLimit = -1;
            return;
        }
        throw new RuntimeException("native movie creation failed");
    }

    private static final Bitmap createBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        float f;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i < 1) {
            i = 1;
        }
        if (i2 < 1) {
            i2 = 1;
        }
        float f2 = 1.0f;
        if (width <= i) {
            f = 1.0f;
        } else {
            f = ((float) i) / ((float) width);
        }
        if (height > i2) {
            f2 = ((float) i2) / ((float) height);
        }
        Bitmap createBitmap = Bitmap.createBitmap((int) (((float) width) * f), (int) (((float) height) * f2), w85.f11599a);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(f, f2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
        if (z) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static native String decode(AssetManager assetManager, String str);

    public static native byte[] encode(String str);

    private static native void nativeDestructor(long j);

    public static native Movie openInputStream(InputStream inputStream);

    public void close() {
        closeGif();
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mBitmap = null;
        }
    }

    public native void closeGif();

    public void finalize() {
        try {
            Bitmap bitmap = this.mBitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            nativeDestructor(this.mNativeMovie);
        } finally {
            super.finalize();
        }
    }

    public Bitmap getBitmap(int i) {
        int i2 = this.mHeightLimit;
        if (i2 == -1) {
            i2 = height();
        }
        this.mHeightLimit = i2;
        int i3 = this.mWidthLimit;
        if (i3 == -1) {
            i3 = width();
        }
        this.mWidthLimit = i3;
        setLimitSize(i3, this.mHeightLimit);
        return getFrameBitmap(i);
    }

    public native Bitmap getFrameBitmap(int i);

    public native int getFrameDuration(int i);

    public native int getTotalFrameCount();

    public native int height();

    public native boolean isGifStream();

    public void setLimit(int i, int i2) {
        if (i < 1) {
            i = 1;
        }
        this.mWidthLimit = i;
        if (i2 < 1) {
            i2 = 1;
        }
        this.mHeightLimit = i2;
    }

    public native void setLimitSize(int i, int i2);

    public native int width();

    public void setLimit(int i) {
        if (i >= 1) {
            int width = width();
            int height = height();
            if (i < width || i < height) {
                float f = (float) i;
                float f2 = (float) width;
                float f3 = (float) height;
                float min = Math.min(f / f2, f / f3);
                this.mWidthLimit = (int) (f2 * min);
                this.mHeightLimit = (int) (min * f3);
                return;
            }
            this.mWidthLimit = width;
            this.mHeightLimit = height;
        }
    }
}
