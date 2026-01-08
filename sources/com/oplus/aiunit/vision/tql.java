package com.oplus.aiunit.vision;

import android.view.View;
import com.coloros.gallery3d.app.tab.TabFragment;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment\n*L\n1#1,432:1\n512#2,2:433\n*E\n"})
/* loaded from: classes5.dex */
public final class tql implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f10476a;
    public final /* synthetic */ TabFragment b;
    public final /* synthetic */ fma c;

    public tql(View view, TabFragment tabFragment, fma fma) {
        this.f10476a = view;
        this.b = tabFragment;
        this.c = fma;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f10476a.removeOnAttachStateChangeListener(this);
        int i = TabFragment.f1;
        this.b.V3(!hma.k(this.c));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
