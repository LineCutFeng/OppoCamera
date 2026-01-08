package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.l9n;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes5.dex */
public final class a2c implements u42 {
    public static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    public final h2c f1764a;
    public final Set<Bitmap.Config> b;
    public final a c = new a();
    public final long d;
    public long e;
    public int f;
    public int g;
    public int h;
    public int i;

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes5.dex */
    public static final class a {
    }

    public a2c(long j2) {
        vsk vsk = new vsk();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.d = j2;
        this.f1764a = vsk;
        this.b = unmodifiableSet;
    }

    @Override // com.oplus.aiunit.vision.u42
    public final synchronized void a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable()) {
                    ((vsk) this.f1764a).getClass();
                    if (((long) l9n.c(bitmap)) <= this.d && this.b.contains(bitmap.getConfig())) {
                        ((vsk) this.f1764a).getClass();
                        int c = l9n.c(bitmap);
                        ((vsk) this.f1764a).f(bitmap);
                        this.c.getClass();
                        this.h++;
                        this.e += (long) c;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            Log.v("LruBitmapPool", "Put bitmap in pool=" + ((vsk) this.f1764a).e(bitmap));
                        }
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            f();
                        }
                        h(this.d);
                        return;
                    }
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((vsk) this.f1764a).e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.b.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.u42
    @NonNull
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap g = g(i, i2, config);
        if (g != null) {
            return g;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.u42
    @SuppressLint({"InlinedApi"})
    public final void c(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            zr2.c("trimMemory, level=", i, "LruBitmapPool");
        }
        if (i >= 40 || i >= 20) {
            d();
        } else if (i >= 20 || i == 15) {
            h(this.d / 2);
        }
    }

    @Override // com.oplus.aiunit.vision.u42
    public final void d() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        h(0);
    }

    @Override // com.oplus.aiunit.vision.u42
    @NonNull
    public final Bitmap e(int i, int i2, Bitmap.Config config) {
        Bitmap g = g(i, i2, config);
        if (g != null) {
            g.eraseColor(0);
            return g;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final void f() {
        Log.v("LruBitmapPool", "Hits=" + this.f + ", misses=" + this.g + ", puts=" + this.h + ", evictions=" + this.i + ", currentSize=" + this.e + ", maxSize=" + this.d + "\nStrategy=" + this.f1764a);
    }

    @Nullable
    public final synchronized Bitmap g(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap b;
        Bitmap.Config config3;
        Bitmap.Config config4;
        int i3;
        try {
            if (config != Bitmap.Config.HARDWARE) {
                h2c h2c = this.f1764a;
                if (config != null) {
                    config2 = config;
                } else {
                    config2 = j;
                }
                b = ((vsk) h2c).b(i, i2, config2);
                int i4 = 8;
                if (b == null) {
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        StringBuilder sb = new StringBuilder("Missing bitmap=");
                        ((vsk) this.f1764a).getClass();
                        char[] cArr = l9n.f6675a;
                        int i5 = i * i2;
                        if (config == null) {
                            config4 = Bitmap.Config.ARGB_8888;
                        } else {
                            config4 = config;
                        }
                        int i6 = l9n.a.f6676a[config4.ordinal()];
                        if (i6 == 1) {
                            i3 = 1;
                        } else if (i6 == 2 || i6 == 3) {
                            i3 = 2;
                        } else if (i6 != 4) {
                            i3 = 4;
                        } else {
                            i3 = 8;
                        }
                        sb.append(vsk.c(i3 * i5, config));
                        Log.d("LruBitmapPool", sb.toString());
                    }
                    this.g++;
                } else {
                    this.f++;
                    long j2 = this.e;
                    ((vsk) this.f1764a).getClass();
                    this.e = j2 - ((long) l9n.c(b));
                    this.c.getClass();
                    b.setHasAlpha(true);
                    b.setPremultiplied(true);
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    StringBuilder sb2 = new StringBuilder("Get bitmap=");
                    ((vsk) this.f1764a).getClass();
                    char[] cArr2 = l9n.f6675a;
                    int i7 = i * i2;
                    if (config == null) {
                        config3 = Bitmap.Config.ARGB_8888;
                    } else {
                        config3 = config;
                    }
                    int i8 = l9n.a.f6676a[config3.ordinal()];
                    if (i8 == 1) {
                        i4 = 1;
                    } else if (i8 == 2 || i8 == 3) {
                        i4 = 2;
                    } else if (i8 != 4) {
                        i4 = 4;
                    }
                    sb2.append(vsk.c(i4 * i7, config));
                    Log.v("LruBitmapPool", sb2.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    f();
                }
            } else {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public final synchronized void h(long j2) {
        while (this.e > j2) {
            vsk vsk = (vsk) this.f1764a;
            Bitmap c = vsk.b.c();
            if (c != null) {
                vsk.a(Integer.valueOf(l9n.c(c)), c);
            }
            if (c == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    f();
                }
                this.e = 0;
                return;
            }
            this.c.getClass();
            long j3 = this.e;
            ((vsk) this.f1764a).getClass();
            this.e = j3 - ((long) l9n.c(c));
            this.i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((vsk) this.f1764a).e(c));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                f();
            }
            c.recycle();
        }
    }
}
