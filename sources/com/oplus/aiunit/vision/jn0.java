package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumsActionTrackHelper.kt */
@SourceDebugExtension({"SMAP\nAlbumsActionTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper$trackAndSendAlbumsAction$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,500:1\n1#2:501\n*E\n"})
/* loaded from: classes8.dex */
public final class jn0 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ CharSequence $albumName;
    final /* synthetic */ CharSequence $albumSetCount;
    final /* synthetic */ CharSequence $click;
    final /* synthetic */ CharSequence $clickShareAlbum;
    final /* synthetic */ CharSequence $createMemoryImageCount;
    final /* synthetic */ CharSequence $enterSelect;
    final /* synthetic */ CharSequence $mediaCount;
    final /* synthetic */ CharSequence $memoryName;
    final /* synthetic */ CharSequence $memoryType;
    final /* synthetic */ CharSequence $totalCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jn0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, CharSequence charSequence7, CharSequence charSequence8, CharSequence charSequence9, CharSequence charSequence10) {
        super(1);
        this.$memoryName = charSequence;
        this.$createMemoryImageCount = charSequence2;
        this.$albumName = charSequence3;
        this.$albumSetCount = charSequence4;
        this.$mediaCount = charSequence5;
        this.$enterSelect = charSequence6;
        this.$memoryType = charSequence7;
        this.$click = charSequence8;
        this.$totalCount = charSequence9;
        this.$clickShareAlbum = charSequence10;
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
        CharSequence charSequence = this.$memoryName;
        if (charSequence != null) {
            singleTrack.putProperty("memory_name", charSequence);
        }
        CharSequence charSequence2 = this.$createMemoryImageCount;
        if (charSequence2 != null) {
            singleTrack.putProperty("create_memory_image_count", charSequence2);
        }
        CharSequence charSequence3 = this.$albumName;
        if (charSequence3 != null) {
            singleTrack.putProperty("album_name", charSequence3);
        }
        CharSequence charSequence4 = this.$albumSetCount;
        if (charSequence4 != null) {
            singleTrack.putProperty("album_set_count", charSequence4);
        }
        CharSequence charSequence5 = this.$mediaCount;
        if (charSequence5 != null) {
            singleTrack.putProperty("media_count", charSequence5);
        }
        CharSequence charSequence6 = this.$enterSelect;
        if (charSequence6 != null) {
            singleTrack.putProperty("enter_select", charSequence6);
        }
        CharSequence charSequence7 = this.$memoryType;
        if (charSequence7 != null) {
            singleTrack.putProperty("type", charSequence7);
        }
        CharSequence charSequence8 = this.$click;
        if (charSequence8 != null) {
            singleTrack.putProperty("click", charSequence8);
        }
        CharSequence charSequence9 = this.$totalCount;
        if (charSequence9 != null) {
            singleTrack.putProperty("image_count", charSequence9);
        }
        CharSequence charSequence10 = this.$clickShareAlbum;
        if (charSequence10 != null) {
            singleTrack.putProperty("click_share_album", charSequence10);
        }
        singleTrack.save();
    }
}
