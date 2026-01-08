package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorEffectTrackUIController.kt */
/* loaded from: classes11.dex */
public final class sg6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isHide;
    final /* synthetic */ View $view;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(View view, boolean z) {
        super(0);
        this.$view = view;
        this.$isHide = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        View view = this.$view;
        if (view != null) {
            view.setVisibility(this.$isHide ? 8 : 0);
        }
        StringBuilder sb = new StringBuilder("[switchVisibility] view = ");
        sb.append(this.$view);
        sb.append(",isHide = ");
        al2.b(sb, this.$isHide, "EditorEffectTrackUIController", 3);
    }
}
