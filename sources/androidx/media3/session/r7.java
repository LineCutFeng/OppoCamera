package androidx.media3.session;

import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionLegacyStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub.AnonymousClass1 f237a;
    public final /* synthetic */ MediaSession.MediaItemsWithStartPosition b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r7(MediaSessionLegacyStub.AnonymousClass1 r1, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition, boolean z) {
        this.f237a = r1;
        this.b = mediaItemsWithStartPosition;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f237a.lambda$onSuccess$0(this.b, this.c);
    }
}
