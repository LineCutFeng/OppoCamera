package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.vfxsdk.naive.parse.COEView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 CoeViewAnimationManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/CoeViewAnimationManager\n*L\n1#1,432:1\n72#2:433\n73#2:438\n248#3,4:434\n*E\n"})
/* loaded from: classes10.dex */
public final class e74 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f3569a;

    public e74(a aVar) {
        this.f3569a = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        a aVar = this.f3569a;
        a.b(aVar);
        COEView cOEView = aVar.f14721a;
        if (cOEView != null) {
            cOEView.start();
        }
        a.c(aVar);
    }
}
