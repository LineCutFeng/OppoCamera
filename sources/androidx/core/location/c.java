package androidx.core.location;

import android.location.GnssMeasurementsEvent;
import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.GnssMeasurementsTransport f28a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ GnssMeasurementsEvent c;

    public /* synthetic */ c(LocationManagerCompat.GnssMeasurementsTransport gnssMeasurementsTransport, Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
        this.f28a = gnssMeasurementsTransport;
        this.b = executor;
        this.c = gnssMeasurementsEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.GnssMeasurementsTransport.b(this.f28a, this.b, this.c);
    }
}
