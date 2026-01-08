package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.md7;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiRecall.java */
/* loaded from: classes7.dex */
public final class ycd {

    /* renamed from: a  reason: collision with root package name */
    public x3j f12495a;
    public hbi b;
    public v0b c;
    public hcd d;
    public final t5l e;
    public hvd f;
    public a23 g;
    public final ArrayList h;
    public final md7 i = md7.a.f7140a;

    public ycd(wbd wbd, nn5 nn5, t5l t5l, avd avd, q03 q03, ofb ofb) {
        lo4 lo4;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.e = t5l;
        int i = pq4.f8611a.B;
        pma pma = t5l.f10222a;
        Intrinsics.checkNotNullParameter(pma, "sqliteAbility");
        yzb.a("CompositeStrategyFactory", "[createCompositeStrategy] strategyType: " + i);
        if (i == 0) {
            lo4 = new lbd();
        } else if (i == 1) {
            lo4 = new lce();
        } else if (i == 2) {
            lo4 = new mce();
        } else if (i != 3) {
            lo4 = new lbd();
        } else {
            lo4 = new rp0(pma);
        }
        this.f12495a = new x3j(lo4);
        ljj ljj = new ljj();
        gcd gcd = new gcd();
        ArrayList arrayList2 = ljj.f6801a;
        arrayList2.add(gcd);
        arrayList2.add(new r0b());
        arrayList2.add(new p5l());
        arrayList2.add(new gvd());
        arrayList2.add(new y13());
        this.b = new hbi(ljj);
        if (wbd != null) {
            hcd hcd = new hcd(wbd);
            this.d = hcd;
            arrayList.add(hcd);
        }
        if (nn5 != null) {
            v0b v0b = new v0b(nn5);
            this.c = v0b;
            v0b.d = ofb;
            arrayList.add(v0b);
        }
        arrayList.add(t5l);
        if (avd != null) {
            hvd hvd = new hvd(avd);
            this.f = hvd;
            arrayList.add(hvd);
        }
        if (q03 != null) {
            a23 a23 = new a23(q03, t5l.f10222a);
            this.g = a23;
            arrayList.add(a23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v12. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r0v14. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r1v29. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r1v34. Raw type applied. Possible types: java.util.List, java.util.List<T> */
    /* JADX DEBUG: Type inference failed for r1v35. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r1v40. Raw type applied. Possible types: java.util.List, java.util.List<T> */
    /* JADX DEBUG: Type inference failed for r1v41. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r9v20. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r11v17. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r10v25. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r12v23. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r12v28. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r14v18. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r1v60. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r4v13. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX DEBUG: Type inference failed for r3v37. Raw type applied. Possible types: java.util.List<T>, java.util.List */
    /* JADX WARN: Type inference failed for: r3v28, types: [com.oplus.aiunit.vision.dv1, S extends com.oplus.aiunit.vision.dv1] */
    /* JADX WARN: Type inference failed for: r11v56 */
    /* JADX WARN: Type inference failed for: r6v27, types: [S extends com.oplus.aiunit.vision.dv1] */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x068d  */
    /* JADX WARNING: Removed duplicated region for block: B:374:0x06d9 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.andes.photos.kit.search.data.a a(com.oplus.aiunit.vision.q9i r36, com.oplus.aiunit.vision.bbi r37) {
        /*
        // Method dump skipped, instructions count: 2959
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ycd.a(com.oplus.aiunit.vision.q9i, com.oplus.aiunit.vision.bbi):com.oplus.andes.photos.kit.search.data.a");
    }
}
