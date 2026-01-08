package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.business_lib.timeline.presentation.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSwitchProcessor.kt */
/* loaded from: classes8.dex */
public final class zqh extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $fromIndex;
    final /* synthetic */ bhh $pivot;
    final /* synthetic */ int $toIndex;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zqh(b bVar, int i, int i2, bhh bhh) {
        super(0);
        this.this$0 = bVar;
        this.$fromIndex = i;
        this.$toIndex = i2;
        this.$pivot = bhh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        cph cph = this.this$0.b;
        jt1<?> jt1 = cph.e;
        jt1<?> jt12 = cph.d;
        int i = this.$fromIndex;
        int i2 = this.$toIndex;
        jt1.getClass();
        Intrinsics.checkNotNullParameter(jt12, TypedValues.AttributesType.S_TARGET);
        qna D = jt1.D(jt12, i, i2);
        jt1.n = D;
        D.b(this.$fromIndex, this.$toIndex, this.$pivot);
    }
}
