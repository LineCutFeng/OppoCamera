package com.oplus.aiunit.vision;

import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.foundation.ui.systembar.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasePictureFragment.kt */
/* loaded from: classes10.dex */
public class gt1 extends n58 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.oplus.aiunit.vision.n58
    public void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        if (z) {
            Fragment fragment = this.f7440a;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IFragmentSystemBarController");
            b bVar = (b) fragment;
            bVar.q(false);
            bVar.y(0);
        }
    }
}
