package com.oplus.aiunit.vision;

/* compiled from: LogExt.kt */
/* loaded from: classes12.dex */
public final class ozb implements ukj {
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(kotlin.jvm.functions.Function1 r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof com.oplus.aiunit.vision.nzb
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.oplus.aiunit.vision.nzb r0 = (com.oplus.aiunit.vision.nzb) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.nzb r0 = new com.oplus.aiunit.vision.nzb
            r0.<init>(r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "ms"
            java.lang.String r4 = ": cost time: "
            r5 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 != r5) goto L_0x0039
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: all -> 0x0037
            goto L_0x0059
        L_0x0037:
            r11 = move-exception
            goto L_0x0074
        L_0x0039:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0041:
            kotlin.ResultKt.throwOnFailure(r11)
            long r6 = java.lang.System.currentTimeMillis()
            r0.L$0 = r9     // Catch: all -> 0x0070
            r0.L$1 = r10     // Catch: all -> 0x0070
            r0.J$0 = r6     // Catch: all -> 0x0070
            r0.label = r5     // Catch: all -> 0x0070
            java.lang.Object r11 = r8.invoke(r0)     // Catch: all -> 0x0070
            if (r11 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r0 = r9
            r8 = r6
        L_0x0059:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r10 = com.oplus.aiunit.vision.zm7.b(r10, r4)
            long r1 = r1 - r8
            r10.append(r1)
            r10.append(r3)
            java.lang.String r8 = r10.toString()
            com.oplus.aiunit.vision.cj0.c(r0, r8)
            return r11
        L_0x0070:
            r8 = move-exception
            r11 = r8
            r0 = r9
            r8 = r6
        L_0x0074:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r10 = com.oplus.aiunit.vision.zm7.b(r10, r4)
            long r1 = r1 - r8
            r10.append(r1)
            r10.append(r3)
            java.lang.String r8 = r10.toString()
            com.oplus.aiunit.vision.cj0.c(r0, r8)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ozb.b(kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00f8, code lost:
        if (r7 != null) goto L_0x00fa;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0079  */
    @Override // com.oplus.aiunit.vision.ukj
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.gsk a(com.oplus.aiunit.vision.gsk r13, com.oplus.aiunit.vision.djj r14) {
        /*
        // Method dump skipped, instructions count: 294
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ozb.a(com.oplus.aiunit.vision.gsk, com.oplus.aiunit.vision.djj):com.oplus.aiunit.vision.gsk");
    }
}
