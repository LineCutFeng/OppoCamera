package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class j0 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final v f824a;
    public boolean b = true;
    public InputStream c;

    public j0(v vVar) {
        this.f824a = vVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
    @Override // java.io.InputStream
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int read() {
        /*
            r3 = this;
            java.io.InputStream r0 = r3.c
            r1 = -1
            if (r0 != 0) goto L_0x0019
            boolean r0 = r3.b
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            com.baidu.mapauto.auth.org.spongycastle.asn1.v r0 = r3.f824a
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r0 = r0.a()
            com.baidu.mapauto.auth.org.spongycastle.asn1.o r0 = (com.baidu.mapauto.auth.org.spongycastle.asn1.o) r0
            if (r0 != 0) goto L_0x0015
            return r1
        L_0x0015:
            r2 = 0
            r3.b = r2
            goto L_0x0030
        L_0x0019:
            java.io.InputStream r0 = r3.c
            int r0 = r0.read()
            if (r0 < 0) goto L_0x0022
            return r0
        L_0x0022:
            com.baidu.mapauto.auth.org.spongycastle.asn1.v r0 = r3.f824a
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r0 = r0.a()
            com.baidu.mapauto.auth.org.spongycastle.asn1.o r0 = (com.baidu.mapauto.auth.org.spongycastle.asn1.o) r0
            if (r0 != 0) goto L_0x0030
            r0 = 0
            r3.c = r0
            return r1
        L_0x0030:
            java.io.InputStream r0 = r0.b()
            r3.c = r0
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.j0.read():int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0029 A[SYNTHETIC] */
    @Override // java.io.InputStream
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int read(byte[] r6, int r7, int r8) {
        /*
            r5 = this;
            java.io.InputStream r0 = r5.c
            r1 = 0
            r2 = -1
            if (r0 != 0) goto L_0x0019
            boolean r0 = r5.b
            if (r0 != 0) goto L_0x000b
            return r2
        L_0x000b:
            com.baidu.mapauto.auth.org.spongycastle.asn1.v r0 = r5.f824a
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r0 = r0.a()
            com.baidu.mapauto.auth.org.spongycastle.asn1.o r0 = (com.baidu.mapauto.auth.org.spongycastle.asn1.o) r0
            if (r0 != 0) goto L_0x0016
            return r2
        L_0x0016:
            r5.b = r1
            goto L_0x003c
        L_0x0019:
            java.io.InputStream r0 = r5.c
            int r3 = r7 + r1
            int r4 = r8 - r1
            int r0 = r0.read(r6, r3, r4)
            if (r0 < 0) goto L_0x0029
            int r1 = r1 + r0
            if (r1 != r8) goto L_0x0019
            return r1
        L_0x0029:
            com.baidu.mapauto.auth.org.spongycastle.asn1.v r0 = r5.f824a
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r0 = r0.a()
            com.baidu.mapauto.auth.org.spongycastle.asn1.o r0 = (com.baidu.mapauto.auth.org.spongycastle.asn1.o) r0
            if (r0 != 0) goto L_0x003c
            r6 = 0
            r5.c = r6
            r5 = 1
            if (r1 >= r5) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r2 = r1
        L_0x003b:
            return r2
        L_0x003c:
            java.io.InputStream r0 = r0.b()
            r5.c = r0
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.j0.read(byte[], int, int):int");
    }
}
