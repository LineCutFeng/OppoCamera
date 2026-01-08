package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseViewDataBinding.kt */
/* loaded from: classes10.dex */
public abstract class gy1<TViewData extends uln, TViewHolder extends BaseViewHolder<TViewData>> implements wpa<TViewData> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4837a;
    public View b;

    public gy1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4837a = context;
    }

    @Override // com.oplus.aiunit.vision.wpa
    public final View a() {
        return this.b;
    }

    public abstract gy1<TViewData, TViewHolder> c(Context context);

    public String d() {
        return "VDB.".concat(getClass().getSimpleName());
    }

    public abstract void e(TViewHolder tviewholder, int i, TViewData tviewdata);

    public abstract TViewHolder f(ViewGroup viewGroup, int i);

    public void g(TViewHolder tviewholder) {
        Intrinsics.checkNotNullParameter(tviewholder, "itemViewHolder");
    }
}
