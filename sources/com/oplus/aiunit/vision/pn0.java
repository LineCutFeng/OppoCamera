package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumsActionTrackHelper.kt */
@SourceDebugExtension({"SMAP\nAlbumsActionTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper$trackAndSendMenuOperationClickForPet$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,500:1\n1#2:501\n*E\n"})
/* loaded from: classes8.dex */
public final class pn0 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $changeCover;
    final /* synthetic */ String $changeName;
    final /* synthetic */ String $createPersonPetGroupType;
    final /* synthetic */ String $dissolveGroup;
    final /* synthetic */ String $myRelation;
    final /* synthetic */ String $removeActor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pn0(String str, String str2, String str3, String str4, String str5, String str6) {
        super(1);
        this.$createPersonPetGroupType = str;
        this.$removeActor = str2;
        this.$dissolveGroup = str3;
        this.$changeCover = str4;
        this.$changeName = str5;
        this.$myRelation = str6;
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
        String str = this.$createPersonPetGroupType;
        if (str != null) {
            singleTrack.putProperty("create_person_pet_group_type", str);
        }
        String str2 = this.$removeActor;
        if (str2 != null) {
            singleTrack.putProperty("remove_actor", str2);
        }
        String str3 = this.$dissolveGroup;
        if (str3 != null) {
            singleTrack.putProperty("dissolve_group", str3);
        }
        String str4 = this.$changeCover;
        if (str4 != null) {
            singleTrack.putProperty("change_cover", str4);
        }
        String str5 = this.$changeName;
        if (str5 != null) {
            singleTrack.putProperty("change_name", str5);
        }
        String str6 = this.$myRelation;
        if (str6 != null) {
            singleTrack.putProperty("my_relation", str6);
        }
        singleTrack.save();
    }
}
