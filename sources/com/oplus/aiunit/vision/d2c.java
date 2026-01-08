package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.n9n;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes10.dex */
public final class d2c implements t42 {
    public static final Bitmap.Config n = Bitmap.Config.ARGB_8888;
    public static final boolean o = fo7.h("debug.gallery.lruBitmapPool", false);

    /* renamed from: a  reason: collision with root package name */
    public final g2c f3095a;
    public final Set<Bitmap.Config> b;
    public final a c;
    public final long d;
    public final String e;
    public final long f;
    public long g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public z1c m;

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes10.dex */
    public interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes10.dex */
    public static class c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final String f3096a;
        public final Set<Bitmap> b = Collections.synchronizedSet(new HashSet());

        public c(String str) {
            this.f3096a = str;
        }

        @Override // com.oplus.aiunit.vision.d2c.a
        public final void a(Bitmap bitmap) {
            Set<Bitmap> set = this.b;
            if (!set.contains(bitmap)) {
                set.add(bitmap);
                return;
            }
            throw new IllegalStateException("<" + this.f3096a + ">Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.oplus.aiunit.vision.d2c.a
        public final void b(Bitmap bitmap) {
            Set<Bitmap> set = this.b;
            if (set.contains(bitmap)) {
                set.remove(bitmap);
                return;
            }
            throw new IllegalStateException(vdo.a(new StringBuilder("<"), this.f3096a, ">Cannot remove bitmap not in tracker"));
        }
    }

    public d2c() {
        throw null;
    }

    public d2c(String str, long j, long j2, float f) {
        wsk wsk = new wsk(f);
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.l = 0;
        this.e = str;
        this.f = j;
        this.d = j2;
        this.f3095a = wsk;
        this.b = unmodifiableSet;
        this.c = o ? new c(str) : new b();
    }

    @Override // com.oplus.aiunit.vision.t42
    public final synchronized void a(Bitmap bitmap) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                if (o) {
                    kg8.K("LruBitmapPool", g("put recycled bitmap!"), null);
                }
                return;
            }
            ((wsk) this.f3095a).getClass();
            int a2 = n9n.a(bitmap);
            if (bitmap.isMutable()) {
                long j = (long) a2;
                if (j <= this.f && this.b.contains(bitmap.getConfig())) {
                    if (!this.f3095a.c(bitmap)) {
                        kg8.o("LruBitmapPool", g("put repeat bitmap! skip..."), null);
                        return;
                    }
                    this.c.a(bitmap);
                    this.j++;
                    this.g += j;
                    boolean z = o;
                    if (z) {
                        kg8.e("LruBitmapPool", g("put bitmap in pool=" + this.f3095a.b(bitmap)), null);
                    }
                    if (z) {
                        d();
                    }
                    i(this.f);
                    if (this.l <= 0 && this.g > this.d) {
                        this.l = SystemClock.elapsedRealtime();
                        if (this.m == null) {
                            this.m = new z1c(this, Looper.getMainLooper());
                        }
                        this.m.sendEmptyMessageDelayed(1, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
                    }
                    return;
                }
            }
            if (o) {
                kg8.K("LruBitmapPool", g("put bitmap: " + this.f3095a.b(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.b.contains(bitmap.getConfig())), null);
            }
            bitmap.recycle();
        }
    }

    @Override // com.oplus.aiunit.vision.t42
    @NonNull
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap f = f(i, i2, config);
        if (f != null) {
            return f;
        }
        if (config == null) {
            config = n;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final void c() {
        kg8.d("LruBitmapPool", g("clearMemory"));
        i(0);
    }

    public final void d() {
        kg8.d("LruBitmapPool", g("Hits=" + this.h + ", misses=" + this.i + ", puts=" + this.j + ", evictions=" + this.k + ", currentSize=" + this.g + ", maxSize=" + this.f + "\nStrategy=" + this.f3095a));
    }

    @Override // com.oplus.aiunit.vision.t42
    @NonNull
    public final Bitmap e(int i, int i2, Bitmap.Config config) {
        Bitmap f = f(i, i2, config);
        if (f != null) {
            f.eraseColor(0);
        }
        if (f != null) {
            return f;
        }
        if (config == null) {
            config = n;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Nullable
    public final synchronized Bitmap f(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap a2;
        Bitmap.Config config3;
        int i3;
        Bitmap.Config config4;
        int i4;
        try {
            if (config != Bitmap.Config.HARDWARE) {
                g2c g2c = this.f3095a;
                if (config != null) {
                    config2 = config;
                } else {
                    config2 = n;
                }
                a2 = g2c.a(i, i2, config2);
                if (a2 == null) {
                    if (o && this.g > 0) {
                        StringBuilder sb = new StringBuilder("getDirtyOrNull missing, currentSize:");
                        sb.append(this.g);
                        sb.append(", w:");
                        sb.append(i);
                        sb.append(", h:");
                        sb.append(i2);
                        sb.append(", size:");
                        ((wsk) this.f3095a).getClass();
                        int i5 = i * i2;
                        if (config == null) {
                            config4 = Bitmap.Config.ARGB_8888;
                        } else {
                            config4 = config;
                        }
                        int i6 = n9n.a.f7502a[config4.ordinal()];
                        if (i6 == 1) {
                            i4 = 1;
                        } else if (i6 == 2) {
                            i4 = 2;
                        } else if (i6 != 3) {
                            i4 = 4;
                        } else {
                            i4 = 8;
                        }
                        sb.append(wsk.f(i5 * i4, config));
                        kg8.K("LruBitmapPool", g(sb.toString()), null);
                    }
                    this.i++;
                } else {
                    this.h++;
                    h(a2);
                    a2.setHasAlpha(true);
                    a2.setPremultiplied(true);
                    if (o) {
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder("getDirtyOrNull success, currentSize:");
                        sb3.append(this.g);
                        sb3.append(", w:");
                        sb3.append(a2.getWidth());
                        sb3.append(", h:");
                        sb3.append(a2.getHeight());
                        sb3.append(", size:");
                        ((wsk) this.f3095a).getClass();
                        int i7 = i * i2;
                        if (config == null) {
                            config3 = Bitmap.Config.ARGB_8888;
                        } else {
                            config3 = config;
                        }
                        int i8 = n9n.a.f7502a[config3.ordinal()];
                        if (i8 == 1) {
                            i3 = 1;
                        } else if (i8 == 2) {
                            i3 = 2;
                        } else if (i8 != 3) {
                            i3 = 4;
                        } else {
                            i3 = 8;
                        }
                        sb3.append(wsk.f(i7 * i3, config));
                        sb2.append(g(sb3.toString()));
                        sb2.append(", realSize:");
                        ((wsk) this.f3095a).getClass();
                        sb2.append(n9n.a(a2));
                        kg8.e("LruBitmapPool", sb2.toString(), null);
                    }
                }
                if (o) {
                    d();
                }
            } else {
                throw new IllegalArgumentException(g("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return a2;
    }

    public final String g(String str) {
        return o58.a(new StringBuilder("<"), this.e, ">", str);
    }

    public final void h(Bitmap bitmap) {
        this.c.b(bitmap);
        long j = this.g;
        ((wsk) this.f3095a).getClass();
        long a2 = j - ((long) n9n.a(bitmap));
        this.g = a2;
        if (this.l > 0 && a2 <= this.d) {
            this.l = 0;
            this.m.removeMessages(1);
        }
    }

    public final synchronized void i(long j) {
        while (this.g > j) {
            Bitmap d = this.f3095a.d();
            if (d == null) {
                kg8.o("LruBitmapPool", g("trimToSize mismatch, resetting"), null);
                d();
                this.g = 0;
                return;
            }
            h(d);
            boolean z = o;
            if (z) {
                kg8.e("LruBitmapPool", g("trimToSize bitmap:" + this.f3095a.b(d) + ", currentSize:" + this.g), null);
            }
            this.k++;
            if (z) {
                d();
            }
            if (!d.isRecycled()) {
                d.recycle();
            }
        }
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes10.dex */
    public static final class b implements a {
        @Override // com.oplus.aiunit.vision.d2c.a
        public final void a(Bitmap bitmap) {
        }

        @Override // com.oplus.aiunit.vision.d2c.a
        public final void b(Bitmap bitmap) {
        }
    }
}
