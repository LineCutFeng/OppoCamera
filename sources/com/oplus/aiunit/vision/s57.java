package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class s57 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDetectResult;
    final /* synthetic */ List<Integer> $layerIds;
    final /* synthetic */ zte $layers;
    final /* synthetic */ PasserbyState $state;
    final /* synthetic */ due $tips;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s57(PasserbyState passerbyState, zte zte, List<Integer> list, due due, boolean z) {
        super(0);
        this.$state = passerbyState;
        this.$layers = zte;
        this.$layerIds = list;
        this.$tips = due;
        this.$isDetectResult = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "sendPasserbyState: state=" + this.$state + ", layers=" + this.$layers + ", layerIds=" + this.$layerIds + ", tips=" + this.$tips + ", isDetectResult=" + this.$isDetectResult;
    }
}
