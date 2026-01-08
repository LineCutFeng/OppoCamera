package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import com.oplus.andes.photos.kit.monitor.DumpStage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiModalResponseFilter.kt */
@SourceDebugExtension({"SMAP\nMultiModalResponseFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/MultiModalResponseFilter\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n17#2,6:415\n17#2,6:421\n1855#3,2:427\n1549#3:430\n1620#3,3:431\n1855#3,2:434\n766#3:436\n857#3,2:437\n766#3:439\n857#3,2:440\n1549#3:442\n1620#3,3:443\n1855#3,2:446\n1855#3,2:448\n766#3:450\n857#3,2:451\n1#4:429\n*S KotlinDebug\n*F\n+ 1 MultiModalResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/MultiModalResponseFilter\n*L\n52#1:415,6\n63#1:421,6\n90#1:427,2\n145#1:430\n145#1:431,3\n153#1:434,2\n222#1:436\n222#1:437,2\n230#1:439\n230#1:440,2\n301#1:442\n301#1:443,3\n348#1:446,2\n351#1:448,2\n376#1:450\n376#1:451,2\n*E\n"})
/* loaded from: classes7.dex */
public final class gcd implements gka<acd> {
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0109, code lost:
        r7 = r6.readLine().trim().split(",");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0116, code lost:
        if (r7.length == r9) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x011d, code lost:
        r8 = new java.util.ArrayList();
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0123, code lost:
        if (r11 >= r9) goto L_0x0135;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0125, code lost:
        r8.add(java.lang.Float.valueOf(java.lang.Float.parseFloat(r7[r11])));
        r11 = r11 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0135, code lost:
        r3.f5592a.add(r10);
        r3.b.add(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x013f, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x015c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x006c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gcd() {
        /*
        // Method dump skipped, instructions count: 356
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gcd.<init>():void");
    }

    @Override // com.oplus.aiunit.vision.gka
    public final int a() {
        return 1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.ev1, com.oplus.aiunit.vision.bbi] */
    @Override // com.oplus.aiunit.vision.gka
    public final void b(acd acd, bbi bbi) {
        acd acd2 = acd;
        Intrinsics.checkNotNullParameter(acd2, "response");
        long currentTimeMillis = System.currentTimeMillis();
        int size = acd2.d.size();
        long currentTimeMillis2 = System.currentTimeMillis();
        int i = ng1.f7584a;
        DumpStage dumpStage = DumpStage.FILTER;
        ng1.b(dumpStage, v83.a(acd.class.getSimpleName(), "(", acd2.b, ")"), "filterByThresholdAndOcrTextLen", new ccd(this, acd2, bbi));
        int size2 = acd2.d.size();
        String d = yzb.d(System.currentTimeMillis() - currentTimeMillis2);
        StringBuilder a2 = bl2.a("[filter][filterByThresholdAndOcrTextLen] mDataList.size: ", size, " -> ", size2, ", ");
        a2.append(d);
        yzb.a("MultiModalResponseFilter", a2.toString());
        int size3 = acd2.d.size();
        long currentTimeMillis3 = System.currentTimeMillis();
        if (bbi == null) {
            yzb.h("MultiModalResponseFilter", "[filterByQueryScene] No need filter: parseData == null.");
        } else if (bbi.i(4)) {
            ng1.b(dumpStage, v83.a(acd.class.getSimpleName(), "(", acd2.b, ")"), "filterByQueryScene=TYPE_ID_CARD", new ecd(acd2, bbi));
        }
        int size4 = acd2.d.size();
        String d2 = yzb.d(System.currentTimeMillis() - currentTimeMillis3);
        StringBuilder a3 = bl2.a("[filter][filterByQueryScene] mDataList.size: ", size3, " -> ", size4, ", ");
        a3.append(d2);
        yzb.a("MultiModalResponseFilter", a3.toString());
        String f = yzb.f(currentTimeMillis);
        yzb.a("MultiModalResponseFilter", "[filter] " + f + ", response: " + acd2);
        Lazy<yjj> lazy = yjj.b;
        StringBuilder sb = new StringBuilder("[filter] response: ");
        sb.append(acd2);
        yjj.b.a().b(c4j.c, d9l.c, q8l.c, System.currentTimeMillis() - currentTimeMillis, sb.toString());
    }

    public final float c(float f) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f <= 0.05f) {
            return 1.0f;
        }
        return 1.0f + ((float) Math.pow((double) Math.min(f * ((float) 2), 1.0f), (double) 1.585f));
    }

    public final boolean d(bbi bbi, xt0 xt0, float f, float f2, float f3, float f4) {
        nyc nyc;
        boolean z;
        f5l f5l;
        if (bbi == null || (f5l = bbi.d) == null) {
            nyc = null;
        } else {
            nyc = f5l.a(xt0.f12256a);
        }
        if (nyc == null || !nyc.c(256)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float b = nyc.b(0.0f, 16) / f;
            float b2 = nyc.b(0.0f, 256) / f2;
            if ((c(b2 - 1.0f) * b2 * 1.1f) + (c(b - 1.0f) * b) >= f3) {
                return true;
            }
        } else if (xt0.h >= f4) {
            return true;
        }
        return false;
    }
}
