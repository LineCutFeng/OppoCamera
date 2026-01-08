package com.oplus.aiunit.vision;

/* compiled from: FileNameSearchResultAssembler.kt */
/* loaded from: classes9.dex */
public final class dv7 implements ukj {
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0096  */
    @Override // com.oplus.aiunit.vision.ukj
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.gsk a(com.oplus.aiunit.vision.gsk r11, com.oplus.aiunit.vision.djj r12) {
        /*
            r10 = this;
            java.lang.String r10 = "singleQueryResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r10)
            java.lang.String r10 = "searchEntry"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r10)
            java.lang.String r10 = r11.f4730a
            if (r10 != 0) goto L_0x0011
            return r11
        L_0x0011:
            java.lang.String r12 = "[assemble] singleKeyword:"
            java.lang.String r12 = r12.concat(r10)
            java.lang.String r0 = "Search.FileNameSearchResultAssembler"
            r1 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r12, r1)
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r12 = com.oplus.aiunit.vision.k25.f6132a
            java.lang.String r12 = "[matchFileNameFromLocalMedia], query cost time:"
            boolean r4 = android.text.TextUtils.isEmpty(r10)
            r5 = 0
            java.lang.String r6 = "DBSearchUtils"
            if (r4 == 0) goto L_0x0038
            java.lang.String r12 = "[matchFileNameFromLocalMedia], keyword:"
            java.lang.String r12 = r12.concat(r10)
            com.oplus.aiunit.vision.kg8.K(r6, r12, r1)
            goto L_0x0087
        L_0x0038:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "((cshot_id = 0 ) OR _id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND _display_name LIKE '%"
            r4.<init>(r7)
            java.util.regex.Pattern r7 = com.oplus.aiunit.vision.m65.f7057a
            java.lang.String r7 = "%.%'"
            java.lang.String r4 = com.oplus.aiunit.vision.vdo.a(r4, r10, r7)
            com.oplus.aiunit.vision.ebi$a r7 = new com.oplus.aiunit.vision.ebi$a
            r7.<init>()
            r7.f6623a = r5
            r7.b = r5
            java.lang.String[] r8 = com.oplus.aiunit.vision.lh2.f6763a
            r7.f = r8
            r7.g = r4
            com.oplus.aiunit.vision.lh2 r4 = new com.oplus.aiunit.vision.lh2
            r4.<init>()
            r7.m = r4
            com.oplus.aiunit.vision.ebi r4 = new com.oplus.aiunit.vision.ebi
            r4.<init>(r7)
            long r7 = java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.j35 r9 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0079, all -> 0x0077
            java.lang.Object r4 = r9.c(r4)     // Catch: Exception -> 0x0079, all -> 0x0077
            java.util.List r4 = (java.util.List) r4     // Catch: Exception -> 0x0079, all -> 0x0077
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r12)
            com.oplus.aiunit.vision.xn.c(r7, r9, r6, r1)
            goto L_0x0088
        L_0x0077:
            r10 = move-exception
            goto L_0x00a6
        L_0x0079:
            r4 = move-exception
            java.lang.String r9 = "[matchFileNameFromLocalMedia], failed to match!"
            com.oplus.aiunit.vision.kg8.o(r6, r9, r4)     // Catch: all -> 0x0077
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r12)
            com.oplus.aiunit.vision.xn.c(r7, r4, r6, r1)
        L_0x0087:
            r4 = r1
        L_0x0088:
            r12 = r4
            java.util.Collection r12 = (java.util.Collection) r12
            if (r12 == 0) goto L_0x0093
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x0094
        L_0x0093:
            r5 = 1
        L_0x0094:
            if (r5 != 0) goto L_0x009b
            r12 = 16384(0x4000, float:2.2959E-41)
            r11.d(r12, r10, r4)
        L_0x009b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "[assemble] costTime:"
            r10.<init>(r12)
            com.oplus.aiunit.vision.xn.c(r2, r10, r0, r1)
            return r11
        L_0x00a6:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r12)
            com.oplus.aiunit.vision.kg8 r12 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.xn.c(r7, r11, r6, r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dv7.a(com.oplus.aiunit.vision.gsk, com.oplus.aiunit.vision.djj):com.oplus.aiunit.vision.gsk");
    }
}
