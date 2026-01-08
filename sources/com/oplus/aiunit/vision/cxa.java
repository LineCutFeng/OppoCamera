package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.ActionResultCode;
import com.oplus.gallery.photoeditor.editingvvm.operating.ActionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class cxa extends Lambda implements Function0<Unit> {
    final /* synthetic */ ss $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxa(ss ssVar) {
        super(0);
        this.$arg = ssVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ss ssVar = this.$arg;
        ActionType actionType = ActionType.RESTORE;
        ActionResultCode actionResultCode = ActionResultCode.CANCEL;
        Intrinsics.checkNotNullParameter(actionType, "type");
        Intrinsics.checkNotNullParameter(actionResultCode, "result");
        ssVar.onResult();
    }
}
