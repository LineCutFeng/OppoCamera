package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: QueryConditionComparer.kt */
@SourceDebugExtension({"SMAP\nQueryConditionComparer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QueryConditionComparer.kt\ncom/oplus/gallery/cobox/ecs/system/query/CoEcsQueryConditionComparer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1726#2,3:77\n1747#2,3:80\n2624#2,3:83\n*S KotlinDebug\n*F\n+ 1 QueryConditionComparer.kt\ncom/oplus/gallery/cobox/ecs/system/query/CoEcsQueryConditionComparer\n*L\n68#1:77,3\n69#1:80,3\n70#1:83,3\n*E\n"})
/* loaded from: classes8.dex */
public final class f54 {

    /* renamed from: a  reason: collision with root package name */
    public final Set<co4<?>> f3995a;
    public final Set<co4<?>> b;
    public final Set<co4<?>> c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.co4<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    public f54(Set<? extends co4<?>> set, Set<? extends co4<?>> set2, Set<? extends co4<?>> set3) {
        Intrinsics.checkNotNullParameter(set, "allOf");
        Intrinsics.checkNotNullParameter(set2, "anyOf");
        Intrinsics.checkNotNullParameter(set3, "noneOf");
        this.f3995a = set;
        this.b = set2;
        this.c = set3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ae A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:61:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(com.oplus.aiunit.vision.ra7 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.x44 r6 = (com.oplus.aiunit.vision.x44) r6
            com.oplus.aiunit.vision.vy9 r1 = r6.f11964a
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.y44 r6 = r6.b
            java.util.Map<com.oplus.aiunit.vision.co4<?>, com.oplus.aiunit.vision.nn4<?>> r6 = r6.d
            java.util.Set r6 = r6.keySet()
            java.util.Set<com.oplus.aiunit.vision.co4<?>> r0 = r5.f3995a
            boolean r1 = r0.isEmpty()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x0049
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L_0x002d
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x002d
        L_0x002b:
            r0 = r3
            goto L_0x0044
        L_0x002d:
            java.util.Iterator r0 = r0.iterator()
        L_0x0031:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x002b
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.vision.co4 r1 = (com.oplus.aiunit.vision.co4) r1
            boolean r1 = r6.contains(r1)
            if (r1 != 0) goto L_0x0031
            r0 = r2
        L_0x0044:
            if (r0 == 0) goto L_0x0047
            goto L_0x0049
        L_0x0047:
            r0 = r2
            goto L_0x004a
        L_0x0049:
            r0 = r3
        L_0x004a:
            java.util.Set<com.oplus.aiunit.vision.co4<?>> r1 = r5.b
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L_0x007a
            boolean r4 = r1 instanceof java.util.Collection
            if (r4 == 0) goto L_0x005e
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L_0x005e
        L_0x005c:
            r1 = r2
            goto L_0x0075
        L_0x005e:
            java.util.Iterator r1 = r1.iterator()
        L_0x0062:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x005c
            java.lang.Object r4 = r1.next()
            com.oplus.aiunit.vision.co4 r4 = (com.oplus.aiunit.vision.co4) r4
            boolean r4 = r6.contains(r4)
            if (r4 == 0) goto L_0x0062
            r1 = r3
        L_0x0075:
            if (r1 == 0) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r1 = r2
            goto L_0x007b
        L_0x007a:
            r1 = r3
        L_0x007b:
            java.util.Set<com.oplus.aiunit.vision.co4<?>> r5 = r5.c
            boolean r4 = r5.isEmpty()
            if (r4 != 0) goto L_0x00ab
            boolean r4 = r5 instanceof java.util.Collection
            if (r4 == 0) goto L_0x008f
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L_0x008f
        L_0x008d:
            r5 = r3
            goto L_0x00a6
        L_0x008f:
            java.util.Iterator r5 = r5.iterator()
        L_0x0093:
            boolean r4 = r5.hasNext()
            if (r4 == 0) goto L_0x008d
            java.lang.Object r4 = r5.next()
            com.oplus.aiunit.vision.co4 r4 = (com.oplus.aiunit.vision.co4) r4
            boolean r4 = r6.contains(r4)
            if (r4 == 0) goto L_0x0093
            r5 = r2
        L_0x00a6:
            if (r5 == 0) goto L_0x00a9
            goto L_0x00ab
        L_0x00a9:
            r5 = r2
            goto L_0x00ac
        L_0x00ab:
            r5 = r3
        L_0x00ac:
            if (r0 == 0) goto L_0x00b3
            if (r1 == 0) goto L_0x00b3
            if (r5 == 0) goto L_0x00b3
            r2 = r3
        L_0x00b3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f54.a(com.oplus.aiunit.vision.ra7):boolean");
    }
}
