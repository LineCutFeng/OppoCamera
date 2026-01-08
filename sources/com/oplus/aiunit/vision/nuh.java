package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class nuh implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f7781a;

    public /* synthetic */ nuh(PreviewSection previewSection) {
        this.f7781a = previewSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        boolean z;
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f7781a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        if (i3 != i7 || i != i5 || i4 != i8 || i2 != i6) {
            if (i3 < i) {
                i9 = i + ((int) wp4.d.d);
            } else {
                i9 = view.getRight();
            }
            if (i4 < i2) {
                i10 = i2 + ((int) wp4.d.e);
            } else {
                i10 = view.getBottom();
            }
            int left = view.getLeft();
            int top = view.getTop();
            vpa vpa = previewSection.j;
            gmd k = han.k(vpa, "PreviewVM/ChangePreviewSize");
            if (k == null) {
                han.e(vpa, "PreviewVM/DisplayRectChanged", new RectF(new Rect(left, top, i9, i10)));
                return;
            }
            BaseActivity baseActivity = previewSection.f;
            Boolean valueOf = Boolean.valueOf(kw6.t(baseActivity.k()));
            Rect rect = new Rect(left, top, i9, i10);
            AppUiResponder.b k2 = baseActivity.k();
            WindowSizeForm.Companion.getClass();
            WindowSizeForm a2 = WindowSizeForm.a.a(k2);
            if (a2 == WindowSizeForm.MULTI_WINDOW || a2 == WindowSizeForm.MICRO_SIZE) {
                z = true;
            } else {
                z = false;
            }
            Rect rect2 = (Rect) k.a(valueOf, rect, Boolean.valueOf(z));
            if (rect2 != null) {
                han.e(vpa, "PreviewVM/DisplayRectChanged", new RectF(rect2));
            }
        }
    }
}
