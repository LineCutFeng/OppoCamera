package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.h52;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.num;
import com.oplus.aiunit.vision.sie;
import com.oplus.aiunit.vision.u42;
import com.oplus.aiunit.vision.uie;
import com.oplus.aiunit.vision.vn9;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.locks.Lock;

/* compiled from: Downsampler.java */
/* loaded from: classes5.dex */
public final class a {
    public static final sie<Boolean> h;
    public static final sie<Boolean> i;

    /* renamed from: a  reason: collision with root package name */
    public final u42 f1264a;
    public final DisplayMetrics b;
    public final k61 c;
    public final List<ImageHeaderParser> d;
    public final vn9 e = vn9.a();
    public static final sie<DecodeFormat> f = sie.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final sie<PreferredColorSpace> g = new sie<>("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, sie.e);
    public static final C0059a j = new C0059a();
    public static final ArrayDeque k = new ArrayDeque(0);

    /* compiled from: Downsampler.java */
    /* loaded from: classes5.dex */
    public interface b {
        void a();

        void b(Bitmap bitmap, u42 u42);
    }

    static {
        DownsampleStrategy.e eVar = DownsampleStrategy.f1263a;
        Boolean bool = Boolean.FALSE;
        h = sie.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        i = sie.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = l9n.f6675a;
    }

    public a(ArrayList arrayList, DisplayMetrics displayMetrics, u42 u42, k61 k61) {
        this.d = arrayList;
        im5.b(displayMetrics);
        this.b = displayMetrics;
        im5.b(u42);
        this.f1264a = u42;
        im5.b(k61);
        this.c = k61;
    }

    public static Bitmap c(b bVar, BitmapFactory.Options options, b bVar2, u42 u42) {
        if (!options.inJustDecodeBounds) {
            bVar2.a();
            bVar.e();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = num.b;
        lock.lock();
        try {
            try {
                Bitmap f2 = bVar.f(options);
                lock.unlock();
                return f2;
            } catch (IllegalArgumentException e) {
                IOException e2 = e(e, i2, i3, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", e2);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        u42.a(bitmap);
                        options.inBitmap = null;
                        Bitmap c = c(bVar, options, bVar2, u42);
                        num.b.unlock();
                        return c;
                    } catch (IOException unused) {
                        throw e2;
                    }
                } else {
                    throw e2;
                }
            }
        } catch (Throwable th) {
            num.b.unlock();
            throw th;
        }
    }

    @Nullable
    @TargetApi(19)
    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static IOException e(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        StringBuilder a2 = bl2.a("Exception decoding bitmap, outWidth: ", i2, ", outHeight: ", i3, ", outMimeType: ");
        a2.append(str);
        a2.append(", inBitmap: ");
        a2.append(d(options.inBitmap));
        return new IOException(a2.toString(), illegalArgumentException);
    }

    public static void f(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final h52 a(b bVar, int i2, int i3, uie uie, b bVar2) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        boolean z;
        byte[] bArr = (byte[]) this.c.e(65536, byte[].class);
        synchronized (a.class) {
            try {
                arrayDeque = k;
                synchronized (arrayDeque) {
                    options = (BitmapFactory.Options) arrayDeque.poll();
                }
                if (options == null) {
                    options = new BitmapFactory.Options();
                    f(options);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        options.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) uie.c(f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) uie.c(g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) uie.c(DownsampleStrategy.f);
        boolean booleanValue = ((Boolean) uie.c(h)).booleanValue();
        sie<Boolean> sie = i;
        if (uie.c(sie) == null || !((Boolean) uie.c(sie)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        try {
            h52 b2 = h52.b(b(bVar, options, downsampleStrategy, decodeFormat, preferredColorSpace, z, i2, i3, booleanValue, bVar2), this.f1264a);
            f(options);
            synchronized (arrayDeque) {
                try {
                    arrayDeque.offer(options);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.c.put(bArr);
            return b2;
        } catch (Throwable th3) {
            f(options);
            ArrayDeque arrayDeque2 = k;
            synchronized (arrayDeque2) {
                try {
                    arrayDeque2.offer(options);
                    this.c.put(bArr);
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:147:0x032b  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0357  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x03da  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0459  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x04f9 A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(com.bumptech.glide.load.resource.bitmap.b r36, android.graphics.BitmapFactory.Options r37, com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r38, com.bumptech.glide.load.DecodeFormat r39, com.bumptech.glide.load.PreferredColorSpace r40, boolean r41, int r42, int r43, boolean r44, com.bumptech.glide.load.resource.bitmap.a.b r45) {
        /*
        // Method dump skipped, instructions count: 1346
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.a.b(com.bumptech.glide.load.resource.bitmap.b, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.DecodeFormat, com.bumptech.glide.load.PreferredColorSpace, boolean, int, int, boolean, com.bumptech.glide.load.resource.bitmap.a$b):android.graphics.Bitmap");
    }

    /* compiled from: Downsampler.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0059a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void b(Bitmap bitmap, u42 u42) {
        }
    }
}
