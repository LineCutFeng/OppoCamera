package androidx.core.location;

import androidx.core.location.LocationManagerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f34a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str) {
        this.f34a = locationListenerTransport;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.a(this.f34a, this.b);
    }
}
