package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class vtm extends Lambda implements Function0<String> {
    final /* synthetic */ RotateOrientation $rotate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vtm(RotateOrientation rotateOrientation) {
        super(0);
        this.$rotate = rotateOrientation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRotateOrientation] rotate: " + this.$rotate;
    }
}
