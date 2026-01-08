package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: PreferencesUtils.kt */
/* loaded from: classes10.dex */
public final class pmh {
    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object a(Context context, String str, String str2, Object obj) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = obj;
        try {
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new nmh(context, str, objectRef, obj, str2, false, null), 1, null);
        } catch (Exception e) {
            int i = lzb.f6985a;
            StringBuilder a2 = xdo.a("get failed: ", str, ": [", str2, ", ");
            a2.append(obj);
            a2.append("], ");
            a2.append(e.getMessage());
            lzb.e("PreferencesUtils", a2.toString());
            objectRef.element = obj;
        }
        int i2 = lzb.f6985a;
        StringBuilder a3 = xdo.a("get: ", str, ": [", str2, ", ");
        a3.append(objectRef.element);
        a3.append(", ");
        a3.append(obj);
        a3.append(']');
        lzb.a("PreferencesUtils", a3.toString());
        return objectRef.element;
    }

    public static long b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("questionnaire_preferences", "preferencesName");
        Intrinsics.checkNotNullParameter(str, "key");
        Long l = (Long) a(context, "questionnaire_preferences", str, 0L);
        if (l != null) {
            return l.longValue();
        }
        return 0;
    }

    public static String c(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("questionnaire_preferences", "preferencesName");
        Intrinsics.checkNotNullParameter(str, "key");
        return (String) a(context, "questionnaire_preferences", str, null);
    }

    public static void d(Context context, String str, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("questionnaire_preferences", "preferencesName");
        Intrinsics.checkNotNullParameter(str, "key");
        int i = lzb.f6985a;
        StringBuilder a2 = xdo.a("put: ", "questionnaire_preferences", ": [", str, ", ");
        a2.append(obj);
        a2.append(']');
        lzb.a("PreferencesUtils", a2.toString());
        try {
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new omh(context, "questionnaire_preferences", str, obj, null), 1, null);
        } catch (Exception e) {
            int i2 = lzb.f6985a;
            StringBuilder a3 = xdo.a("put failed: ", "questionnaire_preferences", ": [", str, ", ");
            a3.append(obj);
            a3.append("], ");
            a3.append(e.getMessage());
            lzb.e("PreferencesUtils", a3.toString());
        }
    }
}
