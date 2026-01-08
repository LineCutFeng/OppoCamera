package com.oplus.gallery.standard_lib.baselist.view;

import android.view.View;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.uln;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseListViewHolder.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/BaseListViewHolder;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseViewHolder;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseListViewHolder<TViewData extends uln> extends BaseViewHolder<TViewData> {
    public final bob<TViewData> c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseListViewHolder(View view, bob<TViewData> bob) {
        super(view, bob);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
        this.c = bob;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder
    public final gy1 D() {
        return this.c;
    }
}
