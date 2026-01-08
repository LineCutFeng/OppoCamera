package androidx.appcompat.app;

import android.window.OnBackInvokedCallback;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatDelegateImpl f19a;

    public /* synthetic */ a(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.f19a = appCompatDelegateImpl;
    }

    public final void onBackInvoked() {
        this.f19a.onBackPressed();
    }
}
