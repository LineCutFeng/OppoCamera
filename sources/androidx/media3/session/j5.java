package androidx.media3.session;

import androidx.media3.session.MediaLibraryServiceLegacyStub;
import java.util.ArrayList;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaLibraryServiceLegacyStub.BrowserLegacyCb f154a;
    public final /* synthetic */ List b;

    public /* synthetic */ j5(MediaLibraryServiceLegacyStub.BrowserLegacyCb browserLegacyCb, ArrayList arrayList) {
        this.f154a = browserLegacyCb;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f154a.lambda$onSearchResultChanged$0(this.b);
    }
}
