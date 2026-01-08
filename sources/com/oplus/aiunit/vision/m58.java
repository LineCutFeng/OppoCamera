package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController;
import com.oplus.gallery.pictureeditorpage.app.text.DoodleTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class m58 implements OnApplyWindowInsetsListener, DoodleTextView.a, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7049a;

    public /* synthetic */ m58(Object obj) {
        this.f7049a = obj;
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        String str = jzj.f6102a;
        return "add Task failed: bean or context is null. context=" + ((Context) this.f7049a);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        FragmentSystemBarController fragmentSystemBarController = (FragmentSystemBarController) this.f7049a;
        Intrinsics.checkNotNullParameter(fragmentSystemBarController, "this$0");
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        fragmentSystemBarController.b(windowInsetsCompat);
        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
    }
}
