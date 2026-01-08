package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bri;

/* compiled from: BitmapSaveHelper.java */
/* loaded from: classes8.dex */
public final class k52 {

    /* compiled from: BitmapSaveHelper.java */
    /* loaded from: classes8.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6154a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            f6154a = iArr;
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6154a[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6154a[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Bitmap.CompressFormat a(String str) {
        if (qf0.e(str)) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public static tt7 b(Context context) {
        tt7 tt7 = new tt7(context.getExternalCacheDir() + "/edit/");
        if (!tt7.e()) {
            tt7.x();
        }
        return tt7;
    }

    public static tt7 c(Context context, tt7 tt7, String str, Bitmap.CompressFormat compressFormat) {
        if (tt7 == null) {
            tt7 = tt7.h(context.getCacheDir());
        } else {
            pv7.r(tt7);
        }
        int i = a.f6154a[compressFormat.ordinal()];
        if (i == 1) {
            str = eq.a(str, ".jpg");
        } else if (i == 2) {
            str = eq.a(str, ".png");
        } else if (i == 3) {
            str = eq.a(str, ".bmp");
        }
        return new tt7(tt7, str);
    }

    public static void d(Bitmap bitmap, String str, ColorSpace colorSpace, int i, tt7 tt7) {
        Bitmap.CompressFormat a2 = a(str);
        if (i <= 0) {
            i = 100;
        }
        l52.a(bitmap, colorSpace, tt7, a2, i);
    }

    public static bw7 e(Context context, tt7 tt7, tt7 tt72, ContentValues contentValues, boolean z) {
        boolean z2;
        bw7 e;
        String asString = contentValues.getAsString("mime_type");
        if (!TextUtils.isEmpty(asString)) {
            z2 = t0d.n(asString);
        } else {
            z2 = false;
        }
        if (tt7.e()) {
            synchronized (k52.class) {
                if (!z) {
                    tt7 = com.oplus.gallery.standard_lib.file.utils.a.a(tt7);
                }
                bri.a aVar = new bri.a();
                aVar.f2485a = tt72;
                aVar.c = tt7;
                aVar.f = z;
                aVar.g = true;
                aVar.e = contentValues;
                if (!z2) {
                    aVar.b = Boolean.TRUE;
                }
                e = pnc.e(context, new bri(aVar));
            }
            return e;
        }
        bri.a aVar2 = new bri.a();
        aVar2.f2485a = tt72;
        aVar2.c = tt7;
        aVar2.f = z;
        aVar2.g = true;
        aVar2.e = contentValues;
        if (!z2) {
            aVar2.b = Boolean.TRUE;
        }
        return pnc.e(context, new bri(aVar2));
    }
}
