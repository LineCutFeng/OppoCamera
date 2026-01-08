package com.oplus.gallery.business_lib.timeline.viewmodel;

import androidx.recyclerview.widget.DiffUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mi5;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nkd;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.t93;
import com.oplus.aiunit.vision.ux1;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.ybm;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: DiffTimeReloadTask.kt */
@SourceDebugExtension({"SMAP\nDiffTimeReloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiffTimeReloadTask.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/DiffTimeReloadTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,354:1\n1#2:355\n1855#3,2:356\n1855#3,2:358\n1855#3,2:360\n1855#3,2:362\n1855#3,2:364\n1855#3,2:366\n1855#3,2:370\n1855#3,2:372\n1855#3,2:374\n1855#3,2:376\n13309#4,2:368\n*S KotlinDebug\n*F\n+ 1 DiffTimeReloadTask.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/DiffTimeReloadTask\n*L\n119#1:356,2\n146#1:358,2\n164#1:360,2\n223#1:362,2\n229#1:364,2\n244#1:366,2\n272#1:370,2\n291#1:372,2\n311#1:374,2\n344#1:376,2\n265#1:368,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class c extends g {
    public final boolean r;
    public final String s;
    public int t;
    public IntRange u;
    public IntRange v;
    public IntRange w;
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public mi5 z;

    /* compiled from: DiffTimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isEqual;
        final /* synthetic */ List<gam> $newTimeNodes;
        final /* synthetic */ List<gam> $timeNodes;
        final /* synthetic */ c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<gam> list, List<gam> list2, boolean z, c cVar) {
            super(0);
            this.$timeNodes = list;
            this.$newTimeNodes = list2;
            this.$isEqual = z;
            this.this$0 = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("reloadTimeNodes, oldSize:");
            nd5.a(this.$timeNodes, sb, ", newSize:");
            nd5.a(this.$newTimeNodes, sb, ", same:");
            sb.append(this.$isEqual);
            sb.append(" isUpdate:");
            sb.append(this.this$0.k.n);
            sb.append(" reloadVersion:");
            sb.append(this.this$0.n.f2743a);
            sb.append(" supportDiff:");
            sb.append(this.this$0.r);
            sb.append(" reloadInfo.totalCount:");
            sb.append(this.this$0.n.e);
            sb.append(" timelineInfo.totalSize():");
            sb.append(this.this$0.k.n());
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, ybm ybm, afi afi, ux1 ux1, cdm cdm, boolean z) {
        super(str, ybm, afi, ux1, cdm);
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(ybm, "timelineInfo");
        Intrinsics.checkNotNullParameter(afi, "rangeInfo");
        Intrinsics.checkNotNullParameter(ux1, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(cdm, "reloadInfo");
        this.r = z;
        this.s = "TIMELINE.DiffTimeReloadTask#".concat(str);
        IntRange.Companion companion = IntRange.Companion;
        this.u = companion.getEMPTY();
        this.v = companion.getEMPTY();
        this.w = companion.getEMPTY();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final int o() {
        ybm ybm = this.k;
        if (ybm.e) {
            return ybm.f12487a.h;
        }
        return ybm.f12487a.j;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public String p() {
        return this.s;
    }

    /* JADX WARNING: Removed duplicated region for block: B:161:0x04b3  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x04c0  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x04c5  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x04c9  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x04df  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x0522 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0522 A[ADDED_TO_REGION, SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(long r18) {
        /*
        // Method dump skipped, instructions count: 1424
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.c.r(long):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final void t() {
        super.t();
        if (this.r) {
            this.t = this.n.e;
            afi afi = this.l;
            this.u = afi.f1913a;
            this.v = afi.b;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public boolean u() {
        mi5 mi5;
        nkd nkd;
        ybm ybm;
        List<gam> list;
        ReentrantReadWriteLock.ReadLock readLock;
        int i;
        ReentrantReadWriteLock.WriteLock writeLock;
        int i2;
        boolean z;
        this.m.reload();
        ybm ybm2 = this.k;
        x8j x8j = ybm2.f12487a;
        List<gam> h = ybm2.h();
        List<gam> h2 = this.m.h(x8j.b);
        boolean x = x(h2, h);
        if (rfm.f9454a) {
            kg8.c(p(), 3, new a(h, h2, x, this));
        }
        int i3 = 0;
        try {
            if (x) {
                if (this.n.f2743a == -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && this.k.n != -1) {
                    return !x;
                }
            }
            list.clear();
            list.addAll(h2);
            ybm.n = h2.size();
            Unit unit = Unit.INSTANCE;
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            this.k.g = true;
            g.a aVar = this.p;
            if (aVar != null) {
                if (nkd != null) {
                    mi5 = nkd.f7629a;
                }
                aVar.x(this, h2, mi5);
            }
            return !x;
        } catch (Throwable th) {
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            throw th;
        }
        mi5 = null;
        if (!this.r || x) {
            nkd = null;
        } else {
            nkd = new nkd();
            synchronized (nkd) {
                Intrinsics.checkNotNullParameter(h, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
                Intrinsics.checkNotNullParameter(h2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
                long currentTimeMillis = System.currentTimeMillis();
                nkd.b.clear();
                nkd.b.addAll(h);
                nkd.c.clear();
                nkd.c.addAll(h2);
                kg8.e("TIMELINE.NodeDiffer", "calculateDiff oldSize: " + nkd.b.size() + ", newSize: " + nkd.c.size(), null);
                DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new nkd.a(nkd));
                Intrinsics.checkNotNullExpressionValue(calculateDiff, "calculateDiff(...)");
                nkd.f7629a.a();
                calculateDiff.dispatchUpdatesTo(new nkd.b(nkd));
                int i4 = 0;
                for (Object obj : nkd.d) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int intValue = ((Number) obj).intValue();
                    if (intValue == -2) {
                        nkd.f7629a.b.add(new t93(((gam) nkd.c.get(i4)).f4497a, 0, i4, 2));
                    } else if (i4 != intValue) {
                        nkd.f7629a.d.add(new t93(((gam) nkd.c.get(i4)).f4497a, intValue, i4));
                    }
                    i4 = i5;
                }
                kg8.e("TIMELINE.NodeDiffer", "calculateDiff, time: " + (System.currentTimeMillis() - currentTimeMillis) + ", " + nkd, null);
            }
        }
        if (x8j.o) {
            int i6 = 0;
            for (gam gam : h2) {
                int k = w65.k(gam.e) / x8j.u;
                if (w65.k(gam.e) % x8j.u > 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                int i7 = k + i2 + i6;
                IntRange until = RangesKt.until(i6, i7);
                Intrinsics.checkNotNullParameter(until, "<set-?>");
                gam.f = until;
                i6 = i7;
            }
        }
        ybm = this.k;
        list = ybm.b;
        Intrinsics.checkNotNullParameter(h2, "timeNodes");
        ReentrantReadWriteLock reentrantReadWriteLock = ybm.h;
        readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i8 = 0; i8 < i; i8++) {
            readLock.unlock();
        }
        writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final boolean v(long j) {
        int i;
        boolean u = u();
        boolean z = rfm.f9454a;
        boolean z2 = this.r;
        if (z) {
            String p = p();
            StringBuilder b = nx9.b("reloadTimeNodes completed. supportDiff=", z2, ", timeNodesChanged=", u, ", ");
            b.append(this);
            kg8.b(p, 3, b.toString());
        }
        if (z2 && u) {
            cdm cdm = this.n;
            cdm.getClass();
            afi afi = this.l;
            Intrinsics.checkNotNullParameter(afi, "rangeInfo");
            if (w65.j(afi.b)) {
                i = -1;
            } else {
                i = cdm.a(afi.b, j);
            }
            cdm.c = i;
            this.k.e = true;
        }
        return u;
    }

    public final ArrayList w(IntRange intRange, IntRange intRange2) {
        ArrayList arrayList = new ArrayList();
        if (Math.max(intRange.getFirst(), intRange2.getFirst()) <= Math.min(intRange.getLast(), intRange2.getLast())) {
            arrayList.add(new vei(Math.min(intRange.getFirst(), intRange2.getFirst()), Math.max(intRange.getLast(), intRange2.getLast())));
        } else if (intRange.getLast() < intRange2.getFirst()) {
            arrayList.add(new vei(intRange.getFirst(), intRange.getLast()));
            arrayList.add(new vei(intRange2.getFirst(), intRange2.getLast()));
        } else if (intRange2.getLast() < intRange.getFirst()) {
            arrayList.add(new vei(intRange2.getFirst(), intRange2.getLast()));
            arrayList.add(new vei(intRange.getFirst(), intRange.getLast()));
        } else {
            String p = p();
            kg8.l(p, 3, "getUnionRange, range error, old" + intRange + ", new" + intRange2, null);
        }
        return arrayList;
    }

    public boolean x(List<gam> list, List<gam> list2) {
        Intrinsics.checkNotNullParameter(list, "newTimeNodes");
        Intrinsics.checkNotNullParameter(list2, "timeNodes");
        Intrinsics.checkNotNullParameter(list, "first");
        Intrinsics.checkNotNullParameter(list2, "last");
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= size) {
                return true;
            }
            gam gam = list.get(i);
            gam gam2 = list2.get(i);
            gam.getClass();
            if (gam2 == null || !(gam == gam2 || (Intrinsics.areEqual(gam.f4497a, gam2.f4497a) && gam.b == gam2.b && gam.c == gam2.c && Intrinsics.areEqual(gam.d, gam2.d) && Intrinsics.areEqual(gam.e, gam2.e) && gam.j == gam2.j && gam.m == gam2.m && gam.k == gam2.k))) {
                z = false;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }
}
