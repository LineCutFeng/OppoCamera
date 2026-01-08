package androidx.core.location;

import androidx.core.location.LocationManagerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f35a;
    public final /* synthetic */ int b;

    public /* synthetic */ j(LocationManagerCompat.LocationListenerTransport locationListenerTransport, int i) {
        this.f35a = locationListenerTransport;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.d(this.f35a, this.b);
    }
}
