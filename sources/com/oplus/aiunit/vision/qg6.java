package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.deepthinker.sdk.app.userprofile.labels.CommuteWayLabel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorEffectConvertHelper.kt */
/* loaded from: classes10.dex */
public final class qg6 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8980a;
    public final fca b;
    public final xpa c;
    public final Lazy d = LazyKt.lazy(new ng6(this));
    public final Lazy e = LazyKt.lazy(mg6.INSTANCE);
    public final Lazy f = LazyKt.lazy(lg6.INSTANCE);
    public final Lazy g = LazyKt.lazy(new og6(this));
    public final Lazy h = LazyKt.lazy(new pg6(this));

    public qg6(Application application, xpa xpa, fca fca) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(fca, "info");
        Intrinsics.checkNotNullParameter(xpa, CommuteWayLabel.BUS_TAG);
        this.f8980a = application;
        this.b = fca;
        this.c = xpa;
    }
}
