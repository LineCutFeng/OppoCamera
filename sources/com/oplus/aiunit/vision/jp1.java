package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Comparator;
import java.util.LinkedHashMap;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseFileCacheService.kt */
@SourceDebugExtension({"SMAP\nBaseFileCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFileCacheService.kt\ncom/oplus/gallery/foundation/cache/diskcache/BaseFileCacheService\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,156:1\n13309#2,2:157\n6143#2,2:159\n*S KotlinDebug\n*F\n+ 1 BaseFileCacheService.kt\ncom/oplus/gallery/foundation/cache/diskcache/BaseFileCacheService\n*L\n116#1:157,2\n124#1:159,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class jp1<T, U> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f5983a = new LinkedHashMap();

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 BaseFileCacheService.kt\ncom/oplus/gallery/foundation/cache/diskcache/BaseFileCacheService\n*L\n1#1,328:1\n125#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((tt7) t).r()), Long.valueOf(((tt7) t2).r()));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.content.Context r14) {
        /*
            r13 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "BaseFileCacheService"
            java.lang.String r1 = "cleanCache"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            com.oplus.aiunit.vision.tt7 r14 = r13.b(r14)
            boolean r0 = r14.e()
            if (r0 != 0) goto L_0x0018
            return
        L_0x0018:
            monitor-enter(r13)
            com.oplus.aiunit.vision.tt7[] r14 = r14.u()     // Catch: all -> 0x00c4
            int r0 = r14.length     // Catch: all -> 0x00c4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)     // Catch: all -> 0x00c4
            int r1 = r14.length     // Catch: all -> 0x00c4
            r3 = 0
            r4 = 0
            r6 = r3
        L_0x0026:
            if (r6 >= r1) goto L_0x0032
            r7 = r14[r6]     // Catch: all -> 0x00c4
            long r7 = r7.t()     // Catch: all -> 0x00c4
            long r4 = r4 + r7
            int r6 = r6 + 1
            goto L_0x0026
        L_0x0032:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x00c4
            r1.<init>()     // Catch: all -> 0x00c4
            r6 = 1
            r7 = r6
        L_0x0039:
            int r8 = com.oplus.aiunit.vision.r2o.c     // Catch: all -> 0x00c4
            if (r0 > r8) goto L_0x0043
            long r8 = com.oplus.aiunit.vision.r2o.d     // Catch: all -> 0x00c4
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0060
        L_0x0043:
            if (r7 == 0) goto L_0x005a
            int r7 = r14.length     // Catch: all -> 0x00c4
            if (r7 <= r6) goto L_0x0050
            com.oplus.aiunit.vision.jp1$a r7 = new com.oplus.aiunit.vision.jp1$a     // Catch: all -> 0x00c4
            r7.<init>()     // Catch: all -> 0x00c4
            kotlin.collections.ArraysKt.sortWith(r14, r7)     // Catch: all -> 0x00c4
        L_0x0050:
            java.util.List r7 = kotlin.collections.ArraysKt.toList(r14)     // Catch: all -> 0x00c4
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: all -> 0x00c4
            r1.addAll(r7)     // Catch: all -> 0x00c4
            r7 = r3
        L_0x005a:
            boolean r8 = r1.isEmpty()     // Catch: all -> 0x00c4
            if (r8 == 0) goto L_0x0064
        L_0x0060:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00c4
            monitor-exit(r13)
            return
        L_0x0064:
            java.lang.Object r8 = r1.remove(r3)     // Catch: all -> 0x00c4
            com.oplus.aiunit.vision.tt7 r8 = (com.oplus.aiunit.vision.tt7) r8     // Catch: all -> 0x00c4
            java.util.LinkedHashMap r9 = r13.f5983a     // Catch: all -> 0x00c4
            java.lang.String r10 = r8.j()     // Catch: all -> 0x00c4
            java.lang.Object r9 = r9.get(r10)     // Catch: all -> 0x00c4
            java.lang.Long r9 = (java.lang.Long) r9     // Catch: all -> 0x00c4
            if (r9 == 0) goto L_0x008b
            long r9 = r9.longValue()     // Catch: all -> 0x00c4
            long r11 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00c4
            long r11 = r11 - r9
            int r9 = com.oplus.aiunit.vision.r2o.e     // Catch: all -> 0x00c4
            long r9 = (long) r9     // Catch: all -> 0x00c4
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x0089
            goto L_0x008b
        L_0x0089:
            r9 = r3
            goto L_0x008c
        L_0x008b:
            r9 = r6
        L_0x008c:
            if (r9 == 0) goto L_0x00bb
            long r9 = r8.t()     // Catch: all -> 0x00c4
            boolean r8 = r8.d()     // Catch: all -> 0x00c4
            if (r8 == 0) goto L_0x00b2
            java.lang.String r8 = "BaseFileCacheService"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: all -> 0x00c4
            r11.<init>()     // Catch: all -> 0x00c4
            java.lang.String r12 = "cleanCache: delete file: "
            r11.append(r12)     // Catch: all -> 0x00c4
            r11.append(r9)     // Catch: all -> 0x00c4
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x00c4
            com.oplus.aiunit.vision.kg8.e(r8, r11, r2)     // Catch: all -> 0x00c4
            int r0 = r0 + -1
            long r4 = r4 - r9
            goto L_0x0039
        L_0x00b2:
            java.lang.String r8 = "BaseFileCacheService"
            java.lang.String r9 = "cleanCache: failed to delete"
            com.oplus.aiunit.vision.kg8.K(r8, r9, r2)     // Catch: all -> 0x00c4
            goto L_0x0039
        L_0x00bb:
            java.lang.String r8 = "BaseFileCacheService"
            java.lang.String r9 = "cleanCache: soon after using, skip this file"
            com.oplus.aiunit.vision.kg8.e(r8, r9, r2)     // Catch: all -> 0x00c4
            goto L_0x0039
        L_0x00c4:
            r14 = move-exception
            monitor-exit(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jp1.a(android.content.Context):void");
    }

    public abstract tt7 b(Context context);
}
