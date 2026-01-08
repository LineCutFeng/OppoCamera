package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionSwitchManager.kt */
/* loaded from: classes8.dex */
public final class fd8 {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, cea> f4086a = MapsKt.mutableMapOf(TuplesKt.to("AiIDPhoto", new ydd("AiIDPhotoSwitchOwner", "pref_aiidphoto_enable", "pref_drivelicense_enable", "pref_socialsecurecard_enable")), TuplesKt.to("VideoEditor", new ydd("VideoEditorSwitchOwner", "pref_jiangwen_filter_enable")), TuplesKt.to("AiFilter", new dsk("AiFilterSwitchOwner", "pref_ai_filter_enable")), TuplesKt.to("yuv_group_name_value", new dsk("preference_yuv_enable", "pref_yuv_enable")), TuplesKt.to("AiRepair", new dsk("AiRepairSwitchOwner", "pref_ai_repair_enable")), TuplesKt.to("media_sync", new dsk("MediaSyncSwitchOwner", "pref_new_date_taken_parse_enable")), TuplesKt.to("OCloudSync", new dsk("CloudSyncSwitchOwner", "pref_hlog_enable")));
    public static final Map<String, String> b = MapsKt.mutableMapOf(TuplesKt.to("pref_aiidphoto_enable", "AiIDPhoto"), TuplesKt.to("pref_drivelicense_enable", "AiIDPhoto"), TuplesKt.to("pref_socialsecurecard_enable", "AiIDPhoto"), TuplesKt.to("pref_ai_filter_enable", "AiFilter"), TuplesKt.to("pref_yuv_enable", "yuv_group_name_value"), TuplesKt.to("pref_ai_repair_enable", "AiRepair"), TuplesKt.to("pref_jiangwen_filter_enable", "VideoEditor"), TuplesKt.to("pref_new_date_taken_parse_enable", "media_sync"), TuplesKt.to("pref_hlog_enable", "OCloudSync"));

    public static cea a(String str) {
        boolean z;
        cea cea = f4086a.get(str);
        StringBuilder a2 = yxh.a("[getOwner]: groupName->", str, ",owner empty?-> ");
        if (cea == null) {
            z = true;
        } else {
            z = false;
        }
        k3c.a(a2, z, "FunctionSwitchManager", null);
        return cea;
    }

    public static boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "spKey");
        String str2 = b.get(str);
        if (str2 == null) {
            str2 = "";
        }
        kg8.e("FunctionSwitchManager", k03.b("[getGroupName]:spKey->", str, ",groupName->", str2), null);
        cea a2 = a(str2);
        if (a2 != null) {
            return a2.b(str);
        }
        return false;
    }

    public static void c(String str) {
        String str2;
        if (Intrinsics.areEqual("Null", str)) {
            ArrayList arrayList = hd8.f5027a;
            str2 = null;
        } else {
            str2 = str;
        }
        kg8.e("FunctionSwitchManager", "[requestSwitchStatus]:realGroupName->" + str2, null);
        cea a2 = a(str);
        if (a2 != null) {
            a2.a(str2, null, false);
        }
    }
}
