package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class eog extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ boolean $isTransferSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eog(boolean z, MotionEvent motionEvent) {
        super(0);
        this.$isTransferSuccess = z;
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleTouchEventForIntegrationUITransition] isTransferSuccess: " + this.$isTransferSuccess + ", event: " + this.$event;
    }
}
