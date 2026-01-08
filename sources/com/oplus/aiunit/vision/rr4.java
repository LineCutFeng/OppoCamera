package com.oplus.aiunit.vision;

import android.support.v4.media.session.PlaybackStateCompat;
import com.meicam.sdk.NvsARFaceContext;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Constants.kt */
@SourceDebugExtension({"SMAP\nConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constants.kt\ncom/oplus/gallery/business_lib/model/data/base/utils/Constants$CameraMode\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,652:1\n215#2,2:653\n*S KotlinDebug\n*F\n+ 1 Constants.kt\ncom/oplus/gallery/business_lib/model/data/base/utils/Constants$CameraMode\n*L\n110#1:653,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rr4 {
    @JvmStatic
    public static final String a(Long l) {
        boolean z;
        if (l == null) {
            return null;
        }
        l.longValue();
        Map mapOf = MapsKt.mapOf(TuplesKt.to(1L, "前置"), TuplesKt.to(2L, "美颜"), TuplesKt.to(4L, "全景"), TuplesKt.to(8L, "延时摄影"), TuplesKt.to(16L, "BOK"), TuplesKt.to(32L, "旋转"), TuplesKt.to(4096L, "超级文本"), TuplesKt.to(8192L, "超清"), TuplesKt.to(16384L, "证件照"), TuplesKt.to(262144L, "LOCAL_HDR"), TuplesKt.to(Long.valueOf((long) PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED), "杜比"), TuplesKt.to(Long.valueOf((long) PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH), "人像景深"), TuplesKt.to(131072L, "水印"), TuplesKt.to(1048576L, "哈苏水印"), TuplesKt.to(4194304L, "合影"), TuplesKt.to(Long.valueOf((long) NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS), "olive"), TuplesKt.to(2097152L, "ULTRA_HDR"), TuplesKt.to(536870912L, "OPLUS_ULTRA_HDR"), TuplesKt.to(16777216L, "项目化"), TuplesKt.to(33554432L, "相册生成的quick图"), TuplesKt.to(67108864L, "相机生成的无影连拍图"), TuplesKt.to(268435456L, "相机错峰生成的quick图"));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : mapOf.entrySet()) {
            long longValue = ((Number) entry.getKey()).longValue();
            String str = (String) entry.getValue();
            if ((l.longValue() & longValue) == longValue) {
                sb.append(str);
                sb.append(",");
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        if (sb2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb2 = sb2.substring(0, sb2.length() - 1);
            Intrinsics.checkNotNullExpressionValue(sb2, "substring(...)");
        }
        return gc7.a("[", sb2, ']');
    }
}
