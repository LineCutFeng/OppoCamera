package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xf7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12087a;
    public final /* synthetic */ LifecycleOwner b;

    public /* synthetic */ xf7(LifecycleOwner lifecycleOwner, int i) {
        this.f12087a = i;
        this.b = lifecycleOwner;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f12087a;
        LifecycleOwner lifecycleOwner = this.b;
        switch (i) {
            case 0:
                ExplorerTabFragment explorerTabFragment = (ExplorerTabFragment) lifecycleOwner;
                int i2 = ExplorerTabFragment.q0;
                Intrinsics.checkNotNullParameter(explorerTabFragment, "this$0");
                kg8.e("ExplorerTabFragment", "label show all: on click: ", null);
                BaseFragment.D2(explorerTabFragment, null, 0, new pkh("router://main/label_fragment"), null, null, null, BaseFragment.B, 59);
                return;
            default:
                AILogoSection aILogoSection = (AILogoSection) lifecycleOwner;
                doj doj = AILogoSection.u;
                Intrinsics.checkNotNullParameter(aILogoSection, "this$0");
                kg8.e("AILogoSection", "[setCloseButtonClickEvent] click", null);
                han.e(aILogoSection.j, "{AILogoVM/AILogoIntent", a.C0917a.f14754a);
                return;
        }
    }
}
