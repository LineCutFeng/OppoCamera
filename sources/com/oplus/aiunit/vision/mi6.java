package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class mi6 extends Lambda implements Function0<String> {
    final /* synthetic */ nc9 $postState;
    final /* synthetic */ nc9 $preState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mi6(nc9 nc9, nc9 nc92) {
        super(0);
        this.$preState = nc9;
        this.$postState = nc92;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<calcExpressionMenuItemState> some param is wrong. return CLOSED_ALWAYS! preState=" + this.$preState + ", postState=" + this.$postState;
    }
}
