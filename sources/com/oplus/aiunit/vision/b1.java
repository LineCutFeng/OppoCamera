package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager\n*L\n1#1,432:1\n72#2:433\n73#2:438\n229#3,4:434\n*E\n"})
/* loaded from: classes10.dex */
public final class b1 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f2173a;

    public b1(v0 v0Var) {
        this.f2173a = v0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        v0 v0Var = this.f2173a;
        v0.a(v0Var, new a1(v0Var));
    }
}
