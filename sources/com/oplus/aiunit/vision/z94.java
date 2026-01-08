package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder\n*L\n1#1,432:1\n78#2:433\n*E\n"})
/* loaded from: classes8.dex */
public final class z94 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f12896a;
    public final /* synthetic */ CollageFloatActionBarViewBinder b;
    public final /* synthetic */ RecyclerView c;

    public z94(RecyclerView recyclerView, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, RecyclerView recyclerView2) {
        this.f12896a = recyclerView;
        this.b = collageFloatActionBarViewBinder;
        this.c = recyclerView2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f12896a.removeOnAttachStateChangeListener(this);
        RecyclerView recyclerView = this.c;
        Intrinsics.checkNotNull(recyclerView);
        this.b.getClass();
        CollageFloatActionBarViewBinder.a(recyclerView);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
