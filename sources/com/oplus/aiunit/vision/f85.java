package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitLassoMenuRotate.kt */
/* loaded from: classes4.dex */
public final class f85 extends PopupWindow {

    /* renamed from: a  reason: collision with root package name */
    public final PaintView f4031a;

    /* compiled from: DeToolkitLassoMenuRotate.kt */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4032a;
        public final f85 b;

        public a(Context context, PaintView paintView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            this.f4032a = context;
            this.b = new f85(this, paintView);
        }
    }

    public f85(a aVar, PaintView paintView) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f4031a = paintView;
        float applyDimension = TypedValue.applyDimension(1, 2.0f, paintView.getContext().getResources().getDisplayMetrics());
        Context context = paintView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "paintView.context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Size size = new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        setContentView(LayoutInflater.from(aVar.f4032a).inflate(R$layout.de_toolkit_lasso_menu_rotate, (ViewGroup) null));
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int width = size.getWidth();
        int measuredWidth = getContentView().getMeasuredWidth();
        width = measuredWidth <= width ? measuredWidth : width;
        int measuredHeight = getContentView().getMeasuredHeight();
        setWidth(width + ((int) applyDimension));
        setHeight(measuredHeight);
        setOutsideTouchable(true);
        setAnimationStyle(R$style.DePopupAniStyle);
    }
}
