package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class rrg extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ qgn $options;
    final /* synthetic */ boolean $this_apply;
    final /* synthetic */ fin $videoSpec;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rrg(qlc qlc, fin fin, qgn qgn, boolean z) {
        super(0);
        this.$mediaItem = qlc;
        this.$videoSpec = fin;
        this.$options = qgn;
        this.$this_apply = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isVideoSpecificationSupported]: codecType=" + this.$mediaItem.F + ",videoSpec:" + this.$videoSpec + ",options:" + this.$options + ",isSupport:" + this.$this_apply;
    }
}
