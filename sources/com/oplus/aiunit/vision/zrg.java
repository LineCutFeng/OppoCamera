package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class zrg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasFocus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zrg(boolean z) {
        super(0);
        this.$hasFocus = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onAudioFocusChanged] hasFocus=" + this.$hasFocus;
    }
}
