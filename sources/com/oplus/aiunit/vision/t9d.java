package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoveToOperation.kt */
/* loaded from: classes8.dex */
public final class t9d implements COUISnackBar.OnStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f10258a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ s9d c;

    /* compiled from: MoveToOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showNotificationSnackBar] show() snackBar";
        }
    }

    public t9d(COUISnackBar cOUISnackBar, ImageView imageView, s9d s9d) {
        this.f10258a = cOUISnackBar;
        this.b = imageView;
        this.c = s9d;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
        s9d s9d = this.c;
        COUISnackBar cOUISnackBar2 = s9d.w;
        if (cOUISnackBar2 != null) {
            cOUISnackBar2.dismiss();
        }
        Lazy<Integer> lazy = BottomMenuHelper.o;
        ImageView imageView = this.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "$imageView");
        Intrinsics.checkNotNullParameter(imageView, "view");
        imageView.clearAnimation();
        s9d.l = true;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
        kg8.c("MoveToOperation", 3, a.INSTANCE);
        Lazy<Integer> lazy = BottomMenuHelper.o;
        Context context = this.f10258a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageView imageView = this.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "$imageView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "view");
        imageView.startAnimation(AnimationUtils.loadAnimation(context, R$anim.quick_loading));
    }
}
