package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.hzg;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class w2m extends Lambda implements Function0<String> {
    final /* synthetic */ r1m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w2m(r1m r1m) {
        super(0);
        this.this$0 = r1m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        hzg.a aVar;
        StringBuilder sb = new StringBuilder("[onCoordinate] invalid trigger : ");
        r1m r1m = this.this$0;
        COUISpringInterpolator cOUISpringInterpolator = r1m.u;
        lu4<CS> lu4 = r1m.b;
        sb.append((lu4 == 0 || (aVar = (hzg.a) lu4.d) == null) ? null : aVar.f5289a);
        return sb.toString();
    }
}
