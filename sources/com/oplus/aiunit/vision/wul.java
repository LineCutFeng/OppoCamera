package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wul implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11872a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wul(Object obj, int i) {
        this.f11872a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f11872a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                TemplateFragment templateFragment = (TemplateFragment) obj;
                int i10 = TemplateFragment.c0;
                Intrinsics.checkNotNullParameter(templateFragment, "this$0");
                COUIEmptyStateView cOUIEmptyStateView = templateFragment.D;
                if (cOUIEmptyStateView != null) {
                    int i11 = templateFragment.C;
                    if (i11 == 0) {
                        i11 = view.getHeight();
                    }
                    zln.p(cOUIEmptyStateView, 0, i11, 0, 0, 13);
                    return;
                }
                return;
            default:
                CollageViewModel collageViewModel = (CollageViewModel) obj;
                Intrinsics.checkNotNullParameter(collageViewModel, "$viewModel");
                zf4 zf4 = (zf4) collageViewModel.p.getValue();
                zf4.c.r3(i, i2, i3, i4);
                zf4.a();
                return;
        }
    }
}
