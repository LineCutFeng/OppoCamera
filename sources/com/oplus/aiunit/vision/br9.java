package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 HdrImageEditorTransition.kt\ncom/oplus/gallery/pictureeditorpage/hdrimage/HdrImageEditorTransition\n*L\n1#1,432:1\n97#2,2:433\n*E\n"})
/* loaded from: classes10.dex */
public final class br9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f2478a;
    public final /* synthetic */ xq9 b;

    public br9(ClipBoundTransitionView clipBoundTransitionView, xq9 xq9) {
        this.f2478a = clipBoundTransitionView;
        this.b = xq9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a();
    }
}
