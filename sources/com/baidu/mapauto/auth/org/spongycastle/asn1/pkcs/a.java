package com.baidu.mapauto.auth.org.spongycastle.asn1.pkcs;

import com.baidu.mapauto.auth.b;
import com.baidu.mapauto.auth.org.spongycastle.asn1.e;
import com.baidu.mapauto.auth.org.spongycastle.asn1.j;
import com.baidu.mapauto.auth.org.spongycastle.asn1.l;
import com.baidu.mapauto.auth.org.spongycastle.asn1.r;
import com.baidu.mapauto.auth.org.spongycastle.asn1.s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.z0;
import java.math.BigInteger;
import java.util.Enumeration;

/* loaded from: classes.dex */
public final class a extends l {

    /* renamed from: a  reason: collision with root package name */
    public BigInteger f833a;
    public BigInteger b;

    public a(s sVar) {
        if (sVar.size() == 2) {
            Enumeration i = sVar.i();
            this.f833a = j.a(i.nextElement()).i();
            this.b = j.a(i.nextElement()).i();
            return;
        }
        StringBuilder a2 = b.a("Bad sequence size: ");
        a2.append(sVar.size());
        throw new IllegalArgumentException(a2.toString());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.l, com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        e eVar = new e();
        eVar.f811a.addElement(new j(this.f833a));
        eVar.f811a.addElement(new j(this.b));
        return new z0(eVar);
    }
}
