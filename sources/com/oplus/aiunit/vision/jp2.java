package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.R$plurals;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CShotMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class jp2 extends nr2 {
    public final CShotViewModel c;
    public final MutableLiveData<a> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public np2 f;

    /* compiled from: CShotMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f5984a = true;
        public final int b = 0;
        public final int c;

        public a(int i) {
            this.c = i;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f5984a == (aVar = (a) obj).f5984a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, Boolean.hashCode(this.f5984a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CShotMenuState(isMenuVisible=");
            sb.append(this.f5984a);
            sb.append(", navigationIconRes=");
            sb.append(this.b);
            sb.append(", menuResId=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: CShotMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f5985a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f5985a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f5985a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f5985a;
        }

        public final int hashCode() {
            return this.f5985a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f5985a.invoke(obj);
        }
    }

    /* compiled from: CShotMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ Integer $totalSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, Integer num) {
            super(0);
            this.$count = i;
            this.$totalSize = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTitle] count =" + this.$count + ", totalSize =" + this.$totalSize;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jp2(CShotViewModel cShotViewModel) {
        super(cShotViewModel);
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        this.c = cShotViewModel;
    }

    public final void a(int i) {
        CShotViewModel cShotViewModel = this.c;
        Integer value = cShotViewModel.getTotalSizeLiveData().getValue();
        if (value == null || value.intValue() <= 0) {
            kg8.i("CShotMenuControlViewModel", new c(i, value), 2);
            return;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        this.e.postValue(cShotViewModel.getContext().getResources().getQuantityString(R$plurals.picture3d_schot_title_has_select, coerceAtLeast, Integer.valueOf(coerceAtLeast), value));
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        CShotViewModel cShotViewModel = this.c;
        cShotViewModel.W().e.observeForever(new b(new kp2(this)));
        cShotViewModel.Y().f.d.observeForever(new b(new lp2(this)));
        cShotViewModel.getTotalSizeLiveData().observeForever(new b(new mp2(this)));
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onResume() {
        Integer value = this.c.Y().f.d.getValue();
        if (value == null) {
            value = 0;
        }
        a(value.intValue());
    }
}
