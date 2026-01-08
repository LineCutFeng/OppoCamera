package com.oplus.aiunit.vision;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.nio.ByteBuffer;

/* compiled from: OplusExifOutputStream.java */
/* loaded from: classes9.dex */
public final class che extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public zge f2798a;
    public int c;
    public int d;
    public final ahe g;
    public int b = 0;
    public final byte[] e = new byte[1];
    public final ByteBuffer f = ByteBuffer.allocate(4);

    public che(FileOutputStream fileOutputStream, ahe ahe) {
        super(new BufferedOutputStream(fileOutputStream, 65536));
        this.g = ahe;
    }

    public static int a(hhe hhe, int i) {
        int size = (hhe.b.size() * 12) + 2 + 4 + i;
        ehe[] a2 = hhe.a();
        for (ehe ehe : a2) {
            if (ehe.d() > 4) {
                ehe.g = size;
                size = ehe.d() + size;
            }
        }
        return size;
    }

    public static void c(hhe hhe, zie zie) {
        ehe[] a2 = hhe.a();
        zie.c((short) a2.length);
        for (ehe ehe : a2) {
            zie.c(ehe.f3691a);
            zie.c(ehe.b);
            zie.a(ehe.d);
            if (ehe.d() > 4) {
                zie.a(ehe.g);
            } else {
                k(ehe, zie);
                int d = 4 - ehe.d();
                for (int i = 0; i < d; i++) {
                    zie.write(0);
                }
            }
        }
        zie.a(hhe.c);
        for (ehe ehe2 : a2) {
            if (ehe2.d() > 4) {
                k(ehe2, zie);
            }
        }
    }

    public static void k(ehe ehe, zie zie) {
        int i = 0;
        switch (ehe.b) {
            case 1:
            case 7:
                byte[] bArr = new byte[ehe.d];
                ehe.c(bArr);
                zie.write(bArr);
                return;
            case 2:
                byte[] bArr2 = (byte[]) ehe.f;
                if (bArr2 != null && bArr2.length != 0) {
                    if (bArr2.length == ehe.d) {
                        bArr2[bArr2.length - 1] = 0;
                        zie.write(bArr2);
                        return;
                    }
                    zie.write(bArr2);
                    zie.write(0);
                    return;
                }
                return;
            case 3:
                int i2 = ehe.d;
                while (i < i2) {
                    zie.c((short) ((int) ehe.g(i)));
                    i++;
                }
                return;
            case 4:
            case 9:
                int i3 = ehe.d;
                while (i < i3) {
                    zie.a((int) ehe.g(i));
                    i++;
                }
                return;
            case 5:
            case 10:
                int i4 = ehe.d;
                while (i < i4) {
                    she e = ehe.e(i);
                    zie.a((int) e.f9930a);
                    zie.a((int) e.b);
                    i++;
                }
                return;
            case 6:
            case 8:
            default:
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:200:0x044d, code lost:
        if (r14 <= 0) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x044f, code lost:
        ((java.io.FilterOutputStream) r11).out.write(r12, r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x0454, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:?, code lost:
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void write(byte[] r12, int r13, int r14) {
        /*
        // Method dump skipped, instructions count: 1109
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.che.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        byte[] bArr = this.e;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }
}
