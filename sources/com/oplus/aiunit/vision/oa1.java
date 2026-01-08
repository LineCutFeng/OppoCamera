package com.oplus.aiunit.vision;

import android.os.Process;
import com.oplus.channel.client.data.Action;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AsyncObj.kt */
/* loaded from: classes10.dex */
public final class oa1<T> {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f7955a;
    public final String b;
    public final boolean c;
    public final Function0<T> d;
    public volatile T e;
    public volatile boolean f;
    public final ArrayList<Function1<T, Unit>> g;
    public final ReentrantLock h;

    /* compiled from: AsyncObj.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ oa1<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oa1<T> oa1) {
            super(0);
            this.this$0 = oa1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getIt: obj:" + this.this$0.e + " isLoading:" + this.this$0.f;
        }
    }

    /* compiled from: AsyncObj.kt */
    @DebugMetadata(c = "com.oplus.gallery.standard_lib.ui.util.AsyncObj$getIt$1$2", f = "AsyncObj.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ oa1<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(oa1<T> oa1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = oa1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                oa1<T> oa1 = this.this$0;
                if (oa1.c) {
                    int threadPriority = Process.getThreadPriority(0);
                    try {
                        Process.setThreadPriority(-10);
                        oa1<T> oa12 = this.this$0;
                        oa12.e = oa12.d.invoke();
                    } finally {
                        Process.setThreadPriority(threadPriority);
                    }
                } else {
                    oa1.e = oa1.d.invoke();
                }
                this.this$0.c();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AsyncObj.kt */
    @DebugMetadata(c = "com.oplus.gallery.standard_lib.ui.util.AsyncObj$notifyCallback$1", f = "AsyncObj.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $performCallback;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$performCallback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$performCallback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$performCallback.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AsyncObj.kt */
    @SourceDebugExtension({"SMAP\nAsyncObj.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncObj.kt\ncom/oplus/gallery/standard_lib/ui/util/AsyncObj$notifyCallback$performCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1855#2,2:126\n*S KotlinDebug\n*F\n+ 1 AsyncObj.kt\ncom/oplus/gallery/standard_lib/ui/util/AsyncObj$notifyCallback$performCallback$1\n*L\n107#1:126,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ oa1<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(oa1<T> oa1) {
            super(0);
            this.this$0 = oa1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            oa1<T> oa1 = this.this$0;
            ReentrantLock reentrantLock = oa1.h;
            reentrantLock.lock();
            try {
                kg8.e("AsyncObj", "notifyCallback: ", null);
                Iterator<Function1<T, Unit>> it = oa1.g.iterator();
                while (it.hasNext()) {
                    Function1<T, Unit> next = it.next();
                    T t = oa1.e;
                    if (t != null) {
                        next.invoke(t);
                    }
                }
                oa1.g.clear();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public oa1() {
        throw null;
    }

    public oa1(CoroutineScope coroutineScope, String str, boolean z, Function0 function0, int i) {
        str = (i & 2) != 0 ? "AsyncObj" : str;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "objFun");
        this.f7955a = coroutineScope;
        this.b = str;
        this.c = z;
        this.d = function0;
        this.g = new ArrayList<>();
        this.h = new ReentrantLock();
    }

    public final void a() {
        kg8.e(this.b, Action.LIFE_CIRCLE_VALUE_DESTROY, null);
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            this.g.clear();
            this.f = false;
            this.e = null;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "func");
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            kg8.c(this.b, 3, new a(this));
            this.g.add(function1);
            if (this.e != null) {
                c();
            } else if (!this.f) {
                this.f = true;
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.f7955a, tfj.b(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new b(this, null), 2, null);
            } else {
                return;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c() {
        CoroutineContext coroutineContext;
        kg8.e(this.b, "notifyCallback", null);
        d dVar = new d(this);
        if (this.c) {
            coroutineContext = tfj.a(Dispatchers.INSTANCE);
        } else {
            coroutineContext = tfj.i(Dispatchers.INSTANCE).getImmediate();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f7955a, coroutineContext, null, new c(dVar, null), 2, null);
    }
}
