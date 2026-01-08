package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaBrowser;
import androidx.media3.session.MediaBrowserImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserImplLegacy.AnonymousClass2 f138a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(MediaBrowserImplLegacy.AnonymousClass2 r1, String str) {
        this.f138a = r1;
        this.b = str;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f138a.lambda$onError$1(this.b, (MediaBrowser.Listener) obj);
    }
}
