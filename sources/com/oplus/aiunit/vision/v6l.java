package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.g19;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: classes10.dex */
public final class v6l implements g19 {
    @ColorInt

    /* renamed from: a  reason: collision with root package name */
    public int[] f11114a;
    public final g19.a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    @ColorInt
    public int[] j;
    public int k;
    public r19 l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    @Nullable
    public Boolean s;
    @ColorInt
    public final int[] b = new int[256];
    @NonNull
    public final Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public v6l(@NonNull w09 w09, r19 r19, ByteBuffer byteBuffer, int i) {
        this.c = w09;
        this.l = new r19();
        synchronized (this) {
            if (i > 0) {
                int highestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = r19;
                this.k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = r19.e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((o19) it.next()).g == 3) {
                            this.n = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.p = highestOneBit;
                int i2 = r19.f;
                this.r = i2 / highestOneBit;
                int i3 = r19.g;
                this.q = i3 / highestOneBit;
                this.i = this.c.a(i2 * i3);
                this.j = this.c.e(this.r * this.q);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g19
    public final int a() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.g19
    @Nullable
    public final synchronized Bitmap b() {
        o19 o19;
        if (this.l.c <= 0 || this.k < 0) {
            if (Log.isLoggable("StandardGifDecoder", 3)) {
                Log.d("StandardGifDecoder", "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (!(i == 1 || i == 2)) {
            this.o = 0;
            if (this.e == null) {
                this.e = this.c.a(255);
            }
            o19 o192 = (o19) this.l.e.get(this.k);
            int i2 = this.k - 1;
            if (i2 >= 0) {
                o19 = (o19) this.l.e.get(i2);
            } else {
                o19 = null;
            }
            int[] iArr = o192.k;
            if (iArr == null) {
                iArr = this.l.f9236a;
            }
            this.f11114a = iArr;
            if (iArr == null) {
                if (Log.isLoggable("StandardGifDecoder", 3)) {
                    Log.d("StandardGifDecoder", "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (o192.f) {
                System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                int[] iArr2 = this.b;
                this.f11114a = iArr2;
                iArr2[o192.h] = 0;
                if (o192.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return g(o192, o19);
        }
        if (Log.isLoggable("StandardGifDecoder", 3)) {
            Log.d("StandardGifDecoder", "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    public final Bitmap c() {
        Bitmap.Config config;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = this.t;
        }
        Bitmap c = this.c.c(this.r, this.q, config);
        c.setHasAlpha(true);
        return c;
    }

    @Override // com.oplus.aiunit.vision.g19
    public final void clear() {
        this.l = null;
        byte[] bArr = this.i;
        g19.a aVar = this.c;
        if (bArr != null) {
            aVar.release();
        }
        if (this.j != null) {
            aVar.b();
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            aVar.d(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        if (this.e != null) {
            aVar.release();
        }
    }

    @Override // com.oplus.aiunit.vision.g19
    public final void d() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // com.oplus.aiunit.vision.g19
    public final int e() {
        return this.l.c;
    }

    @Override // com.oplus.aiunit.vision.g19
    public final int f() {
        int i;
        r19 r19 = this.l;
        int i2 = r19.c;
        if (i2 <= 0 || (i = this.k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return ((o19) r19.e.get(i)).i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v32, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0041, code lost:
        if (r3.j == r36.h) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap g(com.oplus.aiunit.vision.o19 r36, com.oplus.aiunit.vision.o19 r37) {
        /*
        // Method dump skipped, instructions count: 1071
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v6l.g(com.oplus.aiunit.vision.o19, com.oplus.aiunit.vision.o19):android.graphics.Bitmap");
    }
}
