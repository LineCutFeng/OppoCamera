package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.l9j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveToSafeBoxOperation.kt */
@SourceDebugExtension({"SMAP\nMoveToSafeBoxOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveToSafeBoxOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,336:1\n1549#2:337\n1620#2,3:338\n*S KotlinDebug\n*F\n+ 1 MoveToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveToSafeBoxOperation\n*L\n103#1:337\n103#1:338,3\n*E\n"})
/* loaded from: classes8.dex */
public final class w9d extends gxc<Unit> {
    public final ArrayList<fue> i = new ArrayList<>();
    public final l9j.a j = new l9j.a(0);
    public int k;
    public boolean l;
    public boolean m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w9d(HashMap hashMap, Function2 function2, Function1 function1) {
        super(false, hashMap, function2, function1);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        Object obj;
        l9j.a aVar = this.j;
        try {
            Result.Companion companion = Result.Companion;
            aaj.b().d();
            aaj.d();
            boolean z = q9j.f8880a;
            if (bq4.e("feature_is_support_super_encryption", false, 6) && !this.m) {
                HashMap hashMap = new HashMap();
                hashMap.put("failed_count", Integer.valueOf(aVar.f6674a.size()));
                hashMap.put("filtered_count", Integer.valueOf(aVar.c));
                this.e.post(new u1c(1, this, hashMap));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("MoveToSafeBoxOperation", 3, "cancel err=", r0);
        }
        if (this.m) {
            this.l = true;
            kg8.b("MoveToSafeBoxOperation", 3, "is canceled");
        }
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "encrypt";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        if (!aaj.a()) {
            kg8.e("MoveToSafeBoxOperation", "onCheckAndPrepare, check safeBoxService failed", null);
            aaj.d();
            this.e.post(new s3o(this, 4));
            return false;
        }
        Object obj = this.b.get("path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, iu.a("MoveToSafeBoxOperation", "onCheckAndPrepare, idList = null", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        this.i.addAll(list2);
        kg8.e("MoveToSafeBoxOperation", "onCheckAndPrepare, id size = " + list.size(), null);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0086 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.qwb] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList<com.oplus.aiunit.vision.fue> r1 = r12.i
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.h(r1)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L_0x0014:
            boolean r3 = r1.hasNext()
            java.lang.String r4 = "MoveToSafeBoxOperation"
            if (r3 == 0) goto L_0x0057
            java.lang.Object r3 = r1.next()
            com.oplus.aiunit.vision.fue r3 = (com.oplus.aiunit.vision.fue) r3
            com.oplus.gallery.business_lib.model.data.base.MediaObject r5 = r3.f()
            boolean r6 = r5 instanceof com.oplus.aiunit.vision.qlc
            r7 = 0
            if (r6 == 0) goto L_0x002e
            com.oplus.aiunit.vision.qlc r5 = (com.oplus.aiunit.vision.qlc) r5
            goto L_0x002f
        L_0x002e:
            r5 = r7
        L_0x002f:
            if (r5 == 0) goto L_0x0043
            com.oplus.aiunit.vision.qwb r5 = com.oplus.aiunit.vision.vlc.z(r5)
            if (r5 == 0) goto L_0x0043
            int r3 = r5.z()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.add(r3)
            goto L_0x0014
        L_0x0043:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "onRun, error path:"
            r12.<init>(r0)
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            com.oplus.aiunit.vision.kg8.o(r4, r12, r7)
            goto L_0x00db
        L_0x0057:
            r0.addAll(r2)
            com.oplus.aiunit.vision.l9j r1 = com.oplus.aiunit.vision.l9j.f6673a
            r1.getClass()
            com.oplus.aiunit.vision.l9j$a r1 = r12.j
            com.oplus.aiunit.vision.l9j.f(r0, r1)
            java.util.List<java.lang.String> r0 = r1.f6674a
            int r2 = r0.size()
            if (r2 != 0) goto L_0x0086
            int r1 = r1.c
            if (r1 <= 0) goto L_0x0086
            java.lang.String r6 = "result_error_all_file_loading"
            r7 = 0
            com.oplus.aiunit.vision.gxc$c r8 = new com.oplus.aiunit.vision.gxc$c
            java.lang.String r0 = "success"
            java.lang.String r1 = "all file filter"
            r8.<init>(r0, r1)
            r9 = 0
            r10 = 10
            r5 = r12
            com.oplus.aiunit.vision.gxc.m(r5, r6, r7, r8, r9, r10)
            goto L_0x00db
        L_0x0086:
            java.lang.String r1 = "startSafeBox, end."
            java.lang.String r2 = "startSafeBox, pathList size = "
            r3 = 0
            r5 = 3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x00b5, all -> 0x00b3
            r6.<init>(r2)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            int r2 = r0.size()     // Catch: Exception -> 0x00b5, all -> 0x00b3
            r6.append(r2)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            java.lang.String r2 = r6.toString()     // Catch: Exception -> 0x00b5, all -> 0x00b3
            com.oplus.aiunit.vision.kg8.b(r4, r5, r2)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            boolean r2 = r12.l     // Catch: Exception -> 0x00b5, all -> 0x00b3
            if (r2 == 0) goto L_0x00aa
            boolean r2 = r12.m     // Catch: Exception -> 0x00b5, all -> 0x00b3
            if (r2 == 0) goto L_0x00aa
            goto L_0x00d2
        L_0x00aa:
            com.oplus.aiunit.vision.v9d r2 = new com.oplus.aiunit.vision.v9d     // Catch: Exception -> 0x00b5, all -> 0x00b3
            r2.<init>(r12, r0)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            r2.a()     // Catch: Exception -> 0x00b5, all -> 0x00b3
            goto L_0x00d2
        L_0x00b3:
            r0 = move-exception
            goto L_0x00de
        L_0x00b5:
            r0 = move-exception
            java.lang.String r2 = "startSafeBox, e = "
            com.oplus.aiunit.vision.kg8.l(r4, r5, r2, r0)     // Catch: all -> 0x00b3
            java.lang.String r7 = "result_failed_unknown"
            r8 = 0
            com.oplus.aiunit.vision.gxc$c r9 = new com.oplus.aiunit.vision.gxc$c     // Catch: all -> 0x00b3
            java.lang.String r2 = "failed_unknown"
            java.lang.String r0 = r0.getMessage()     // Catch: all -> 0x00b3
            r9.<init>(r2, r0)     // Catch: all -> 0x00b3
            r10 = 0
            r11 = 10
            r6 = r12
            com.oplus.aiunit.vision.gxc.m(r6, r7, r8, r9, r10, r11)     // Catch: all -> 0x00b3
        L_0x00d2:
            com.oplus.aiunit.vision.kg8.b(r4, r5, r1)
            r12.k = r3
            r12.l = r3
            r12.m = r3
        L_0x00db:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x00de:
            com.oplus.aiunit.vision.kg8.b(r4, r5, r1)
            r12.k = r3
            r12.l = r3
            r12.m = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w9d.j():java.lang.Object");
    }
}
