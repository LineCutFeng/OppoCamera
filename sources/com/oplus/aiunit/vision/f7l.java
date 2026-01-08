package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatHandler.kt */
/* loaded from: classes6.dex */
public final class f7l {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4024a = LazyKt.lazy(new d7l(this));
    public final Lazy b = LazyKt.lazy(new e7l(this));
    public final Context c;
    public final a8l d;
    public final j0c e;
    public final Executor f;

    public f7l(Context context, a8l a8l, j0c j0c) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newSingleThreadExecutor, "executor");
        this.c = context;
        this.d = a8l;
        this.e = j0c;
        this.f = newSingleThreadExecutor;
    }

    public final void a(String str, Pair<String, String>... pairArr) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(pairArr, "keyValue");
        j0c j0c = this.e;
        if (j0c != null) {
            StringBuilder a2 = yxh.a("event ", str, ",value ");
            a2.append(MapsKt.toMap(pairArr));
            j0c.b(j0c, "IPv6 StatHandler", a2.toString(), null, 12);
        }
    }
}
