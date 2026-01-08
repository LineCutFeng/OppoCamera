package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class me5 extends Lambda implements Function0<String> {
    final /* synthetic */ hy0 $targetState;
    final /* synthetic */ ky0 $transition;
    final /* synthetic */ ae5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public me5(ae5 ae5, hy0 hy0, ky0 ky0) {
        super(0);
        this.this$0 = ae5;
        this.$targetState = hy0;
        this.$transition = ky0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transition repetition transition currentState:" + this.this$0.h + ",targetState:" + this.$targetState + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.this$0.h + " -> " + this.$transition;
    }
}
