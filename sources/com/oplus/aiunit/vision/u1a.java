package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: IAIEliminateScope.kt */
/* loaded from: classes10.dex */
public final class u1a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f10613a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: IAIEliminateScope.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("EliminateScope", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: IAIEliminateScope.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("EliminateScope", 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    public static final ExecutorCoroutineDispatcher a(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) f10613a.getValue();
    }

    public static final ExecutorCoroutineDispatcher b(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) b.getValue();
    }
}
