package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import com.oplus.aiunit.vision.sxk;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowStateReply.kt */
/* loaded from: classes10.dex */
public final class jcl extends q4o {
    public final icl j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jcl(bxk bxk, u7l u7l, r4o.g gVar, d dVar) {
        super(sxk.d.b, sxk.a.b, u7l, gVar, dVar);
        Intrinsics.checkNotNullParameter(bxk, "loadingProxy");
        Intrinsics.checkNotNullParameter(u7l, "replyObserver");
        Intrinsics.checkNotNullParameter(gVar, "replyFor");
        Intrinsics.checkNotNullParameter(dVar, "slot");
        this.j = new icl(bxk, this);
    }

    @Override // com.oplus.aiunit.vision.q4o
    public final Function0<Unit> f() {
        return this.j;
    }
}
