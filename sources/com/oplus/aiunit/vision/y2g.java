package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLocalPlaybackControl.kt */
/* loaded from: classes8.dex */
public final class y2g extends Lambda implements Function0<IAudioVolumeController> {
    final /* synthetic */ x2g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y2g(x2g x2g) {
        super(0);
        this.this$0 = x2g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final IAudioVolumeController invoke() {
        return this.this$0.c.invoke();
    }
}
