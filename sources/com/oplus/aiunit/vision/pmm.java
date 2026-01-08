package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libsync.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.OkHttp;

/* compiled from: TrackException.kt */
/* loaded from: classes6.dex */
public final class pmm {

    /* renamed from: a  reason: collision with root package name */
    public static volatile rmm f8572a;
    public static final pmm c = new pmm();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TrackException.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<C0391a> {
        public static final a INSTANCE = new a();

        /* compiled from: TrackException.kt */
        /* renamed from: com.oplus.aiunit.vision.pmm$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C0391a implements IExceptionProcess {
            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public final boolean filter(Thread thread, Throwable th) {
                if (th != null) {
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "p1.stackTrace");
                    for (StackTraceElement stackTraceElement : ArraysKt.filterNotNull(stackTrace)) {
                        String className = stackTraceElement.getClassName();
                        if (className != null && ((StringsKt__StringsKt.contains$default(className, "okhttp", false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(className, "httpdns", false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(className, BuildConfig.FLAVOR_netrequest, false, 2, (Object) null)))) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public final xnm getKvProperties() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public final String getModuleVersion() {
                return OkHttp.VERSION;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0391a invoke() {
            return new C0391a();
        }
    }

    public static void a(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f8572a == null) {
            synchronized (pmm.class) {
                if (f8572a == null) {
                    rmm rmm = new rmm(j, context);
                    c.getClass();
                    rmm.a((IExceptionProcess) b.getValue());
                    f8572a = rmm;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
