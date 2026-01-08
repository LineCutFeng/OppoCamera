package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ytm extends Lambda implements Function1<d, Boolean> {
    final /* synthetic */ boolean $isRemoveRecord;
    final /* synthetic */ Function0<Unit> $onRemoved;
    final /* synthetic */ gtm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytm(gtm gtm, Function0<Unit> function0, boolean z) {
        super(1);
        this.this$0 = gtm;
        this.$onRemoved = function0;
        this.$isRemoveRecord = z;
    }

    public final Boolean invoke(d dVar) {
        boolean z;
        yqm yqm;
        Intrinsics.checkNotNullParameter(dVar, "it");
        if (Intrinsics.areEqual(dVar, d.a.f14998a)) {
            gtm gtm = this.this$0;
            if (!gtm.e && (yqm = (yqm) gtm.h.getValue()) != null) {
                Function0<Unit> function0 = this.$onRemoved;
                boolean z2 = this.$isRemoveRecord;
                Intrinsics.checkNotNullParameter(function0, "onRemoved");
                kg8.b("TransformRemember", 5, "[removeTransformEffect]");
                tqm a2 = yqm.a();
                if (a2 == null) {
                    function0.invoke();
                } else {
                    z4a z4a = yqm.f12676a;
                    if (z2) {
                        han.e(z4a, "OperatingVM/CancelEffectAndRecord", a2, Boolean.TRUE);
                    } else {
                        han.e(z4a, "OperatingVM/CancelEffect", a2, Boolean.TRUE);
                    }
                    yqm.b(new wqm(yqm, a2, function0));
                }
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
