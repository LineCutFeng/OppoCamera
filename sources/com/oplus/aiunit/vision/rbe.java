package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.ErrorCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.LongRange;

/* compiled from: OneDayBatch.kt */
/* loaded from: classes9.dex */
public final class rbe extends kz1<pz1> {

    /* compiled from: OneDayBatch.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ pz1 $this_apply;
        final /* synthetic */ rbe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pz1 pz1, rbe rbe) {
            super(0);
            this.$this_apply = pz1;
            this.this$0 = rbe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getData. No scannedData. ");
            sb.append(this.$this_apply);
            sb.append(", remain=");
            return dic.a(this.this$0.d, sb);
        }
    }

    /* compiled from: OneDayBatch.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ LongRange $dateRange;
        final /* synthetic */ long $nextStartDateTaken;
        final /* synthetic */ List<cq1> $overdueInfo;
        final /* synthetic */ pz1 $this_apply;
        final /* synthetic */ rbe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pz1 pz1, rbe rbe, List<cq1> list, LongRange longRange, long j) {
            super(0);
            this.$this_apply = pz1;
            this.this$0 = rbe;
            this.$overdueInfo = list;
            this.$dateRange = longRange;
            this.$nextStartDateTaken = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getData. ");
            sb.append(this.$this_apply);
            sb.append(", remainSize=");
            nd5.a(this.this$0.e, sb, ", overdueInfoSize=");
            nd5.a(this.$overdueInfo, sb, " dateRange=");
            sb.append(this.$dateRange);
            sb.append(", nextStartDateTaken=");
            sb.append(this.$nextStartDateTaken);
            return sb.toString();
        }
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final pz1 b() {
        long j;
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        List<cq1> list = this.d;
        int size = list.size();
        float f = (float) size;
        int ceil = (int) ((float) Math.ceil((double) (f / ((float) Math.ceil((double) (f / ((float) 200)))))));
        String str2 = "OneDayBatch";
        kg8.e(str2, cfi.a("getSuggestMaxCountInDay suggestMaxCount: ", ceil, ", size: ", size), null);
        arrayList5.addAll(list.subList(0, Integer.min(ceil, size)));
        Pair a2 = kz1.a(arrayList5);
        arrayList3.addAll((Collection) a2.getFirst());
        arrayList4.addAll((Collection) a2.getSecond());
        this.d.removeAll(arrayList5);
        if (this.e.isEmpty()) {
            pz1 pz1 = new pz1(arrayList3, arrayList, arrayList4, arrayList2);
            kg8.i(str2, new a(pz1, this), 2);
            return pz1;
        }
        long j2 = ((cq1) arrayList5.get(0)).e;
        long j3 = ((cq1) q93.a(arrayList5, 1)).e;
        long j4 = (long) ErrorCode.REASON_RD_VIDEO;
        LongRange longRange = new LongRange(j3 - j4, j2 + j4);
        ArrayList arrayList6 = new ArrayList();
        if (this.d.size() > 0) {
            j = this.d.get(0).e + j4;
        } else {
            j = -1;
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator<cq1> it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = str2;
                break;
            }
            cq1 next = it.next();
            if (next.e > j) {
                arrayList7.add(next);
            }
            long first = longRange.getFirst();
            long last = longRange.getLast();
            str = str2;
            long j5 = next.e;
            if (first > j5 || j5 > last) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList6.add(next);
            }
            if (arrayList6.size() > 2000 || (next.e < longRange.getFirst() && next.e < j)) {
                break;
            }
            str2 = str;
            it = it;
        }
        this.e.removeAll(arrayList7);
        Pair a3 = kz1.a(arrayList6);
        arrayList.addAll((Collection) a3.getFirst());
        arrayList2.addAll((Collection) a3.getSecond());
        pz1 pz12 = new pz1(arrayList3, arrayList, arrayList4, arrayList2);
        kg8.i(str, new b(pz12, this, arrayList7, longRange, j), 2);
        return pz12;
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean e() {
        return !this.d.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final boolean f() {
        return !e();
    }

    @Override // com.oplus.aiunit.vision.kz1
    public final void g() {
    }
}
