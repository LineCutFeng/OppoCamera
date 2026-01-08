package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.b85;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$style;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitLassoMenuCopy.kt */
/* loaded from: classes4.dex */
public final class b85 extends PopupWindow {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final PaintView f2254a;
    public final float b;
    public final float c;
    public final Size d;
    public final boolean e;

    /* compiled from: DeToolkitLassoMenuCopy.kt */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f2255a;
        public final b85 b;
        public Function0<Unit> c;
        public Function0<Unit> d;
        public Function0<Unit> e;
        public Function0<Unit> f;

        public a(Context context, PaintView paintView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            this.f2255a = context;
            this.b = new b85(this, paintView);
        }
    }

    public b85(a aVar, PaintView paintView) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "builder");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f2254a = paintView;
        boolean z2 = true;
        float applyDimension = TypedValue.applyDimension(1, 12.0f, paintView.getContext().getResources().getDisplayMetrics());
        this.b = applyDimension;
        this.c = applyDimension;
        DisplayMetrics displayMetrics = aVar.f2255a.getResources().getDisplayMetrics();
        this.d = new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        setContentView(LayoutInflater.from(aVar.f2255a).inflate(R$layout.de_toolkit_lasso_menu_copy, (ViewGroup) null));
        a();
        setOutsideTouchable(false);
        View findViewById = getContentView().findViewById(R$id.tv_cut);
        Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById;
        textView.setOnClickListener(new ham(1, this, aVar));
        View findViewById2 = getContentView().findViewById(R$id.tv_copy);
        Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) findViewById2;
        textView2.setOnClickListener(new gye(1, this, aVar));
        View findViewById3 = getContentView().findViewById(R$id.tv_save);
        Intrinsics.checkNotNull(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) findViewById3;
        textView3.setOnClickListener(new View.OnClickListener(aVar) { // from class: com.oplus.aiunit.vision.y75
            public final /* synthetic */ b85.a b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b85 b85 = b85.this;
                Intrinsics.checkNotNullParameter(b85, "this$0");
                b85.a aVar2 = this.b;
                Intrinsics.checkNotNullParameter(aVar2, "$builder");
                b85.dismiss();
                Function0<Unit> function0 = aVar2.e;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        View findViewById4 = getContentView().findViewById(R$id.tv_del);
        Intrinsics.checkNotNull(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) findViewById4;
        textView4.setOnClickListener(new View.OnClickListener(aVar) { // from class: com.oplus.aiunit.vision.z75
            public final /* synthetic */ b85.a b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b85 b85 = b85.this;
                Intrinsics.checkNotNullParameter(b85, "this$0");
                b85.a aVar2 = this.b;
                Intrinsics.checkNotNullParameter(aVar2, "$builder");
                b85.dismiss();
                Function0<Unit> function0 = aVar2.f;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        setAnimationStyle(R$style.DePopupAniStyle);
        Context context = paintView.getContext();
        int i = R$drawable.de_toolkit_lasso_middle_button_bg;
        textView2.setBackground(ContextCompat.getDrawable(context, i));
        textView3.setBackground(ContextCompat.getDrawable(paintView.getContext(), i));
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1 ? false : z2) {
            textView.setBackground(ContextCompat.getDrawable(paintView.getContext(), R$drawable.de_toolkit_lasso_right_button_bg));
            textView4.setBackground(ContextCompat.getDrawable(paintView.getContext(), R$drawable.de_toolkit_lasso_left_button_bg));
            return;
        }
        textView.setBackground(ContextCompat.getDrawable(paintView.getContext(), R$drawable.de_toolkit_lasso_left_button_bg));
        textView4.setBackground(ContextCompat.getDrawable(paintView.getContext(), R$drawable.de_toolkit_lasso_right_button_bg));
    }

    public final void a() {
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        Context context = this.f2254a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "paintView.context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int width = new Size(displayMetrics.widthPixels, displayMetrics.heightPixels).getWidth();
        int measuredWidth = getContentView().getMeasuredWidth();
        Log.d("Paint", "get screenWidth:" + width + " contentView measureWidth:" + measuredWidth);
        int measuredHeight = getContentView().getMeasuredHeight();
        setWidth(measuredWidth);
        setHeight(measuredHeight);
    }
}
