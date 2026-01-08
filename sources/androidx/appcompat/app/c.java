package androidx.appcompat.app;

import androidx.appcompat.app.AppLocalesStorageHelper;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppLocalesStorageHelper.SerialExecutor f21a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ c(AppLocalesStorageHelper.SerialExecutor serialExecutor, Runnable runnable) {
        this.f21a = serialExecutor;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21a.lambda$execute$0(this.b);
    }
}
