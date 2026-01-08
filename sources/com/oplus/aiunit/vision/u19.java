package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* compiled from: GifHeaderParser.java */
/* loaded from: classes5.dex */
public final class u19 {
    public ByteBuffer b;
    public s19 c;

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f10612a = new byte[256];
    public int d = 0;

    public final boolean a() {
        if (this.c.b != 0) {
            return true;
        }
        return false;
    }

    @NonNull
    public final s19 b() {
        boolean z;
        boolean z2;
        byte[] bArr;
        boolean z3;
        boolean z4;
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (a()) {
            return this.c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) c());
            }
            if (!sb.toString().startsWith(SmartOpenProvider.SEARCH_RESULT_TYPE_SPECIAL)) {
                this.c.b = 1;
            } else {
                this.c.f = f();
                this.c.g = f();
                int c = c();
                s19 s19 = this.c;
                if ((c & 128) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                s19.h = z4;
                s19.i = (int) Math.pow(2.0d, (double) ((c & 7) + 1));
                this.c.j = c();
                s19 s192 = this.c;
                c();
                s192.getClass();
                if (this.c.h && !a()) {
                    s19 s193 = this.c;
                    s193.f9717a = e(s193.i);
                    s19 s194 = this.c;
                    s194.k = s194.f9717a[s194.j];
                }
            }
            if (!a()) {
                boolean z5 = false;
                while (!z5 && !a() && this.c.c <= Integer.MAX_VALUE) {
                    int c2 = c();
                    if (c2 == 33) {
                        int c3 = c();
                        if (c3 == 1) {
                            g();
                        } else if (c3 == 249) {
                            this.c.d = new p19();
                            c();
                            int c4 = c();
                            p19 p19 = this.c.d;
                            int i2 = (c4 & 28) >> 2;
                            p19.g = i2;
                            if (i2 == 0) {
                                p19.g = 1;
                            }
                            if ((c4 & 1) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            p19.f = z3;
                            int f = f();
                            if (f < 2) {
                                f = 10;
                            }
                            p19 p192 = this.c.d;
                            p192.i = f * 10;
                            p192.h = c();
                            c();
                        } else if (c3 == 254) {
                            g();
                        } else if (c3 != 255) {
                            g();
                        } else {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            int i3 = 0;
                            while (true) {
                                bArr = this.f10612a;
                                if (i3 >= 11) {
                                    break;
                                }
                                sb2.append((char) bArr[i3]);
                                i3++;
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    if (bArr[0] == 1) {
                                        byte b = bArr[1];
                                        byte b2 = bArr[2];
                                        this.c.getClass();
                                    }
                                    if (this.d > 0) {
                                    }
                                } while (!a());
                            } else {
                                g();
                            }
                        }
                    } else if (c2 == 44) {
                        s19 s195 = this.c;
                        if (s195.d == null) {
                            s195.d = new p19();
                        }
                        this.c.d.f8309a = f();
                        this.c.d.b = f();
                        this.c.d.c = f();
                        this.c.d.d = f();
                        int c5 = c();
                        if ((c5 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int pow = (int) Math.pow(2.0d, (double) ((c5 & 7) + 1));
                        p19 p193 = this.c.d;
                        if ((c5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        p193.e = z2;
                        if (z) {
                            p193.k = e(pow);
                        } else {
                            p193.k = null;
                        }
                        this.c.d.j = this.b.position();
                        c();
                        g();
                        if (!a()) {
                            s19 s196 = this.c;
                            s196.c++;
                            s196.e.add(s196.d);
                        }
                    } else if (c2 != 59) {
                        this.c.b = 1;
                    } else {
                        z5 = true;
                    }
                }
                s19 s197 = this.c;
                if (s197.c < 0) {
                    s197.b = 1;
                }
            }
            return this.c;
        }
    }

    public final int c() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void d() {
        int c = c();
        this.d = c;
        if (c > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    i2 = this.d;
                    if (i < i2) {
                        i2 -= i;
                        this.b.get(this.f10612a, i, i2);
                        i += i2;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        StringBuilder a2 = bl2.a("Error Reading Block n: ", i, " count: ", i2, " blockSize: ");
                        a2.append(this.d);
                        Log.d("GifHeaderParser", a2.toString(), e);
                    }
                    this.c.b = 1;
                    return;
                }
            }
        }
    }

    @Nullable
    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.b.getShort();
    }

    public final void g() {
        int c;
        do {
            c = c();
            this.b.position(Math.min(this.b.position() + c, this.b.limit()));
        } while (c > 0);
    }
}
