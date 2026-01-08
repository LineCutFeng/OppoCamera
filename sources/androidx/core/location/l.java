package androidx.core.location;

import androidx.core.location.LocationManagerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f37a;
    public final /* synthetic */ String b;

    public /* synthetic */ l(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str) {
        this.f37a = locationListenerTransport;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.e(this.f37a, this.b);
    }
}
