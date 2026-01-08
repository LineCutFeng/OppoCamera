package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.aiunit.vision.dhe;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* compiled from: XMPPath.java */
/* loaded from: classes.dex */
public final class q6o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8834a;
    public Object b;

    public q6o(int i) {
        this.f8834a = i;
        if (i != 2) {
            this.b = new ArrayList(5);
        }
    }

    public final void a(t6o t6o) {
        ((List) this.b).add(t6o);
    }

    public final t6o b(int i) {
        return (t6o) ((List) this.b).get(i);
    }

    public final zge c(InputStream inputStream) {
        dhe dhe = new dhe(inputStream, 63, (ahe) this.b);
        uge uge = dhe.f3271a;
        zge zge = new zge(uge.c.order());
        for (int f = dhe.f(); f != 5; f = dhe.f()) {
            if (f != 0) {
                int i = 0;
                if (f == 1) {
                    ehe ehe = dhe.f;
                    if (ehe.f != null) {
                        i = 1;
                    }
                    if (i == 0) {
                        int i2 = ehe.g;
                        if (i2 >= uge.f10797a) {
                            dhe.r.put(Integer.valueOf(i2), new dhe.a(ehe, true));
                        }
                    } else {
                        zge.c(ehe.e).d(ehe);
                    }
                } else if (f == 2) {
                    ehe ehe2 = dhe.f;
                    if (ehe2.b == 7) {
                        dhe.g(ehe2);
                    }
                    zge.c(ehe2.e).d(ehe2);
                } else if (f == 3) {
                    ehe ehe3 = dhe.i;
                    if (ehe3 != null) {
                        i = (int) ehe3.g(0);
                    }
                    byte[] bArr = new byte[i];
                    if (i == uge.read(bArr)) {
                        zge.b = bArr;
                    } else {
                        Log.w("ExifReader", "Failed to read the compressed thumbnail");
                    }
                } else if (f == 4) {
                    ehe ehe4 = dhe.h;
                    if (ehe4 != null) {
                        i = (int) ehe4.g(0);
                    }
                    byte[] bArr2 = new byte[i];
                    if (i == uge.read(bArr2)) {
                        int i3 = dhe.g.f3274a;
                        ArrayList<byte[]> arrayList = zge.c;
                        if (i3 < arrayList.size()) {
                            arrayList.set(i3, bArr2);
                        } else {
                            for (int size = arrayList.size(); size < i3; size++) {
                                arrayList.add(null);
                            }
                            arrayList.add(bArr2);
                        }
                    } else {
                        Log.w("ExifReader", "Failed to read the strip bytes");
                    }
                }
            } else {
                hhe hhe = new hhe(dhe.e);
                zge.f12991a[hhe.f5077a] = hhe;
            }
        }
        return zge;
    }

    public final int d() {
        return ((List) this.b).size();
    }

    public final String toString() {
        int i;
        switch (this.f8834a) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                for (int i2 = 1; i2 < d(); i2++) {
                    stringBuffer.append(b(i2));
                    if (i2 < d() - 1 && ((i = b(i2 + 1).b) == 1 || i == 2)) {
                        stringBuffer.append(IOUtils.DIR_SEPARATOR_UNIX);
                    }
                }
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    public q6o(ahe ahe) {
        this.f8834a = 1;
        this.b = ahe;
    }
}
