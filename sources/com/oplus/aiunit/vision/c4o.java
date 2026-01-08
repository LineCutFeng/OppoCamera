package com.oplus.aiunit.vision;

import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.sxk;
import com.oplus.aiunit.vision.tv2;
import com.oplus.gallery.photopager.PhotoPager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: WindowLoadingStrategy.kt */
@SourceDebugExtension({"SMAP\nWindowLoadingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowLoadingStrategy.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowLoadingStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,664:1\n1855#2,2:665\n1855#2,2:667\n1603#2,9:669\n1855#2:678\n1856#2:680\n1612#2:681\n1855#2,2:682\n1045#2:684\n1855#2,2:685\n1#3:679\n1#3:687\n*S KotlinDebug\n*F\n+ 1 WindowLoadingStrategy.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowLoadingStrategy\n*L\n260#1:665,2\n324#1:667,2\n425#1:669,9\n425#1:678\n425#1:680\n425#1:681\n426#1:682,2\n459#1:684\n461#1:685,2\n425#1:679\n*E\n"})
/* loaded from: classes10.dex */
public final class c4o implements cxk {

    /* renamed from: a  reason: collision with root package name */
    public final edl f2644a;
    public final int b;
    public final int c;
    public bxk d;
    public dxk e;
    public gxk f;
    public final LinkedHashSet g;
    public final Lazy h;
    public final tv2<r4o> i;

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public final class a implements tv2.b<r4o> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void a(int i, r4o r4o) {
            r4o r4o2 = r4o;
            Intrinsics.checkNotNullParameter(r4o2, "slot");
            com.oplus.gallery.photopager.d dVar = r4o2.e;
            gxk gxk = null;
            if (dVar == null) {
                n85.c("WindowLoadingStrategy", "[onDestroySlot] StateMachine lost its PhotoSlot, check code !!! position=" + i + ", stateMachine=" + r4o2, null);
                return;
            }
            c4o c4o = c4o.this;
            c4o.g.add(r4o2);
            ((Handler) c4o.h.getValue()).postDelayed(new gp3(2, c4o, r4o2), Integer.valueOf(r4o2.hashCode()), 3000);
            sxk sxk = r4o2.b;
            sxk.f fVar = sxk.f.b;
            if (sxk.compareTo(fVar) > 0) {
                r4o2.e(fVar);
            }
            gxk gxk2 = c4o.f;
            if (gxk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotRefresh");
            } else {
                gxk = gxk2;
            }
            gxk.e(i, dVar);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void b(int i, r4o r4o) {
            r4o r4o2 = r4o;
            Intrinsics.checkNotNullParameter(r4o2, "slot");
            com.oplus.gallery.photopager.d dVar = r4o2.e;
            gxk gxk = null;
            if (dVar == null) {
                n85.c("WindowLoadingStrategy", "[onSlotAttached] StateMachine lost its PhotoSlot, check code !!! position=" + i + ", stateMachine=" + r4o2, null);
                return;
            }
            gxk gxk2 = c4o.this.f;
            if (gxk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotRefresh");
            } else {
                gxk = gxk2;
            }
            gxk.b(i, dVar);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final r4o c(int i) {
            c4o c4o = c4o.this;
            c4o.getClass();
            n85.b("WindowLoadingStrategy", new h4o(i));
            c4o.f2644a.b();
            r4o r4o = new r4o(2, false);
            gxk gxk = null;
            if (c4o.e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotLookup");
            }
            bxk bxk = c4o.d;
            if (bxk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotLoadingProxy");
                bxk = null;
            }
            r4o.f = bxk;
            gxk gxk2 = c4o.f;
            if (gxk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotRefresh");
            } else {
                gxk = gxk2;
            }
            r4o.e = gxk.c();
            r4o.h = new i4o(c4o);
            return r4o;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tv2.b
        public final void d(int i, r4o r4o) {
            r4o r4o2 = r4o;
            Intrinsics.checkNotNullParameter(r4o2, "slot");
            com.oplus.gallery.photopager.d dVar = r4o2.e;
            gxk gxk = null;
            if (dVar == null) {
                n85.c("WindowLoadingStrategy", "[onSlotDetached] StateMachine lost its PhotoSlot, check code !!! position=" + i + ", stateMachine=" + r4o2, null);
                return;
            }
            gxk gxk2 = c4o.this.f;
            if (gxk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotRefresh");
            } else {
                gxk = gxk2;
            }
            gxk.a(i, dVar);
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2646a;

        static {
            int[] iArr = new int[yxk.values().length];
            try {
                iArr[yxk.DEPEND_ON_DATA_DIRTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yxk.DEPEND_ON_CONTENT_DIRTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yxk.DEPEND_ON_CALCULATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2646a = iArr;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ r4o $stateMachine;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, r4o r4o) {
            super(0);
            this.$position = i;
            this.$stateMachine = r4o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doDestroyStateMachine] start destroy, position=" + this.$position + ", stateMachine=" + this.$stateMachine;
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WindowLoadingStrategy.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowLoadingStrategy\n*L\n1#1,328:1\n459#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class e<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c4o f2647a;

        public e(c4o c4o) {
            this.f2647a = c4o;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            c4o c4o = this.f2647a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - c4o.i.b)), Integer.valueOf(Math.abs(((Number) t2).intValue() - c4o.i.b)));
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ c4o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(c4o c4o) {
            super(0);
            this.this$0 = c4o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doUpdateSlotStates] slidingWindow=(" + this.this$0.i + ')';
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<Integer, CharSequence> {
        final /* synthetic */ c4o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(c4o c4o) {
            super(1);
            this.this$0 = c4o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final CharSequence invoke(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(": ");
            sb.append(this.this$0.i.get(Integer.valueOf(i)));
            sb.append(' ');
            sb.append(i == this.this$0.i.b ? "◀" : "");
            return sb.toString();
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $slotCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$slotCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyDataSetChanged] slotCount=" + this.$slotCount;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Lifecycle.Event $lifecycleEvent;
        final /* synthetic */ Lifecycle.State $lifecycleState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Lifecycle.State state, Lifecycle.Event event) {
            super(0);
            this.$lifecycleState = state;
            this.$lifecycleEvent = event;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyLifeCycleChanged] lifecycleState=" + this.$lifecycleState + ", lifecycleEvent=" + this.$lifecycleEvent;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$focusSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotFocusChanged] focusSlot=" + this.$focusSlot;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ IntRange $notifyRange;
        final /* synthetic */ int $slot;
        final /* synthetic */ c4o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i, int i2, c4o c4o, IntRange intRange) {
            super(0);
            this.$slot = i;
            this.$count = i2;
            this.this$0 = c4o;
            this.$notifyRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotInvalidated] slot=" + this.$slot + ", count=" + this.$count + ", window=" + this.this$0.i.i() + ", notifyRange=" + this.$notifyRange;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i, int i2) {
            super(0);
            this.$slot = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsInserted] slot=" + this.$slot + ", count=" + this.$count;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromSlot;
        final /* synthetic */ int $toSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i, int i2) {
            super(0);
            this.$fromSlot = i;
            this.$toSlot = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsMoved] fromSlot=" + this.$fromSlot + ", toSlot=" + this.$toSlot;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, int i2) {
            super(0);
            this.$slot = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsRemoved] slot=" + this.$slot + ", count=" + this.$count;
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotsUpdateEventsFinished]";
        }
    }

    /* compiled from: WindowLoadingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ r4o $stateMachine;
        final /* synthetic */ sxk $targetState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i, sxk sxk, r4o r4o) {
            super(0);
            this.$position = i;
            this.$targetState = sxk;
            this.$stateMachine = r4o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[transferSlotToExpectState] position: " + this.$position + ", targetState=" + this.$targetState + ", stateMachine=" + this.$stateMachine;
        }
    }

    public c4o() {
        this(null, 0, 7);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void a(Lifecycle.State state, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(state, "lifecycleState");
        Intrinsics.checkNotNullParameter(event, "lifecycleEvent");
        n85.b("WindowLoadingStrategy", new i(state, event));
        this.f2644a.a(state, event);
        o(yxk.DEPEND_ON_CALCULATING);
        if (event == Lifecycle.Event.ON_DESTROY) {
            ((Handler) this.h.getValue()).removeCallbacksAndMessages(null);
            LinkedHashSet<r4o> linkedHashSet = this.g;
            for (r4o r4o : linkedHashSet) {
                com.oplus.gallery.photopager.d dVar = r4o.e;
                if (dVar != null) {
                    n(dVar.b, r4o);
                }
            }
            linkedHashSet.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void b(int i2) {
        n85.b("WindowLoadingStrategy", new j(i2));
        tv2<r4o> tv2 = this.i;
        tv2.d(i2);
        dxk dxk = this.e;
        if (dxk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotLookup");
            dxk = null;
        }
        int a2 = dxk.a() - 1;
        if (a2 != tv2.f12735a) {
            tv2.c(a2);
        }
        o(yxk.DEPEND_ON_CALCULATING);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void c() {
        dxk dxk = this.e;
        if (dxk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotLookup");
            dxk = null;
        }
        int a2 = dxk.a();
        n85.b("WindowLoadingStrategy", new h(a2));
        this.i.c(a2 - 1);
        o(yxk.DEPEND_ON_DATA_DIRTY);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void d() {
        n85.b("WindowLoadingStrategy", o.INSTANCE);
        tv2<r4o> tv2 = this.i;
        if (tv2.b < 0) {
            n85.b("WindowLoadingStrategy", new g4o(this));
            tv2.d(0);
        }
        dxk dxk = this.e;
        if (dxk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotLookup");
            dxk = null;
        }
        int a2 = dxk.a() - 1;
        if (a2 != tv2.f12735a) {
            tv2.c(a2);
        }
        o(yxk.DEPEND_ON_CALCULATING);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void detach() {
        this.d = yfj.f12543a;
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void e(int i2, int i3) {
        n85.b("WindowLoadingStrategy", new m(i2, i3));
        this.i.o(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void f(int i2, int i3) {
        IntRange intRange;
        IntRange intRange2 = new IntRange(i2, (i2 + i3) - 1);
        IntRange i4 = this.i.i();
        Intrinsics.checkNotNullParameter(i4, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        int max = Math.max(i4.getFirst(), intRange2.getFirst());
        int min = Math.min(i4.getLast(), intRange2.getLast());
        if (max <= min) {
            intRange = new IntRange(max, min);
        } else {
            intRange = IntRange.Companion.getEMPTY();
        }
        n85.b("WindowLoadingStrategy", new k(i2, i3, this, intRange));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            m(((IntIterator) it).nextInt());
        }
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void g(int i2) {
        r4o r4o = this.i.get(Integer.valueOf(i2));
        if (r4o != null) {
            r4o.g(sxk.c.b);
            n85.b("WindowStateMachine", new b5o(r4o));
            p(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final int h() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void i(bxk bxk, PhotoPager.f fVar, PhotoPager.g gVar) {
        Intrinsics.checkNotNullParameter(bxk, "slotLoadingProxy");
        Intrinsics.checkNotNullParameter(fVar, "slotLookup");
        Intrinsics.checkNotNullParameter(gVar, "slotRefresh");
        this.d = bxk;
        this.e = fVar;
        this.f = gVar;
        tv2<r4o> tv2 = this.i;
        IntRange i2 = tv2.i();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = i2.iterator();
        while (it.hasNext()) {
            r4o r4o = tv2.get(Integer.valueOf(((IntIterator) it).nextInt()));
            if (r4o != null) {
                arrayList.add(r4o);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            r4o r4o2 = (r4o) it2.next();
            bxk bxk2 = this.d;
            if (bxk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotLoadingProxy");
                bxk2 = null;
            }
            r4o2.f = bxk2;
        }
        o(yxk.DEPEND_ON_DATA_DIRTY);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void j(int i2, int i3) {
        n85.b("WindowLoadingStrategy", new l(i2, i3));
        this.i.m(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void k(int i2, int i3) {
        n85.b("WindowLoadingStrategy", new n(i2, i3));
        this.i.p(i2, i3);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final String l() {
        IntRange i2 = this.i.i();
        String lineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(lineSeparator, "lineSeparator()");
        return CollectionsKt___CollectionsKt.joinToString$default(i2, lineSeparator, null, null, 0, null, new g(this), 30, null);
    }

    @Override // com.oplus.aiunit.vision.cxk
    public final void m(int i2) {
        r4o r4o = this.i.get(Integer.valueOf(i2));
        if (r4o != null) {
            r4o.g(sxk.b.b);
            n85.b("WindowStateMachine", new a5o(r4o));
            p(i2);
        }
    }

    @MainThread
    public final void n(int i2, r4o r4o) {
        if (n85.f7485a.c) {
            n85.b("WindowLoadingStrategy", new c(i2, r4o));
        }
        d dVar = new d(r4o, i2, this);
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        r4o.g = dVar;
        r4o.e(sxk.c.b);
    }

    public final void o(yxk yxk) {
        IntRange i2 = this.i.i();
        n85.b("WindowLoadingStrategy", new f(this));
        if (!i2.isEmpty()) {
            bxk bxk = this.d;
            if (bxk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotLoadingProxy");
                bxk = null;
            }
            bxk.k(i2.getFirst(), i2.getLast());
            for (Number number : CollectionsKt.sortedWith(i2, new e(this))) {
                int intValue = number.intValue();
                int i3 = b.f2646a[yxk.ordinal()];
                if (i3 == 1) {
                    g(intValue);
                } else if (i3 == 2) {
                    m(intValue);
                } else if (i3 == 3) {
                    p(intValue);
                }
            }
        }
    }

    public final void p(int i2) {
        Integer valueOf = Integer.valueOf(i2);
        tv2<r4o> tv2 = this.i;
        r4o r4o = tv2.get(valueOf);
        if (r4o == null) {
            n85.f("WindowLoadingStrategy", "[transferSlotToExpectState] What happened! state machine not found in position(" + i2 + "), check code!!!", null);
            return;
        }
        sxk c2 = this.f2644a.c(i2 - tv2.b, this.b / 2, this.c / 2);
        if (n85.f7485a.c) {
            n85.e("WindowLoadingStrategy", new p(i2, c2, r4o));
        }
        r4o.e(c2);
    }

    public c4o(h5o h5o, int i2, int i3) {
        h5o = (i3 & 1) != 0 ? new h5o() : h5o;
        int i4 = (i3 & 2) != 0 ? 1 : 0;
        i2 = (i3 & 4) != 0 ? 7 : i2;
        Intrinsics.checkNotNullParameter(h5o, "strategyLookup");
        this.f2644a = h5o;
        this.b = i4;
        this.c = i2;
        this.g = new LinkedHashSet();
        this.h = LazyKt.lazy(j4o.INSTANCE);
        this.i = new tv2<>(i2 / 2, new a());
    }

    /* compiled from: WindowLoadingStrategy.kt */
    @SourceDebugExtension({"SMAP\nWindowLoadingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowLoadingStrategy.kt\ncom/oplus/gallery/photopager/strategy/windowstrategy/WindowLoadingStrategy$doDestroyStateMachine$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,664:1\n1#2:665\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<r4o, Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ r4o $stateMachine;
        final /* synthetic */ c4o this$0;

        /* compiled from: WindowLoadingStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ r4o $stateMachine;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, r4o r4o) {
                super(0);
                this.$position = i;
                this.$stateMachine = r4o;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doDestroyStateMachine] really destroy, position=" + this.$position + ", stateMachine=" + this.$stateMachine;
            }
        }

        /* compiled from: WindowLoadingStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<r4o, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final void invoke(r4o r4o) {
                Intrinsics.checkNotNullParameter(r4o, "it");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(r4o r4o) {
                invoke(r4o);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(r4o r4o, int i, c4o c4o) {
            super(1);
            this.$stateMachine = r4o;
            this.$position = i;
            this.this$0 = c4o;
        }

        public final void invoke(r4o r4o) {
            Intrinsics.checkNotNullParameter(r4o, "it");
            if (n85.f7485a.c) {
                n85.b("WindowLoadingStrategy", new a(this.$position, this.$stateMachine));
            }
            r4o r4o2 = this.$stateMachine;
            b bVar = b.INSTANCE;
            r4o2.getClass();
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            r4o2.g = bVar;
            com.oplus.gallery.photopager.d dVar = this.$stateMachine.e;
            if (dVar != null) {
                gxk gxk = this.this$0.f;
                if (gxk == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("slotRefresh");
                    gxk = null;
                }
                gxk.d(dVar);
            }
            this.$stateMachine.e = null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(r4o r4o) {
            invoke(r4o);
            return Unit.INSTANCE;
        }
    }
}
