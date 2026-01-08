package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class y68 extends Lambda implements Function0<String> {
    final /* synthetic */ IAvAsset.AvAssetType $assetType;
    final /* synthetic */ wh1 $presentResolution;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y68(n68 n68, IAvAsset.AvAssetType avAssetType, wh1 wh1) {
        super(0);
        this.this$0 = n68;
        this.$assetType = avAssetType;
        this.$presentResolution = wh1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromDecoder], sessionName = " + this.this$0.b.f8285a + ", assetType = " + this.$assetType + ", presentResolution: " + this.$presentResolution;
    }
}
