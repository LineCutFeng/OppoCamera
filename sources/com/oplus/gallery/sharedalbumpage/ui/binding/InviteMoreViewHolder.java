package com.oplus.gallery.sharedalbumpage.ui.binding;

import android.view.View;
import android.widget.TextView;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.oplus.aiunit.vision.ez5;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.rv1;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicInviteMoreViewDataBinding.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/binding/InviteMoreViewHolder;", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListViewHolder;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/aiunit/vision/n06;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class InviteMoreViewHolder extends BaseListViewHolder<rv1<n06>> {
    public final TextView d;
    public final COUIRotateView e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InviteMoreViewHolder(View view, ez5 ez5) {
        super(view, ez5);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ez5, "viewDataBinding");
        this.d = (TextView) view.findViewById(R$id.tv_invite_more);
        this.e = (COUIRotateView) view.findViewById(R$id.rv_invite_arrow);
    }
}
