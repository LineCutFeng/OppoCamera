package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n*L\n1#1,432:1\n72#2:433\n73#2:436\n259#3,2:434\n*E\n"})
/* loaded from: classes9.dex */
public final class puf implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f8692a;
    public final /* synthetic */ int b;
    public final /* synthetic */ PhotoFunctionalSection c;

    public puf(View view, int i, PhotoFunctionalSection photoFunctionalSection) {
        this.f8692a = view;
        this.b = i;
        this.c = photoFunctionalSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.f8692a;
        this.c.e.invoke((ztf) new Rect(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), this.b));
    }
}
