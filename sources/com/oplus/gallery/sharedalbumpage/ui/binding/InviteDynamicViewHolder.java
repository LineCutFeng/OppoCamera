package com.oplus.gallery.sharedalbumpage.ui.binding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.oplus.aiunit.vision.fz5;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.rv1;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicInviteMsgViewDataBinding.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/binding/InviteDynamicViewHolder;", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListViewHolder;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/aiunit/vision/n06;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class InviteDynamicViewHolder extends BaseListViewHolder<rv1<n06>> {
    public static final /* synthetic */ int l = 0;
    public final fz5 d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final Button h;
    public final Button i;
    public Function2<? super String, ? super String, Unit> j;
    public Function2<? super String, ? super String, Unit> k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InviteDynamicViewHolder(View view, fz5 fz5) {
        super(view, fz5);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fz5, "dynamicViewDataBinding");
        this.d = fz5;
        this.e = (TextView) view.findViewById(R$id.tv_invite_content);
        this.f = (TextView) view.findViewById(R$id.tv_invite_time);
        this.g = (ImageView) view.findViewById(R$id.iv_invite_avatar);
        this.h = (Button) view.findViewById(R$id.btn_invite_accept);
        this.i = (Button) view.findViewById(R$id.btn_invite_cancel);
    }
}
