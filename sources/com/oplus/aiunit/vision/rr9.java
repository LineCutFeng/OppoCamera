package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 HdrImageRendererCompatLHDR.kt\ncom/oplus/gallery/business/renderer/brighten/HdrImageRendererCompatLHDR\n*L\n1#1,432:1\n866#2:433\n904#2:434\n*E\n"})
/* loaded from: classes8.dex */
public final class rr9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f9590a;
    public final /* synthetic */ or9 b;

    public rr9(View view, or9 or9) {
        this.f9590a = view;
        this.b = or9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qi8.b("HdrImageRendererCompatLHDR.notifyEdrParametersUpdate", new tr9(this.b));
    }
}
