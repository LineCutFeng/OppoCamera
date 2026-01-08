package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.asset.FrameProvider;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetFrameAccessor.kt */
/* loaded from: classes9.dex */
public final class h71 extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<FrameProvider.DecodeResult, a95> $decodeFramePair;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends com.oplus.gallery.framework.editingability.asset.FrameProvider$DecodeResult, com.oplus.aiunit.vision.a95> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h71(Pair<? extends FrameProvider.DecodeResult, a95> pair) {
        super(0);
        this.$decodeFramePair = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDecodeFrame, decode result: " + this.$decodeFramePair;
    }
}
