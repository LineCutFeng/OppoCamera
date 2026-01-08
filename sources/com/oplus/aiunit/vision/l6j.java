package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* compiled from: RoundedCorners.java */
/* loaded from: classes5.dex */
public final class l6j extends t52 {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(heb.f5032a);
    public final int b;

    public l6j(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        im5.a("roundingRadius must be greater than 0.", z);
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.t52
    public final Bitmap c(@NonNull u42 u42, @NonNull Bitmap bitmap, int i, int i2) {
        boolean z;
        Bitmap.Config config;
        Bitmap.Config config2;
        Bitmap bitmap2;
        Paint paint = num.f7784a;
        int i3 = this.b;
        if (i3 > 0) {
            z = true;
        } else {
            z = false;
        }
        im5.a("roundingRadius must be greater than 0.", z);
        if (Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config = Bitmap.Config.RGBA_F16;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        if (Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config2 = Bitmap.Config.RGBA_F16;
        } else {
            config2 = Bitmap.Config.ARGB_8888;
        }
        if (config2.equals(bitmap.getConfig())) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = u42.e(bitmap.getWidth(), bitmap.getHeight(), config2);
            new Canvas(bitmap2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Bitmap e = u42.e(bitmap2.getWidth(), bitmap2.getHeight(), config);
        e.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, (float) e.getWidth(), (float) e.getHeight());
        Lock lock = num.b;
        lock.lock();
        try {
            Canvas canvas = new Canvas(e);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = (float) i3;
            canvas.drawRoundRect(rectF, f, f, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmap2.equals(bitmap)) {
                u42.a(bitmap2);
            }
            return e;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (!(obj instanceof l6j) || this.b != ((l6j) obj).b) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        char[] cArr = l9n.f6675a;
        return ((this.b + 527) * 31) - 569625254;
    }
}
