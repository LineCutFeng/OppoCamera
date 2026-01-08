package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncFadeAnimator.kt */
@SourceDebugExtension({"SMAP\nFuncFadeAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncFadeAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/FuncFadeAnimator$isValidFadeState$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,207:1\n260#2:208\n*S KotlinDebug\n*F\n+ 1 FuncFadeAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/FuncFadeAnimator$isValidFadeState$1$1\n*L\n158#1:208\n*E\n"})
/* loaded from: classes9.dex */
public final class uc8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $currentAlpha;
    final /* synthetic */ View $it;
    final /* synthetic */ boolean $shouldSkip;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uc8(boolean z, View view, float f) {
        super(0);
        this.$shouldSkip = z;
        this.$it = view;
        this.$currentAlpha = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isValidFadeState], shouldSkip ");
        sb.append(this.$shouldSkip);
        sb.append(" by it.isVisible");
        sb.append(this.$it.getVisibility() == 0);
        sb.append(" and currentAlpha is");
        sb.append(this.$currentAlpha);
        return sb.toString();
    }
}
