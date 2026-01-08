package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumsActionTrackHelper.kt */
@SourceDebugExtension({"SMAP\nAlbumsActionTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,500:1\n1855#2,2:501\n1855#2,2:503\n*S KotlinDebug\n*F\n+ 1 AlbumsActionTrackHelper.kt\ncom/oplus/gallery/basebiz/track/AlbumsActionTrackHelper\n*L\n421#1:501,2\n463#1:503,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fn0 {

    /* compiled from: AlbumsActionTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $addType;
        final /* synthetic */ String $resCnt;
        final /* synthetic */ String $selfName;
        final /* synthetic */ String $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, String str4) {
            super(1);
            this.$resCnt = str;
            this.$addType = str2;
            this.$selfName = str3;
            this.$type = str4;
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
            singleTrack.putProperty("res_cnt", this.$resCnt);
            singleTrack.putProperty("add_type", this.$addType);
            singleTrack.putProperty("self_name", this.$selfName);
            singleTrack.putProperty("type", this.$type);
            singleTrack.save();
        }
    }

    /* compiled from: AlbumsActionTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(1);
            this.$from = i;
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
            ln0.a(this.$from, singleTrack, "entrance_type");
        }
    }

    /* compiled from: AlbumsActionTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $albumCount;
        final /* synthetic */ String $albumName;
        final /* synthetic */ Long $createCostTime;
        final /* synthetic */ String $createSuccess;
        final /* synthetic */ String $memoriesTotalCount;
        final /* synthetic */ String $memoryType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, String str3, String str4, String str5, Long l) {
            super(1);
            this.$memoryType = str;
            this.$albumName = str2;
            this.$albumCount = str3;
            this.$memoriesTotalCount = str4;
            this.$createSuccess = str5;
            this.$createCostTime = l;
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
            singleTrack.putProperty("type", this.$memoryType);
            singleTrack.putProperty("album_name", this.$albumName);
            singleTrack.putProperty("album_count", this.$albumCount);
            singleTrack.putProperty("memories_total_count", this.$memoriesTotalCount);
            singleTrack.putProperty("memories_create_success", this.$createSuccess);
            singleTrack.putProperty("memories_create_cost_time", this.$createCostTime);
            singleTrack.save();
        }
    }

    /* compiled from: AlbumsActionTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ String $dropType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.$dropType = str;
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
            singleTrack.putProperty("drop_type", this.$dropType);
            singleTrack.save();
        }
    }

    public static void a(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006002", null, false, function1, 12);
    }

    @JvmStatic
    public static final void b(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "resCnt");
        Intrinsics.checkNotNullParameter(str2, "addType");
        Intrinsics.checkNotNullParameter(str3, "selfName");
        Intrinsics.checkNotNullParameter(str4, "type");
        a("2006002031", new a(str, str2, str3, str4));
    }

    public static void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        if ((i & 1) != 0) {
            str10 = null;
        } else {
            str10 = str;
        }
        if ((i & 2) != 0) {
            str11 = null;
        } else {
            str11 = str2;
        }
        if ((i & 4) != 0) {
            str12 = null;
        } else {
            str12 = str3;
        }
        if ((i & 8) != 0) {
            str13 = null;
        } else {
            str13 = str4;
        }
        if ((i & 16) != 0) {
            str14 = null;
        } else {
            str14 = str5;
        }
        if ((i & 32) != 0) {
            str15 = null;
        } else {
            str15 = str6;
        }
        if ((i & 64) != 0) {
            str16 = null;
        } else {
            str16 = str7;
        }
        if ((i & 128) != 0) {
            str17 = null;
        } else {
            str17 = str8;
        }
        if ((i & 256) != 0) {
            str18 = null;
        } else {
            str18 = str9;
        }
        a("2006002001", new jn0(str10, str11, str12, str13, str14, str15, str16, str17, str18, null));
    }

    @JvmStatic
    public static final void d(String str, String str2, String str3, String str4) {
        a("2006002005", new kn0(str, str2, str3, str4));
    }

    @JvmStatic
    public static final void e(int i) {
        a("2006002027", new b(i));
    }

    @JvmStatic
    public static final void f(String str, String str2, String str3, String str4, String str5, Long l) {
        a("2006002011", new c(str, str2, str3, str4, str5, l));
    }

    public static void g(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, List list, int i) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        Integer num2;
        List list2;
        if ((i & 1) != 0) {
            str10 = null;
        } else {
            str10 = str;
        }
        if ((i & 4) != 0) {
            str11 = null;
        } else {
            str11 = str2;
        }
        if ((i & 8) != 0) {
            str12 = null;
        } else {
            str12 = str3;
        }
        if ((i & 16) != 0) {
            str13 = null;
        } else {
            str13 = str4;
        }
        if ((i & 32) != 0) {
            str14 = null;
        } else {
            str14 = str5;
        }
        if ((i & 64) != 0) {
            str15 = null;
        } else {
            str15 = str6;
        }
        if ((i & 128) != 0) {
            str16 = null;
        } else {
            str16 = str7;
        }
        if ((i & 256) != 0) {
            str17 = null;
        } else {
            str17 = str8;
        }
        if ((i & 512) != 0) {
            str18 = null;
        } else {
            str18 = str9;
        }
        if ((i & 1024) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 4096) != 0) {
            list2 = null;
        } else {
            list2 = list;
        }
        a("2006002002", new on0(str10, null, str11, str12, str13, str14, str15, str16, str17, str18, num2, null, list2));
    }

    public static void h(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i & 1) != 0) {
            str7 = null;
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            str8 = null;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            str10 = null;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            str11 = null;
        } else {
            str11 = str5;
        }
        if ((i & 32) != 0) {
            str12 = null;
        } else {
            str12 = str6;
        }
        a("2006002032", new pn0(str7, str8, str9, str10, str11, str12));
    }

    @JvmStatic
    public static final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "dropType");
        a("2006002023", new d(str));
    }
}
