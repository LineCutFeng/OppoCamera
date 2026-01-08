package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class m3d extends he1 {
    public final Context e;
    public final String f;
    public final String g;
    public final String h;

    public m3d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.f = resources.getString(R$string.picture3d_ai_filter_update_dialog_title);
        this.g = resources.getString(R$string.picture3d_ai_filter_update_dialog_negative);
        String string = resources.getString(R$string.picture3d_ai_filter_update_dialog_positive);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.h = string;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0061  */
    @Override // com.oplus.aiunit.vision.a3a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(com.oplus.aiunit.vision.vn0<android.os.Bundle> r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.f10 r7 = com.oplus.aiunit.vision.f10.f3918a
            int r7 = com.oplus.aiunit.vision.f10.a()
            android.content.Context r8 = com.oplus.aiunit.vision.zt4.f13129a
            r0 = 0
            if (r8 == 0) goto L_0x000c
            goto L_0x0012
        L_0x000c:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r8 = r0
        L_0x0012:
            android.content.SharedPreferences r8 = com.oplus.aiunit.vision.zn4.d(r8)
            java.lang.String r1 = "ai_filter_component_refuse_count"
            java.lang.String r2 = ""
            java.lang.String r8 = r8.getString(r1, r2)
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L_0x002b
            int r3 = r8.length()
            if (r3 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r3 = r1
            goto L_0x002c
        L_0x002b:
            r3 = r2
        L_0x002c:
            if (r3 != 0) goto L_0x004e
            java.lang.String r3 = "_"
            java.util.List r8 = com.oplus.aiunit.vision.yj3.b(r3, r8, r1)
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r3 = new java.lang.String[r1]
            java.lang.Object[] r8 = r8.toArray(r3)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r3 = r8.length
            if (r3 <= r2) goto L_0x004e
            r3 = r8[r1]
            int r3 = java.lang.Integer.parseInt(r3)
            r8 = r8[r2]
            int r8 = java.lang.Integer.parseInt(r8)
            goto L_0x0050
        L_0x004e:
            r8 = r1
            r3 = r8
        L_0x0050:
            java.lang.String r4 = "getRefuseUpgradeCount: cloudVersion = "
            java.lang.String r5 = " , version = "
            java.lang.String r6 = " , count = "
            java.lang.StringBuilder r4 = com.oplus.aiunit.vision.bl2.a(r4, r7, r5, r3, r6)
            java.lang.String r5 = "AiFilterHelper"
            com.oplus.aiunit.vision.d3c.a(r4, r8, r5, r0)
            if (r7 == r3) goto L_0x0062
            r8 = r1
        L_0x0062:
            r7 = 3
            if (r8 >= r7) goto L_0x0072
            boolean r7 = com.oplus.aiunit.vision.f10.d()
            if (r7 == 0) goto L_0x0072
            boolean r7 = com.oplus.aiunit.vision.f10.c()
            if (r7 == 0) goto L_0x0072
            r1 = r2
        L_0x0072:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m3d.b(com.oplus.aiunit.vision.vn0):boolean");
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.f;
        String str2 = this.g;
        String str3 = this.h;
        k3d k3d = new k3d(this);
        l3d l3d = new l3d(this);
        ai5 ai5 = new ai5(context, str, null, 5, str2, str3, null, 0);
        ai5.i = k3d;
        ai5.j = l3d;
        ai5.k = null;
        ai5.l = null;
        return ai5;
    }
}
