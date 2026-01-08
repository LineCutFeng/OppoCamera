package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class li6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isPostOpen;
    final /* synthetic */ boolean $isPreOpen;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public li6(boolean z, boolean z2) {
        super(0);
        this.$isPreOpen = z;
        this.$isPostOpen = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<calcExpressionMenuItemState> isPreOpen=" + this.$isPreOpen + ", isPostOpen=" + this.$isPostOpen;
    }
}
