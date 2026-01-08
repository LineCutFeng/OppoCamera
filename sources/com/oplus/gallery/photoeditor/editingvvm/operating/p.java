package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.yde;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class p extends Lambda implements Function0<String> {
    final /* synthetic */ yde $record;
    final /* synthetic */ boolean $render;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(yde yde, boolean z) {
        super(0);
        this.$record = yde;
        this.$render = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[undoEffectObserver] record:" + this.$record + ", render:" + this.$render;
    }
}
