package androidx.media3.session;

import androidx.media3.session.PlayerWrapper;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ba implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayerWrapper.AnonymousClass1 f75a;
    public final /* synthetic */ int b;

    public /* synthetic */ ba(PlayerWrapper.AnonymousClass1 r1, int i) {
        this.f75a = r1;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f75a.lambda$onAdjustVolume$1(this.b);
    }
}
