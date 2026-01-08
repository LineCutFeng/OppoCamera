package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareAudioVolumeImpl.kt */
/* loaded from: classes9.dex */
public final class tn9 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tn9(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean l6;
        h7a h7a = this.this$0.b;
        boolean z = true;
        if (!(h7a == null || (l6 = h7a.l6("video_auto_play_default_value", true)) == null)) {
            z = l6.booleanValue();
        }
        return Boolean.valueOf(z);
    }
}
