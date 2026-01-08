package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class yfe extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $hasRemoveEffect;
    final /* synthetic */ yde $record;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfe(f fVar, yde yde, Ref.BooleanRef booleanRef) {
        super(0);
        this.this$0 = fVar;
        this.$record = yde;
        this.$hasRemoveEffect = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a0k.H(this.this$0.f9810a.b, this.$record, false, false, 10);
        this.$hasRemoveEffect.element = true;
    }
}
