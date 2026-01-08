package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n*L\n1#1,432:1\n*E\n"})
/* loaded from: classes9.dex */
public final class gzg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f4867a;
    public final /* synthetic */ View b;

    public gzg(PhotoThumbLineAnimator.d.a aVar, View view) {
        this.f4867a = aVar;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4867a.invoke(this.b);
    }
}
