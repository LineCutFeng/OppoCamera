package com.baidu.mapauto.auth.org.spongycastle.asn1.x509;

import com.baidu.mapauto.auth.org.spongycastle.asn1.e;
import com.baidu.mapauto.auth.org.spongycastle.asn1.l;
import com.baidu.mapauto.auth.org.spongycastle.asn1.m0;
import com.baidu.mapauto.auth.org.spongycastle.asn1.r;
import com.baidu.mapauto.auth.org.spongycastle.asn1.s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.z0;
import java.util.Enumeration;

/* loaded from: classes.dex */
public final class b extends l {

    /* renamed from: a  reason: collision with root package name */
    public a f850a;
    public m0 b;

    @Deprecated
    public b(s sVar) {
        if (sVar.size() == 2) {
            Enumeration i = sVar.i();
            this.f850a = a.a(i.nextElement());
            this.b = m0.a(i.nextElement());
            return;
        }
        StringBuilder a2 = com.baidu.mapauto.auth.b.a("Bad sequence size: ");
        a2.append(sVar.size());
        throw new IllegalArgumentException(a2.toString());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.l, com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        e eVar = new e();
        eVar.f811a.addElement(this.f850a);
        eVar.f811a.addElement(this.b);
        return new z0(eVar);
    }
}
