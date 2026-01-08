package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;

/* compiled from: BasePresentation.kt */
@SourceDebugExtension({"SMAP\nBasePresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,522:1\n33#2,3:523\n33#2,3:526\n33#2,3:529\n1855#3,2:532\n*S KotlinDebug\n*F\n+ 1 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n*L\n120#1:523,3\n129#1:526,3\n134#1:529,3\n450#1:532,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class jt1<LAYOUT extends BaseLayouter> implements mae, lae {
    public static final /* synthetic */ KProperty<Object>[] C = {it1.a(jt1.class, "selectModeSpec", "getSelectModeSpec()I", 0), it1.a(jt1.class, "isCheckBoxAnimEnable", "isCheckBoxAnimEnable()Z", 0), it1.a(jt1.class, "isMaskVisible", "isMaskVisible()Z", 0)};
    public int A;
    public final c B;

    /* renamed from: a  reason: collision with root package name */
    public int f6034a;
    public int b;
    public long c;
    public final ArrayList d;
    public final Rect e;
    public final RectF f;
    public final Rect g;
    public boolean h;
    public glb i;
    public int j;
    public mae k;
    public ElementAdapter.b l;
    public a m;
    public qna n;
    public TimelineView.k o;
    public TimelineView p;
    public ybm q;
    public LAYOUT r;
    public final String s;
    public boolean t;
    public gnh u;
    public final d v;
    public final e w;
    public final f x;
    public boolean y;
    public boolean z;

    /* compiled from: BasePresentation.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void b(jt1<?> jt1);
    }

    /* compiled from: BasePresentation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutComplete: Fragment is in background, skip scroll operations";
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n121#2,2:74\n123#2,2:78\n1855#3,2:76\n*S KotlinDebug\n*F\n+ 1 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n*L\n122#1:76,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends ObservableProperty<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jt1 f6036a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Integer num, jt1 jt1) {
            super(num);
            this.f6036a = jt1;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            int intValue = num2.intValue();
            int intValue2 = num.intValue();
            jt1 jt1 = this.f6036a;
            if (jt1.L() && intValue2 != intValue) {
                Iterator it = jt1.d.iterator();
                while (it.hasNext()) {
                    ((m7l) it.next()).a(intValue);
                }
                jt1.C();
            }
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n130#2,2:74\n132#2:78\n1855#3,2:76\n*S KotlinDebug\n*F\n+ 1 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n*L\n131#1:76,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jt1 f6037a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Boolean bool, jt1 jt1) {
            super(bool);
            this.f6037a = jt1;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue) {
                Iterator it = this.f6037a.d.iterator();
                while (it.hasNext()) {
                    ((m7l) it.next()).d(booleanValue);
                }
            }
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n135#2,2:74\n137#2,2:77\n139#2,2:80\n1855#3:76\n1856#3:79\n*S KotlinDebug\n*F\n+ 1 BasePresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/BasePresentation\n*L\n136#1:76\n136#1:79\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jt1 f6038a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Boolean bool, jt1 jt1) {
            super(bool);
            this.f6038a = jt1;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue) {
                jt1 jt1 = this.f6038a;
                Iterator it = jt1.d.iterator();
                while (it.hasNext()) {
                    ((m7l) it.next()).c(booleanValue);
                }
                jt1.o().postInvalidate();
            }
        }
    }

    public jt1() {
        this(0);
    }

    public static int g(jt1 jt1, int i, int i2, boolean z, int i3) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        return ((Number) jt1.i().r(i, i2, null, false, z).getSecond()).intValue();
    }

    public abstract void A();

    public abstract qna D(jt1<?> jt1, int i, int i2);

    public void E(boolean z) {
        i().E = z;
    }

    /* JADX INFO: finally extract failed */
    public final void F() {
        if (this.c / TextUtil.ONE_DAY != System.currentTimeMillis() / TextUtil.ONE_DAY) {
            ybm n = n();
            ReentrantReadWriteLock.ReadLock readLock = n.h.readLock();
            readLock.lock();
            try {
                for (gam gam : n.b) {
                    gam.c(true, false);
                }
                Unit unit = Unit.INSTANCE;
                readLock.unlock();
                this.c = SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    public int G() {
        return i().S() - i().A;
    }

    public final void H(boolean z) {
        this.w.setValue(this, C[1], Boolean.valueOf(z));
    }

    public final void I(int i, int i2) {
        LAYOUT i3 = i();
        if (i3.j != i || i3.k != i2) {
            boolean z = i3.z();
            boolean y = i3.y();
            i3.j = i;
            i3.k = i2;
            if (z) {
                i3.a(i3.T(), true);
            } else if (y) {
                i3.a(i3.S(), true);
            } else {
                i3.a(0, false);
            }
        }
    }

    public void J(boolean z) {
        if (this.t != z) {
            this.t = z;
            i().V(z);
        }
    }

    public boolean K() {
        return this instanceof PickedDayPresentation;
    }

    public boolean L() {
        return this instanceof PickedDayPresentation;
    }

    public void N(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        this.i = glb;
        LAYOUT i = i();
        i.getClass();
        Intrinsics.checkNotNullParameter(glb, "<set-?>");
        i.d = glb;
    }

    /* JADX INFO: finally extract failed */
    public void O(List<gam> list, mi5 mi5) {
        int i;
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        LAYOUT i2 = i();
        i2.getClass();
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        kg8.i(i2.v(), new vq1(list), 2);
        ReentrantReadWriteLock reentrantReadWriteLock = i2.r;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        r4 = false;
        boolean z = false;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        ArrayList arrayList = i2.q;
        try {
            arrayList.clear();
            arrayList.addAll(list);
            for (int i4 = 0; i4 < i; i4++) {
                readLock.lock();
            }
            writeLock.unlock();
            if (this.f6034a <= 0 || this.b <= 0) {
                String m = m();
                StringBuilder sb = new StringBuilder("updateTimeNodes. skip layout, width = ");
                sb.append(this.f6034a);
                sb.append(", height = ");
                d3c.a(sb, this.b, m, null);
                return;
            }
            if (K() && mi5 != null) {
                z = true;
            }
            BaseLayouter.H(i(), this.f6034a, this.b, z, 0, 24);
        } catch (Throwable th) {
            for (int i5 = 0; i5 < i; i5++) {
                readLock.lock();
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.lae
    public void a() {
        boolean z;
        int i;
        a aVar = this.m;
        if (aVar != null) {
            aVar.b(this);
        }
        if (this.p == null || !o().s) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.c(m(), 3, b.INSTANCE);
        } else if (this.y && i().c() > 0) {
            this.y = false;
            if (e01.j().e()) {
                i = i().S();
            } else {
                i = i().T();
            }
            BaseLayouter.U(i(), i);
        } else if (this.z) {
            this.z = false;
            BaseLayouter.U(i(), i().S());
        }
    }

    @Override // com.oplus.aiunit.vision.mae
    public void c(String str, IntRange intRange, IntRange intRange2, IntRange intRange3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        mae mae = this.k;
        if (mae != null) {
            mae.c(str, intRange, intRange2, intRange3, z);
        }
    }

    @Override // com.oplus.aiunit.vision.mae
    public final void d(String str, IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        mae mae = this.k;
        if (mae != null) {
            mae.d(str, intRange, intRange2, intRange3);
        }
    }

    public final void f(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.n != null) {
            y(canvas);
        } else {
            w(canvas);
        }
    }

    public boolean h() {
        return false;
    }

    public final LAYOUT i() {
        LAYOUT layout = this.r;
        if (layout != null) {
            return layout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layouter");
        return null;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this.t;
    }

    public final int l() {
        return this.v.getValue(this, C[0]).intValue();
    }

    public String m() {
        return this.s;
    }

    public final ybm n() {
        ybm ybm = this.q;
        if (ybm != null) {
            return ybm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timelineInfo");
        return null;
    }

    public final TimelineView o() {
        TimelineView timelineView = this.p;
        if (timelineView != null) {
            return timelineView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timelineView");
        return null;
    }

    public final vam p(int i) {
        return n().e(i);
    }

    public final void q(TimelineView timelineView) {
        Intrinsics.checkNotNullParameter(timelineView, "view");
        kg8.e(m(), "initialize", null);
        Intrinsics.checkNotNullParameter(timelineView, "<set-?>");
        this.p = timelineView;
        LAYOUT t = t();
        Intrinsics.checkNotNullParameter(t, "<set-?>");
        this.r = t;
        i().w = this;
        i().y = this;
        i().V(k());
        o().g(this.B);
        A();
    }

    public boolean r() {
        return false;
    }

    public void s() {
        String m = m();
        kg8.e(m, "onBackground. visibleItem:" + i().p + ", visibleNode=" + i().n, null);
    }

    public abstract LAYOUT t();

    public final String toString() {
        return this.i.f4628a;
    }

    public void v() {
        kg8.e(m(), "onDestroy", null);
        i().w = null;
        i().y = null;
        i().x = null;
        TimelineView o = o();
        o.getClass();
        c cVar = this.B;
        Intrinsics.checkNotNullParameter(cVar, "listener");
        o.e0.remove(cVar);
    }

    public abstract void w(Canvas canvas);

    public void x(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public abstract void y(Canvas canvas);

    public void z() {
        String m = m();
        kg8.e(m, "onForeground. visibleItem:" + i().p + ", visibleNode=" + i().n, null);
    }

    public jt1(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        this.c = System.currentTimeMillis();
        this.d = new ArrayList();
        this.e = new Rect();
        this.f = new RectF();
        this.g = new Rect();
        this.i = glb;
        this.j = -1;
        this.s = "TIMELINE." + getClass().getSimpleName() + '#' + glb.f4628a;
        this.t = true;
        Delegates delegates = Delegates.INSTANCE;
        this.v = new d(Integer.valueOf(((Number) rmn.f9540a.getValue()).intValue()), this);
        this.w = new e(Boolean.TRUE, this);
        this.x = new f(Boolean.FALSE, this);
        this.y = true;
        this.A = -1;
        this.B = new c(this);
    }

    public void C() {
    }

    public void M() {
    }

    public void b() {
    }

    public void e() {
    }

    /* compiled from: BasePresentation.kt */
    /* loaded from: classes8.dex */
    public static final class c implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jt1<LAYOUT> f6035a;

        public c(jt1<LAYOUT> jt1) {
            this.f6035a = jt1;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
            boolean z;
            ybm n = this.f6035a.n();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            n.i = z;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
        }
    }

    public /* synthetic */ jt1(int i) {
        this(new glb());
    }

    public void B(TimelineView.k kVar) {
    }

    public void P(int i) {
    }

    public void Q(int i) {
    }

    public void u(mi5 mi5) {
    }
}
