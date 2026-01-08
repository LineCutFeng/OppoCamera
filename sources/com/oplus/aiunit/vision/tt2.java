package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gj0;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

/* compiled from: CacheAlbumSortBRComponent.kt */
/* loaded from: classes9.dex */
public final class tt2 implements i4a {
    public static String e(gj0.a aVar) {
        try {
            ArrayList arrayList = new ArrayList();
            List<hh0> a2 = aVar.a();
            if (a2 != null) {
                arrayList.addAll(a2);
            }
            List<hh0> b = aVar.b();
            if (b != null) {
                arrayList.addAll(b);
            }
            if (arrayList.size() > 0) {
                arrayList.subList(0, RangesKt.coerceAtMost(arrayList.size(), 100));
            }
            return ydb.h(arrayList);
        } catch (JSONException e) {
            kg8.l("CacheAlbumSortBRComponent", 3, "trackCatchData, error: ", e);
            return "cause is fail";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(android.content.Context r8, com.oplus.backup.sdk.component.plugin.AbstractPlugin r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r7 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.String r8 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r8)
            java.lang.String r8 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r8)
            com.oplus.aiunit.vision.gj0$a r8 = new com.oplus.aiunit.vision.gj0$a
            r8.<init>()
            boolean r0 = com.oplus.aiunit.vision.fk0.t()
            r1 = 0
            java.lang.String r2 = "CacheAlbumSortBRComponent"
            if (r0 == 0) goto L_0x0066
            com.oplus.aiunit.vision.ns2 r0 = new com.oplus.aiunit.vision.ns2
            r0.<init>(r2)
            java.util.List r3 = r0.d(r1)
            r8.c(r3)
            java.util.List r3 = r8.a()
            boolean r4 = com.oplus.aiunit.vision.ps7.j()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x0048
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
            if (r4 == 0) goto L_0x003c
            goto L_0x0040
        L_0x003c:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r4 = r6
        L_0x0040:
            boolean r7 = com.oplus.aiunit.vision.hh2.e(r4)
            if (r7 == 0) goto L_0x0048
            r7 = r5
            goto L_0x0049
        L_0x0048:
            r7 = r1
        L_0x0049:
            if (r7 != 0) goto L_0x005f
            boolean r7 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r3)
            if (r7 == 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r3 = r6
        L_0x0053:
            if (r3 == 0) goto L_0x005f
            com.oplus.aiunit.vision.st2 r7 = com.oplus.aiunit.vision.st2.INSTANCE
            com.oplus.aiunit.vision.bcd r4 = new com.oplus.aiunit.vision.bcd
            r4.<init>(r7, r5)
            r3.removeIf(r4)
        L_0x005f:
            java.util.List r7 = r0.e()
            r8.d(r7)
        L_0x0066:
            com.oplus.aiunit.vision.ydb.h(r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r10)
            java.lang.String r10 = "/Gallery/Albums/CacheSort.json"
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            java.io.FileDescriptor r7 = r9.getFileDescriptor(r7)
            java.lang.String r9 = com.oplus.aiunit.vision.ydb.h(r8)
            boolean r7 = com.oplus.aiunit.vision.ehc.o(r7, r9)
            com.oplus.aiunit.vision.v8n r9 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r8 = e(r8)
            if (r8 != 0) goto L_0x0090
            java.lang.String r8 = "data is null"
        L_0x0090:
            r9.C(r1, r2, r8, r7)
            if (r7 == 0) goto L_0x0099
            java.lang.String r7 = "success"
            goto L_0x009b
        L_0x0099:
            java.lang.String r7 = "io_exception"
        L_0x009b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tt2.a(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        String j = ehc.j(abstractPlugin.getFileDescriptor(str + tt7.c + "/Gallery/Albums/CacheSort.json"));
        if (j == null) {
            return "string_parser_exception";
        }
        boolean z = true;
        try {
            Result.Companion companion = Result.Companion;
            gj0.a aVar = (gj0.a) ydb.c(j, gj0.a.class);
            if (aVar != null) {
                Intrinsics.checkNotNull(aVar);
                ns2 ns2 = new ns2("CacheAlbumSortBRComponent");
                List<hh0> a2 = aVar.a();
                if (a2 != null) {
                    ns2.h(a2);
                }
                List<hh0> b = aVar.b();
                if (b != null) {
                    ns2.i(b);
                }
                v8n.f11143a.C(1, "CacheAlbumSortBRComponent", e(aVar), true);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("CacheAlbumSortBRComponent", 3, "restoreAlbumsSortData, error:", c);
                v8n.f11143a.C(1, "CacheAlbumSortBRComponent", "cause is fail", false);
            }
            z = false;
        }
        if (z) {
            return "success";
        }
        return "string_parser_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
