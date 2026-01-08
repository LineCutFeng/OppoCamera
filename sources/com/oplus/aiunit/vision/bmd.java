package com.oplus.aiunit.vision;

import android.view.View;
import android.view.Window;
import com.oplus.gallery.foundation.ui.notification.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class bmd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f2431a;
    public final /* synthetic */ a b;
    public final /* synthetic */ a.View$OnLayoutChangeListenerC0772a c;

    public /* synthetic */ bmd(View view, a aVar, a.View$OnLayoutChangeListenerC0772a aVar2) {
        this.f2431a = view;
        this.b = aVar;
        this.c = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        a.View$OnLayoutChangeListenerC0772a aVar2 = this.c;
        Intrinsics.checkNotNullParameter(aVar2, "this$1");
        if (this.f2431a.isAttachedToWindow()) {
            Window window = aVar2.f14008a;
            aVar.getClass();
            a.g(window, aVar2.b, aVar2.c, aVar2.d);
        }
    }
}
