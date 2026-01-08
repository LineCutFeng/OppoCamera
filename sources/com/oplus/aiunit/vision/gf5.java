package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailViewModeControl.kt */
/* loaded from: classes9.dex */
public final class gf5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isShowBottomMenu;
    final /* synthetic */ boolean $isShowStatusBarCollapse;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gf5(boolean z, boolean z2) {
        super(0);
        this.$isShowStatusBarCollapse = z;
        this.$isShowBottomMenu = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        w07.b("isShowStatusBarCollapse:" + this.$isShowStatusBarCollapse, sb);
        sb.append("isShowBottomMenu:" + this.$isShowBottomMenu);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return lda.b("normalCollapse ", sb2);
    }
}
