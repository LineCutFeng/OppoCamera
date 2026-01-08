package androidx.core.location;

import androidx.core.location.LocationManagerCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.CancellableLocationListener f26a;

    public /* synthetic */ a(LocationManagerCompat.CancellableLocationListener cancellableLocationListener) {
        this.f26a = cancellableLocationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.CancellableLocationListener.b(this.f26a);
    }
}
