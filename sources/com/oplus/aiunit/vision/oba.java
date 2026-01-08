package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: IGroupPhotoScope.kt */
/* loaded from: classes9.dex */
public final class oba {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f7967a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: IGroupPhotoScope.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("GroupPhotoScope", 0));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }
}
