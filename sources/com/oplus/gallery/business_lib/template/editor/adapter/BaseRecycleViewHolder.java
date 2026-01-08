package com.oplus.gallery.business_lib.template.editor.adapter;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseRecycleViewHolder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecycleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class BaseRecycleViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<View> f13606a = new SparseArray<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecycleViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
    }

    public final <T extends View> T findViewById(int i) {
        SparseArray<View> sparseArray = this.f13606a;
        View view = sparseArray.get(i);
        if (view == null) {
            view = this.itemView.findViewById(i);
            Unit unit = Unit.INSTANCE;
        }
        T t = (T) view;
        if (t != null) {
            sparseArray.put(i, t);
        }
        if (view instanceof View) {
            return t;
        }
        return null;
    }
}
