package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import com.coui.appcompat.statusbar.COUIStatusBarResponseUtil;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StatusBarClickManager.kt */
@SourceDebugExtension({"SMAP\nStatusBarClickManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatusBarClickManager.kt\ncom/oplus/gallery/foundation/uikit/systembar/StatusBarClickManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1855#2,2:130\n*S KotlinDebug\n*F\n+ 1 StatusBarClickManager.kt\ncom/oplus/gallery/foundation/uikit/systembar/StatusBarClickManager\n*L\n40#1:130,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m8l {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f7084a = new ArrayList();
    public static final i8l b = new i8l();
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final Lazy d = LazyKt.lazy(c.INSTANCE);
    public static final Lazy e = LazyKt.lazy(b.INSTANCE);
    @SuppressLint({"StaticFieldLeak"})
    public static COUIStatusBarResponseUtil f;

    /* compiled from: StatusBarClickManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Runnable> {
        public static final a INSTANCE = new a();

        /* compiled from: StatusBarClickManager.kt */
        /* renamed from: com.oplus.aiunit.vision.m8l$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0326a extends Lambda implements Function0<String> {
            public static final C0326a INSTANCE = new C0326a();

            public C0326a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("registerStatusBarResponseAction before onResume utils:");
                sb.append(m8l.f);
                sb.append(" size:");
                return z53.b(m8l.f7084a, sb);
            }
        }

        public a() {
            super(0);
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2() {
            Object obj;
            Unit unit;
            ArrayList arrayList = m8l.f7084a;
            try {
                Result.Companion companion = Result.Companion;
                kg8.c("StatusClickManager", 3, C0326a.INSTANCE);
                COUIStatusBarResponseUtil cOUIStatusBarResponseUtil = m8l.f;
                if (cOUIStatusBarResponseUtil != null) {
                    cOUIStatusBarResponseUtil.onResume();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.l("StatusClickManager", 3, "registerStatusBarResponseAction", r2);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new l8l();
        }
    }

    /* compiled from: StatusBarClickManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<oa1<Handler>> {
        public static final b INSTANCE = new b();

        /* compiled from: StatusBarClickManager.kt */
        @SourceDebugExtension({"SMAP\nStatusBarClickManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatusBarClickManager.kt\ncom/oplus/gallery/foundation/uikit/systembar/StatusBarClickManager$statusBarHandlerAsyncObj$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Handler> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                HandlerThread handlerThread = new HandlerThread("handlerAsync");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final oa1<Handler> invoke() {
            return new oa1<>(y41.f12395a, "handlerAsync", false, a.INSTANCE, 4);
        }
    }

    /* compiled from: StatusBarClickManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Runnable> {
        public static final c INSTANCE = new c();

        /* compiled from: StatusBarClickManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("unRegisterStatusBarResponseAction before onPause utils:");
                sb.append(m8l.f);
                sb.append(" size:");
                return z53.b(m8l.f7084a, sb);
            }
        }

        public c() {
            super(0);
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2() {
            Object obj;
            ArrayList arrayList = m8l.f7084a;
            try {
                Result.Companion companion = Result.Companion;
                kg8.c("StatusClickManager", 3, a.INSTANCE);
                COUIStatusBarResponseUtil cOUIStatusBarResponseUtil = m8l.f;
                if (cOUIStatusBarResponseUtil != null) {
                    cOUIStatusBarResponseUtil.onPause();
                }
                m8l.f = null;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.l("StatusClickManager", 3, "registerStatusBarResponseAction", r2);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new n8l();
        }
    }
}
