package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.CancellationSignal;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalLocation.kt */
/* loaded from: classes9.dex */
public final class bwb implements CancellationSignal.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2557a;
    public final String b;
    public final Executor c;
    public final IMapAbility.d d;
    public final Lazy e = LazyKt.lazy(new a(this));
    public long f;
    public CancellationSignal g;

    /* compiled from: LocalLocation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<LocationManager> {
        final /* synthetic */ bwb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bwb bwb) {
            super(0);
            this.this$0 = bwb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LocationManager invoke() {
            Object systemService = this.this$0.f2557a.getSystemService("location");
            if (systemService instanceof LocationManager) {
                return (LocationManager) systemService;
            }
            return null;
        }
    }

    public bwb(Context context, String str, Executor executor, IMapAbility.d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "locationType");
        Intrinsics.checkNotNullParameter(executor, "executer");
        Intrinsics.checkNotNullParameter(dVar, "innerLocationResultCallback");
        this.f2557a = context;
        this.b = str;
        this.c = executor;
        this.d = dVar;
    }

    @SuppressLint({"MissingPermission"})
    public final void a() {
        Object obj;
        Unit unit;
        IMapAbility.d dVar = this.d;
        dVar.b(2, "network location start", null);
        this.f = System.currentTimeMillis();
        kg8.b("LocalLocation", 3, "startLocalLocation, startTime:" + this.f);
        try {
            Result.Companion companion = Result.Companion;
            LocationManager locationManager = (LocationManager) this.e.getValue();
            if (locationManager != null) {
                LocationRequest build = new LocationRequest.Builder(1000).setQuality(100).setMinUpdateDistanceMeters(100.0f).build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                CancellationSignal cancellationSignal = new CancellationSignal();
                cancellationSignal.setOnCancelListener(this);
                this.g = cancellationSignal;
                locationManager.getCurrentLocation(this.b, build, cancellationSignal, this.c, new jj2(this, 1));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.G(3, "LocalLocation", "locationManager is null");
                dVar.b(6, "location manager null", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
        if (r12 != null) {
            kg8.l("LocalLocation", 3, "startLocalLocation Exception: " + r12.getMessage(), null);
            dVar.b(6, "has exception：" + r12.getMessage(), null);
        }
    }

    public final void b() {
        CancellationSignal cancellationSignal;
        kg8.b("LocalLocation", 3, "stopLocalLocation");
        CancellationSignal cancellationSignal2 = this.g;
        boolean z = false;
        if (cancellationSignal2 != null && !cancellationSignal2.isCanceled()) {
            z = true;
        }
        if (z && (cancellationSignal = this.g) != null) {
            cancellationSignal.cancel();
        }
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        kg8.b("LocalLocation", 3, "onCancel " + this);
    }
}
