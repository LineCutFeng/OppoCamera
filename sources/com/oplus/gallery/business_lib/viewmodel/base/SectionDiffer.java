package com.oplus.gallery.business_lib.viewmodel.base;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.aiunit.vision.b6n;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.po1;
import com.oplus.aiunit.vision.w65;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: SectionDiffer.kt */
@SourceDebugExtension({"SMAP\nSectionDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/SectionDiffer\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n17#2,6:154\n1855#3,2:160\n*S KotlinDebug\n*F\n+ 1 SectionDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/SectionDiffer\n*L\n58#1:154,6\n80#1:160,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SectionDiffer<T> extends po1<DiffUpdateEventListener> {

    /* renamed from: a  reason: collision with root package name */
    public final int f13736a;
    public final int b;
    public final int c;
    public final int d = 108;
    public final DiffUpdateEventListener e;

    /* compiled from: SectionDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $consume;
        final /* synthetic */ SectionDiffer<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SectionDiffer<T> sectionDiffer, long j) {
            super(0);
            this.this$0 = sectionDiffer;
            this.$consume = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateDiff: " + this.this$0.e + ", consume=" + this.$consume;
        }
    }

    public SectionDiffer(int i, int i2, IntRange intRange, int i3, int i4) {
        Intrinsics.checkNotNullParameter(intRange, "visibleRange");
        this.f13736a = i;
        this.b = i3;
        this.c = i4;
        this.e = new DiffUpdateEventListener(i2, intRange);
    }

    @Override // com.oplus.aiunit.vision.po1
    public final void a(DiffUtil.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "diffCallback");
        long currentTimeMillis = System.currentTimeMillis();
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(callback);
        Intrinsics.checkNotNullExpressionValue(calculateDiff, "calculateDiff(...)");
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        DiffUpdateEventListener diffUpdateEventListener = this.e;
        calculateDiff.dispatchUpdatesTo(diffUpdateEventListener);
        kg8.c("SectionDiffer", 3, new a(this, currentTimeMillis2));
        kg8.c("SectionDiffer", 3, new a(diffUpdateEventListener));
        if (diffUpdateEventListener.d > this.d) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = diffUpdateEventListener.f13731a;
            Iterator it = arrayList2.iterator();
            int i = 0;
            while (it.hasNext()) {
                b6n b6n = (b6n) it.next();
                Operation operation = b6n.f2232a;
                if (operation == Operation.REMOVE) {
                    arrayList.add(b6n);
                } else if (operation == Operation.INSERT) {
                    i += b6n.d;
                }
            }
            arrayList2.removeAll(arrayList);
            IntRange intRange = diffUpdateEventListener.b;
            int first = intRange.getFirst();
            int i2 = this.f13736a;
            int i3 = first - i2;
            int k = (i2 * 2) + w65.k(intRange);
            int i4 = this.c;
            int i5 = this.b;
            int coerceAtLeast = RangesKt.coerceAtLeast(i4 - i5, 0) + i;
            if (k < coerceAtLeast && i5 < intRange.getLast()) {
                i3 = RangesKt.coerceAtLeast((intRange.getLast() - coerceAtLeast) + 1, 0);
                k = coerceAtLeast;
            }
            arrayList2.add(new b6n(Operation.REMOVE, i3, -1, k));
        }
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback' to match base method */
    @Override // com.oplus.aiunit.vision.po1
    public final DiffUpdateEventListener c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.po1
    public final String d() {
        return "SectionDiffer";
    }

    /* compiled from: SectionDiffer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/SectionDiffer$DiffUpdateEventListener;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class DiffUpdateEventListener extends BaseDiffUpdateEventCallback {
        public final IntRange b;
        public final int c;
        public int d;

        public DiffUpdateEventListener() {
            this(-1, IntRange.Companion.getEMPTY());
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
        public final String a() {
            return "DiffUpdateListener";
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
        public final b6n b(int i, int i2) {
            int i3 = i + this.c;
            return new b6n(Operation.CHANGE, i3, i3, i2);
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
        public final b6n c(int i, int i2) {
            return new b6n(Operation.INSERT, -1, i + this.c, i2);
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
        public final b6n d(int i, int i2) {
            int i3 = this.c;
            return new b6n(Operation.MOVE, i + i3, i2 + i3, -1);
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
        public final b6n e(int i, int i2) {
            boolean z;
            int i3 = i + this.c;
            IntRange intRange = this.b;
            if (i3 < intRange.getFirst()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.d = Math.min(i2, intRange.getFirst() - i3) + this.d;
            }
            return new b6n(Operation.REMOVE, i3, -1, i2);
        }

        public DiffUpdateEventListener(int i, IntRange intRange) {
            Intrinsics.checkNotNullParameter(intRange, "visibleRange");
            this.b = intRange;
            this.c = i;
        }
    }
}
