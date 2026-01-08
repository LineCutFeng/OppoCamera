package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class lfe extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $canCompare;
    final /* synthetic */ b $pressEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lfe(b bVar, boolean z) {
        super(0);
        this.$pressEvent = bVar;
        this.$canCompare = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "previewLongPressStateObserver " + this.$pressEvent + " canCompare: " + this.$canCompare;
    }
}
