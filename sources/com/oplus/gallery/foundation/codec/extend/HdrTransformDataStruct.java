package com.oplus.gallery.foundation.codec.extend;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.baidu.platform.comapi.UIMsg;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.internal.ViewUtils;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.usercenter.accountsdk.helper.Constants;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pel;
import com.oplus.aiunit.vision.uu7;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.sharealbum.net.ConnectServerException;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrTransformDataStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/HdrTransformDataStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/gallery/foundation/codec/extend/HdrTransformData;", "", "byteArray", "<init>", "([B)V", "c", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHdrTransformDataStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformDataStruct.kt\ncom/oplus/gallery/foundation/codec/extend/HdrTransformDataStruct\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1#2:392\n*E\n"})
/* loaded from: classes9.dex */
public final class HdrTransformDataStruct extends ExtendStruct<HdrTransformData> {
    public static final Lazy<int[]> r = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<int[]> s = LazyKt.lazy(b.INSTANCE);
    public static final int[] t = {0, 92, 150, Downloads.Impl.STATUS_PENDING, 223, 252, 276, 297, 317, 336, 353, 370, 385, 400, Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID, CloudHttpStatusCode.HTTP_UNINIT_CLOUD, 441, 454, 466, 478, Downloads.Impl.STATUS_CANNOT_RESUME, 500, 511, 522, 532, 541, 550, 559, 567, 575, Constants.REQUEST_CODE_MODIFY_ACCOUNTNAME, 589, 596, 603, 610, 616, 622, 628, 633, 639, 644, 649, 654, 659, 664, 668, 673, 677, 682, 686, 690, 694, 698, 702, 706, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_FORMAT, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_INDEX, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_HEIGHT, 720, 724, 727, 731, 734, 737, 740, 743, 746, 749, 752, 755, 758, 761, 764, 767, ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, 772, 775, 777, 780, 782, 785, 787, 790, 792, 795, 797, 800, 802, 804, 806, 809, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_FACE_DETECT_ERROR, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_ADD_EFFECT_ERROR, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_PROCESS_IMAGE_ERROR, 817, 819, 822, 824, 826, 828, 830, 832, 834, 836, 838, UIUtil.LARGE_WIDTH_DP, GalleryProvider.VERSION_841, 843, 845, 847, 849, 851, 853, 854, 856, 858, 860, 862, 863, 865, 867, 868, 870, 872, 873, 875, 876, 878, 879, 881, 883, 884, 886, 887, 889, 890, 892, 894, 895, 897, 898, ConnectServerException.REQUEST_DNS_FROM_SERVER_FAIL, 901, 902, 903, 905, 906, Constant.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME, Constant.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, 910, 912, Constant.CODE_INVALID_INPUT_MAP_PACKAGE, Constant.CODE_INVALID_INPUT_MAP, Constant.CODE_INVALID_INPUT_MAP_HEIGHT, Constant.CODE_INVALID_OUTPUT_MAP_INDEX, Constant.CODE_INVALID_OUTPUT_MAP, Constant.CODE_INVALID_OUTPUT_MAP_HEIGHT, 921, 922, 924, 925, 926, 927, 929, 930, 931, 933, 934, 935, 936, 937, 939, 940, 941, 942, 944, 945, 946, 947, 948, 949, 951, 952, 953, 954, 955, 956, 957, 958, 959, 961, 962, 963, 964, 965, 966, 967, 968, 969, 970, 971, 972, 973, 974, 976, 977, 978, 979, 980, 981, 982, 983, 984, 985, 986, 987, 988, 989, 990, 991, 992, 993, 994, 995, ErrorCode.DETAIL_HTTP_CODE_OTHER, ErrorCode.REASON_DS_HTTP_INVALID_CONTENT, 998, 999, 1000, 1001, 1002, 1003, 1004, 1005, 1006, 1007, 1007, 1008, 1009, 1010, 1011, 1012, 1013, 1014, 1014, 1015, 1016, 1017, 1018, 1019, 1019, 1020, 1021, AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES};
    public static final int[] u = {0, 51, 87, 113, TsExtractor.TS_STREAM_TYPE_E_AC3, 153, 170, 185, Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR, EventType.SCENE_MODE_GAME, 223, 235, 245, 256, 265, 275, 284, 292, 301, 309, 317, com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant.CODE_SERVICE_BUSY, com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant.CODE_CONTENT_NOT_SUPPORT, com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant.CODE_COMPLETE_COMPLETING_PROGRESS_INVALID, 346, 353, 360, 366, 373, 379, 385, 392, 398, 403, Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID, Const.TRANSFORM_CODE_OUTPUT_MAP_INDEX_INVALID, 420, 426, 431, 436, 442, 447, 452, 457, 462, 467, 472, 476, com.oplus.tblplayer.Constants.VIDEO_WARNING_FPS_MAX, 486, Downloads.Impl.STATUS_CANCELED, Downloads.Impl.STATUS_HTTP_DATA_ERROR, ConnectServerException.NO_CHECK_LICENSE, 504, 508, 512, 517, 521, UIMsg.MsgDefine.MSG_MSG_CENTER, 529, 533, 537, 541, 545, 549, 553, 557, 561, 565, 569, 572, 576, 580, 584, 587, 591, 594, 598, 601, 605, 608, 612, 615, 619, 622, 625, 629, 632, 635, 639, 642, 645, 648, 652, 655, 658, 661, 664, 667, 670, 673, 676, 679, 682, 685, 688, 691, 694, 697, 700, 703, 706, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_COUNT, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_PACKAGE, com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_HEIGHT, 720, 723, 725, 728, 731, 734, 736, 739, 742, 744, 747, 750, 752, 755, 758, 760, 763, 765, ViewUtils.EDGE_TO_EDGE_FLAGS, ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, ArcSpotlightOffscreen.ASVL_PAF_RGB32_R8G8B8A8, 775, 778, 781, 783, 786, 788, 790, 793, 795, 798, 800, 803, 805, 808, 810, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_PREPROCESS_ERROR, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_PROCESS_IMAGE_ERROR, 817, 819, 822, 824, 826, 829, 831, 833, 836, 838, UIUtil.LARGE_WIDTH_DP, 843, 845, 847, 849, 852, 854, 856, 858, 860, 863, 865, 867, 869, 871, 874, 876, 878, 880, 882, 884, 886, 889, 891, 893, 895, 897, ConnectServerException.REQUEST_DNS_FROM_SERVER_FAIL, 901, 903, 905, 907, Constant.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, 911, Constant.CODE_INVALID_INPUT_MAP_PACKAGE, Constant.CODE_INVALID_INPUT_MAP_WIDTH, Constant.CODE_INVALID_OUTPUT_MAP, Constant.CODE_INVALID_OUTPUT_MAP_HEIGHT, 922, 924, 926, 928, 930, 932, 934, 936, 938, 939, 941, 943, 945, 947, 949, 951, 953, 955, 957, 959, 961, 963, 965, 966, 968, 970, 972, 974, 976, 978, 980, 981, 983, 985, 987, 989, 991, 993, 994, ErrorCode.DETAIL_HTTP_CODE_OTHER, 998, 1000, 1002, 1003, 1005, 1007, 1009, 1011, 1012, 1014, 1016, 1018, 1019, 1021, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES};

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13961a;
    public final pel.g[] i;
    public final pel.g[] j;
    public final pel.c[] o;
    public final pel.g p;
    public final pel.c[] q;
    public final pel.g b = new pel.g();
    public final pel.g c = new pel.g();
    public final pel.g d = new pel.g();
    public final pel.c e = new pel.c();
    public final pel.g f = new pel.g();
    public final pel.c g = new pel.c();
    public final pel.g h = new pel.g();
    public final pel.g k = new pel.g();
    public final pel.g l = new pel.g();
    public final pel.c m = new pel.c();
    public final pel.g n = new pel.g();

    /* compiled from: HdrTransformDataStruct.kt */
    @SourceDebugExtension({"SMAP\nHdrTransformDataStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformDataStruct.kt\ncom/oplus/gallery/foundation/codec/extend/HdrTransformDataStruct$Companion$defaultHlgGamma$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1#2:392\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<int[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            InputStream open = context.getAssets().open("hdrtransform/hlg.gamma");
            try {
                Intrinsics.checkNotNull(open);
                return uu7.b(open);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: HdrTransformDataStruct.kt */
    @SourceDebugExtension({"SMAP\nHdrTransformDataStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformDataStruct.kt\ncom/oplus/gallery/foundation/codec/extend/HdrTransformDataStruct$Companion$defaultSrgbGamma$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1#2:392\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<int[]> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            InputStream open = context.getAssets().open("hdrtransform/srgb.gamma");
            try {
                Intrinsics.checkNotNull(open);
                return uu7.b(open);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: HdrTransformDataStruct.kt */
    /* loaded from: classes9.dex */
    public static final class c {
        public static HdrTransformData a() {
            return new HdrTransformData(1.0f, 0, 1, 0, 0.0f, 0, 0.0f, false, null, null, false, 0, 0.0f, true, null, false, null);
        }

        public static HdrTransformData b() {
            return new HdrTransformData(1.0f, 0, 1, 0, 0.0f, 0, 0.0f, true, HdrTransformDataStruct.t, HdrTransformDataStruct.u, false, 0, 0.0f, false, null, false, null);
        }
    }

    /* compiled from: HdrTransformDataStruct.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toData: is error.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HdrTransformDataStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        pel.c cVar = new pel.c();
        this.f13961a = cVar;
        pel.e[] array = array(new pel.g[257]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.i = (pel.g[]) array;
        pel.e[] array2 = array(new pel.g[257]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.j = (pel.g[]) array2;
        if (cVar.c() >= 1.1f) {
            this.o = (pel.c[]) array(new pel.c[9]);
        }
        if (cVar.c() >= 1.2f) {
            this.p = new pel.g();
            this.q = (pel.c[]) array(new pel.c[5]);
        }
    }

    /* renamed from: e */
    public final HdrTransformData a() {
        HdrTransformData hdrTransformData;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        float[] fArr;
        boolean z6;
        float[] fArr2;
        try {
            Result.Companion companion = Result.Companion;
            float c2 = this.f13961a.c();
            int c3 = this.b.c();
            int c4 = this.c.c();
            int c5 = this.d.c();
            float c6 = this.e.c();
            int c7 = this.f.c();
            float c8 = this.g.c();
            if (this.h.c() != 0) {
                z = true;
            } else {
                z = false;
            }
            int[] c9 = ExtendStruct.c(this.i);
            HdrTransformData.Companion.getClass();
            Intrinsics.checkNotNullParameter(c9, "<this>");
            if (c9[c9.length - 1] > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                c9 = null;
            }
            if (c9 == null) {
                c9 = r.getValue();
            }
            int[] c10 = ExtendStruct.c(this.j);
            Intrinsics.checkNotNullParameter(c10, "<this>");
            if (c10[c10.length - 1] > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                c10 = null;
            }
            if (c10 == null) {
                c10 = s.getValue();
            }
            if (this.k.c() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int c11 = this.l.c();
            float c12 = this.m.c();
            if (this.n.c() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            pel.c[] cVarArr = this.o;
            if (cVarArr != null) {
                fArr = b(cVarArr);
            } else {
                fArr = null;
            }
            pel.g gVar = this.p;
            if (gVar == null || gVar.c() != 1) {
                z6 = false;
            } else {
                z6 = true;
            }
            pel.c[] cVarArr2 = this.q;
            if (cVarArr2 != null) {
                fArr2 = b(cVarArr2);
            } else {
                fArr2 = null;
            }
            hdrTransformData = Result.m99constructorimpl(new HdrTransformData(c2, c3, c4, c5, c6, c7, c8, z, c9, c10, z4, c11, c12, z5, fArr, z6, fArr2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            hdrTransformData = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(hdrTransformData);
        if (r1 != null) {
            kg8.m("HdrTransformDataStruct", 3, r1, d.INSTANCE);
        }
        HdrTransformData a2 = c.a();
        if (Result.m105isFailureimpl(hdrTransformData)) {
            hdrTransformData = a2;
        }
        return (HdrTransformData) hdrTransformData;
    }
}
