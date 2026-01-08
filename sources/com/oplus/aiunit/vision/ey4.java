package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreationClickTrackHelper.kt */
/* loaded from: classes9.dex */
public final class ey4 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $creationEntrance;
    final /* synthetic */ int $itemEntrance;
    final /* synthetic */ int $itemId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ey4(int i, int i2, int i3) {
        super(1);
        this.$itemId = i;
        this.$itemEntrance = i2;
        this.$creationEntrance = i3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        singleTrack.putProperty("creation_item_id", Integer.valueOf(this.$itemId));
        singleTrack.putProperty("item_entrance", Integer.valueOf(this.$itemEntrance));
        ln0.a(this.$creationEntrance, singleTrack, "creation_entrance");
    }
}
