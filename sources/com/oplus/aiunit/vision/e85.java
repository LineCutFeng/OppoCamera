package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.oplus.aiunit.vision.e85;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$style;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeToolkitLassoMenuPaste.kt */
/* loaded from: classes4.dex */
public final class e85 extends PopupWindow {

    /* renamed from: a  reason: collision with root package name */
    public final PaintView f3575a;

    /* compiled from: DeToolkitLassoMenuPaste.kt */
    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f3576a;
        public final e85 b;
        public Function0<Unit> c = C0162a.INSTANCE;

        /* compiled from: DeToolkitLassoMenuPaste.kt */
        /* renamed from: com.oplus.aiunit.vision.e85$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0162a extends Lambda implements Function0<Unit> {
            public static final C0162a INSTANCE = new C0162a();

            public C0162a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
            }
        }

        public a(Context context, PaintView paintView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            this.f3576a = context;
            this.b = new e85(this, paintView);
        }
    }

    public e85(a aVar, PaintView paintView) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f3575a = paintView;
        float applyDimension = TypedValue.applyDimension(1, 2.0f, paintView.getContext().getResources().getDisplayMetrics());
        setContentView(LayoutInflater.from(aVar.f3576a).inflate(R$layout.de_toolkit_lasso_menu_paste, (ViewGroup) null));
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        setWidth(getContentView().getMeasuredWidth() + ((int) applyDimension));
        setHeight(getContentView().getMeasuredHeight());
        setOutsideTouchable(true);
        getContentView().findViewById(R$id.tv_paste).setOnClickListener(new View.OnClickListener(aVar) { // from class: com.oplus.aiunit.vision.d85
            public final /* synthetic */ e85.a b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e85 e85 = e85.this;
                Intrinsics.checkNotNullParameter(e85, "this$0");
                e85.a aVar2 = this.b;
                Intrinsics.checkNotNullParameter(aVar2, "$builder");
                e85.dismiss();
                aVar2.c.invoke();
            }
        });
        setAnimationStyle(R$style.DePopupAniStyle);
    }
}
