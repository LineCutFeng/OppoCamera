package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: ListViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nListViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListViewDataBinding.kt\ncom/oplus/gallery/standard_lib/baselist/view/ListViewDataBinding\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,70:1\n33#2,3:71\n*S KotlinDebug\n*F\n+ 1 ListViewDataBinding.kt\ncom/oplus/gallery/standard_lib/baselist/view/ListViewDataBinding\n*L\n30#1:71,3\n*E\n"})
/* loaded from: classes10.dex */
public abstract class bob<TViewData extends uln> extends gy1<TViewData, BaseListViewHolder<TViewData>> {
    public static final /* synthetic */ KProperty<Object>[] e = {it1.a(bob.class, "selectModeSpec", "getSelectModeSpec()I", 0)};
    public View c;
    public final a d = new a(Integer.valueOf(((Number) rmn.f9540a.getValue()).intValue()), this);

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 ListViewDataBinding.kt\ncom/oplus/gallery/standard_lib/baselist/view/ListViewDataBinding\n*L\n1#1,73:1\n31#2,3:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends ObservableProperty<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bob f2453a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, bob bob) {
            super(num);
            this.f2453a = bob;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (num.intValue() != num2.intValue()) {
                this.f2453a.l();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bob(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Delegates delegates = Delegates.INSTANCE;
    }

    public final int h() {
        return this.d.getValue(this, e[0]).intValue();
    }

    public final View i() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public abstract View j(ViewGroup viewGroup, int i);

    /* renamed from: k */
    public BaseListViewHolder<TViewData> f(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        p(j(viewGroup, i));
        return new BaseListViewHolder<>(i(), this);
    }

    public final void n(int i) {
        this.d.setValue(this, e[0], Integer.valueOf(i));
    }

    public final void p(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.c = view;
    }

    public void l() {
    }

    public void m(boolean z, boolean z2) {
    }
}
