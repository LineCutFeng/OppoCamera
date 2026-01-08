package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class c57 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDetectResult;
    final /* synthetic */ yte $passerbyInfo;
    final /* synthetic */ zte $passerbyLayers;
    final /* synthetic */ PasserbyState $passerbyState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c57(PasserbyState passerbyState, yte yte, zte zte, boolean z) {
        super(0);
        this.$passerbyState = passerbyState;
        this.$passerbyInfo = yte;
        this.$passerbyLayers = zte;
        this.$isDetectResult = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePasserby] " + this.$passerbyState + ", " + this.$passerbyInfo + ", " + this.$passerbyLayers + ", " + this.$isDetectResult;
    }
}
