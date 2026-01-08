package androidx.media3.session;

import androidx.media3.session.MediaSessionLegacyStub;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub.AnonymousClass2 f247a;
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;

    public /* synthetic */ s7(MediaSessionLegacyStub.AnonymousClass2 r1, int i, List list) {
        this.f247a = r1;
        this.b = i;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f247a.lambda$onSuccess$0(this.b, this.c);
    }
}
