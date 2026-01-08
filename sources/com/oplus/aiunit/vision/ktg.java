package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoReactiveFoldViewModel.kt */
/* loaded from: classes8.dex */
public final class ktg extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isMoveTaskSuccess;
    final /* synthetic */ Ref.ObjectRef<Boolean> $isResetDisplayStatusSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ktg(Boolean bool, Ref.ObjectRef<Boolean> objectRef) {
        super(0);
        this.$isMoveTaskSuccess = bool;
        this.$isResetDisplayStatusSuccess = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPageTaskMovedToBack] isMoveTaskSuccess=" + this.$isMoveTaskSuccess + ", isResetDisplayStatusSuccess=" + this.$isResetDisplayStatusSuccess.element;
    }
}
