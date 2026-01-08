package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.providers.downloads.Downloads;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.map.NodeType;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.internal.ViewUtils;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterRecommendHelper.kt */
@SourceDebugExtension({"SMAP\nFilterRecommendHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterRecommendHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/FilterRecommendHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n1855#2,2:509\n766#2:511\n857#2,2:512\n1194#2,2:514\n1222#2,4:516\n1855#2:520\n1856#2:522\n1549#2:523\n1620#2,3:524\n766#2:527\n857#2,2:528\n766#2:530\n857#2,2:531\n1#3:521\n*S KotlinDebug\n*F\n+ 1 FilterRecommendHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/FilterRecommendHelper\n*L\n353#1:509,2\n379#1:511\n379#1:512,2\n383#1:514,2\n383#1:516,4\n387#1:520\n387#1:522\n409#1:523\n409#1:524,3\n425#1:527\n425#1:528,2\n425#1:530\n425#1:531,2\n*E\n"})
/* loaded from: classes10.dex */
public final class zz7 {
    public static final List<Integer> b;
    public static final List<Integer> c;
    public static final List<Integer> d;
    public static final List<Integer> e;
    public static final List<Integer> f;
    public static final List<Integer> g;
    public static final List<Integer> h;
    public static final List<Integer> i;
    public static final List<Integer> j;
    public static final Map<String, Integer> k;
    public static final Map<String, Integer> l;
    public static final c m;
    public static final c n;
    public static final c o;
    public static final c p;
    public static final c r;
    public static final c s;
    public static final c t;
    public static final c u;
    public static final c v;

    /* renamed from: a  reason: collision with root package name */
    public static final zz7 f13195a = new zz7();
    public static final c q = new c(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new String[]{Const.KEY_CAMERA_FILTER_EMERALD, Const.KEY_CAMERA_FILTER_SERENITY, Const.KEY_CAMERA_FILTER_RADIANCE, Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Const.KEY_CAMERA_FILTER_NATURAL}));
    public static final c w = new c(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new String[]{"fuji_cc.bin", "fuji-eterna-v2.cube.rgb.bin", "meicam.child.bin", "Serenity.cube.rgb.bin", "natural.cube.rgb.bin"}));
    public static final LinkedHashMap x = new LinkedHashMap();
    public static final LinkedHashMap y = new LinkedHashMap();

    /* compiled from: FilterRecommendHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f13196a;
        public final int b;
        public final int c;

        public a(String str, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.f13196a = str;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13196a, aVar.f13196a) && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, this.f13196a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Filter(name=");
            sb.append(this.f13196a);
            sb.append(", masterType=");
            sb.append(this.b);
            sb.append(", iconId=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: FilterRecommendHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final a f13197a;
        public final AvEffect.n b;

        public b(a aVar, AvEffect.n nVar) {
            Intrinsics.checkNotNullParameter(aVar, "filter");
            Intrinsics.checkNotNullParameter(nVar, "argument");
            this.f13197a = aVar;
            this.b = nVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13197a, bVar.f13197a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f13197a.hashCode() * 31);
        }

        public final String toString() {
            return "filterName:" + this.f13197a.f13196a + "，extras:" + this.b.d;
        }
    }

    /* compiled from: FilterRecommendHelper.kt */
    @SourceDebugExtension({"SMAP\nFilterRecommendHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterRecommendHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/FilterRecommendHelper$FilterRecommend\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,508:1\n288#2,2:509\n*S KotlinDebug\n*F\n+ 1 FilterRecommendHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/FilterRecommendHelper$FilterRecommend\n*L\n188#1:509,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final List<Integer> f13198a;
        public final List<String> b;

        public c(List<Integer> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(list, "secondLabelIds");
            Intrinsics.checkNotNullParameter(list2, "filters");
            this.f13198a = list;
            this.b = list2;
        }

        public final boolean a(List<Integer> list) {
            Object obj;
            Intrinsics.checkNotNullParameter(list, "orgLabelIds");
            List<Integer> list2 = this.f13198a;
            if (list2.isEmpty() || this.b.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (list.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    break;
                }
            }
            if (obj != null) {
                return true;
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f13198a, cVar.f13198a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f13198a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FilterRecommend(secondLabelIds=");
            sb.append(this.f13198a);
            sb.append(", filters=");
            return irl.a(sb, this.b, ')');
        }
    }

    static {
        List<Integer> listOf = CollectionsKt.listOf((Object[]) new Integer[]{85, 86, 100, 101, 159, 168, 207, Integer.valueOf((int) EventType.SCENE_MODE_VPN), 226, 246, 254, 266, 284, 343, 347, 399, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.transform.Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID), Integer.valueOf((int) CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT), 468, Integer.valueOf((int) Downloads.Impl.STATUS_CANNOT_RESUME), 501, 511, 624, 633, 637, 653, 654, 671, 672, 682, 683, 689, 699, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INPUT_MAP_INDEX_NULL), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_INDEX), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_WIDTH), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_OUTPUT_MAP_INDEX), 727, 743, 745, Integer.valueOf((int) ViewUtils.EDGE_TO_EDGE_FLAGS), 799, 807, 826, 834, 861, 900, 925, 1045, 1402, 1423, 1431, 1435, 1443, 1448, 1462, 1463, 1473, 1476, 1486, Integer.valueOf((int) GalleryProvider.VERSION_1513), Integer.valueOf((int) GalleryProvider.VERSION_1517), Integer.valueOf((int) GalleryProvider.VERSION_1527), 1556, 1581, 1584});
        b = listOf;
        List<Integer> listOf2 = CollectionsKt.listOf((Object[]) new Integer[]{28, 29, 30, 31, 73, 74, 75, 76, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_DTS), 139, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP), 235, 242, 257, 259, 305, 362, 383, 386, 390, 394, 395, 396, 397, Integer.valueOf((int) TypedValues.CycleType.TYPE_WAVE_PHASE), 435, 437, 446, 451, 462, 463, 469, 472, 475, 479, Integer.valueOf((int) Downloads.Impl.STATUS_UNKNOWN_ERROR), 500, 504, 514, 519, 528, 530, 535, 547, 588, 604, 621, 626, 639, 662, 669, 686, 687, 698, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_COUNT), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_OUTPUT_MAP_HEIGHT), 725, 728, 730, 738, 755, 771, Integer.valueOf((int) ArcSpotlightOffscreen.ASVL_PAF_RGB32_R8G8B8A8), 775, 780, 782, 783, 789, 793, 794, 801, 805, 819, 820, 829, 833, 867, 888, 896, 912, 926, 942, 944, 958, 960, 962, 963, 973, 984, 991, Integer.valueOf((int) ErrorCode.DETAIL_HTTP_CODE_OTHER), 1016, 1018, 1019, Integer.valueOf((int) AnalyticsListener.EVENT_DRM_KEYS_LOADED), Integer.valueOf((int) AnalyticsListener.EVENT_DRM_KEYS_REMOVED), 1056, 1065, 1069, 1084, 1088, 1089, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.empty.Const.EMPTY_CODE_OUTPUT_MAP_INDEX_INVALID), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.empty.Const.EMPTY_CODE_OUTPUT_MAP_INVALID), 1108, 1115, 1116, 1124, 1125, 1135, 1137, 1143, 1145, 1147, 1151, 1153, 1172, 1173, 1180, 1183, 1185, 1198, 1233, Integer.valueOf((int) NodeType.E_STREET_POI), 1240, 1241, 1246, 1263, 1275, 1277, 1286, 1293, Integer.valueOf((int) GalleryProvider.VERSION_1323), Integer.valueOf((int) GalleryProvider.VERSION_1325), 1327, 1332, 1340, 1341, 1342, 1351, 1365, 1367, 1380, 1381, 1403, 1411, 1416, 1420, 1438, 1459, 1461, 1487, 1495, Integer.valueOf((int) GalleryProvider.VERSION_1506), Integer.valueOf((int) GalleryProvider.VERSION_1507), Integer.valueOf((int) GalleryProvider.VERSION_1512), Integer.valueOf((int) GalleryProvider.VERSION_1515), 1532, 1557, 1566, 1589, 1594, 1616});
        c = listOf2;
        List<Integer> listOf3 = CollectionsKt.listOf((Object[]) new Integer[]{32, 33, 105, 314, Integer.valueOf((int) Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID), 423, 509, 526, 536, 680, 692, 756, 758, 761, 785, 928, 1003, 1005, 1291, 1484});
        d = listOf3;
        List<Integer> listOf4 = CollectionsKt.listOf((Object[]) new Integer[]{12, 59, 60, 61, 62, 63, 142, 147, 160, 163, 200, Integer.valueOf((int) EventType.SCENE_MODE_MUSIC_PLAY), 244, 304, 317, Integer.valueOf((int) Constant.CODE_COMPLETE_RECOGNIZED_LAYER_NULL), Integer.valueOf((int) Constant.CODE_COMPLETE_PRE_COMPLETE_LAYER_NULL), 369, 443, 458, 476, 488, 726, 803, 858, 936, 939, 950, 983, 1006, 1017, Integer.valueOf((int) AnalyticsListener.EVENT_VIDEO_SIZE_CHANGED), Integer.valueOf((int) AnalyticsListener.EVENT_SURFACE_SIZE_CHANGED), 1044, 1066, 1098, 1129, 1138, 1197, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_ROAD_COUNT), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_MAP_PACKAGE), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_MAP), 1364, 1499, 1573});
        e = listOf4;
        List<Integer> listOf5 = CollectionsKt.listOf((Object[]) new Integer[]{703, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_PACKAGE), 1004, 1052, 1057, 1077, 1104, 1130, 1134, 1141, 1160, 1188, 1189, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_MAP_COUNT), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_OUTPUT_MAP_INDEX), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_OUTPUT_MAP_HEIGHT), 1225, 1227, 1228, 1230, 1250, 1257, 1269, 1272, Integer.valueOf((int) GalleryProvider.VERSION_1302), Integer.valueOf((int) GalleryProvider.VERSION_1305), Integer.valueOf((int) GalleryProvider.VERSION_1307), 1310, 1316, 1328, 1331, 1333, 1334, 1337, 1339, 1344, 1348, 1349, 1353, 1357, 1358, 1359, 1360, 1361, 1362, 1370, 1371, 1374, 1378});
        f = listOf5;
        List<Integer> listOf6 = CollectionsKt.listOf((Object[]) new Integer[]{58, 1470});
        g = listOf6;
        List<Integer> listOf7 = CollectionsKt.listOf((Object[]) new Integer[]{9, 10, 11, 54, 56, 57, 110, 111, 137, 146, 177, Integer.valueOf((int) Downloads.Impl.STATUS_WAITING_TO_RETRY), Integer.valueOf((int) Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR), 249, 281, 282, 285, 300, 330, 349, 391, 403, 416, 432, 459, 461, 486, Integer.valueOf((int) Downloads.Impl.STATUS_HTTP_DATA_ERROR), 510, 537, 545, 572, 587, 638, 656, 670, 677, 720, 724, 740, 746, 747, 796, 809, Integer.valueOf((int) UIUtil.LARGE_WIDTH_DP), 852, 873, 876, 881, 882, 887, 890, 904, 927, 930, 947, 972, 979, 992, 1043, 1090, 1102, 1103, 1111, 1126, 1142, 1170, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_MAP_INDEX), 1252, Integer.valueOf((int) GalleryProvider.VERSION_1300), Integer.valueOf((int) GalleryProvider.VERSION_1320), 1355, 1369, 1375, 1388, 1392, 1406, 1422, 1444, 1450, 1466, 1471, 1479, 1480, 1483, 1488, 1496, Integer.valueOf((int) GalleryProvider.VERSION_1516), Integer.valueOf((int) GalleryProvider.VERSION_1518), Integer.valueOf((int) ArcSpotlightOffscreen.ASVL_PAF_I420), 1560, 1569});
        h = listOf7;
        List<Integer> listOf8 = CollectionsKt.listOf((Object[]) new Integer[]{5, 6, 7, 8, 51, 52, 104, 149, 164, 224, 271, 336, Integer.valueOf((int) Constant.CODE_COMPLETE_COMPLETING_PROGRESS_INVALID), 388, 393, 412, 440, 448, 478, 505, 617, 645, 657, 660, 664, 751, 757, 786, 877, 880, 891, 895, 902, 906, 938, 964, 988, 989, 1002, 1011, 1014, 1024, 1054, 1067, 1068, 1074, 1082, 1083, 1117, 1149, 1167, 1169, 1204, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS), Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const.CODE_INVALID_OUTPUT_MAP), 1244, 1260, 1264, 1265, 1266, Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1280), 1326, 1346, 1356, 1379, Integer.valueOf((int) GalleryProvider.VERSION_1514), Integer.valueOf((int) GalleryProvider.VERSION_1523), 1533, 1592, 1607, 1610, 1622});
        i = listOf8;
        List<Integer> listOf9 = CollectionsKt.listOf((Object[]) new Integer[]{112, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_AC4), 178, Integer.valueOf((int) Downloads.Impl.STATUS_WAITING_FOR_NETWORK), Integer.valueOf((int) Downloads.Impl.STATUS_DEVICE_NOT_FOUND_ERROR), Integer.valueOf((int) EventType.SCENE_MODE_LEARNING), 230, 234, 238, 354, 450, Integer.valueOf((int) UIMsg.MsgDefine.MSG_MSG_CENTER), 531, 598, Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const.CODE_INVALID_INPUT_MAP_HEIGHT), 1047, 1184});
        j = listOf9;
        int i2 = R$drawable.picture3d_ai_composition_filter_blackandwhite;
        Pair pair = TuplesKt.to("blackandwhite.cube.rgb.bin", Integer.valueOf(i2));
        int i3 = R$drawable.picture3d_ai_composition_filter_cc;
        Pair pair2 = TuplesKt.to("fuji_cc.bin", Integer.valueOf(i3));
        int i4 = R$drawable.picture3d_ai_composition_filter_cool;
        Pair pair3 = TuplesKt.to("vivid-cool.cube.rgb.bin", Integer.valueOf(i4));
        int i5 = R$drawable.picture3d_ai_composition_filter_cyberpunk;
        Pair pair4 = TuplesKt.to("cyberpunk-kitsch-3.1.CUBE.rgb.bin", Integer.valueOf(i5));
        int i6 = R$drawable.picture3d_ai_composition_filter_gourmet;
        Pair pair5 = TuplesKt.to("gourmet.cube.rgb.bin", Integer.valueOf(i6));
        int i7 = R$drawable.picture3d_ai_composition_filter_kodak;
        Pair pair6 = TuplesKt.to("kodak.cube.rgb.bin", Integer.valueOf(i7));
        int i8 = R$drawable.picture3d_ai_composition_filter_meicam;
        Pair pair7 = TuplesKt.to("meicam.child.bin", Integer.valueOf(i8));
        int i9 = R$drawable.picture3d_ai_composition_filter_mono;
        Pair pair8 = TuplesKt.to("mono.cube.rgb.bin", Integer.valueOf(i9));
        int i10 = R$drawable.picture3d_ai_composition_filter_morandi;
        Pair pair9 = TuplesKt.to("morandi.cube.rgb.bin", Integer.valueOf(i10));
        int i11 = R$drawable.picture3d_ai_composition_filter_natural;
        Pair pair10 = TuplesKt.to("natural.cube.rgb.bin", Integer.valueOf(i11));
        int i12 = R$drawable.picture3d_ai_composition_filter_nc;
        Pair pair11 = TuplesKt.to("fuji-nc.bin", Integer.valueOf(i12));
        int i13 = R$drawable.picture3d_ai_composition_filter_nh;
        Pair pair12 = TuplesKt.to("fuji-proNegHi.bin", Integer.valueOf(i13));
        Pair pair13 = TuplesKt.to("Serenity.cube.rgb.bin", Integer.valueOf(R$drawable.picture3d_ai_composition_filter_serenity));
        int i14 = R$drawable.picture3d_ai_composition_filter_warm;
        Pair pair14 = TuplesKt.to("vivid-warm.cube.rgb.bin", Integer.valueOf(i14));
        int i15 = R$drawable.picture3d_ai_composition_filter_eterna;
        k = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, TuplesKt.to("fuji-eterna-v2.cube.rgb.bin", Integer.valueOf(i15)));
        l = MapsKt.mapOf(TuplesKt.to(Const.KEY_CAMERA_FILTER_BLACK_AND_WHITE, Integer.valueOf(i2)), TuplesKt.to(Const.KEY_FILTER_FRESH, Integer.valueOf(i3)), TuplesKt.to(Const.KEY_FILTER_COOL, Integer.valueOf(i4)), TuplesKt.to(Const.KEY_FILTER_CYBERPUNK, Integer.valueOf(i5)), TuplesKt.to(Const.KEY_FILTER_FOOD, Integer.valueOf(i6)), TuplesKt.to(Const.KEY_FILTER_FOREST, Integer.valueOf(i7)), TuplesKt.to(Const.KEY_CAMERA_FILTER_RADIANCE, Integer.valueOf(i8)), TuplesKt.to(Const.KEY_CAMERA_FILTER_MONO, Integer.valueOf(i9)), TuplesKt.to(Const.KEY_CAMERA_FILTER_MORANDI, Integer.valueOf(i10)), TuplesKt.to(Const.KEY_CAMERA_FILTER_NATURAL, Integer.valueOf(i11)), TuplesKt.to(Const.KEY_FILTER_VINTAGE, Integer.valueOf(i12)), TuplesKt.to(Const.KEY_FILTER_CLEAR, Integer.valueOf(i13)), TuplesKt.to(Const.KEY_CAMERA_FILTER_VIVID_WARM, Integer.valueOf(i14)), TuplesKt.to(Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Integer.valueOf(i15)));
        m = new c(listOf, CollectionsKt.listOf((Object[]) new String[]{Const.KEY_CAMERA_FILTER_EMERALD, Const.KEY_CAMERA_FILTER_SERENITY, Const.KEY_CAMERA_FILTER_RADIANCE, Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Const.KEY_FILTER_FILM}));
        List<Integer> list = listOf2;
        List<Integer> list2 = listOf3;
        n = new c(CollectionsKt.plus((Collection) list, (Iterable) list2), CollectionsKt.listOf((Object[]) new String[]{Const.KEY_FILTER_FOOD, Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Const.KEY_CAMERA_FILTER_RADIANCE, Const.KEY_CAMERA_FILTER_VIVID_WARM, Const.KEY_FILTER_FILM}));
        List<Integer> list3 = listOf4;
        List<Integer> list4 = listOf5;
        o = new c(CollectionsKt.plus((Collection) list3, (Iterable) list4), CollectionsKt.listOf((Object[]) new String[]{Const.KEY_CAMERA_FILTER_EMERALD, Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Const.KEY_FILTER_COOL, Const.KEY_CAMERA_FILTER_VIVID_WARM, Const.KEY_FILTER_FILM}));
        List<Integer> list5 = listOf8;
        List<Integer> list6 = listOf9;
        p = new c(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf6, (Iterable) listOf7), (Iterable) list5), (Iterable) list6), CollectionsKt.listOf((Object[]) new String[]{Const.KEY_CAMERA_FILTER_EMERALD, Const.KEY_CAMERA_FILTER_RADIANCE, Const.KEY_CAMERA_FILTER_FUJI_ETERNA, Const.KEY_CAMERA_FILTER_VIVID_WARM, Const.KEY_FILTER_FILM}));
        r = new c(listOf, CollectionsKt.listOf((Object[]) new String[]{"fuji_cc.bin", "fuji-nc.bin", "fuji-proNegHi.bin", "fuji-eterna-v2.cube.rgb.bin", "meicam.child.bin"}));
        s = new c(CollectionsKt.plus((Collection) list, (Iterable) list2), CollectionsKt.listOf((Object[]) new String[]{"gourmet.cube.rgb.bin", "fuji-eterna-v2.cube.rgb.bin", "meicam.child.bin", "fuji-proNegHi.bin", "vivid-warm.cube.rgb.bin"}));
        t = new c(CollectionsKt.plus((Collection) list3, (Iterable) list4), CollectionsKt.listOf((Object[]) new String[]{"fuji-nc.bin", "fuji-proNegHi.bin", "fuji-eterna-v2.cube.rgb.bin", "Serenity.cube.rgb.bin", "vivid-cool.cube.rgb.bin"}));
        u = new c(listOf6, CollectionsKt.listOf((Object[]) new String[]{"fuji-nc.bin", "fuji-proNegHi.bin", "fuji-eterna-v2.cube.rgb.bin", "meicam.child.bin", "vivid-warm.cube.rgb.bin"}));
        v = new c(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf7, (Iterable) list5), (Iterable) list6), CollectionsKt.listOf((Object[]) new String[]{"fuji_cc.bin", "fuji-nc.bin", "fuji-proNegHi.bin", "fuji-eterna-v2.cube.rgb.bin", "meicam.child.bin"}));
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v12, types: [T, java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0076, code lost:
        if (r9 != null) goto L_0x007a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x007c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0033 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList a(java.util.List r13, com.oplus.gallery.photoeditor.editingvvm.EditingVM r14) {
        /*
        // Method dump skipped, instructions count: 656
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zz7.a(java.util.List, com.oplus.gallery.photoeditor.editingvvm.EditingVM):java.util.ArrayList");
    }
}
