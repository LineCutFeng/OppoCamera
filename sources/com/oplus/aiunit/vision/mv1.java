package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseSelector.kt */
/* loaded from: classes11.dex */
public abstract class mv1 implements c {

    /* renamed from: a  reason: collision with root package name */
    public final PageType f7342a;
    public ViewGroup b;
    public m03 c;

    public mv1(PageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.f7342a = pageType;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
    }

    public void e() {
        this.c = null;
    }

    public abstract void f();

    public abstract void g();

    public final void h(ViewGroup viewGroup) {
        if (!Intrinsics.areEqual(this.b, viewGroup)) {
            this.b = viewGroup;
            g();
            f();
        }
    }
}
