package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MaskEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class iac extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<Integer> $eliminatedLayers;
    final /* synthetic */ boolean $isOnlyPreComplete;
    final /* synthetic */ List<vkb> $layerInfoList;
    final /* synthetic */ int $preCompleteEffectDuration;
    final /* synthetic */ int $progress;
    final /* synthetic */ Bitmap $result;
    final /* synthetic */ EliminateState $state;
    final /* synthetic */ Bitmap $textMask;
    final /* synthetic */ eac this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iac(eac eac, EliminateState eliminateState, Bitmap bitmap, List<vkb> list, int i, boolean z, Bitmap bitmap2, List<Integer> list2, int i2) {
        super(0);
        this.this$0 = eac;
        this.$state = eliminateState;
        this.$result = bitmap;
        this.$layerInfoList = list;
        this.$progress = i;
        this.$isOnlyPreComplete = z;
        this.$textMask = bitmap2;
        this.$eliminatedLayers = list2;
        this.$preCompleteEffectDuration = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        eac eac = this.this$0;
        eac.b.a(new v37(this.$state, eac, this.$result, this.$layerInfoList, this.$progress, this.$isOnlyPreComplete, this.$textMask, this.$eliminatedLayers, this.$preCompleteEffectDuration));
    }
}
