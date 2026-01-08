package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class epi extends zoi {
    public final tt7 j = new tt7(this.h).n();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public epi(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        super(wni, arrayList, arrayList2, z, str);
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFiles");
        Intrinsics.checkNotNullParameter(str, "filePath");
    }

    @Override // com.oplus.aiunit.vision.zoi
    public final tt7 b() {
        tt7 n;
        tt7 n2 = new tt7(this.h).n();
        if (n2 == null || (n = n2.n()) == null) {
            return null;
        }
        return n.n();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r1 != false) goto L_0x0020;
     */
    @Override // com.oplus.aiunit.vision.zoi, java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r7 = this;
            super.run()
            com.oplus.aiunit.vision.tt7 r0 = r7.j
            java.lang.String r1 = "cshotFolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r1 = r0.p()
            if (r1 == 0) goto L_0x0056
            com.oplus.aiunit.vision.tt7[] r1 = r0.u()
            r2 = 1
            if (r1 == 0) goto L_0x0020
            int r1 = r1.length
            r3 = 0
            if (r1 != 0) goto L_0x001d
            r1 = r2
            goto L_0x001e
        L_0x001d:
            r1 = r3
        L_0x001e:
            if (r1 == 0) goto L_0x0021
        L_0x0020:
            r3 = r2
        L_0x0021:
            if (r3 == 0) goto L_0x0056
            java.lang.String r1 = r0.f()
            boolean r0 = r0.d()
            r3 = 3
            if (r0 != 0) goto L_0x0037
            com.oplus.aiunit.vision.dpi r0 = com.oplus.aiunit.vision.dpi.INSTANCE
            r4 = 4
            java.lang.String r5 = "ReleaseCShotHelper"
            r6 = 0
            com.oplus.aiunit.vision.kg8.s(r5, r3, r6, r0, r4)
        L_0x0037:
            com.oplus.aiunit.vision.ld5$a r0 = new com.oplus.aiunit.vision.ld5$a
            r0.<init>()
            r0.f6623a = r3
            r0.b = r2
            java.lang.String r7 = r7.i
            r0.d = r7
            java.lang.String r7 = "_data = ?"
            r0.f = r7
            java.lang.String[] r7 = new java.lang.String[]{r1}
            r0.g = r7
            com.oplus.aiunit.vision.ld5 r7 = new com.oplus.aiunit.vision.ld5
            r7.<init>(r0)
            r7.a()
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.epi.run():void");
    }
}
