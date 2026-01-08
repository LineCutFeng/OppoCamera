package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionSection.kt */
/* loaded from: classes10.dex */
public final class jvm extends Lambda implements Function0<Unit> {
    final /* synthetic */ nya $imageTransitionScene;
    final /* synthetic */ TransitionSection this$0;

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[beginEnterTransition] doTransition onEnd.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvm(TransitionSection transitionSection, nya nya) {
        super(0);
        this.this$0 = transitionSection;
        this.$imageTransitionScene = nya;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("TransitionSection", 3, a.INSTANCE);
        TransitionSection transitionSection = this.this$0;
        transitionSection.r = true;
        if (transitionSection.s) {
            TransitionSection.x0(transitionSection);
            nya nya = this.$imageTransitionScene;
            if (nya != null) {
                nya.f(false);
            }
        }
    }
}
