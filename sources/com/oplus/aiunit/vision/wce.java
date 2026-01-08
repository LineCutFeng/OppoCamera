package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.oplus.channel.client.utils.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OpenAbilityTrackHelper.kt */
/* loaded from: classes8.dex */
public final class wce {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f11650a = {"MemTotal:", "MemFree:", "Buffers:", "Cached:", "Active:", "Inactive:", "Dirty:"};

    public static LinkedHashMap a(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "featureName");
        Intrinsics.checkNotNullParameter(str4, "callResult");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str3 != null) {
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            String obj = applicationInfo.loadLabel(context3.getPackageManager()).toString();
            Context context4 = zt4.f13129a;
            if (context4 != null) {
                context2 = context4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            String e = m51.e(context2, str3);
            linkedHashMap.put("caller_app_package_name", str3);
            linkedHashMap.put("caller_app_name", obj);
            linkedHashMap.put("caller_app_version", e);
        }
        linkedHashMap.put("call_feature_name", str);
        linkedHashMap.put("call_interface_name", str2);
        linkedHashMap.put(Constants.CALL_RESULT, str4);
        linkedHashMap.put("call_fail_reason", str5);
        linkedHashMap.put("call_cost_time", str6);
        return linkedHashMap;
    }

    public static LinkedHashMap b(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "queryTime");
        Intrinsics.checkNotNullParameter(str2, "firstQueryTime");
        Intrinsics.checkNotNullParameter(str3, "albumCount");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("recommend_album_query_time", str);
        linkedHashMap.put("recommend_album_first_query_time", str2);
        linkedHashMap.put("recommend_album_count", str3);
        return linkedHashMap;
    }

    public static LinkedHashMap c(String str) {
        Intrinsics.checkNotNullParameter(str, "callTypeAndNum");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("virtual_album_call_type_and_num", str);
        return linkedHashMap;
    }

    public static void d(LinkedHashMap linkedHashMap, Map map) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "commonParam");
        ynm.c(kom.b, "2006021001", "2006021", null, false, new vce(linkedHashMap, map), 12);
    }
}
