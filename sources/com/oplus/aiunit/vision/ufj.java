package com.oplus.aiunit.vision;

import android.util.Log;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ScopeDomain.kt */
@SourceDebugExtension({"SMAP\nScopeDomain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeDomain.kt\ncom/oplus/andes/photos/kit/search/db/ScopeDomainKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,43:1\n48#2,4:44\n*S KotlinDebug\n*F\n+ 1 ScopeDomain.kt\ncom/oplus/andes/photos/kit/search/db/ScopeDomainKt\n*L\n27#1:44,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ufj {

    /* renamed from: a  reason: collision with root package name */
    public static final c f10794a = new c(CoroutineExceptionHandler.Key);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<CoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getDefault();
        }
    }

    /* compiled from: ScopeDomain.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<MainCoroutineDispatcher> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MainCoroutineDispatcher invoke() {
            return Dispatchers.getMain();
        }
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 ScopeDomain.kt\ncom/oplus/andes/photos/kit/search/db/ScopeDomainKt\n*L\n1#1,110:1\n29#2,2:111\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Key key) {
            super(key);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext coroutineContext, Throwable th) {
            Log.e("ScopeDomain", "ScopeDomain: ", th);
        }
    }
}
