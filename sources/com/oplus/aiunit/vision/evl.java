package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TemplateFragment.kt */
/* loaded from: classes8.dex */
public final class evl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isNeedAnimation;
    final /* synthetic */ boolean $shouldToolbarTint;
    final /* synthetic */ TemplateFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public evl(boolean z, boolean z2, TemplateFragment templateFragment) {
        super(0);
        this.$shouldToolbarTint = z;
        this.$isNeedAnimation = z2;
        this.this$0 = templateFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("startToolbarTintAnimation shouldToolbarTint:");
        sb.append(this.$shouldToolbarTint);
        sb.append(" isNeedAnimation:");
        sb.append(this.$isNeedAnimation);
        sb.append(" lightNightElementList.size:");
        return z53.b(this.this$0.X, sb);
    }
}
