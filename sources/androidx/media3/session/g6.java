package androidx.media3.session;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f124a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g6(Object obj, int i) {
        this.f124a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f124a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((MediaSessionImpl) obj).schedulePeriodicSessionPositionInfoChanges();
                return;
            default:
                ((MediaController) obj).release();
                return;
        }
    }
}
