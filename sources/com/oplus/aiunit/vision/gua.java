package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.q9n;
import java.io.IOException;

/* compiled from: ImageLayer.java */
/* loaded from: classes.dex */
public final class gua extends a {
    @Nullable
    public kan B;
    public final mgb y = new mgb(3);
    public final Rect z = new Rect();
    public final Rect A = new Rect();

    public gua(g1c g1c, Layer layer) {
        super(g1c, layer);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        Bitmap q = q();
        if (q != null) {
            rectF.set(0.0f, 0.0f, q9n.c() * ((float) q.getWidth()), q9n.c() * ((float) q.getHeight()));
            this.l.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        if (obj != m1c.E) {
            return;
        }
        if (r1c == null) {
            this.B = null;
        } else {
            this.B = new kan(r1c, null);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap q = q();
        if (q != null && !q.isRecycled()) {
            float c = q9n.c();
            mgb mgb = this.y;
            mgb.setAlpha(i);
            kan kan = this.B;
            if (kan != null) {
                mgb.setColorFilter((ColorFilter) kan.f());
            }
            canvas.save();
            canvas.concat(matrix);
            int width = q.getWidth();
            int height = q.getHeight();
            Rect rect = this.z;
            rect.set(0, 0, width, height);
            Rect rect2 = this.A;
            rect2.set(0, 0, (int) (((float) q.getWidth()) * c), (int) (((float) q.getHeight()) * c));
            canvas.drawBitmap(q, rect, rect2, mgb);
            canvas.restore();
        }
    }

    @Nullable
    public final Bitmap q() {
        jra jra;
        Bitmap bitmap;
        Context context;
        boolean z;
        String str = this.n.g;
        g1c g1c = this.m;
        if (g1c.getCallback() == null) {
            jra = null;
        } else {
            jra jra2 = g1c.h;
            if (jra2 != null) {
                Drawable.Callback callback = g1c.getCallback();
                if (callback != null && (callback instanceof View)) {
                    context = ((View) callback).getContext();
                } else {
                    context = null;
                }
                Context context2 = jra2.f6011a;
                if (!(context == null && context2 == null) && !context2.equals(context)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    g1c.h = null;
                }
            }
            if (g1c.h == null) {
                g1c.h = new jra(g1c.getCallback(), g1c.i, g1c.b.d);
            }
            jra = g1c.h;
        }
        if (jra == null) {
            return null;
        }
        String str2 = jra.b;
        i1c i1c = jra.c.get(str);
        if (i1c == null) {
            return null;
        }
        Bitmap bitmap2 = i1c.d;
        if (bitmap2 != null) {
            return bitmap2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        String str3 = i1c.c;
        if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(jra.f6011a.getAssets().open(str2 + str3), null, options);
                        int i = i1c.f5319a;
                        int i2 = i1c.b;
                        q9n.a aVar = q9n.f8881a;
                        if (decodeStream.getWidth() == i && decodeStream.getHeight() == i2) {
                            bitmap = decodeStream;
                        } else {
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, i, i2, true);
                            decodeStream.recycle();
                            bitmap = createScaledBitmap;
                        }
                        synchronized (jra.d) {
                            jra.c.get(str).d = bitmap;
                        }
                        return bitmap;
                    } catch (IllegalArgumentException e) {
                        p0c.c("Unable to decode image.", e);
                        return null;
                    }
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException e2) {
                p0c.c("Unable to open asset.", e2);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                synchronized (jra.d) {
                    jra.c.get(str).d = decodeByteArray;
                }
                return decodeByteArray;
            } catch (IllegalArgumentException e3) {
                p0c.c("data URL did not have correct base64 format.", e3);
                return null;
            }
        }
    }
}
