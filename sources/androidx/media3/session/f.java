package androidx.media3.session;

import androidx.media3.session.MediaBrowser;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f106a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(int i, Object obj, Object obj2) {
        this.f106a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f106a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MediaBrowser.Builder.a((MediaControllerHolder) obj2, (MediaBrowser) obj);
                return;
            default:
                ((MediaSessionStub) obj2).lambda$release$18((IMediaController) obj);
                return;
        }
    }
}
