package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.mo2;
import com.oplus.aiunit.vision.tt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: CShotIndicatorLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nCShotIndicatorLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotIndicatorLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorLoadingProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1855#2,2:194\n1855#2,2:196\n*S KotlinDebug\n*F\n+ 1 CShotIndicatorLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorLoadingProxy\n*L\n116#1:194,2\n117#1:196,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mo2 {

    /* renamed from: a  reason: collision with root package name */
    public final CShotViewModel f7255a;
    public final ArrayList b = new ArrayList();
    public IntRange c = IntRange.Companion.getEMPTY();
    public Function1<? super Integer, Unit> d = e.INSTANCE;

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
        final /* synthetic */ mo2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mo2 mo2) {
            super(1);
            this.this$0 = mo2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(ListViewModel<qlc, vbb>.a aVar) {
            boolean z;
            mo2 mo2 = this.this$0;
            Iterator it = mo2.b.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                vbb vbb = (vbb) mo2.f7255a.A.b(intValue);
                if (vbb == null) {
                    sum.a("[handleBindDataRequest] data is null, position=", intValue, "CShotIndicatorLoadingProxy", null);
                    z = false;
                } else {
                    if (vbb.getPosition() != intValue) {
                        sum.a("[handleBindDataRequest] position changed, position=", intValue, "CShotIndicatorLoadingProxy", null);
                    } else {
                        sum.a("[handleBindDataRequest] onItemChanged, position=", intValue, "CShotIndicatorLoadingProxy", null);
                        mo2.d.invoke(Integer.valueOf(intValue));
                    }
                    z = true;
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ mo2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mo2 mo2) {
            super(1);
            this.this$0 = mo2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            this.this$0.b();
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ mo2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mo2 mo2) {
            super(1);
            this.this$0 = mo2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            this.this$0.b();
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f7257a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f7257a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f7257a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f7257a;
        }

        public final int hashCode() {
            return this.f7257a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f7257a.invoke(obj);
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<startLoadContent> current position("), this.$position, ") drawable is null, add to bindDataRequests");
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<startLoadContent> current position("), this.$position, ") viewData is null, add to bindDataRequests");
        }
    }

    public mo2(LifecycleOwner lifecycleOwner, CShotViewModel cShotViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        this.f7255a = cShotViewModel;
        cShotViewModel.getActiveInfoLiveData().observe(lifecycleOwner, new f(new a(this)));
        cShotViewModel.x.observe(lifecycleOwner, new f(new b(this)));
        cShotViewModel.y.observe(lifecycleOwner, new f(new c(this)));
    }

    public final void a(int i, Function1<? super Drawable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        CShotViewModel cShotViewModel = this.f7255a;
        vbb vbb = (vbb) cShotViewModel.A.b(i);
        if (vbb != null) {
            mn2.i(cShotViewModel.V(), vbb, new etk.c(4), new tv5(this, i) { // from class: com.oplus.aiunit.vision.lo2
                public final /* synthetic */ mo2 b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    Function1 function12 = Function1.this;
                    Intrinsics.checkNotNullParameter(function12, "$callback");
                    mo2 mo2 = this.b;
                    Intrinsics.checkNotNullParameter(mo2, "this$0");
                    if (drawable != null) {
                        function12.invoke(drawable);
                        return;
                    }
                    int i2 = this.c;
                    kg8.H("CShotIndicatorLoadingProxy", 3, new mo2.g(i2));
                    mo2.b.add(Integer.valueOf(i2));
                }
            });
            return;
        }
        kg8.H("CShotIndicatorLoadingProxy", 3, new h(i));
        this.b.add(Integer.valueOf(i));
    }

    public final void b() {
        d dVar;
        CShotViewModel cShotViewModel = this.f7255a;
        Integer value = cShotViewModel.x.getValue();
        Integer value2 = cShotViewModel.y.getValue();
        if (value2 == null) {
            value2 = 0;
        }
        int intValue = value2.intValue();
        int totalSize = cShotViewModel.getTotalSize();
        IntRange intRange = this.c;
        Intrinsics.checkNotNullParameter(intRange, "oldCacheRange");
        if (value != null) {
            value.intValue();
            int coerceAtLeast = RangesKt.coerceAtLeast(totalSize, 0);
            int coerceAtLeast2 = RangesKt.coerceAtLeast(intValue, 0);
            IntRange until = RangesKt.until(0, coerceAtLeast);
            if (until.isEmpty()) {
                dVar = new d(intRange);
            } else {
                int coerceIn = RangesKt.coerceIn(value.intValue(), (ClosedRange<Integer>) until);
                int i = coerceAtLeast - 1;
                IntRange intRange2 = new IntRange(((Number) tgc.f(Integer.valueOf(coerceIn - coerceAtLeast2), 0, Integer.valueOf(i))).intValue(), ((Number) tgc.f(Integer.valueOf(coerceIn + coerceAtLeast2), 0, Integer.valueOf(i))).intValue());
                dVar = new d(intRange2, CollectionsKt.minus((Iterable) intRange2, (Iterable) intRange), CollectionsKt.minus((Iterable) intRange, (Iterable) intRange2));
            }
        } else {
            dVar = new d(intRange);
        }
        this.c = dVar.f7256a;
        for (Number number : dVar.b) {
            a(number.intValue(), c5a.INSTANCE);
        }
        for (Number number2 : dVar.c) {
            vbb vbb = (vbb) cShotViewModel.A.b(number2.intValue());
            if (vbb != null) {
                mn2 V = cShotViewModel.V();
                V.getClass();
                Intrinsics.checkNotNullParameter(vbb, "itemViewData");
                PhotoItemViewData e2 = V.e(vbb);
                if (e2 == null) {
                    kg8.P("CShotContentLoadingViewModel", null, new nn2(vbb), 2);
                } else {
                    V.f().b(e2, 1, tt4.g.f10507a);
                }
            }
        }
    }

    /* compiled from: CShotIndicatorLoadingProxy.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final IntRange f7256a;
        public final List<Integer> b;
        public final List<Integer> c;

        public d(IntRange intRange, List<Integer> list, List<Integer> list2) {
            Intrinsics.checkNotNullParameter(intRange, "newRange");
            Intrinsics.checkNotNullParameter(list, "appendingIndices");
            Intrinsics.checkNotNullParameter(list2, "outdatedIndices");
            this.f7256a = intRange;
            this.b = list;
            this.c = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f7256a, dVar.f7256a) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + ra3.a(this.b, this.f7256a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CacheRanges(newRange=");
            sb.append(this.f7256a);
            sb.append(", appendingIndices=");
            sb.append(this.b);
            sb.append(", outdatedIndices=");
            return irl.a(sb, this.c, ')');
        }

        public /* synthetic */ d(IntRange intRange) {
            this(intRange, CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
    }
}
