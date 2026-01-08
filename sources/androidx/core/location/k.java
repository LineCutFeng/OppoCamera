package androidx.core.location;

import androidx.core.location.LocationManagerCompat;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f36a;
    public final /* synthetic */ List b;

    public /* synthetic */ k(LocationManagerCompat.LocationListenerTransport locationListenerTransport, List list) {
        this.f36a = locationListenerTransport;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.c(this.f36a, this.b);
    }
}
