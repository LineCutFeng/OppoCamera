package androidx.core.location;

import android.location.Location;
import androidx.core.location.LocationManagerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f38a;
    public final /* synthetic */ Location b;

    public /* synthetic */ m(LocationManagerCompat.LocationListenerTransport locationListenerTransport, Location location) {
        this.f38a = locationListenerTransport;
        this.b = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.f(this.f38a, this.b);
    }
}
