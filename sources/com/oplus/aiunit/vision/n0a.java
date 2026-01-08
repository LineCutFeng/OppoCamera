package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xp5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class n0a extends Lambda implements Function0<pp5> {
    final /* synthetic */ s0a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n0a(s0a s0a) {
        super(0);
        this.this$0 = s0a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final pp5 invoke() {
        s0a s0a = this.this$0;
        wb7 wb7 = s0a.f;
        j0c j0c = s0a.c.d;
        o3a o3a = s0a.j;
        Intrinsics.checkNotNullParameter(wb7, "env");
        Intrinsics.checkNotNullParameter(wb7, "env");
        xp5.a aVar = new xp5.a();
        qp5 qp5 = new qp5(s0a.d);
        Intrinsics.checkNotNullParameter(qp5, "hostListCall");
        aVar.c = qp5;
        rp5 rp5 = new rp5(wb7);
        Intrinsics.checkNotNullParameter(rp5, "lastHost");
        aVar.b = rp5;
        sp5 sp5 = new sp5(wb7);
        Intrinsics.checkNotNullParameter(sp5, "lastHost");
        aVar.f12215a = sp5;
        return new pp5(wb7, j0c, o3a, new xp5(wb7, aVar), this.this$0.c);
    }
}
