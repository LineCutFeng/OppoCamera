package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class w0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public o1 f847a;

    public w0(o1 o1Var) {
        this.f847a = o1Var;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return new v0(this.f847a.c());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.o
    public final InputStream b() {
        return this.f847a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        try {
            return a();
        } catch (IOException e) {
            StringBuilder a2 = b.a("IOException converting stream to byte array: ");
            a2.append(e.getMessage());
            throw new q(a2.toString(), e);
        }
    }
}
