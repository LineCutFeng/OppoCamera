package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ssc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AlbumsActionTrackHelper.kt */
@SourceDebugExtension({"SMAP\nAlbumsActionTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper$trackAndSendMenuOperationClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,500:1\n1#2:501\n1855#3,2:502\n*S KotlinDebug\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper$trackAndSendMenuOperationClick$1\n*L\n160#1:502,2\n*E\n"})
/* loaded from: classes8.dex */
public final class on0 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $albumCount;
    final /* synthetic */ List<fue> $albumList;
    final /* synthetic */ String $albumName;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ String $faceAlbumName;
    final /* synthetic */ String $imageCount;
    final /* synthetic */ String $itemId;
    final /* synthetic */ Integer $operResult;
    final /* synthetic */ String $path;
    final /* synthetic */ String $sendTo;
    final /* synthetic */ String $targetAlbum;
    final /* synthetic */ String $type;
    final /* synthetic */ String $videoCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public on0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, String str11, List<fue> list) {
        super(1);
        this.$faceAlbumName = str;
        this.$albumCount = str2;
        this.$targetAlbum = str3;
        this.$itemId = str4;
        this.$albumName = str5;
        this.$path = str6;
        this.$currentPage = str7;
        this.$videoCount = str8;
        this.$imageCount = str9;
        this.$sendTo = str10;
        this.$operResult = num;
        this.$type = str11;
        this.$albumList = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        int i;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        String str = this.$faceAlbumName;
        if (str != null) {
            singleTrack.putProperty("face_album_name", str);
        }
        String str2 = this.$albumCount;
        if (str2 != null) {
            singleTrack.putProperty("album_count", str2);
        }
        String str3 = this.$targetAlbum;
        if (str3 != null) {
            singleTrack.putProperty("target_album", str3);
        }
        String str4 = this.$itemId;
        if (str4 != null) {
            singleTrack.putProperty("item_id", str4);
        }
        String str5 = this.$albumName;
        if (str5 != null) {
            singleTrack.putProperty("album_name", str5);
        }
        String str6 = this.$path;
        if (str6 != null) {
            singleTrack.putProperty("path", str6);
        }
        String str7 = this.$currentPage;
        if (str7 != null) {
            singleTrack.putProperty("current_page", str7);
        }
        String str8 = this.$videoCount;
        if (str8 != null) {
            singleTrack.putProperty("video_cnt", str8);
        }
        String str9 = this.$imageCount;
        if (str9 != null) {
            singleTrack.putProperty("image_count", str9);
        }
        String str10 = this.$sendTo;
        if (str10 != null) {
            singleTrack.putProperty("send_to", str10);
        }
        Integer num = this.$operResult;
        if (num != null) {
            num.intValue();
            singleTrack.putProperty("oper_result", num.toString());
        }
        String str11 = this.$type;
        if (str11 != null) {
            singleTrack.putProperty("type", str11);
        }
        List<fue> list = this.$albumList;
        boolean z = true;
        if (!(list == null || list.isEmpty())) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (fue fue : this.$albumList) {
                MediaObject f = fue.f();
                Intrinsics.checkNotNull(f, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.set.MediaSet");
                wmc wmc = (wmc) f;
                String E = wmc.E();
                int q = wmc.q();
                if (wmc.g().equals(ssc.class.getName())) {
                    Intrinsics.checkNotNull(wmc, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.memories.set.MemoriesAlbum");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(E);
                    sb3.append(Soundex.SILENT_MARKER);
                    sb3.append(q);
                    sb3.append(Soundex.SILENT_MARKER);
                    ssc.a aVar = ((ssc) wmc).y;
                    if (aVar == null) {
                        i = 1;
                    } else {
                        i = aVar.c;
                    }
                    sb3.append(i);
                    sb2.append(sb3.toString());
                    sb2.append("||");
                } else {
                    sb.append(E + Soundex.SILENT_MARKER + q);
                    sb.append("||");
                }
            }
            if (-1 != sb.lastIndexOf("||")) {
                sb.delete(sb.length() - 2, sb.length());
            }
            if (-1 != sb2.lastIndexOf("||")) {
                sb2.delete(sb2.length() - 2, sb2.length());
            }
            if (sb.length() > 0) {
                singleTrack.putProperty("album_info", sb.toString());
            } else {
                if (sb2.length() <= 0) {
                    z = false;
                }
                if (z) {
                    singleTrack.putProperty("memory_info", sb2.toString());
                }
            }
        }
        singleTrack.save();
    }
}
