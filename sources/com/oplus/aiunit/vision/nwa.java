package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class nwa implements dee {

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isConsumed;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isConsumed = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "confirmRep. CONFIRM_EXIT  isConsumed: " + this.$isConsumed;
        }
    }

    @Override // com.oplus.aiunit.vision.dee
    public final void onResult(boolean z) {
        kg8.c("ImageQualityEnhanceVM", 3, new a(z));
    }
}
