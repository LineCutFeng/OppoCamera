package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.a;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLoadUtil.kt */
/* loaded from: classes10.dex */
public final class v2g extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ IAvAsset $asset;
    final /* synthetic */ a $it;
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ IAvTrack $track;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v2g(c9a c9a, a aVar, IAvTrack iAvTrack, IAvAsset iAvAsset) {
        super(1);
        this.$this_apply = c9a;
        this.$it = aVar;
        this.$track = iAvTrack;
        this.$asset = iAvAsset;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        this.$this_apply.X().f12982a.b(IAvSink.AvSinkType.BITMAP, this.$it);
        b4a.c(this.$track, this.$asset, fhm.d, "");
    }
}
