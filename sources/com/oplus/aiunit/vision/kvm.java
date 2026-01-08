package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionSection.kt */
/* loaded from: classes10.dex */
public final class kvm extends Lambda implements Function1<Object, Boolean> {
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
            return "[beginEnterTransition] subscribeUntilConsumed RenderEnd.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kvm(TransitionSection transitionSection) {
        super(1);
        this.this$0 = transitionSection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        kg8.c("TransitionSection", 3, a.INSTANCE);
        TransitionSection transitionSection = this.this$0;
        transitionSection.s = true;
        if (transitionSection.r) {
            TransitionSection.x0(transitionSection);
        }
        return Boolean.TRUE;
    }
}
