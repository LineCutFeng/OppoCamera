package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.collagepage.ui.preview.CollagePreviewFragment;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 CollagePreviewFragment.kt\ncom/oplus/gallery/collagepage/ui/preview/CollagePreviewFragment\n*L\n1#1,432:1\n72#2:433\n73#2:435\n60#3:434\n*E\n"})
/* loaded from: classes8.dex */
public final class bg4 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollagePreviewFragment f2351a;
    public final /* synthetic */ CoBoxView b;

    public bg4(CollagePreviewFragment collagePreviewFragment, CoBoxView coBoxView) {
        this.f2351a = collagePreviewFragment;
        this.b = coBoxView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        int i9 = CollagePreviewFragment.e;
        CollageViewModel collageViewModel = (CollageViewModel) this.f2351a.d.getValue();
        collageViewModel.getClass();
        collageViewModel.D.d(new ei4(this.b));
    }
}
