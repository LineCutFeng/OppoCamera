package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f19;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: classes5.dex */
public final class w6l implements f19 {
    @ColorInt

    /* renamed from: a  reason: collision with root package name */
    public int[] f11584a;
    public final f19.a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    @ColorInt
    public int[] j;
    public int k;
    public s19 l;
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
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public w6l(@NonNull x09 x09, s19 s19, ByteBuffer byteBuffer, int i) {
        byte[] bArr;
        int[] iArr;
        this.c = x09;
        this.l = new s19();
        synchronized (this) {
            if (i > 0) {
                int highestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = s19;
                this.k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = s19.e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((p19) it.next()).g == 3) {
                            this.n = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.p = highestOneBit;
                int i2 = s19.f;
                this.r = i2 / highestOneBit;
                int i3 = s19.g;
                this.q = i3 / highestOneBit;
                int i4 = i2 * i3;
                k61 k61 = ((x09) this.c).b;
                if (k61 == null) {
                    bArr = new byte[i4];
                } else {
                    bArr = (byte[]) k61.e(i4, byte[].class);
                }
                this.i = bArr;
                f19.a aVar = this.c;
                int i5 = this.r * this.q;
                k61 k612 = ((x09) aVar).b;
                if (k612 == null) {
                    iArr = new int[i5];
                } else {
                    iArr = (int[]) k612.e(i5, int[].class);
                }
                this.j = iArr;
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.f19
    public final int a() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.f19
    @Nullable
    public final synchronized Bitmap b() {
        p19 p19;
        byte[] bArr;
        if (this.l.c <= 0 || this.k < 0) {
            if (Log.isLoggable("w6l", 3)) {
                Log.d("w6l", "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (!(i == 1 || i == 2)) {
            this.o = 0;
            if (this.e == null) {
                k61 k61 = ((x09) this.c).b;
                if (k61 == null) {
                    bArr = new byte[255];
                } else {
                    bArr = (byte[]) k61.e(255, byte[].class);
                }
                this.e = bArr;
            }
            p19 p192 = (p19) this.l.e.get(this.k);
            int i2 = this.k - 1;
            if (i2 >= 0) {
                p19 = (p19) this.l.e.get(i2);
            } else {
                p19 = null;
            }
            int[] iArr = p192.k;
            if (iArr == null) {
                iArr = this.l.f9717a;
            }
            this.f11584a = iArr;
            if (iArr == null) {
                if (Log.isLoggable("w6l", 3)) {
                    Log.d("w6l", "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (p192.f) {
                System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                int[] iArr2 = this.b;
                this.f11584a = iArr2;
                iArr2[p192.h] = 0;
                if (p192.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return i(p192, p19);
        }
        if (Log.isLoggable("w6l", 3)) {
            Log.d("w6l", "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.f19
    public final int c() {
        return (this.j.length * 4) + this.d.limit() + this.i.length;
    }

    @Override // com.oplus.aiunit.vision.f19
    public final void clear() {
        k61 k61;
        k61 k612;
        k61 k613;
        this.l = null;
        byte[] bArr = this.i;
        f19.a aVar = this.c;
        if (!(bArr == null || (k613 = ((x09) aVar).b) == null)) {
            k613.put(bArr);
        }
        int[] iArr = this.j;
        if (!(iArr == null || (k612 = ((x09) aVar).b) == null)) {
            k612.put(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            ((x09) aVar).f11921a.a(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null && (k61 = ((x09) aVar).b) != null) {
            k61.put(bArr2);
        }
    }

    @Override // com.oplus.aiunit.vision.f19
    public final void d() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // com.oplus.aiunit.vision.f19
    public final int e() {
        return this.l.c;
    }

    @Override // com.oplus.aiunit.vision.f19
    public final int f() {
        int i;
        s19 s19 = this.l;
        int i2 = s19.c;
        if (i2 <= 0 || (i = this.k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return ((p19) s19.e.get(i)).i;
    }

    public final Bitmap g() {
        Bitmap.Config config;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = this.t;
        }
        Bitmap b = ((x09) this.c).f11921a.b(this.r, this.q, config);
        b.setHasAlpha(true);
        return b;
    }

    @Override // com.oplus.aiunit.vision.f19
    @NonNull
    public final ByteBuffer getData() {
        return this.d;
    }

    public final void h(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v32, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0046, code lost:
        if (r3.j == r36.h) goto L_0x0048;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap i(com.oplus.aiunit.vision.p19 r36, com.oplus.aiunit.vision.p19 r37) {
        /*
        // Method dump skipped, instructions count: 1089
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w6l.i(com.oplus.aiunit.vision.p19, com.oplus.aiunit.vision.p19):android.graphics.Bitmap");
    }
}
