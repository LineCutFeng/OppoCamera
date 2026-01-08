package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxRenderingManager.kt */
/* loaded from: classes8.dex */
public final class w34 extends Lambda implements Function0<String> {
    final /* synthetic */ asi $maskTarget;
    final /* synthetic */ a44 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w34(asi asi, a44 a44) {
        super(0);
        this.$maskTarget = asi;
        this.this$0 = a44;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        asi asi = this.$maskTarget;
        a aVar = new Function5<Integer, Integer, List<? extends vyl.b>, asi.a, vj9.c, asi>(this.this$0.r().getResources()) { // from class: com.oplus.aiunit.vision.w34.a
            public final asi invoke(int i, int i2, List<? extends vyl.b> list, asi.a aVar2, vj9.c cVar) {
                Intrinsics.checkNotNullParameter(list, "p2");
                return ((vj9) this.receiver).k(i, i2, list, aVar2, cVar);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ asi invoke(Integer num, Integer num2, List<? extends vyl.b> list, asi.a aVar2, vj9.c cVar) {
                return invoke(num.intValue(), num2.intValue(), list, aVar2, cVar);
            }
        };
        return "[rebuildMaskContent] no stencilBuffer in " + asi + ", check " + aVar;
    }
}
