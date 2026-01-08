package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class ex4 implements COUISnackBar.OnStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f3880a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ gx4 c;

    public ex4(COUISnackBar cOUISnackBar, ImageView imageView, gx4 gx4) {
        this.f3880a = cOUISnackBar;
        this.b = imageView;
        this.c = gx4;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.aiunit.vision.gxc, com.oplus.aiunit.vision.ev7] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDismissed(com.coui.appcompat.snackbar.COUISnackBar r2) {
        /*
            r1 = this;
            com.oplus.aiunit.vision.gx4 r2 = r1.c
            com.coui.appcompat.snackbar.COUISnackBar r0 = r2.s
            if (r0 == 0) goto L_0x0009
            r0.dismiss()
        L_0x0009:
            kotlin.Lazy<java.lang.Integer> r0 = com.oplus.gallery.business_lib.helper.BottomMenuHelper.o
            android.widget.ImageView r1 = r1.b
            java.lang.String r0 = "$imageView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r1.clearAnimation()
            com.oplus.aiunit.vision.gxc r1 = r2.p
            if (r1 == 0) goto L_0x0022
            r1.b()
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ex4.onDismissed(com.coui.appcompat.snackbar.COUISnackBar):void");
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
        Lazy<Integer> lazy = BottomMenuHelper.o;
        Context context = this.f3880a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageView imageView = this.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "$imageView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "view");
        imageView.startAnimation(AnimationUtils.loadAnimation(context, R$anim.quick_loading));
    }
}
