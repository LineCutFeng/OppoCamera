package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailViewModeControl.kt */
/* loaded from: classes9.dex */
public final class ff5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isShowBottomMenu;
    final /* synthetic */ boolean $isShowStatusBarExpand;
    final /* synthetic */ boolean $isShowTopDecorationView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ff5(boolean z, boolean z2, boolean z3) {
        super(0);
        this.$isShowStatusBarExpand = z;
        this.$isShowTopDecorationView = z2;
        this.$isShowBottomMenu = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        w07.b("isShowStatusBarExpand:" + this.$isShowStatusBarExpand, sb);
        w07.b("isShowTopDecorationView:" + this.$isShowTopDecorationView, sb);
        sb.append("isShowBottomMenu:" + this.$isShowBottomMenu);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return lda.b("immersionExpand ", sb2);
    }
}
