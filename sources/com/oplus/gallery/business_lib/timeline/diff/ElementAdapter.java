package com.oplus.gallery.business_lib.timeline.diff;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.fmk;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m07;
import com.oplus.aiunit.vision.mi5;
import com.oplus.aiunit.vision.n07;
import com.oplus.aiunit.vision.okh;
import com.oplus.aiunit.vision.r93;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.znb;
import com.oplus.gallery.business_lib.timeline.diff.ElementHolder;
import com.oplus.gallery.business_lib.timeline.diff.c;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ElementAdapter.kt */
@SourceDebugExtension({"SMAP\nElementAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElementAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/ElementAdapter\n+ 2 ListResult.kt\ncom/oplus/gallery/business_lib/timeline/diff/ListResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,575:1\n42#2,2:576\n55#2:578\n1855#3,2:579\n1855#3,2:581\n1855#3,2:583\n1855#3,2:585\n1855#3,2:587\n1855#3,2:589\n1855#3,2:591\n1855#3,2:593\n1855#3,2:597\n1855#3,2:599\n1855#3,2:601\n1855#3,2:603\n1855#3,2:605\n1855#3,2:607\n1855#3,2:609\n215#4,2:595\n*S KotlinDebug\n*F\n+ 1 ElementAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/ElementAdapter\n*L\n97#1:576,2\n97#1:578\n116#1:579,2\n144#1:581,2\n157#1:583,2\n194#1:585,2\n197#1:587,2\n225#1:589,2\n274#1:591,2\n288#1:593,2\n328#1:597,2\n335#1:599,2\n356#1:601,2\n406#1:603,2\n417#1:605,2\n463#1:607,2\n488#1:609,2\n313#1:595,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class ElementAdapter<T extends ElementHolder> implements c.a<T> {

    /* renamed from: a */
    public final View f13624a;
    public boolean b;
    public final boolean c = true;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public IntRange f;
    public IntRange g;
    public IntRange h;
    public IntRange i;
    public Function1<? super Integer, Unit> j;
    public b k;
    public boolean l;
    public final f m;
    public final c<T> n;

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public final class a implements Comparator<ElementHolder> {
        public static boolean a(ElementHolder elementHolder) {
            int i;
            int i2 = elementHolder.h.f8096a;
            if (i2 == -1 || (i = elementHolder.i.f8096a) == -1 || i2 == i) {
                return false;
            }
            return true;
        }

        @Override // java.util.Comparator
        public final int compare(ElementHolder elementHolder, ElementHolder elementHolder2) {
            ElementHolder elementHolder3 = elementHolder;
            ElementHolder elementHolder4 = elementHolder2;
            Intrinsics.checkNotNullParameter(elementHolder3, "holder1");
            Intrinsics.checkNotNullParameter(elementHolder4, "holder2");
            if (a(elementHolder3) && !a(elementHolder4)) {
                return 1;
            }
            if (!a(elementHolder3) && a(elementHolder4)) {
                return -1;
            }
            int i = elementHolder3.h.f8096a;
            if (i == -1) {
                i = elementHolder3.i.f8096a;
            }
            int i2 = elementHolder4.h.f8096a;
            if (i2 == -1) {
                i2 = elementHolder4.i.f8096a;
            }
            return i2 - i;
        }
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void onFinish();

        void onStart();
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public final class c implements Comparator<ElementHolder> {
        @Override // java.util.Comparator
        public final int compare(ElementHolder elementHolder, ElementHolder elementHolder2) {
            ElementHolder elementHolder3 = elementHolder;
            ElementHolder elementHolder4 = elementHolder2;
            Intrinsics.checkNotNullParameter(elementHolder3, "holder1");
            Intrinsics.checkNotNullParameter(elementHolder4, "holder2");
            int i = elementHolder3.h.f8096a;
            if (i == -1) {
                i = elementHolder3.i.f8096a;
            }
            int i2 = elementHolder4.h.f8096a;
            if (i2 == -1) {
                i2 = elementHolder4.i.f8096a;
            }
            return i - i2;
        }
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ mi5 $diffResult;
        final /* synthetic */ ElementAdapter<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(mi5 mi5, ElementAdapter<T> elementAdapter) {
            super(0);
            this.$diffResult = mi5;
            this.this$0 = elementAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("notifyDataChanged. differ=");
            sb.append(this.$diffResult);
            sb.append(",animEnable=");
            sb.append(this.this$0.c);
            sb.append(",newSize=");
            u4c.b(this.this$0.e, sb, ",itemCount=");
            sb.append(this.this$0.q());
            return sb.toString();
        }
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ ElementAdapter<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ElementAdapter<T> elementAdapter, long j) {
            super(0);
            this.this$0 = elementAdapter;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("notifyDataChanged. ");
            sb.append(this.this$0.n);
            sb.append("，time=");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<T, Unit> {
        final /* synthetic */ ElementAdapter<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ElementAdapter<T> elementAdapter) {
            super(1);
            this.this$0 = elementAdapter;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter$g */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((g) ((ElementHolder) obj));
            return Unit.INSTANCE;
        }

        public final void invoke(T t) {
            Intrinsics.checkNotNullParameter(t, "it");
            this.this$0.w(t);
        }
    }

    public ElementAdapter(TimelineView timelineView, boolean z) {
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        this.f13624a = timelineView;
        this.b = z;
        IntRange.Companion companion = IntRange.Companion;
        this.f = companion.getEMPTY();
        this.g = companion.getEMPTY();
        this.h = companion.getEMPTY();
        this.i = companion.getEMPTY();
        f fVar = new f(new n07(this));
        fVar.c = new d(this);
        this.m = fVar;
        c<T> cVar = new c<>(new m07(this));
        cVar.k = this;
        this.n = cVar;
    }

    public static boolean o(Rect rect, IntRange intRange) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(rect, "<this>");
        Intrinsics.checkNotNullParameter(intRange, "range");
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i = rect.top;
        if (first > i || i > last) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        int first2 = intRange.getFirst();
        int last2 = intRange.getLast();
        int i2 = rect.bottom;
        if (first2 > i2 || i2 > last2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final void A(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "visibleRange");
        Intrinsics.checkNotNullParameter(intRange2, "extendVisibleRange");
        this.h = intRange;
        this.i = intRange2;
        if (!this.l) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = this.d;
            znb znb = new znb();
            znb.f13067a = new Function0<Unit>(arrayList, znb, intRange2) { // from class: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter$updateHolders$$inlined$dropSelf$1
                final /* synthetic */ IntRange $extendVisibleRange$inlined;
                final /* synthetic */ znb $this_apply;
                final /* synthetic */ Iterable $this_dropSelf;

                {
                    this.$this_dropSelf = r1;
                    this.$this_apply = r2;
                    this.$extendVisibleRange$inlined = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    Iterator it = this.$this_dropSelf.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        ElementHolder elementHolder = (ElementHolder) next;
                        int first = this.$extendVisibleRange$inlined.getFirst();
                        int last = this.$extendVisibleRange$inlined.getLast();
                        int i = elementHolder.h.f8096a;
                        boolean z = false;
                        if (!(first <= i && i <= last)) {
                            int first2 = this.$extendVisibleRange$inlined.getFirst();
                            int last2 = this.$extendVisibleRange$inlined.getLast();
                            int i2 = elementHolder.i.f8096a;
                            if (!(first2 <= i2 && i2 <= last2)) {
                                if (!(elementHolder.g != ElementHolder.DiffAnimateState.NONE)) {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            it.remove();
                            Function1<? super T, Unit> function1 = this.$this_apply.b;
                            if (function1 != 0) {
                                function1.invoke(next);
                            }
                        } else {
                            Function1<? super T, Unit> function12 = this.$this_apply.c;
                            if (function12 != 0) {
                                function12.invoke(next);
                            }
                        }
                    }
                }
            };
            f fVar = new f(hashSet, this);
            Intrinsics.checkNotNullParameter(fVar, TrackHelper.KEY_ACTION_NAME);
            znb.c = fVar;
            g gVar = new g(this);
            Intrinsics.checkNotNullParameter(gVar, TrackHelper.KEY_ACTION_NAME);
            znb.b = gVar;
            Function0<Unit> function0 = znb.f13067a;
            if (function0 != null) {
                function0.invoke();
            }
            Iterator<Integer> it = intRange2.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (!hashSet.contains(Integer.valueOf(nextInt))) {
                    T v = v(nextInt);
                    okh okh = v.h;
                    okh.getClass();
                    Rect rect = v.f13625a;
                    Intrinsics.checkNotNullParameter(rect, "rect");
                    okh.f8096a = nextInt;
                    okh.b.set(rect);
                    arrayList.add(v);
                    u(v, v.h.f8096a, false);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B(IntRange intRange, IntRange intRange2, int i) {
        Intrinsics.checkNotNullParameter(intRange, "visibleRange");
        Intrinsics.checkNotNullParameter(intRange2, "extendVisibleRange");
        this.f = this.h;
        this.g = this.i;
        this.h = intRange;
        this.i = intRange2;
        String m = m();
        kg8.e(m, "updateHoldersAfterLayout. visible[" + intRange + "],extend[" + intRange2 + "],lastVisible[" + this.f + "],lastExtend[" + this.g + "],offset[" + i + ']', null);
        ArrayList arrayList = this.e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((ElementHolder) it.next());
        }
        arrayList.clear();
        if (i != 0) {
            t(i);
        }
        Iterator<Integer> it2 = intRange2.iterator();
        while (it2.hasNext()) {
            int nextInt = ((IntIterator) it2).nextInt();
            ElementHolder v = v(nextInt);
            okh okh = v.i;
            okh.getClass();
            Rect rect = v.f13625a;
            Intrinsics.checkNotNullParameter(rect, "rect");
            okh.f8096a = nextInt;
            okh.b.set(rect);
            arrayList.add(v);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void a() {
        kg8.e(m(), "onAllFinished.", null);
        l();
        A(this.h, this.i);
        x();
        b bVar = this.k;
        if (bVar != null) {
            bVar.onFinish();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void c(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ElementHolder elementHolder = (ElementHolder) it.next();
            int i = elementHolder.h.f8096a;
            if (i != -1 && elementHolder != t && i == t.i.f8096a && !this.n.f(elementHolder)) {
                String m = m();
                kg8.e(m, "onInsertFinished. Remove repeat holder:" + elementHolder, null);
                w(elementHolder);
            }
        }
        okh okh = t.h;
        okh okh2 = new okh(okh);
        okh okh3 = t.i;
        okh.a(okh3);
        okh3.a(okh2);
        u(t, t.h.f8096a, true);
        x();
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void d(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        w(t);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void e(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void f(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void g(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void h(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ElementHolder elementHolder = (ElementHolder) it.next();
            int i = elementHolder.h.f8096a;
            if (i != -1 && elementHolder != t && i == t.i.f8096a && !this.n.f(elementHolder)) {
                w(elementHolder);
            }
        }
        okh okh = t.h;
        okh okh2 = t.i;
        okh.a(okh2);
        okh2.f8096a = -1;
        okh2.b.setEmpty();
        u(t, t.h.f8096a, true);
        x();
    }

    public final void k() {
        this.n.d();
        ValueAnimator valueAnimator = this.m.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l() {
        kg8.e(m(), "clear.", null);
        this.e.clear();
        ArrayList arrayList = this.d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((ElementHolder) it.next());
        }
        arrayList.clear();
    }

    public abstract String m();

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n() {
        /*
            r3 = this;
            com.oplus.gallery.business_lib.timeline.diff.c<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> r0 = r3.n
            boolean r0 = r0.e()
            r1 = 1
            if (r0 != 0) goto L_0x0032
            com.oplus.gallery.business_lib.timeline.diff.f r3 = r3.m
            android.animation.ValueAnimator r0 = r3.b
            r2 = 0
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.isStarted()
            if (r0 != r1) goto L_0x0018
            r0 = r1
            goto L_0x0019
        L_0x0018:
            r0 = r2
        L_0x0019:
            if (r0 != 0) goto L_0x002d
            android.animation.ValueAnimator r3 = r3.b
            if (r3 == 0) goto L_0x0027
            boolean r3 = r3.isRunning()
            if (r3 != r1) goto L_0x0027
            r3 = r1
            goto L_0x0028
        L_0x0027:
            r3 = r2
        L_0x0028:
            if (r3 == 0) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r3 = r2
            goto L_0x002e
        L_0x002d:
            r3 = r1
        L_0x002e:
            if (r3 == 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r1 = r2
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.n():boolean");
    }

    public abstract boolean p(T t);

    public abstract int q();

    /* JADX DEBUG: Multi-variable search result rejected for r20v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void r(mi5 mi5) {
        HashMap hashMap;
        long j;
        Comparator comparator;
        b bVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        IntProgression intProgression;
        boolean z5;
        boolean z6;
        Comparator comparator2;
        boolean z7;
        boolean z8;
        boolean z9;
        Intrinsics.checkNotNullParameter(mi5, "diffResult");
        kg8.c(m(), 3, new d(mi5, this));
        if (this.c) {
            ArrayList arrayList = this.e;
            if (!arrayList.isEmpty() || q() == 0) {
                c<T> cVar = this.n;
                cVar.d();
                boolean z10 = mi5.f7193a;
                ArrayList arrayList2 = this.d;
                if (z10) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ElementHolder elementHolder = (ElementHolder) it.next();
                        IntRange intRange = this.h;
                        int first = intRange.getFirst();
                        int last = intRange.getLast();
                        int i = elementHolder.h.f8096a;
                        if (first > i || i > last) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            IntRange intRange2 = this.f;
                            int first2 = intRange2.getFirst();
                            int last2 = intRange2.getLast();
                            int i2 = elementHolder.h.f8096a;
                            if (first2 > i2 || i2 > last2) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (z9) {
                            }
                        }
                        okh okh = elementHolder.i;
                        okh.f8096a = -1;
                        okh.b.setEmpty();
                        cVar.c(elementHolder);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ElementHolder elementHolder2 = (ElementHolder) it2.next();
                        IntRange intRange3 = this.h;
                        int first3 = intRange3.getFirst();
                        int last3 = intRange3.getLast();
                        int i3 = elementHolder2.i.f8096a;
                        if (first3 > i3 || i3 > last3) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z7) {
                            u(elementHolder2, i3, false);
                            cVar.a(elementHolder2);
                            arrayList2.add(elementHolder2);
                        }
                    }
                    arrayList.clear();
                    if (this.b) {
                        comparator2 = new c();
                    } else {
                        comparator2 = new a();
                    }
                    CollectionsKt.sortWith(arrayList2, comparator2);
                    x();
                    kg8.e(m(), "refreshAllWithAnim. " + cVar, null);
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ElementHolder elementHolder3 = (ElementHolder) it3.next();
                    int i4 = elementHolder3.h.f8096a;
                    if (i4 != -1) {
                        hashMap2.put(Integer.valueOf(i4), elementHolder3);
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    ElementHolder elementHolder4 = (ElementHolder) it4.next();
                    int i5 = elementHolder4.i.f8096a;
                    if (i5 != -1) {
                        hashMap3.put(Integer.valueOf(i5), elementHolder4);
                    }
                }
                Iterator it5 = mi5.c.iterator();
                while (it5.hasNext()) {
                    r93 r93 = (r93) it5.next();
                    ElementHolder elementHolder5 = (ElementHolder) hashMap2.get(Integer.valueOf(r93.b));
                    if (elementHolder5 != null) {
                        Intrinsics.checkNotNull(elementHolder5);
                        okh okh2 = elementHolder5.i;
                        okh2.f8096a = -1;
                        okh2.b.setEmpty();
                        hashMap2.remove(Integer.valueOf(r93.b));
                        IntRange intRange4 = this.h;
                        int first4 = intRange4.getFirst();
                        int last4 = intRange4.getLast();
                        int i6 = r93.b;
                        if (first4 > i6 || i6 > last4) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (!z5) {
                            IntRange intRange5 = this.f;
                            int first5 = intRange5.getFirst();
                            int last5 = intRange5.getLast();
                            int i7 = r93.b;
                            if (first5 > i7 || i7 > last5) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z6 && i7 < q()) {
                            }
                        }
                        cVar.c(elementHolder5);
                    }
                }
                Function1<? super Integer, Unit> function1 = this.j;
                ArrayList arrayList3 = mi5.d;
                if (function1 != null) {
                    if (this.b) {
                        intProgression = RangesKt.downTo(this.f.getLast() - 1, this.f.getFirst());
                    } else {
                        intProgression = this.f;
                    }
                    kg8.e(m(), "notifyDataChanged. searchRange=" + intProgression, null);
                    int first6 = intProgression.getFirst();
                    int last6 = intProgression.getLast();
                    int step = intProgression.getStep();
                    if ((step > 0 && first6 <= last6) || (step < 0 && last6 <= first6)) {
                        loop5: while (true) {
                            if (hashMap2.containsKey(Integer.valueOf(first6))) {
                                Object obj = hashMap2.get(Integer.valueOf(first6));
                                Intrinsics.checkNotNull(obj);
                                if (p((ElementHolder) obj)) {
                                    for (Iterator it6 = arrayList3.iterator(); it6.hasNext(); it6 = it6) {
                                        r93 r932 = (r93) it6.next();
                                        if (r932.b == first6) {
                                            ElementHolder elementHolder6 = (ElementHolder) hashMap3.get(Integer.valueOf(r932.c));
                                            if (elementHolder6 != null) {
                                                Intrinsics.checkNotNull(elementHolder6);
                                                Rect rect = elementHolder6.f13625a;
                                                int i8 = rect.top - ((ElementHolder) MapsKt.getValue(hashMap2, Integer.valueOf(first6))).h.b.top;
                                                String m = m();
                                                j = currentTimeMillis;
                                                hashMap = hashMap2;
                                                StringBuilder a2 = bl2.a("notifyDataChanged. offset=", i8, ", index=", first6, ", changeElement=");
                                                a2.append(r932);
                                                a2.append(", visible=");
                                                a2.append(this.f);
                                                kg8.e(m, a2.toString(), null);
                                                if (this.b || rect.top > this.f13624a.getHeight()) {
                                                    function1.invoke(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                    }
                                    break loop5;
                                }
                            }
                            hashMap = hashMap2;
                            j = currentTimeMillis;
                            if (first6 == last6) {
                                break;
                            }
                            first6 += step;
                            currentTimeMillis = j;
                            hashMap2 = hashMap;
                        }
                    }
                }
                hashMap = hashMap2;
                j = currentTimeMillis;
                Iterator it7 = mi5.b.iterator();
                while (it7.hasNext()) {
                    r93 r933 = (r93) it7.next();
                    ElementHolder elementHolder7 = (ElementHolder) hashMap3.get(Integer.valueOf(r933.c));
                    if (elementHolder7 != null) {
                        Intrinsics.checkNotNull(elementHolder7);
                        int i9 = r933.c;
                        u(elementHolder7, i9, false);
                        arrayList2.add(elementHolder7);
                        arrayList.remove(elementHolder7);
                        hashMap3.remove(Integer.valueOf(i9));
                        IntRange intRange6 = this.h;
                        int first7 = intRange6.getFirst();
                        int last7 = intRange6.getLast();
                        if (first7 > i9 || i9 > last7) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            cVar.a(elementHolder7);
                        }
                    }
                }
                Iterator it8 = arrayList3.iterator();
                while (it8.hasNext()) {
                    r93 r934 = (r93) it8.next();
                    IntRange intRange7 = this.f;
                    int first8 = intRange7.getFirst();
                    int last8 = intRange7.getLast();
                    int i10 = r934.b;
                    if (first8 > i10 || i10 > last8) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    int i11 = r934.c;
                    if (!z2) {
                        IntRange intRange8 = this.h;
                        int first9 = intRange8.getFirst();
                        int last9 = intRange8.getLast();
                        if (first9 > i11 || i11 > last9) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                        }
                    }
                    ElementHolder elementHolder8 = (ElementHolder) hashMap.get(Integer.valueOf(r934.b));
                    ElementHolder elementHolder9 = (ElementHolder) hashMap3.get(Integer.valueOf(i11));
                    hashMap.remove(Integer.valueOf(r934.b));
                    hashMap3.remove(Integer.valueOf(i11));
                    if (elementHolder8 == null && elementHolder9 != null) {
                        u(elementHolder9, elementHolder9.i.f8096a, false);
                        cVar.a(elementHolder9);
                        arrayList2.add(elementHolder9);
                        arrayList.remove(elementHolder9);
                    } else if (elementHolder8 != null && elementHolder9 == null) {
                        cVar.c(elementHolder8);
                    } else if (!(elementHolder8 == null || elementHolder9 == null || !(p(elementHolder8) || p(elementHolder9)))) {
                        elementHolder8.i.a(elementHolder9.i);
                        cVar.b(elementHolder8);
                        arrayList.remove(elementHolder9);
                    }
                    hashMap = hashMap;
                }
                for (Map.Entry entry : hashMap3.entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    ElementHolder elementHolder10 = (ElementHolder) entry.getValue();
                    if (!cVar.f(elementHolder10)) {
                        IntRange intRange9 = this.h;
                        int first10 = intRange9.getFirst();
                        if (intValue > intRange9.getLast() || first10 > intValue) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z || mi5.b()) {
                            if (hashMap.containsKey(Integer.valueOf(intValue))) {
                                ElementHolder elementHolder11 = (ElementHolder) MapsKt.getValue(hashMap, Integer.valueOf(intValue));
                                Rect rect2 = elementHolder11.h.b;
                                okh okh3 = elementHolder10.i;
                                if (!Intrinsics.areEqual(rect2, okh3.b)) {
                                    elementHolder11.i.a(okh3);
                                    cVar.b(elementHolder11);
                                    arrayList.remove(elementHolder10);
                                }
                            }
                        }
                    }
                }
                A(this.h, this.i);
                if (cVar.e() && (bVar = this.k) != null) {
                    bVar.onStart();
                }
                if (this.b) {
                    comparator = new c();
                } else {
                    comparator = new a();
                }
                CollectionsKt.sortWith(arrayList2, comparator);
                kg8.c(m(), 3, new e(this, j));
                mi5.a();
                x();
                return;
            }
        }
        A(this.h, this.i);
        x();
    }

    public final void t(int i) {
        sum.a("offsetHolders. offset=", i, m(), null);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ElementHolder elementHolder = (ElementHolder) it.next();
            elementHolder.h.b.offset(0, i);
            elementHolder.i.b.offset(0, i);
            elementHolder.f13625a.offset(0, i);
        }
    }

    public abstract void u(T t, int i, boolean z);

    public abstract T v(int i);

    public void w(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        okh okh = t.h;
        okh.f8096a = -1;
        okh.b.setEmpty();
        okh okh2 = t.i;
        okh2.f8096a = -1;
        okh2.b.setEmpty();
        ValueAnimator valueAnimator = t.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f13624a.post(new s3o(valueAnimator, 5));
        }
    }

    public final void x() {
        View view = this.f13624a;
        view.invalidate();
        view.postOnAnimation(new fmk(this, 3));
    }

    public final void y() {
        c<T> cVar = this.n;
        if (cVar.e()) {
            Iterator it = cVar.j.iterator();
            while (it.hasNext()) {
                ValueAnimator valueAnimator = ((ElementHolder) it.next()).j;
                if (valueAnimator != null) {
                    valueAnimator.reverse();
                }
            }
        }
    }

    public final boolean z(T t) {
        boolean z;
        Intrinsics.checkNotNullParameter(t, "holder");
        if (!t.a(this.h) || !t.a(this.f)) {
            return false;
        }
        if (t.g != ElementHolder.DiffAnimateState.NONE) {
            z = true;
        } else {
            z = false;
        }
        if (z || t.c) {
            return false;
        }
        return true;
    }

    /* compiled from: ElementAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<T, Unit> {
        final /* synthetic */ HashSet<Integer> $existedSet;
        final /* synthetic */ ElementAdapter<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(HashSet<Integer> hashSet, ElementAdapter<T> elementAdapter) {
            super(1);
            this.$existedSet = hashSet;
            this.this$0 = elementAdapter;
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(T r6) {
            /*
                r5 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.oplus.gallery.business_lib.timeline.diff.ElementHolder$DiffAnimateState r0 = r6.g
                com.oplus.gallery.business_lib.timeline.diff.ElementHolder$DiffAnimateState r1 = com.oplus.gallery.business_lib.timeline.diff.ElementHolder.DiffAnimateState.INSERT
                r2 = 0
                r3 = 1
                if (r0 != r1) goto L_0x000f
                r1 = r3
                goto L_0x0010
            L_0x000f:
                r1 = r2
            L_0x0010:
                com.oplus.aiunit.vision.okh r4 = r6.h
                if (r1 != 0) goto L_0x002a
                com.oplus.gallery.business_lib.timeline.diff.ElementHolder$DiffAnimateState r1 = com.oplus.gallery.business_lib.timeline.diff.ElementHolder.DiffAnimateState.MOVE
                if (r0 != r1) goto L_0x001a
                r0 = r3
                goto L_0x001b
            L_0x001a:
                r0 = r2
            L_0x001b:
                if (r0 == 0) goto L_0x001e
                goto L_0x002a
            L_0x001e:
                java.util.HashSet<java.lang.Integer> r0 = r5.$existedSet
                int r1 = r4.f8096a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.add(r1)
                goto L_0x0037
            L_0x002a:
                java.util.HashSet<java.lang.Integer> r0 = r5.$existedSet
                com.oplus.aiunit.vision.okh r1 = r6.i
                int r1 = r1.f8096a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.add(r1)
            L_0x0037:
                com.oplus.gallery.business_lib.timeline.diff.ElementHolder$DiffAnimateState r0 = r6.g
                com.oplus.gallery.business_lib.timeline.diff.ElementHolder$DiffAnimateState r1 = com.oplus.gallery.business_lib.timeline.diff.ElementHolder.DiffAnimateState.NONE
                if (r0 == r1) goto L_0x003e
                r2 = r3
            L_0x003e:
                if (r2 != 0) goto L_0x0047
                com.oplus.gallery.business_lib.timeline.diff.ElementAdapter<T> r5 = r5.this$0
                int r0 = r4.f8096a
                r5.u(r6, r0, r3)
            L_0x0047:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.f.invoke(com.oplus.gallery.business_lib.timeline.diff.ElementHolder):void");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.timeline.diff.ElementAdapter$f */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((f) ((ElementHolder) obj));
            return Unit.INSTANCE;
        }
    }
}
