package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaBrowser;
import androidx.media3.session.MediaBrowserImplLegacy;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaBrowserImplLegacy.AnonymousClass2 f148a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ j(MediaBrowserImplLegacy.AnonymousClass2 r1, String str, List list) {
        this.f148a = r1;
        this.b = str;
        this.c = list;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f148a.lambda$onSearchResult$0(this.b, this.c, (MediaBrowser.Listener) obj);
    }
}
