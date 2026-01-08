package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import com.oplus.gallery.foundation.ui.R$style;
import com.oplus.gallery.foundation.ui.widget.DialogRootLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoTitleLoadingHelper.kt */
/* loaded from: classes9.dex */
public final class jkd extends rtb {
    public RectF i;
    public final int j;
    public int k;
    public int l;
    public int m;

    /* compiled from: NoTitleLoadingHelper.kt */
    /* loaded from: classes9.dex */
    public final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final Window f5932a;
        public final /* synthetic */ jkd b;

        public a(jkd jkd, Window window) {
            Intrinsics.checkNotNullParameter(window, "window");
            this.b = jkd;
            this.f5932a = window;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            jkd jkd = this.b;
            RectF rectF = jkd.i;
            if (rectF == null) {
                kg8.K("CustomLoadingHelper", "[onLayoutChange], displayRect is null", null);
                return;
            }
            int centerY = ((int) rectF.centerY()) - (jkd.k / 2);
            if (centerY != jkd.m) {
                jkd.m = centerY;
                if (view != null) {
                    view.post(new nzl(1, jkd, this));
                }
            }
        }
    }

    public /* synthetic */ jkd(Context context, RectF rectF, int i, int i2) {
        this(context, (i2 & 2) != 0 ? null : rectF, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.oplus.aiunit.vision.rtb
    public final void d(mtb mtb) {
        if (mtb == null) {
            kg8.K("CustomLoadingHelper", "[setDialogCustomView], dialog is null", null);
            return;
        }
        Window e = mtb.e();
        if (e != null) {
            int i = this.j;
            if (i != 0) {
                e.setContentView(i);
            } else {
                e.setContentView(R$layout.common_custom_dialog_loading);
            }
            ((DialogRootLayout) e.findViewById(R$id.root_dialog)).setLayoutChangeListener(new a(this, e));
            h(e);
        }
    }

    @Override // com.oplus.aiunit.vision.rtb
    public final mtb f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        mtb.a aVar = new mtb.a(context, R$style.Common_Custom_LoadingDialogStyle);
        aVar.e(false);
        aVar.f(false);
        mtb mtb = (mtb) aVar.a();
        mtb.k();
        COUIThemeOverlay.getInstance().applyThemeOverlays(mtb.d());
        this.k = context.getResources().getDimensionPixelSize(R$dimen.common_custom_loading_dialog_height);
        this.l = context.getResources().getDimensionPixelSize(R$dimen.common_custom_loading_dialog_width);
        return mtb;
    }

    @Override // com.oplus.aiunit.vision.rtb
    public final void g(RectF rectF) {
        this.i = rectF;
    }

    public final void h(Window window) {
        RectF rectF = this.i;
        if (rectF == null) {
            kg8.K("CustomLoadingHelper", "[updateWindowLayoutParams], displayRect is null", null);
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 51;
        attributes.y = ((int) rectF.centerY()) - (this.k / 2);
        attributes.x = ((int) rectF.centerX()) - (this.l / 2);
        window.setAttributes(attributes);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jkd(Context context, RectF rectF, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = rectF;
        this.j = i;
    }
}
