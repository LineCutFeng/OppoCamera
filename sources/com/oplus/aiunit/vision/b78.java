package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class b78 extends Lambda implements Function0<String> {
    final /* synthetic */ IAvAsset.AvAssetType $assetType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b78(IAvAsset.AvAssetType avAssetType) {
        super(0);
        this.$assetType = avAssetType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromDecoder], assetType:" + this.$assetType + " has not been added yet";
    }
}
