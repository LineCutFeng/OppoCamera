package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: GeoUpdateJob.kt */
/* loaded from: classes8.dex */
public final class ex8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3882a;
    public final hw8 b;
    public Job c;

    public ex8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3882a = context;
        Job job = this.c;
        if (job != null) {
            job.isActive();
        }
        this.b = new hw8(context);
    }
}
