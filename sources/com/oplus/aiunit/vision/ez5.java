package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.binding.InviteMoreViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicInviteMoreViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class ez5 extends bob<rv1<n06>> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ez5(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ez5(context);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        InviteMoreViewHolder inviteMoreViewHolder;
        n06 n06;
        boolean z;
        int i2;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        df7 df7 = null;
        if (baseListViewHolder instanceof InviteMoreViewHolder) {
            inviteMoreViewHolder = (InviteMoreViewHolder) baseListViewHolder;
        } else {
            inviteMoreViewHolder = null;
        }
        if (inviteMoreViewHolder != null) {
            if (rv1 != null) {
                n06 = (n06) rv1.f9641a;
            } else {
                n06 = null;
            }
            if (n06 instanceof df7) {
                df7 = (df7) n06;
            }
            if (df7 != null) {
                z = Boolean.valueOf(df7.b).booleanValue();
            } else {
                z = false;
            }
            inviteMoreViewHolder.e.setExpanded(z);
            if (z) {
                i2 = R$string.shared_album_close_more;
            } else {
                i2 = R$string.shared_album_see_more;
            }
            inviteMoreViewHolder.d.setText(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_invite_more, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    /* renamed from: k */
    public final BaseListViewHolder<rv1<n06>> f(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        p(j(viewGroup, i));
        return new InviteMoreViewHolder(i(), this);
    }
}
