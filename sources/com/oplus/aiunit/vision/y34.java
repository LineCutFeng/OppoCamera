package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxRenderingManager.kt */
/* loaded from: classes8.dex */
public final class y34 extends Lambda implements Function0<String> {
    final /* synthetic */ vyl $colorBuffer;
    final /* synthetic */ a44 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y34(vyl vyl, a44 a44) {
        super(0);
        this.$colorBuffer = vyl;
        this.this$0 = a44;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl vyl = this.$colorBuffer;
        a aVar = new Function1<vyl, Bitmap>(this.this$0.r().getResources()) { // from class: com.oplus.aiunit.vision.y34.a
            public final Bitmap invoke(vyl vyl2) {
                Intrinsics.checkNotNullParameter(vyl2, "p0");
                return ((vj9) this.receiver).b(vyl2);
            }
        };
        return "[rebuildMaskContent] failed fetch bitmap from " + vyl + ", check " + aVar;
    }
}
