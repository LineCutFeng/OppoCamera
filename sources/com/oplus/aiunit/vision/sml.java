package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackDebugger.kt */
/* loaded from: classes9.dex */
public final class sml {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f9996a = LazyKt.lazy(a.INSTANCE);
    public static final Map<String, String> b = MapsKt.mapOf(TuplesKt.to("soi", "ssoid"), TuplesKt.to("ckv", "cloudkit版本号"), TuplesKt.to("swb", "是否允许上传500MB文件"), TuplesKt.to("swg", "是否允许在移动网络下进行同步"), TuplesKt.to("swo", "是否优化存储空间"), TuplesKt.to("tems", "开始时手机温度"), TuplesKt.to("teme", "结束时手机温度"), TuplesKt.to("bats", "开始时电池电量"), TuplesKt.to("bate", "结束时电池电量"), TuplesKt.to("tid", "任务id"), TuplesKt.to("at", "同步总耗时"), TuplesKt.to("ildt", "是否超长任务"), TuplesKt.to("isd", "是否同步完成"), TuplesKt.to("rc", "本次同步结果码"), TuplesKt.to("st", "触发阶段结果"), TuplesKt.to("smfr", "媒体文件元数据-恢复阶段结果"), TuplesKt.to("smfb", "媒体文件元数据-备份阶段结果"), TuplesKt.to("smar", "图集元数据-恢复阶段结果"), TuplesKt.to("smab", "图集元数据-备份阶段结果"), TuplesKt.to("sfdt", "文件-小缩图下载阶段结果"), TuplesKt.to("sfu", "文件-上传阶段结果"), TuplesKt.to("sfdc", "文件-大缩图下载阶段结果"), TuplesKt.to("sfdo", "文件-原图下载阶段结果"), TuplesKt.to("tic", "图片总数"), TuplesKt.to("tis", "图片大小"), TuplesKt.to("tvc", "视频总数"), TuplesKt.to("tvs", "视频大小"), TuplesKt.to("aic", "图集开关为开的图片数"), TuplesKt.to("ais", "图集开关为开的图片大小"), TuplesKt.to("avc", "图集开关为开的视频数"), TuplesKt.to("avs", "图集开关为开的视频大小"), TuplesKt.to("acic", "图集开关为关的图片数"), TuplesKt.to("acis", "图集开关为关的图片大小"), TuplesKt.to("acvc", "图集开关为关的视频数"), TuplesKt.to("acvs", "图集开关为关的视频大小"), TuplesKt.to("ric", "回收站内图片数"), TuplesKt.to("rvc", "回收站内视频数"), TuplesKt.to("nric", "回收站外图片数"), TuplesKt.to("nrvc", "回收站外视频数"), TuplesKt.to("arc", "元数据-图集-已恢复数量"), TuplesKt.to("abc", "元数据-图集-待备份数量"), TuplesKt.to("mdric", "元数据-媒体文件-已恢复图片数"), TuplesKt.to("mdrvc", "元数据-媒体文件-已恢复视频数"), TuplesKt.to("mdbic", "元数据-媒体文件-待上传图片数"), TuplesKt.to("mdbvc", "元数据-媒体文件-待上传视频数"), TuplesKt.to("uwic", "文件-待上传图片数"), TuplesKt.to("uwvc", "文件-待上传视频数"), TuplesKt.to("uwis", "文件-待上传图片大小"), TuplesKt.to("uwvs", "文件-待上传视频大小"), TuplesKt.to("dtic", "文件-已下载图片小缩图数"), TuplesKt.to("dcic", "文件-已下载图片大缩图数"), TuplesKt.to("doic", "文件-已下载图片原图数"), TuplesKt.to("dtvc", "文件-已下载视频小缩图数"), TuplesKt.to("dovc", "文件-已下载原始视频数"), TuplesKt.to(MapBundleKey.MapObjKey.OBJ_DIS, "文件-已下载图片大小"), TuplesKt.to("dvs", "文件-已下载视频大小"), TuplesKt.to("cmdrc", "元数据-媒体文件-本次恢复数"), TuplesKt.to("cmdbc", "元数据-媒体文件-本次备份数"), TuplesKt.to("carc", "元数据-图集-本次恢复数"), TuplesKt.to("cabc", "元数据-图集-本次备份数"), TuplesKt.to("cuic", "文件-本次上传图片数"), TuplesKt.to("cuvc", "文件-本次上传视频数"), TuplesKt.to("cdtc", "文件-本次下载小缩图数"), TuplesKt.to("cdcc", "文件-本次下载大缩图数"), TuplesKt.to("cdioc", "文件-本次下载图片原文件数"), TuplesKt.to("cdvoc", "文件-本次下载视频原文件数"), TuplesKt.to("cuis", "文件-本次上传图片文件大小"), TuplesKt.to("cuvs", "文件-本次上传视频文件大小"), TuplesKt.to("cdts", "文件-本次下载小缩图文件大小"), TuplesKt.to("cdcs", "文件-本次下载大缩图文件大小"), TuplesKt.to("cdios", "文件-本次下载图片原文件的文件大小"), TuplesKt.to("cdvos", "文件-本次下载视频原文件的文件大小"), TuplesKt.to("catc", "本次同步过程舍弃的缩略图数量"), TuplesKt.to("mfmrcst", "耗时-媒体文件元数据恢复"), TuplesKt.to("mfmbcst", "耗时-媒体文件元数据备份"), TuplesKt.to("arcst", "耗时-图集元数据恢复"), TuplesKt.to("abcst", "耗时-图集元数据备份"), TuplesKt.to("mfucst", "耗时-文件上传"), TuplesKt.to("tdcst", "耗时-小缩图下载"), TuplesKt.to("cdcst", "耗时-大缩图下载"), TuplesKt.to("odcst", "耗时-原文件下载"), TuplesKt.to("ci", "文件冲突"));

    /* compiled from: SyncLinkTrackDebugger.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.f2380a ? ((Boolean) ci8.M.getValue()).booleanValue() : false);
        }
    }

    public static String a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        String str2 = b.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static String b(String str, Map map) {
        String str2;
        if (map == null || (str2 = (String) map.get(str)) == null) {
            return "";
        }
        return "[" + b.get(str) + '=' + str2 + "]，";
    }

    public static boolean c() {
        return ((Boolean) f9996a.getValue()).booleanValue();
    }
}
