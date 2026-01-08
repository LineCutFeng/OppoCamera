package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.widget.ImageView;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewBottomFragment.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ SelectionPreviewBottomFragment.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(SelectionPreviewBottomFragment.a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ImageView imageView = this.this$0.j;
        EffectiveAnimationView effectiveAnimationView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectionBgView");
            imageView = null;
        }
        imageView.setSelected(false);
        EffectiveAnimationView effectiveAnimationView2 = this.this$0.k;
        if (effectiveAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
            effectiveAnimationView2 = null;
        }
        effectiveAnimationView2.setVisibility(4);
        EffectiveAnimationView effectiveAnimationView3 = this.this$0.k;
        if (effectiveAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAnimationView");
        } else {
            effectiveAnimationView = effectiveAnimationView3;
        }
        effectiveAnimationView.removeAnimatorListener(this.this$0.l);
    }
}
