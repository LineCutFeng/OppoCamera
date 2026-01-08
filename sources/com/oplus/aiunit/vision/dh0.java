package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumModel.kt */
/* loaded from: classes9.dex */
public class dh0 extends yv8<shc> {
    public dh0() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.util.HashMap<java.lang.String, java.util.HashMap<com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty, java.util.Set<java.lang.Integer>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashSet, T, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.aiunit.vision.wmc r4 = r4.getMediaSet()
            com.oplus.aiunit.vision.shc r4 = (com.oplus.aiunit.vision.shc) r4
            if (r4 == 0) goto L_0x0068
            java.util.HashMap<java.lang.String, java.util.HashMap<com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty, java.util.Set<java.lang.Integer>>> r0 = com.oplus.aiunit.vision.b45.f2212a
            com.oplus.aiunit.vision.fue r4 = r4.b
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "property"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.HashMap<java.lang.String, java.util.HashMap<com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty, java.util.Set<java.lang.Integer>>> r0 = com.oplus.aiunit.vision.b45.f2212a
            monitor-enter(r0)
            java.lang.Object r1 = r0.get(r4)     // Catch: all -> 0x0065
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: all -> 0x0065
            if (r1 != 0) goto L_0x0034
            java.util.HashMap r1 = new java.util.HashMap     // Catch: all -> 0x0065
            r1.<init>()     // Catch: all -> 0x0065
            r0.put(r4, r1)     // Catch: all -> 0x0065
        L_0x0034:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: all -> 0x0065
            r2.<init>()     // Catch: all -> 0x0065
            java.lang.Object r3 = r1.get(r5)     // Catch: all -> 0x0065
            r2.element = r3     // Catch: all -> 0x0065
            if (r3 != 0) goto L_0x004b
            java.util.HashSet r3 = new java.util.HashSet     // Catch: all -> 0x0065
            r3.<init>()     // Catch: all -> 0x0065
            r2.element = r3     // Catch: all -> 0x0065
            r1.put(r5, r3)     // Catch: all -> 0x0065
        L_0x004b:
            T r1 = r2.element     // Catch: all -> 0x0065
            java.util.Set r1 = (java.util.Set) r1     // Catch: all -> 0x0065
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch: all -> 0x0065
            r1.add(r3)     // Catch: all -> 0x0065
            java.lang.String r1 = "DataFilterStorage"
            com.oplus.aiunit.vision.z35 r3 = new com.oplus.aiunit.vision.z35     // Catch: all -> 0x0065
            r3.<init>(r4, r5, r6, r2)     // Catch: all -> 0x0065
            r4 = 5
            com.oplus.aiunit.vision.kg8.c(r1, r4, r3)     // Catch: all -> 0x0065
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0065
            monitor-exit(r0)
            goto L_0x0068
        L_0x0065:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dh0.g(com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty, int):void");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dh0(fue fue, String str, boolean z) {
        super(fue, str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
    }
}
