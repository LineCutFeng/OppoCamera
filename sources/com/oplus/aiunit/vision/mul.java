package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class mul extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $h;
    final /* synthetic */ asi $target;
    final /* synthetic */ pri.l $viewport;
    final /* synthetic */ Ref.IntRef $w;
    final /* synthetic */ Ref.IntRef $x;
    final /* synthetic */ Ref.IntRef $y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mul(pri.l lVar, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, asi asi) {
        super(0);
        this.$viewport = lVar;
        this.$x = intRef;
        this.$y = intRef2;
        this.$w = intRef3;
        this.$h = intRef4;
        this.$target = asi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.l lVar = this.$viewport;
        int i = this.$x.element;
        int i2 = this.$y.element;
        int i3 = this.$w.element;
        int i4 = this.$h.element;
        asi asi = this.$target;
        StringBuilder sb = new StringBuilder("[applyViewport] invalid viewport=");
        sb.append(lVar);
        sb.append(", bound=(x=");
        sb.append(i);
        sb.append(", y=");
        u61.b(sb, i2, ", w=", i3, ", h=");
        sb.append(i4);
        sb.append("), target=");
        sb.append(asi);
        return sb.toString();
    }
}
