package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* loaded from: classes.dex */
public final class i0 implements d, p1 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f821a;
    public final int b;
    public final v c;

    public i0(boolean z, int i, v vVar) {
        this.f821a = z;
        this.b = i;
        this.c = vVar;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return this.c.a(this.f821a, this.b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        try {
            return a();
        } catch (IOException e) {
            throw new q(e.getMessage());
        }
    }
}
