package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumTrackHelper.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTrackHelper.kt\ncom/oplus/sharealbum/track/SharedAlbumTrackHelper$trackSendSettingClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
/* loaded from: classes11.dex */
public final class rhk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ String $albumType;
    final /* synthetic */ String $btnName;
    final /* synthetic */ String $doubleCheck;
    final /* synthetic */ String $faqId;
    final /* synthetic */ String $faqQuestion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rhk(String str, String str2, String str3, String str4, String str5, String str6) {
        super(1);
        this.$btnName = str;
        this.$faqQuestion = str2;
        this.$faqId = str3;
        this.$doubleCheck = str4;
        this.$albumType = str5;
        this.$albumId = str6;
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
        String str = this.$btnName;
        if (str != null) {
            singleTrack.putProperty("button", str);
        }
        String str2 = this.$faqQuestion;
        if (str2 != null) {
            singleTrack.putProperty("faq_question", str2);
        }
        String str3 = this.$faqId;
        if (str3 != null) {
            singleTrack.putProperty("faq_id", str3);
        }
        String str4 = this.$doubleCheck;
        if (str4 != null) {
            singleTrack.putProperty("double_check", str4);
        }
        String str5 = this.$albumType;
        if (str5 != null) {
            singleTrack.putProperty("album_type", str5);
        }
        String str6 = this.$albumId;
        if (str6 != null) {
            singleTrack.putProperty("album_id", str6);
        }
        singleTrack.save();
    }
}
