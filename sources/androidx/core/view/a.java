package androidx.core.view;

import android.view.View;
import androidx.core.view.SoftwareKeyboardControllerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f44a;

    public /* synthetic */ a(View view) {
        this.f44a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SoftwareKeyboardControllerCompat.Impl20.lambda$show$0(this.f44a);
    }
}
