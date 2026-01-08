package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.MirrorOrientation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class otm extends Lambda implements Function0<String> {
    final /* synthetic */ MirrorOrientation $mirror;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public otm(MirrorOrientation mirrorOrientation) {
        super(0);
        this.$mirror = mirrorOrientation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyMirrorOrientation] mirror: " + this.$mirror;
    }
}
