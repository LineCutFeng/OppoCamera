package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import com.oplus.gallery.photoeditor.editingvvm.operating.ActionResultCode;
import com.oplus.gallery.photoeditor.editingvvm.operating.ActionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class bxa extends Lambda implements Function0<Unit> {
    final /* synthetic */ ss $arg;
    final /* synthetic */ fwa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bxa(fwa fwa, ss ssVar) {
        super(0);
        this.this$0 = fwa;
        this.$arg = ssVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        fwa fwa = this.this$0;
        fwa.getClass();
        kg8.e("ImageQualityEnhanceVM", "doRestore.", null);
        eva eva = fwa.p;
        if (eva != null) {
            fwa.a(eva, false);
        }
        fwa.r(ImageQualityEnhanceStatus.ENHANCE_RESTORE);
        ss ssVar = this.$arg;
        ActionType actionType = ActionType.RESTORE;
        ActionResultCode actionResultCode = ActionResultCode.DONE_CONTINUE;
        Intrinsics.checkNotNullParameter(actionType, "type");
        Intrinsics.checkNotNullParameter(actionResultCode, "result");
        ssVar.onResult();
    }
}
