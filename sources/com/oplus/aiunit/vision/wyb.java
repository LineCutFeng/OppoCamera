package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Address;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocationReverseGeocode.kt */
/* loaded from: classes8.dex */
public abstract class wyb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11908a;
    public volatile g62 b;

    public wyb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11908a = context;
    }

    public final g62 a() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = bl5.d(this.f11908a, "rev_geocoding", 1000, 512000, 2);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return this.b;
    }

    public abstract eq4 b(double d, double d2, int i);

    public abstract Address c(double d, double d2, int i);
}
