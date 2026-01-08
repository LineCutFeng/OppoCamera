package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateEffectView.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ AIEliminateEffectView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(AIEliminateEffectView aIEliminateEffectView) {
        super(0);
        this.this$0 = aIEliminateEffectView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onAnimationStop animation:" + this.this$0.getAnimation() + ", touchState:" + this.this$0.r + ", needShowLayerOutline:" + this.this$0.w;
    }
}
