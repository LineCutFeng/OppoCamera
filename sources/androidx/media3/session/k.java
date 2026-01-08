package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaBrowser;
import androidx.media3.session.MediaBrowserImplLegacy;
import androidx.media3.session.MediaLibraryService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserImplLegacy.SubscribeCallback f158a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ MediaLibraryService.LibraryParams d;

    public /* synthetic */ k(MediaBrowserImplLegacy.SubscribeCallback subscribeCallback, String str, int i, MediaLibraryService.LibraryParams libraryParams) {
        this.f158a = subscribeCallback;
        this.b = str;
        this.c = i;
        this.d = libraryParams;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f158a.lambda$onChildrenLoadedInternal$0(this.b, this.c, this.d, (MediaBrowser.Listener) obj);
    }
}
