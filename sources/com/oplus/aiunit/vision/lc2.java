package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.basebiz.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomTabMainSelectReplaceAnimator.kt */
/* loaded from: classes5.dex */
public final class lc2 extends Lambda implements Function0<View> {
    final /* synthetic */ oc2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(oc2 oc2) {
        super(0);
        this.this$0 = oc2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        return this.this$0.c.findViewById(R$id.bottomMenuBlurLayer);
    }
}
