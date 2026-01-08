package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: SlidingShowPhotoPagerAdapter.kt */
/* loaded from: classes10.dex */
public final class ztk extends zmg {
    public final SlidingShowViewModel b;
    public final /* synthetic */ auk c;

    /* compiled from: SlidingShowPhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ztk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ztk ztk) {
            super(1);
            this.this$0 = ztk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.e(i);
        }
    }

    /* compiled from: SlidingShowPhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ztk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ztk ztk) {
            super(1);
            this.this$0 = ztk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            this.this$0.f13059a.a(umg.INSTANCE);
        }
    }

    /* compiled from: SlidingShowPhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13134a;

        public c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f13134a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13134a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13134a;
        }

        public final int hashCode() {
            return this.f13134a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13134a.invoke(obj);
        }
    }

    static {
        new ColorDrawable();
    }

    public ztk(SlidingShowViewModel slidingShowViewModel, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(slidingShowViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "viewLifecycleOwner");
        this.b = slidingShowViewModel;
        ouk ouk = slidingShowViewModel.d;
        this.c = ouk.l;
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        ouk.b = aVar;
        slidingShowViewModel.f15514a.observe(lifecycleOwner, new c(new b(this)));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        this.c.a(u22);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final int b() {
        Integer value = this.b.f15514a.getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        this.c.c(bpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        this.c.d(zmh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        this.c.f(z6l);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        this.c.g(gpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        this.c.h(jcl);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        this.c.i(oki);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final void j(int i, boolean z) {
        boolean z2;
        SlidingShowViewModel slidingShowViewModel = this.b;
        vtk vtk = slidingShowViewModel.e;
        if (i < 0) {
            vtk.getClass();
        } else if (i != vtk.c) {
            vtk.c = i;
            vei a2 = vtk.a(i, vtk.f11414a);
            vei vei = vtk.d;
            int i2 = vei.f11210a;
            int i3 = a2.f11210a;
            boolean z3 = true;
            if (i2 == i3 && vei.b == a2.b) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                vtk.d = a2;
                vei vei2 = vtk.e;
                int i4 = vei2.f11210a;
                int i5 = vtk.f11414a;
                if (i3 <= i4 + i5 || a2.b >= vei2.b - i5) {
                    vei a3 = vtk.a(vtk.c, vtk.b);
                    vei vei3 = vtk.e;
                    if (!(vei3.f11210a == a3.f11210a && vei3.b == a3.b)) {
                        z3 = false;
                    }
                    if (!z3) {
                        vtk.e = a3;
                        vtk.l.invoke(a3);
                        if (!vtk.g.a(new vei(RangesKt.coerceAtLeast(a3.f11210a - 32, 0), RangesKt.coerceAtMost(a3.b + 32, vtk.i - 1)))) {
                            vtk.n.invoke(new ytk(vtk, vtk.a(vtk.c, 256), null));
                        }
                        kg8.e("PagingManager", "activeRange: " + a3, null);
                    }
                }
                kg8.e("PagingManager", "visibleRange: " + a2, null);
            }
        }
        slidingShowViewModel.b.setValue(Integer.valueOf(i));
        kg8.e("SlidingShowViewModel", "[onFocusChanged] focus: " + i, null);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i, int i2) {
        this.c.k(i, i2);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        this.c.l(fnh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        this.c.m(c4n);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        this.c.n(bnh);
    }
}
