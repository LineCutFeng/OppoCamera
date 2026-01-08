package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OrigDownloadTrackHelper.kt */
/* loaded from: classes8.dex */
public final class eke extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ List<wt5> $downloadMediaItems;
    final /* synthetic */ String $photoSizeValue;
    final /* synthetic */ FileProcessScene $scene;
    final /* synthetic */ boolean $useConfirmed;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eke(FileProcessScene fileProcessScene, boolean z, List<wt5> list, String str) {
        super(1);
        this.$scene = fileProcessScene;
        this.$useConfirmed = z;
        this.$downloadMediaItems = list;
        this.$photoSizeValue = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
        singleTrack.putProperty("operating_scene", this.$scene.getSceneName());
        singleTrack.putProperty("oper_type", Integer.valueOf(this.$useConfirmed ? 1 : 0));
        singleTrack.putProperty("photo_num", Integer.valueOf(this.$downloadMediaItems.size()));
        singleTrack.putProperty("photo_size", this.$photoSizeValue);
        singleTrack.save();
    }
}
