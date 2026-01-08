package com.oplus.gallery.foundation.ui.split;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.cvj;
import com.oplus.aiunit.vision.d4l;
import com.oplus.aiunit.vision.dvj;
import com.oplus.aiunit.vision.e4l;
import com.oplus.aiunit.vision.fvj;
import com.oplus.aiunit.vision.hlg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tdd;
import com.oplus.aiunit.vision.vt;
import com.oplus.gallery.foundation.ui.split.SelfSplitter$activityMultiWindowAllowanceObserver$2;
import com.oplus.gallery.foundation.ui.split.b;
import com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelfSplitter.kt */
@SourceDebugExtension({"SMAP\nSelfSplitter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfSplitter.kt\ncom/oplus/gallery/foundation/ui/split/SelfSplitter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final ComponentActivity f14014a;
    public final Function1<d4l, Unit> b;
    public boolean c;
    public final cvj d;
    public final Lazy e = LazyKt.lazy(new Function0<SelfSplitter$activityMultiWindowAllowanceObserver$2.AnonymousClass1>() { // from class: com.oplus.gallery.foundation.ui.split.SelfSplitter$activityMultiWindowAllowanceObserver$2
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            a aVar = a.this;
            if (!aVar.a(aVar.f14014a)) {
                return null;
            }
            final a aVar2 = a.this;
            return new ActivityMultiWindowAllowanceObserverWrapper() { // from class: com.oplus.gallery.foundation.ui.split.SelfSplitter$activityMultiWindowAllowanceObserver$2.1

                /* compiled from: SelfSplitter.kt */
                /* renamed from: com.oplus.gallery.foundation.ui.split.SelfSplitter$activityMultiWindowAllowanceObserver$2$1$a */
                /* loaded from: classes9.dex */
                public static final class a extends Lambda implements Function0<String> {
                    final /* synthetic */ d4l $it;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public a(d4l d4l) {
                        super(0);
                        this.$it = d4l;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "onMultiWindowAllowanceChanged allowance allowMoveToSplittingPage= " + this.$it.f3116a + "allowSplitAsNewInstance= " + this.$it.b + " allowFullScreen= " + this.$it.c;
                    }
                }

                @Override // com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper
                public void onMultiWindowAllowanceChangedWrapper(vt vtVar) {
                    d4l d4l;
                    Intrinsics.checkNotNullParameter(vtVar, "allowance");
                    aVar2.getClass();
                    if (vtVar != null) {
                        d4l = new d4l(vtVar.f11406a, vtVar.c, vtVar.b);
                    } else {
                        d4l = new d4l(false, false, false);
                    }
                    a aVar3 = aVar2;
                    kg8.i("SelfSplitter", new a(d4l), 2);
                    aVar3.getClass();
                    aVar3.b.invoke(d4l);
                }
            };
        }
    });
    public final Lazy f = LazyKt.lazy(new dvj(this));

    public a(FragmentActivity fragmentActivity, hlg hlg) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "requestActivity");
        Intrinsics.checkNotNullParameter(hlg, "onSplitUsabilityChanged");
        this.f14014a = fragmentActivity;
        this.b = hlg;
        cvj cvj = new cvj(this);
        this.d = cvj;
        fragmentActivity.getLifecycle().addObserver(cvj);
    }

    public final boolean a(ComponentActivity componentActivity) {
        Boolean bool;
        boolean z;
        Boolean b;
        try {
            Result.Companion companion = Result.Companion;
            tdd tdd = (tdd) this.f.getValue();
            if (tdd == null || (b = tdd.b(componentActivity)) == null) {
                z = false;
            } else {
                z = b.booleanValue();
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    public final void b() {
        f();
        this.f14014a.getLifecycle().removeObserver(this.d);
    }

    public final boolean c(ComponentActivity componentActivity, b.C0774b bVar) {
        Boolean bool;
        int i;
        Boolean d;
        try {
            Result.Companion companion = Result.Companion;
            e4l.a aVar = e4l.f3541a;
            e4l.a b = aVar.b(bVar.f14015a);
            boolean z = false;
            if (bVar.b == SplitPosition.LEFT_TOP) {
                i = 1;
            } else {
                i = 0;
            }
            b.c(i);
            tdd tdd = (tdd) this.f.getValue();
            if (!(tdd == null || (d = tdd.d(componentActivity, aVar)) == null)) {
                z = d.booleanValue();
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    public final boolean d(b.C0774b bVar) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "splittingMode");
        try {
            Result.Companion companion = Result.Companion;
            synchronized (this) {
                if (!a(this.f14014a)) {
                    z = false;
                } else if (bVar instanceof b.a) {
                    b.a aVar = (b.a) bVar;
                    z = e(this.f14014a);
                } else {
                    z = c(this.f14014a, bVar);
                }
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    public final boolean e(ComponentActivity componentActivity) {
        Boolean bool;
        int i;
        Boolean d;
        try {
            Result.Companion companion = Result.Companion;
            e4l.a aVar = e4l.f3541a;
            e4l.a d2 = aVar.d();
            boolean z = false;
            if (SplitPosition.LEFT_TOP == null) {
                i = 0;
            } else {
                i = 1;
            }
            d2.c(i);
            tdd tdd = (tdd) this.f.getValue();
            if (!(tdd == null || (d = tdd.d(componentActivity, aVar)) == null)) {
                z = d.booleanValue();
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    public final void f() {
        try {
            Result.Companion companion = Result.Companion;
            synchronized (this) {
                if (a(this.f14014a)) {
                    this.c = false;
                    long currentTimeMillis = System.currentTimeMillis();
                    tdd tdd = (tdd) this.f.getValue();
                    if (tdd != null) {
                        tdd.e(this.f14014a, (ActivityMultiWindowAllowanceObserverWrapper) this.e.getValue());
                    }
                    kg8.i("SelfSplitter", new fvj(currentTimeMillis), 2);
                }
            }
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }
}
