package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OlivePreviewController.kt */
/* loaded from: classes10.dex */
public final class c1e extends Lambda implements Function0<String> {
    final /* synthetic */ long $frameCount;
    final /* synthetic */ f $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1e(f fVar, long j) {
        super(0);
        this.$this_runCatching = fVar;
        this.$frameCount = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extractMetadata: totalDuration=" + this.$this_runCatching.f + " frameCount=" + this.$frameCount + " frameDuration=" + this.$this_runCatching.e;
    }
}
