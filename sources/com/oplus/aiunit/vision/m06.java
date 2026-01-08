package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicTitleViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class m06 extends bob<rv1<n06>> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m06(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new m06(context);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_invite_title, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }
}
