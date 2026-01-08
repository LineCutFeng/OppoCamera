package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseCacheCleanUpStrategy.kt */
/* loaded from: classes9.dex */
public abstract class qn1 implements d5a {

    /* compiled from: BaseCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tt7 $fileToCheck;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tt7 tt7) {
            super(0);
            this.$fileToCheck = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkNeedCacheCleanUp] cancel cleaning up for " + this.$fileToCheck.z() + ", cause file is forbidden to delete";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0093 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0094 A[RETURN] */
    @Override // com.oplus.aiunit.vision.d5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(com.oplus.aiunit.vision.tt7 r8, long r9, int r11) {
        /*
            r7 = this;
            java.lang.String r0 = "fileToCheck"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.h()
            java.lang.String r0 = r8.f()
            java.lang.String r1 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = com.oplus.aiunit.vision.j21.b()
            boolean r0 = kotlin.text.StringsKt.i(r0, r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001e
            goto L_0x0038
        L_0x001e:
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r8.r()
            long r3 = r3 - r5
            long r3 = java.lang.Math.abs(r3)
            long r5 = r7.f()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x0035
            r0 = r2
            goto L_0x0036
        L_0x0035:
            r0 = r1
        L_0x0036:
            if (r0 == 0) goto L_0x003a
        L_0x0038:
            r0 = r2
            goto L_0x003b
        L_0x003a:
            r0 = r1
        L_0x003b:
            r3 = 2
            if (r0 == 0) goto L_0x004c
            java.lang.String r7 = r7.getTag()
            com.oplus.aiunit.vision.qn1$a r9 = new com.oplus.aiunit.vision.qn1$a
            r9.<init>(r8)
            r8 = 0
            com.oplus.aiunit.vision.kg8.P(r7, r8, r9, r3)
            return r1
        L_0x004c:
            long r4 = r7.e()
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 > 0) goto L_0x005d
            int r9 = r7.g()
            if (r11 <= r9) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            r9 = r1
            goto L_0x005e
        L_0x005d:
            r9 = r2
        L_0x005e:
            if (r9 == 0) goto L_0x0061
            return r2
        L_0x0061:
            boolean r9 = r8.e()
            if (r9 != 0) goto L_0x0074
            java.lang.String r7 = r7.getTag()
            com.oplus.aiunit.vision.rn1 r9 = new com.oplus.aiunit.vision.rn1
            r9.<init>(r8)
            com.oplus.aiunit.vision.kg8.i(r7, r9, r3)
            goto L_0x0090
        L_0x0074:
            long r9 = java.lang.System.currentTimeMillis()
            long r3 = r8.r()
            long r9 = r9 - r3
            long r8 = java.lang.Math.abs(r9)
            long r10 = r7.d()
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 <= 0) goto L_0x008b
            r7 = r2
            goto L_0x008c
        L_0x008b:
            r7 = r1
        L_0x008c:
            if (r7 == 0) goto L_0x0090
            r7 = r2
            goto L_0x0091
        L_0x0090:
            r7 = r1
        L_0x0091:
            if (r7 == 0) goto L_0x0094
            return r2
        L_0x0094:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qn1.a(com.oplus.aiunit.vision.tt7, long, int):boolean");
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final boolean b(tt7 tt7) {
        Intrinsics.checkNotNullParameter(tt7, "fileToCleanUp");
        if (tt7.e()) {
            return tt7.d();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final tt7 c() {
        return i();
    }

    public abstract long d();

    public abstract long e();

    public abstract long f();

    public abstract int g();

    public abstract void h();

    public abstract tt7 i();
}
