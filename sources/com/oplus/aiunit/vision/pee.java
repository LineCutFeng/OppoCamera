package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class pee extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pee(f fVar) {
        super(1);
        this.this$0 = fVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        f fVar = this.this$0;
        boolean z2 = false;
        fVar.w = false;
        if (z && fVar.E()) {
            z2 = true;
        }
        fVar.C(z2);
        kg8.b("OperatingVM", 5, "confirm");
    }
}
