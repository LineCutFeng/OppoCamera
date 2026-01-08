package com.oplus.gallery.foundation.ui.systembar;

import androidx.core.view.WindowInsetsAnimationControlListenerCompat;
import androidx.core.view.WindowInsetsAnimationControllerCompat;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.x3o;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemBarController.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/foundation/ui/systembar/SystemBarController$Impl$WindowInsetsAnimationRunnable$run$2", "Landroidx/core/view/WindowInsetsAnimationControlListenerCompat;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SystemBarController$Impl$WindowInsetsAnimationRunnable$run$2 implements WindowInsetsAnimationControlListenerCompat {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SystemBarController.Impl.WindowInsetsAnimationRunnable f14023a;
    public final /* synthetic */ SystemBarController.Impl b;

    public SystemBarController$Impl$WindowInsetsAnimationRunnable$run$2(SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable, SystemBarController.Impl impl) {
        this.f14023a = windowInsetsAnimationRunnable;
        this.b = impl;
    }

    @Override // androidx.core.view.WindowInsetsAnimationControlListenerCompat
    public final void onCancelled(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat) {
        StringBuilder sb = new StringBuilder("[WindowInsetsAnimationRunnable] onCancelled=$");
        SystemBarController.Impl impl = this.b;
        sb.append(impl.b());
        kg8.e("SystemBarController", sb.toString(), null);
        SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable = this.f14023a;
        windowInsetsAnimationRunnable.b.cancel();
        windowInsetsAnimationRunnable.b.b = null;
        SystemBarController.Impl.a(impl, false);
    }

    @Override // androidx.core.view.WindowInsetsAnimationControlListenerCompat
    public final void onFinished(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsAnimationControllerCompat, "controller");
        StringBuilder sb = new StringBuilder("[WindowInsetsAnimationRunnable] onFinished visible=$");
        SystemBarController.Impl impl = this.b;
        sb.append(impl.b());
        kg8.e("SystemBarController", sb.toString(), null);
        this.f14023a.b.b = null;
        SystemBarController.Impl.a(impl, false);
    }

    @Override // androidx.core.view.WindowInsetsAnimationControlListenerCompat
    public final void onReady(WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat, int i) {
        Intrinsics.checkNotNullParameter(windowInsetsAnimationControllerCompat, "controller");
        kg8.e("SystemBarController", "[WindowInsetsAnimationRunnable] onReady ", null);
        x3o x3o = this.f14023a.b;
        x3o.b = windowInsetsAnimationControllerCompat;
        x3o.start();
    }
}
