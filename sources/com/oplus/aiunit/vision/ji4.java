package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class ji4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ Configs.b $popoutState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ji4(int i, Configs.b bVar) {
        super(0);
        this.$layoutSlot = i;
        this.$popoutState = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPopoutStateChanged] layoutSlot: " + this.$layoutSlot + ", popoutState=" + this.$popoutState;
    }
}
