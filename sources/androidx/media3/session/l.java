package androidx.media3.session;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerHolder f167a;
    public final /* synthetic */ MediaController b;

    public /* synthetic */ l(MediaControllerHolder mediaControllerHolder, MediaController mediaController) {
        this.f167a = mediaControllerHolder;
        this.b = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f167a.setController(this.b);
    }
}
