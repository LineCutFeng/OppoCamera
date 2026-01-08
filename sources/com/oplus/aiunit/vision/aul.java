package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class aul extends Lambda implements Function0<String> {
    final /* synthetic */ asi $target;
    final /* synthetic */ xtl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aul(asi asi, xtl xtl) {
        super(0);
        this.$target = asi;
        this.this$0 = xtl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        asi asi = this.$target;
        a aVar = new Function5<asi, tii, wj4, Float, Integer, Boolean>(this.this$0.f12266a.f11856a.getResources()) { // from class: com.oplus.aiunit.vision.aul.a
            public final Boolean invoke(asi asi2, tii tii, wj4 wj4, Float f, Integer num) {
                Intrinsics.checkNotNullParameter(asi2, "p0");
                return Boolean.valueOf(((vj9) this.receiver).f(asi2, tii, wj4, f, num));
            }
        };
        return "[applyClearBuffer] failed to clear " + asi + ", check error in " + aVar;
    }
}
