package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterSwitchHelper.kt */
@SourceDebugExtension({"SMAP\nFilterSwitchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterSwitchHelper.kt\ncom/oplus/gallery/basebiz/helper/FilterSwitchHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n223#2,2:128\n*S KotlinDebug\n*F\n+ 1 FilterSwitchHelper.kt\ncom/oplus/gallery/basebiz/helper/FilterSwitchHelperKt\n*L\n92#1:128,2\n*E\n"})
/* loaded from: classes8.dex */
public final class v08 {
    public static final boolean a(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "handle");
        if (bi8.f2380a) {
            z = ((Boolean) ci8.j3.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (z || !xy7.g.contains(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b(java.lang.String r3) {
        /*
            java.lang.String r0 = "filter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.ArrayList<java.lang.String> r0 = com.oplus.aiunit.vision.xy7.e
            boolean r0 = r0.contains(r3)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001d
            java.util.Map<java.lang.String, com.oplus.aiunit.vision.cea> r0 = com.oplus.aiunit.vision.fd8.f4086a
            java.lang.String r0 = "pref_jiangwen_filter_enable"
            boolean r0 = com.oplus.aiunit.vision.fd8.b(r0)
            if (r0 == 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r0 = r1
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            if (r0 == 0) goto L_0x0038
            java.util.ArrayList<java.lang.String> r0 = com.oplus.aiunit.vision.xy7.f
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x0034
            java.lang.String r3 = "feature_is_support_hassel_watermark"
            r0 = 6
            boolean r3 = com.oplus.aiunit.vision.bq4.e(r3, r1, r0)
            if (r3 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r3 = r1
            goto L_0x0035
        L_0x0034:
            r3 = r2
        L_0x0035:
            if (r3 == 0) goto L_0x0038
            r1 = r2
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v08.b(java.lang.String):boolean");
    }

    public static final Map<String, Object> c(List<Pair<Integer, Integer>> list) {
        return MapsKt.mapOf(TuplesKt.to(Const.KEY_FILTER_FRESH, d(R$string.picture3d_new_editor_text_filter_common_1, list)), TuplesKt.to(Const.KEY_FILTER_CLEAR, d(R$string.picture3d_new_editor_text_filter_common_3, list)), TuplesKt.to(Const.KEY_FILTER_WARM, d(R$string.picture3d_new_editor_text_filter_g_gr3slide_2020, list)), TuplesKt.to(Const.KEY_FILTER_FILM, d(R$string.picture3d_new_editor_text_filter_c_g_ssx04_2020, list)), TuplesKt.to(Const.KEY_FILTER_MODERN, d(R$string.picture3d_new_editor_text_filter_oplus_black_gold_2020, list)), TuplesKt.to(Const.KEY_FILTER_JIANG_WEN_ONE, d(R$string.picture3d_new_editor_text_filter_jiangwen_1, list)), TuplesKt.to(Const.KEY_FILTER_JIANG_WEN_TWO, d(R$string.picture3d_new_editor_text_filter_jiangwen_2, list)), TuplesKt.to(Const.KEY_FILTER_BKANDWH, d(R$string.picture3d_new_editor_text_filter_common_5, list)), TuplesKt.to(Const.KEY_FILTER_CONTRAST, d(R$string.picture3d_new_editor_text_filter_g_gr3hc_2020, list)), TuplesKt.to(Const.KEY_FILTER_GRAY, d(R$string.picture3d_new_editor_text_filter_common_6, list)), TuplesKt.to(Const.KEY_FILTER_COOL, d(R$string.picture3d_new_editor_text_filter_back_4, list)), TuplesKt.to(Const.KEY_FILTER_VINTAGE, d(R$string.picture3d_new_editor_text_filter_common_4, list)), TuplesKt.to(Const.KEY_FILTER_FADE, d(R$string.picture3d_new_editor_text_filter_back_2, list)), TuplesKt.to(Const.KEY_FILTER_MIST, d(R$string.picture3d_new_editor_text_filter_baowu_2020, list)), TuplesKt.to(Const.KEY_FILTER_FOOD, d(R$string.picture3d_new_editor_text_filter_meiwei_2020, list)), TuplesKt.to(Const.KEY_FILTER_AUTUMN, d(R$string.picture3d_new_editor_text_filter_qiuri_2020, list)), TuplesKt.to(Const.KEY_FILTER_CITY, d(R$string.picture3d_new_editor_text_filter_back_3, list)), TuplesKt.to(Const.KEY_FILTER_COUNTRY, d(R$string.picture3d_new_editor_text_filter_front_5, list)), TuplesKt.to(Const.KEY_FILTER_SUNSET, d(R$string.picture3d_new_editor_text_filter_front_3, list)), TuplesKt.to(Const.KEY_FILTER_VOYAGE, d(R$string.picture3d_new_editor_text_filter_front_1, list)), TuplesKt.to(Const.KEY_FILTER_FOREST, d(R$string.picture3d_new_editor_text_filter_back_5, list)), TuplesKt.to(Const.KEY_FILTER_FLAMINGO, d(R$string.picture3d_new_editor_text_filter_oplus_infra_2020, list)), TuplesKt.to(Const.KEY_FILTER_CYBERPUNK, d(R$string.picture3d_new_editor_text_filter_oplus_cyberpunk_2020, list)), TuplesKt.to(Const.KEY_CAMERA_FILTER_RADIANCE, d(R$string.picture3d_new_editor_text_filter_master_fairy_tale, list)), TuplesKt.to(Const.KEY_CAMERA_FILTER_SERENITY, d(R$string.picture3d_new_editor_text_filter_master_portrait, list)), TuplesKt.to(Const.KEY_CAMERA_FILTER_EMERALD, d(R$string.picture3d_new_editor_text_filter_master_scenery, list)));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0032 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.Pair] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable d(int r2, java.util.List r3) {
        /*
            if (r3 == 0) goto L_0x002e
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0008:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x0026
            java.lang.Object r0 = r3.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != r2) goto L_0x0022
            r1 = 1
            goto L_0x0023
        L_0x0022:
            r1 = 0
        L_0x0023:
            if (r1 == 0) goto L_0x0008
            goto L_0x0032
        L_0x0026:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r3 = "Collection contains no element matching the predicate."
            r2.<init>(r3)
            throw r2
        L_0x002e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L_0x0032:
            java.io.Serializable r0 = (java.io.Serializable) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v08.d(int, java.util.List):java.io.Serializable");
    }
}
