package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import com.oplus.gallery.basebiz.dfm.ICollageRouterRegister;
import com.oplus.gallery.basebiz.dfm.PluginName;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageOperation.kt */
/* loaded from: classes8.dex */
public final class sc4 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ uc4 f9841a;

    public sc4(uc4 uc4) {
        this.f9841a = uc4;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            uc4 uc4 = this.f9841a;
            uc4.getClass();
            WeakReference<Fragment> weakReference = null;
            if (u6j.f10683a.b(new pkh("router://collage/collage_activity")) == null) {
                Intrinsics.checkNotNullParameter(PluginName.COLLAGE.getPluginName(), "pluginName");
                zdh.b(ICollageRouterRegister.class);
                WeakReference<Fragment> weakReference2 = uc4.i;
                if (weakReference2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
                } else {
                    weakReference = weakReference2;
                }
                Fragment fragment = weakReference.get();
                if (fragment != null) {
                    uc4.n(fragment);
                    return;
                }
                return;
            }
            WeakReference<Fragment> weakReference3 = uc4.i;
            if (weakReference3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
            } else {
                weakReference = weakReference3;
            }
            Fragment fragment2 = weakReference.get();
            if (fragment2 != null) {
                uc4.n(fragment2);
            }
        }
    }
}
