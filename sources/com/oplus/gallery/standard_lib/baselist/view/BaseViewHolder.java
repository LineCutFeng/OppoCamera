package com.oplus.gallery.standard_lib.baselist.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.uln;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseListViewHolder.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/BaseViewHolder;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseViewHolder<TViewData extends uln> extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f15517a;
    public final gy1<TViewData, ?> b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View view, gy1<TViewData, ?> gy1) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(gy1, "viewDataBinding");
        this.f15517a = view;
        this.b = gy1;
    }

    public gy1<TViewData, ?> D() {
        return this.b;
    }
}
