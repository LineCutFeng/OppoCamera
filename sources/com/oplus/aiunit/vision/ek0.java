package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class ek0 extends Lambda implements Function1<a, Boolean> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ List<a> $outDeleteAlbums;
    final /* synthetic */ List<a> $outInsertAlbums;
    final /* synthetic */ List<b> $outInsertBuckets;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ek0(int i, List<a> list, List<a> list2, List<b> list3) {
        super(1);
        this.$albumId = i;
        this.$outDeleteAlbums = list;
        this.$outInsertAlbums = list2;
        this.$outInsertBuckets = list3;
    }

    public final Boolean invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        boolean z = aVar.f13970a == this.$albumId;
        if (z) {
            this.$outDeleteAlbums.add(aVar);
            this.$outInsertAlbums.add(aVar);
            this.$outInsertBuckets.addAll(aVar.g);
        }
        return Boolean.valueOf(z);
    }
}
