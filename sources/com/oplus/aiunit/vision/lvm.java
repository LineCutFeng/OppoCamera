package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransitionSection.kt */
@SourceDebugExtension({"SMAP\nTransitionSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionSection$beginExitTransition$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1855#2,2:323\n*S KotlinDebug\n*F\n+ 1 TransitionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionSection$beginExitTransition$2\n*L\n299#1:323,2\n*E\n"})
/* loaded from: classes10.dex */
public final class lvm extends Lambda implements Function0<Unit> {
    final /* synthetic */ nya $imageTransitionScene;
    final /* synthetic */ TransitionSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lvm(TransitionSection transitionSection, nya nya) {
        super(0);
        this.this$0 = transitionSection;
        this.$imageTransitionScene = nya;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        for (voa voa : this.this$0.x.values()) {
            voa.setVisibility(0);
        }
        nya nya = this.$imageTransitionScene;
        if (nya != null) {
            nya.f(true);
        }
        han.e(this.this$0.j, "TransitionVM/TransitionStateChanged", TransitionState.EXIT_START);
    }
}
