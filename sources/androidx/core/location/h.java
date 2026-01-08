package androidx.core.location;

import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.GpsStatusTransport f33a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ GnssStatusCompat c;

    public /* synthetic */ h(LocationManagerCompat.GpsStatusTransport gpsStatusTransport, Executor executor, GnssStatusCompat gnssStatusCompat) {
        this.f33a = gpsStatusTransport;
        this.b = executor;
        this.c = gnssStatusCompat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.GpsStatusTransport.b(this.f33a, this.b, this.c);
    }
}
