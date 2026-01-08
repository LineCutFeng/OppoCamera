package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.util.Pools;
import com.oplus.gallery.sharepage.R$color;
import com.oplus.gallery.sharepage.R$dimen;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: SimpleIconFactory.java */
/* loaded from: classes10.dex */
public final class lqk implements AutoCloseable {
    public static final Pools.SynchronizedPool<lqk> i = new Pools.SynchronizedPool<>(Runtime.getRuntime().availableProcessors());
    public static final boolean j = true;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f6880a = new Rect();
    public final Paint b = new Paint(3);
    public final Context c;
    public final Canvas d;
    public final int e;
    public final int f;
    public final int g;
    public final Paint h;

    @Deprecated
    public lqk(Context context, int i2, int i3) {
        new Paint(3);
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        applicationContext.getPackageManager();
        this.e = i2;
        this.f = i3;
        Canvas canvas = new Canvas();
        this.d = canvas;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(4, 2));
        int i4 = i2 * 2;
        new Canvas(Bitmap.createBitmap(i4, i4, Bitmap.Config.ALPHA_8));
        byte[] bArr = new byte[i4 * i4];
        float[] fArr = new float[i4];
        float[] fArr2 = new float[i4];
        new Rect();
        new Rect();
        new BlurMaskFilter(((float) i2) * 0.052083332f, BlurMaskFilter.Blur.NORMAL);
        Paint paint = new Paint();
        this.h = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(context.getColor(R$color.chooser_badge_stroke_color));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.chooser_badge_stroke_size);
        this.g = dimensionPixelSize;
        paint.setStrokeWidth((float) dimensionPixelSize);
    }

    public static Bitmap k(Bitmap bitmap, int i2, boolean z) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(7);
        int max = Math.max((int) Math.ceil((double) (((float) bitmap.getWidth()) * 0.052083332f)), 1);
        if (z) {
            i2 = max;
        }
        paint.setColor(-1);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawCircle(((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f, (((float) bitmap.getWidth()) / 2.0f) - ((float) i2), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public final Bitmap a(Drawable drawable, float f) {
        int i2;
        int i3;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i4 = this.e;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, config);
        Canvas canvas = this.d;
        canvas.setBitmap(createBitmap);
        Rect bounds = drawable.getBounds();
        Rect rect = this.f6880a;
        rect.set(bounds);
        if (drawable instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            int round = Math.round(((1.0f - f) * ((float) i4)) / 2.0f);
            int i5 = i4 - round;
            Rect rect2 = new Rect(round, round, i5, i5);
            int width = rect2.width() / 2;
            int height = rect2.height() / 2;
            float extraInsetFraction = (1.0f / ((AdaptiveIconDrawable.getExtraInsetFraction() * 2.0f) + 1.0f)) * 2.0f;
            int width2 = (int) (((float) rect2.width()) / extraInsetFraction);
            int height2 = (int) (((float) rect2.height()) / extraInsetFraction);
            Rect rect3 = new Rect(width - width2, height - height2, width + width2, height + height2);
            Optional.ofNullable(adaptiveIconDrawable.getBackground()).ifPresent(new Consumer(rect3) { // from class: com.oplus.aiunit.vision.jqk
                public final /* synthetic */ Rect b;

                {
                    this.b = r2;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Drawable drawable2 = (Drawable) obj;
                    lqk lqk = lqk.this;
                    lqk.getClass();
                    drawable2.setBounds(this.b);
                    drawable2.draw(lqk.d);
                }
            });
            Optional.ofNullable(adaptiveIconDrawable.getForeground()).ifPresent(new Consumer(rect3) { // from class: com.oplus.aiunit.vision.kqk
                public final /* synthetic */ Rect b;

                {
                    this.b = r2;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Drawable drawable2 = (Drawable) obj;
                    lqk lqk = lqk.this;
                    lqk.getClass();
                    drawable2.setBounds(this.b);
                    drawable2.draw(lqk.d);
                }
            });
        } else {
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (createBitmap != null && bitmap.getDensity() == 0) {
                    bitmapDrawable.setTargetDensity(this.c.getResources().getDisplayMetrics());
                }
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f2 = ((float) intrinsicWidth) / ((float) intrinsicHeight);
                if (intrinsicWidth > intrinsicHeight) {
                    i3 = (int) (((float) i4) / f2);
                    i2 = i4;
                } else if (intrinsicHeight > intrinsicWidth) {
                    i2 = (int) (((float) i4) * f2);
                    i3 = i4;
                }
                int i6 = (i4 - i2) / 2;
                int i7 = (i4 - i3) / 2;
                drawable.setBounds(i6, i7, i2 + i6, i3 + i7);
                canvas.save();
                float f3 = (float) (i4 / 2);
                canvas.scale(f, f, f3, f3);
                drawable.draw(canvas);
                canvas.restore();
            }
            i2 = i4;
            i3 = i2;
            int i6 = (i4 - i2) / 2;
            int i7 = (i4 - i3) / 2;
            drawable.setBounds(i6, i7, i2 + i6, i3 + i7);
            canvas.save();
            float f3 = (float) (i4 / 2);
            canvas.scale(f, f, f3, f3);
            drawable.draw(canvas);
            canvas.restore();
        }
        drawable.setBounds(rect);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0073 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c(android.graphics.drawable.Drawable r7, android.graphics.Bitmap r8) {
        /*
            r6 = this;
            r0 = 0
            int r1 = r7.getIntrinsicWidth()     // Catch: all -> 0x0082
            int r2 = r7.getIntrinsicHeight()     // Catch: all -> 0x0082
            if (r2 <= r1) goto L_0x0011
            if (r1 <= 0) goto L_0x0011
            float r2 = (float) r2     // Catch: all -> 0x0082
            float r1 = (float) r1     // Catch: all -> 0x0082
            float r2 = r2 / r1
            goto L_0x001c
        L_0x0011:
            if (r1 <= r2) goto L_0x001a
            if (r2 <= 0) goto L_0x001a
            float r1 = (float) r1     // Catch: all -> 0x0082
            float r2 = (float) r2     // Catch: all -> 0x0082
            float r2 = r1 / r2
            goto L_0x001c
        L_0x001a:
            r2 = 1065353216(0x3f800000, float:1.0)
        L_0x001c:
            android.graphics.Bitmap r7 = r6.a(r7, r2)     // Catch: all -> 0x0082
            int r1 = r6.g     // Catch: all -> 0x0082
            r2 = 0
            android.graphics.Bitmap r7 = k(r7, r1, r2)     // Catch: all -> 0x0082
            android.graphics.Canvas r1 = r6.d     // Catch: all -> 0x0082
            r1.setBitmap(r7)     // Catch: all -> 0x0082
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r7)     // Catch: all -> 0x0082
            android.graphics.Canvas r3 = r6.d     // Catch: all -> 0x0082
            monitor-enter(r6)     // Catch: all -> 0x0082
            monitor-enter(r6)     // Catch: all -> 0x007f
            android.graphics.Paint r4 = r6.b     // Catch: all -> 0x007c
            r5 = 255(0xff, float:3.57E-43)
            r4.setAlpha(r5)     // Catch: all -> 0x007c
            android.graphics.Paint r4 = r6.b     // Catch: all -> 0x007c
            r5 = 0
            r3.drawBitmap(r1, r5, r5, r4)     // Catch: all -> 0x007c
            monitor-exit(r6)     // Catch: all -> 0x007f
            monitor-exit(r6)     // Catch: all -> 0x0082
            int r1 = r6.f     // Catch: all -> 0x0082
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createScaledBitmap(r8, r1, r1, r2)     // Catch: all -> 0x0082
            int r1 = r6.g     // Catch: all -> 0x0082
            r2 = 1
            android.graphics.Bitmap r8 = k(r8, r1, r2)     // Catch: all -> 0x0082
            int r1 = r6.e     // Catch: all -> 0x0082
            int r2 = r6.f     // Catch: all -> 0x0082
            int r3 = r1 - r2
            int r4 = r6.g     // Catch: all -> 0x0082
            int r5 = r4 / 2
            int r3 = r3 - r5
            int r2 = r2 + r4
            int r2 = r2 / 2
            int r1 = r1 - r2
            int r2 = r1 - r3
            int r2 = r2 - r4
            android.graphics.Canvas r4 = r6.d     // Catch: all -> 0x0082
            float r3 = (float) r3     // Catch: all -> 0x0082
            r4.drawBitmap(r8, r3, r3, r0)     // Catch: all -> 0x0082
            android.graphics.Canvas r3 = r6.d     // Catch: all -> 0x0082
            float r1 = (float) r1     // Catch: all -> 0x0082
            float r2 = (float) r2     // Catch: all -> 0x0082
            android.graphics.Paint r4 = r6.h     // Catch: all -> 0x0082
            r3.drawCircle(r1, r1, r2, r4)     // Catch: all -> 0x0082
            if (r8 == 0) goto L_0x0076
            r8.recycle()
        L_0x0076:
            android.graphics.Canvas r6 = r6.d
            r6.setBitmap(r0)
            return r7
        L_0x007c:
            r7 = move-exception
            monitor-exit(r6)     // Catch: all -> 0x007f
            throw r7     // Catch: all -> 0x007f
        L_0x007f:
            r7 = move-exception
            monitor-exit(r6)     // Catch: all -> 0x0082
            throw r7     // Catch: all -> 0x0082
        L_0x0082:
            r7 = move-exception
            if (r8 == 0) goto L_0x0088
            r8.recycle()
        L_0x0088:
            android.graphics.Canvas r6 = r6.d
            r6.setBitmap(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lqk.c(android.graphics.drawable.Drawable, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (j) {
            Color.alpha(-1);
            i.release(this);
        }
    }
}
