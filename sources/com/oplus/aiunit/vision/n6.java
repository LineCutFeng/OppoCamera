package com.oplus.aiunit.vision;

import com.baidu.mapapi.SDKInitializer;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeTrackHelper.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/track/AIBestTakeTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,373:1\n1855#2:374\n1747#2,3:375\n1856#2:378\n*S KotlinDebug\n*F\n+ 1 AIBestTakeTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/track/AIBestTakeTrackHelper\n*L\n241#1:374\n242#1:375,3\n241#1:378\n*E\n"})
/* loaded from: classes10.dex */
public final class n6 {

    /* renamed from: a  reason: collision with root package name */
    public static final m6 f7447a = new m6(0);
    public static final ArrayList b = new ArrayList();
    public static final ArrayList c = new ArrayList();

    /* compiled from: AIBestTakeTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(int i) {
            int i2;
            m6 m6Var = n6.f7447a;
            switch (i) {
                case -1:
                    i2 = -1;
                    break;
                case 0:
                    i2 = 0;
                    break;
                case 1:
                    i2 = 8;
                    break;
                case 2:
                    i2 = 9;
                    break;
                case 3:
                    i2 = 10;
                    break;
                case 4:
                    i2 = 11;
                    break;
                case 5:
                    i2 = 12;
                    break;
                case 6:
                    i2 = 13;
                    break;
                case 7:
                    i2 = 14;
                    break;
                case 8:
                    i2 = 15;
                    break;
                case 9:
                    i2 = 16;
                    break;
                case 10:
                    i2 = 17;
                    break;
                case 11:
                    i2 = 18;
                    break;
                case 12:
                    i2 = 19;
                    break;
                default:
                    switch (i) {
                        case 3000400:
                            i2 = 1;
                            break;
                        case 3000502:
                            i2 = 6;
                            break;
                        case 3000505:
                            i2 = 2;
                            break;
                        case 3000509:
                            i2 = 5;
                            break;
                        case 3000600:
                            i2 = 3;
                            break;
                        case 3000603:
                            i2 = 4;
                            break;
                        default:
                            i2 = 7;
                            break;
                    }
            }
            return String.valueOf(i2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: AIBestTakeTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $resultType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(1);
            this.$resultType = i;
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
            singleTrack.putProperty("result_type", Integer.valueOf(this.$resultType));
            m6 m6Var = n6.f7447a;
            singleTrack.putProperty("from_page", Integer.valueOf(m6Var.f7054a));
            singleTrack.putProperty(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, m6Var.b);
            singleTrack.putProperty("refer_from", Integer.valueOf(m6Var.c));
            singleTrack.putProperty("face_num", Integer.valueOf(m6Var.d));
            singleTrack.putProperty("focus_face_num", Integer.valueOf(m6Var.e));
            singleTrack.putProperty("repair_face_num", Integer.valueOf(m6Var.f));
            singleTrack.putProperty("best_type", Integer.valueOf(m6Var.g));
            singleTrack.putProperty("auto_process_time", Long.valueOf(m6Var.h));
            singleTrack.putProperty("manual_process_time", Long.valueOf(m6Var.i));
            singleTrack.putProperty("photo_type", Integer.valueOf(m6Var.j));
            singleTrack.putProperty("algo_filter_input_num", Integer.valueOf(m6Var.k));
            ln0.a(m6Var.l, singleTrack, "algo_filter_output_num");
            n6.b.clear();
            n6.c.clear();
            m6Var.f7054a = 0;
            m6Var.b = "";
            m6Var.c = 0;
            m6Var.d = 0;
            m6Var.e = 0;
            m6Var.f = 0;
            m6Var.g = 0;
            m6Var.h = 0;
            m6Var.i = 0;
        }
    }

    public static void a(List list) {
        Intrinsics.checkNotNullParameter(list, "errorCodeList");
        String str = CollectionsKt___CollectionsKt.joinToString$default(list, ",", null, null, 0, null, a.INSTANCE, 30, null);
        m6 m6Var = f7447a;
        m6Var.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        m6Var.b = str;
    }

    public static void b(int i) {
        ynm.c(kom.b, "2006025044", "2006025", null, false, new b(i), 12);
    }

    public static void c(int i, int i2, qlc qlc, String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        sh6.a(i, i2, str, R$id.strategy_ai_best_take, qlc);
    }
}
