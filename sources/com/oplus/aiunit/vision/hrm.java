package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.MirrorOrientation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class hrm extends Lambda implements Function0<String> {
    final /* synthetic */ MirrorOrientation $mirrorOrientation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hrm(MirrorOrientation mirrorOrientation) {
        super(0);
        this.$mirrorOrientation = mirrorOrientation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateMirrorIcon] mirrorOrientation: " + this.$mirrorOrientation;
    }
}
