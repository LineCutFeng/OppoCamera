package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitLassoMenuScale.kt */
/* loaded from: classes4.dex */
public final class g85 extends PopupWindow {

    /* renamed from: a  reason: collision with root package name */
    public final PaintView f4459a;
    public int b;
    public int c;
    public final Size d;

    /* compiled from: DeToolkitLassoMenuScale.kt */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4460a;
        public final g85 b;

        public a(Context context, PaintView paintView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            this.f4460a = context;
            this.b = new g85(this, paintView);
        }
    }

    public g85(a aVar, PaintView paintView) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f4459a = paintView;
        Context context = paintView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "paintView.context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.d = new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        setContentView(LayoutInflater.from(aVar.f4460a).inflate(R$layout.de_toolkit_lasso_menu_scale, (ViewGroup) null));
        a();
        setOutsideTouchable(true);
        setAnimationStyle(R$style.DePopupAniStyle);
    }

    public final void a() {
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int width = this.d.getWidth();
        int measuredWidth = getContentView().getMeasuredWidth();
        if (measuredWidth <= width) {
            width = measuredWidth;
        }
        int measuredHeight = getContentView().getMeasuredHeight();
        setWidth(width);
        setHeight(measuredHeight);
    }
}
