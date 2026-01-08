package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 HdrModeManager.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/HdrModeManager\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n215#2:433\n1#3:434\n*E\n"})
/* loaded from: classes10.dex */
public final class fs9 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f4262a;
    public final /* synthetic */ es9 b;

    public fs9(EditingSurfaceView editingSurfaceView, es9 es9) {
        this.f4262a = editingSurfaceView;
        this.b = es9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f4262a.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            Intrinsics.checkNotNull(viewTreeObserver);
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnWindowFocusChangeListener(this.b);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
