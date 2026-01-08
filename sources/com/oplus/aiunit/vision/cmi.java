package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleTrackHelper.kt */
/* loaded from: classes8.dex */
public final class cmi extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $deleteMediaStoreCount;
    final /* synthetic */ int $deleteRecycleCount;
    final /* synthetic */ String $packageName;
    final /* synthetic */ String $versionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cmi(String str, String str2, int i, int i2) {
        super(1);
        this.$packageName = str;
        this.$versionName = str2;
        this.$deleteMediaStoreCount = i;
        this.$deleteRecycleCount = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("package_name", this.$packageName);
        singleTrack.putProperty("package_version_code", this.$versionName);
        singleTrack.putProperty("delete_media_store_count", Integer.valueOf(this.$deleteMediaStoreCount));
        singleTrack.putProperty("delete_recycle_count", Integer.valueOf(this.$deleteRecycleCount));
        kg8.e("RecycleTrackHelper", "trackGalleryOpenProviderDeleteRecycle, packageName = " + this.$packageName + ", versionName = " + this.$versionName + ", deleteMediaStoreCount = " + this.$deleteMediaStoreCount + ", deleteRecycleCount = " + this.$deleteRecycleCount, null);
        singleTrack.save();
    }
}
