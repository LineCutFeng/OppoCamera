package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.gallery.business_lib.http.cloudparameter.base.GroupResponseBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CloudParamConfig.kt */
@SourceDebugExtension({"SMAP\nCloudParamConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudParamConfig.kt\ncom/oplus/gallery/business_lib/http/cloudparameter/CloudParamConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n766#2:110\n857#2,2:111\n1855#2,2:113\n*S KotlinDebug\n*F\n+ 1 CloudParamConfig.kt\ncom/oplus/gallery/business_lib/http/cloudparameter/CloudParamConfig\n*L\n102#1:110\n102#1:111,2\n103#1:113,2\n*E\n"})
/* loaded from: classes8.dex */
public final class po3 {

    /* renamed from: a */
    public static final po3 f8587a = new po3();

    public static void a(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        zr2.e(xdo.a("clearConfig, group=", str, ", module=", str2, ", variable="), str3, "CloudParamConfig", null);
        boolean z3 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("CloudParamConfig", "clearConfig, group isNullOrEmpty, return", null);
            return;
        }
        String b = lda.b(GroupResponseBean.SP_KEY_PRE, str);
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            b = mu4.b(b, '_', str2);
            if (!(str3 == null || str3.length() == 0)) {
                z3 = false;
            }
            if (!z3) {
                b = mu4.b(b, '_', str3);
            }
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        SharedPreferences f = r8j.f(context, "pref_cloud_param_storage");
        SharedPreferences.Editor edit = f.edit();
        Set<String> keySet = f.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            String str4 = (String) obj;
            Intrinsics.checkNotNull(str4);
            if (StringsKt__StringsJVMKt.startsWith$default(str4, b, false, 2, null)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str5 = (String) it.next();
            kg8.e("CloudParamConfig", "clearConfig, clean key=" + str5, null);
            edit.remove(str5);
        }
        edit.apply();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x00c6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Float] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00dc  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object b(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "module"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "variable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "group"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r5 = d(r8, r5, r6)
            android.content.Context r8 = com.oplus.aiunit.vision.zt4.f13129a
            r0 = 0
            if (r8 == 0) goto L_0x001f
            goto L_0x0025
        L_0x001f:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r8 = r0
        L_0x0025:
            java.lang.String r1 = "pref_cloud_param_storage"
            java.lang.String r7 = com.oplus.aiunit.vision.r8j.g(r8, r1, r5, r7)
            java.lang.String r8 = ""
            if (r7 != 0) goto L_0x0031
            r7 = r8
        L_0x0031:
            boolean r1 = com.oplus.aiunit.vision.bi8.f2380a
            r2 = 0
            if (r1 == 0) goto L_0x0043
            kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.g2
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            goto L_0x0044
        L_0x0043:
            r1 = r2
        L_0x0044:
            java.lang.String r3 = "CloudParamConfig"
            if (r1 == 0) goto L_0x0053
            java.lang.String r1 = "getValue, key="
            java.lang.String r4 = ", value="
            java.lang.String r5 = com.oplus.aiunit.vision.k03.b(r1, r5, r4, r7)
            com.oplus.aiunit.vision.kg8.e(r3, r5, r0)
        L_0x0053:
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 == 0) goto L_0x005b
            goto L_0x00e1
        L_0x005b:
            java.lang.Object r5 = new java.lang.Object
            r5.<init>()
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch: all -> 0x00c8
            r8 = 1
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch: all -> 0x00c8
            java.lang.String r1 = "_"
            r8[r2] = r1     // Catch: all -> 0x00c8
            java.util.List r6 = kotlin.text.StringsKt.G(r6, r8)     // Catch: all -> 0x00c8
            java.lang.Object r6 = r6.get(r2)     // Catch: all -> 0x00c8
            java.lang.String r6 = (java.lang.String) r6     // Catch: all -> 0x00c8
            int r8 = r6.hashCode()     // Catch: all -> 0x00c8
            r1 = 104431(0x197ef, float:1.46339E-40)
            if (r8 == r1) goto L_0x00ad
            r1 = 64711720(0x3db6c28, float:1.2896495E-36)
            if (r8 == r1) goto L_0x0099
            r1 = 97526364(0x5d0225c, float:1.9572848E-35)
            if (r8 == r1) goto L_0x0087
            goto L_0x00bf
        L_0x0087:
            java.lang.String r8 = "float"
            boolean r6 = r6.equals(r8)     // Catch: all -> 0x00c8
            if (r6 != 0) goto L_0x0090
            goto L_0x00bf
        L_0x0090:
            float r6 = java.lang.Float.parseFloat(r7)     // Catch: all -> 0x00c8
            java.lang.Float r7 = java.lang.Float.valueOf(r6)     // Catch: all -> 0x00c8
            goto L_0x00bf
        L_0x0099:
            java.lang.String r8 = "boolean"
            boolean r6 = r6.equals(r8)     // Catch: all -> 0x00c8
            if (r6 != 0) goto L_0x00a2
            goto L_0x00bf
        L_0x00a2:
            java.lang.String r6 = "1"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)     // Catch: all -> 0x00c8
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)     // Catch: all -> 0x00c8
            goto L_0x00bf
        L_0x00ad:
            java.lang.String r8 = "int"
            boolean r6 = r6.equals(r8)     // Catch: all -> 0x00c8
            if (r6 != 0) goto L_0x00b6
            goto L_0x00bf
        L_0x00b6:
            double r6 = java.lang.Double.parseDouble(r7)     // Catch: all -> 0x00c8
            int r6 = (int) r6     // Catch: all -> 0x00c8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)     // Catch: all -> 0x00c8
        L_0x00bf:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00c6
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x00c6
            goto L_0x00d5
        L_0x00c6:
            r5 = move-exception
            goto L_0x00cb
        L_0x00c8:
            r6 = move-exception
            r7 = r5
            r5 = r6
        L_0x00cb:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x00d5:
            r8 = r7
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x00e1
            java.lang.String r6 = "getValue. "
            com.oplus.aiunit.vision.jq.a(r6, r5, r3, r0)
        L_0x00e1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.po3.b(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.Object");
    }

    public static /* synthetic */ Object c(po3 po3, String str, String str2, String str3, int i) {
        String str4;
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 8) != 0) {
            str4 = "group_public";
        } else {
            str4 = null;
        }
        po3.getClass();
        return b(str, str2, str3, str4);
    }

    public static String d(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "group");
        Intrinsics.checkNotNullParameter(str2, "module");
        Intrinsics.checkNotNullParameter(str3, "variable");
        return GroupResponseBean.SP_KEY_PRE + str + '_' + str2 + '_' + str3;
    }
}
