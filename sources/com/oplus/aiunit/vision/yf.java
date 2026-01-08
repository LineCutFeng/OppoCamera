package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class yf extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ ald $record;
    final /* synthetic */ vf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yf(vf vfVar, ald ald) {
        super(1);
        this.this$0 = vfVar;
        this.$record = ald;
    }

    public final void invoke(d4a d4a) {
        if (d4a == null) {
            kg8.l("AIRepairVM", 3, "[emitRecord] error, effectUsage is null", null);
            vf.y(this.this$0, AIRepairState.ERROR_UNKNOWN);
            return;
        }
        this.this$0.j = this.$record;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }
}
