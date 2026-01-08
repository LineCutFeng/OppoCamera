package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProjectionBoundBox.kt */
/* loaded from: classes10.dex */
public final class qc2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ float $value;
    final /* synthetic */ BoundingBox this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qc2(BoundingBox boundingBox, float f) {
        super(1);
        this.this$0 = boundingBox;
        this.$value = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.b[i] = this.$value;
    }
}
