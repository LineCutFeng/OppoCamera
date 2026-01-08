package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onAnimationFinished;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, Function0<Unit> function0) {
        super(0);
        this.this$0 = bVar;
        this.$onAnimationFinished = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a aVar = this.this$0.e;
        if (aVar != null) {
            aVar.r = null;
        }
        this.$onAnimationFinished.invoke();
    }
}
