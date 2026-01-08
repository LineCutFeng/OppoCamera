package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.ydn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.memories.business.time.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class cu6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2992a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu6(int i, Object obj, Object obj2, Object obj3) {
        this.f2992a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewTreeObserver viewTreeObserver;
        ydn.a aVar;
        int i;
        int i2;
        int i3 = this.f2992a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                a aVar2 = (a) obj3;
                BaseActivity baseActivity = (BaseActivity) obj2;
                AppUiResponder.b bVar = (AppUiResponder.b) obj;
                aVar2.getClass();
                if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                    kg8.e("EditorTimeSetUIController", "adaptToolBarContainer, UI controller has been destroyed, cancel perform post runnable", null);
                    return;
                }
                int intValue = bVar.f14055a.f14056a.intValue();
                int q = ogj.q(intValue);
                if (q < 600) {
                    aVar = ydn.a.T0;
                } else if (q < 840) {
                    aVar = ydn.a.T1;
                } else {
                    aVar = ydn.a.T2;
                }
                boolean z = false;
                if (aVar == ydn.a.T0) {
                    i = 0;
                } else {
                    i = 48;
                }
                int a2 = ogj.a(ydn.c(aVar, q, i));
                int F = baseActivity.F(false);
                int dimensionPixelSize = baseActivity.getResources().getDimensionPixelSize(R$dimen.memories_editor_timeset_menu_selected_bg_margin_border) * 2;
                if (intValue - a2 < dimensionPixelSize) {
                    a2 -= dimensionPixelSize;
                }
                int i4 = a2 - F;
                aVar2.Z.setPadding(baseActivity.O0(false), 0, baseActivity.k1(false), 0);
                if (aVar2.l(bVar)) {
                    i2 = R$dimen.memories_editor_timeset_menu_selected_bg_height_landscape;
                } else {
                    i2 = R$dimen.memories_editor_timeset_menu_selected_bg_height;
                }
                int dimensionPixelOffset = baseActivity.getResources().getDimensionPixelOffset(i2);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aVar2.a0.getLayoutParams();
                if (!(i4 == ((ViewGroup.MarginLayoutParams) layoutParams).width && dimensionPixelOffset == ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
                    z = true;
                }
                if (z) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i4;
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = dimensionPixelOffset;
                    aVar2.a0.setLayoutParams(layoutParams);
                    return;
                }
                return;
            default:
                y1n y1n = (y1n) obj3;
                Function0 function0 = (Function0) obj2;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(y1n, "this$0");
                Intrinsics.checkNotNullParameter(function0, "$onTimeout");
                Intrinsics.checkNotNullParameter(view, "$view");
                x1n x1n = y1n.q;
                if (!(x1n == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                    viewTreeObserver.removeOnGlobalLayoutListener(x1n);
                }
                function0.invoke();
                return;
        }
    }
}
