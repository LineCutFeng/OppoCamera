package com.oplus.gallery.framework.abilities.hardware.audio;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IAudioVolumeController.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ int $ringerMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i) {
        super(0);
        this.$ringerMode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getRingerState] unknown mode!!! ringerMode = " + this.$ringerMode;
    }
}
