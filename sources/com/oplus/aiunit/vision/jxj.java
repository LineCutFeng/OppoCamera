package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectBatchChain.kt */
/* loaded from: classes9.dex */
public final class jxj extends kz1<pz1> {

    /* compiled from: SeniorSelectBatchChain.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDataToNextBatch. nothing update.";
        }
    }

    /* compiled from: SeniorSelectBatchChain.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<cq1> $allNotScannedInfo;
        final /* synthetic */ List<cq1> $allScannedInfo;
        final /* synthetic */ List<cyj> $notScannedNodeList;
        final /* synthetic */ List<cyj> $scannedNodeList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<cyj> list, List<cyj> list2, List<cq1> list3, List<cq1> list4) {
            super(0);
            this.$notScannedNodeList = list;
            this.$scannedNodeList = list2;
            this.$allNotScannedInfo = list3;
            this.$allScannedInfo = list4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateDataToNextBatch. notScannedNodeSize=");
            nd5.a(this.$notScannedNodeList, sb, ", scannedNodeSize=");
            nd5.a(this.$scannedNodeList, sb, ", notScannedItemSize=");
            nd5.a(this.$allNotScannedInfo, sb, ", scannedItemSize=");
            return dic.a(this.$allScannedInfo, sb);
        }
    }

    public jxj() {
        rbe rbe = new rbe();
        gbd gbd = new gbd();
        this.f6552a = gbd;
        gbd.f6552a = rbe;
        rbe.f6552a = gbd;
        g();
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final pz1 b() {
        return new pz1(0);
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean e() {
        kz1<T> kz1 = this.f6552a;
        if (kz1 == 0 || !kz1.e()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean f() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final void g() {
        ArrayList arrayList;
        qxj.f9206a.getClass();
        StringBuilder sb = new StringBuilder(" SELECT ");
        sb.append((CharSequence) m65.P(null, cyj.e));
        sb.append(" FROM local_media");
        StringBuilder sb2 = new StringBuilder(" WHERE ");
        kxj kxj = kxj.INSTANCE;
        sb2.append(w07.e(kxj));
        sb.append(sb2.toString());
        sb.append(" AND ");
        sb.append((CharSequence) y4h.a(false, null, 0, 7));
        sb.append(" GROUP BY day ORDER BY day DESC ");
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        ArrayList d = qxj.d(sb3);
        if (d.isEmpty()) {
            kg8.i("SeniorSelectBatchChain", a.INSTANCE, 2);
            return;
        }
        StringBuilder sb4 = new StringBuilder(" SELECT ");
        sb4.append((CharSequence) m65.P(null, bua.c()));
        sb4.append(" FROM local_media");
        sb4.append(" WHERE " + w07.e(kxj));
        sb4.append(" AND ");
        sb4.append((CharSequence) y4h.a(false, null, 0, 7));
        sb4.append(" ORDER BY datetaken DESC ");
        uwj uwj = uwj.f11008a;
        String sb5 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        uwj.getClass();
        ArrayList c = uwj.c(sb5);
        String str = ((cyj) d.get(0)).f3046a;
        String str2 = ((cyj) d.get(d.size() - 1)).f3046a;
        Intrinsics.checkNotNullParameter(str2, "startDate");
        Intrinsics.checkNotNullParameter(str, "endDate");
        StringBuilder sb6 = new StringBuilder(" SELECT ");
        sb6.append((CharSequence) m65.P(null, cyj.d));
        sb6.append(" FROM senior_media INNER JOIN local_media ON senior_media._data = local_media._data WHERE ");
        mxj mxj = mxj.INSTANCE;
        sb6.append(w07.e(mxj));
        sb6.append(" AND ");
        sb6.append((CharSequence) y4h.a(false, null, 0, 7));
        sb6.append(" AND ");
        sb6.append((CharSequence) vxb.d(Integer.parseInt(str2), Integer.parseInt(str)));
        sb6.append(" GROUP BY day ORDER BY day DESC ");
        String sb7 = sb6.toString();
        Intrinsics.checkNotNullExpressionValue(sb7, "toString(...)");
        ArrayList d2 = qxj.d(sb7);
        if (!d2.isEmpty()) {
            Intrinsics.checkNotNullParameter(str2, "startDate");
            Intrinsics.checkNotNullParameter(str, "endDate");
            StringBuilder sb8 = new StringBuilder(" SELECT ");
            sb8.append((CharSequence) m65.P("local_media", bua.c()));
            sb8.append(" FROM senior_media INNER JOIN local_media ON senior_media._data = local_media._data");
            sb8.append(" WHERE " + w07.e(mxj));
            sb8.append(" AND ");
            sb8.append((CharSequence) y4h.a(false, null, 0, 7));
            sb8.append(" AND ");
            sb8.append((CharSequence) vxb.d(Integer.parseInt(str2), Integer.parseInt(str)));
            sb8.append(" ORDER BY datetaken DESC ");
            String sb9 = sb8.toString();
            Intrinsics.checkNotNullExpressionValue(sb9, "toString(...)");
            arrayList = uwj.c(sb9);
        } else {
            arrayList = new ArrayList();
        }
        kg8.i("SeniorSelectBatchChain", new b(d, d2, c, arrayList), 2);
        kz1<T> kz1 = this.f6552a;
        if (kz1 != 0) {
            Intrinsics.checkNotNullParameter(d, "notScannedNodes");
            Intrinsics.checkNotNullParameter(d2, "scannedNodes");
            kz1.b = d;
            kz1.c = d2;
            Intrinsics.checkNotNullParameter(c, "notScannedInfo");
            Intrinsics.checkNotNullParameter(arrayList, "scannedInfo");
            kz1.d = c;
            kz1.e = arrayList;
        }
    }
}
