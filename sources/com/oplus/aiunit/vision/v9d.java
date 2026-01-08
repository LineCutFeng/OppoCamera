package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import com.oplus.aiunit.vision.l9j;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MoveToSafeBoxOperation.kt */
/* loaded from: classes8.dex */
public final class v9d extends mz1<String> {
    public final int d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public final /* synthetic */ w9d i;

    /* compiled from: MoveToSafeBoxOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements rka {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v9d f11153a;
        public final /* synthetic */ w9d b;
        public final /* synthetic */ List<String> c;
        public final /* synthetic */ CountDownLatch d;

        /* compiled from: MoveToSafeBoxOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveToSafeBoxOperation$startSafeBox$batchProcess$1$processOneBatch$1$onFinished$2", f = "MoveToSafeBoxOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.v9d$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0511a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $count;
            final /* synthetic */ l9j.a $taskInfo;
            int label;
            final /* synthetic */ w9d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0511a(w9d w9d, l9j.a aVar, int i, Continuation<? super C0511a> continuation) {
                super(2, continuation);
                this.this$0 = w9d;
                this.$taskInfo = aVar;
                this.$count = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0511a(this.this$0, this.$taskInfo, this.$count, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long j;
                Throwable th;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    w9d w9d = this.this$0;
                    l9j.a aVar = this.$taskInfo;
                    int i = this.$count;
                    Handler handler = w9d.e;
                    l9j.a aVar2 = w9d.j;
                    try {
                        j = Binder.clearCallingIdentity();
                    } catch (Throwable th2) {
                        th = th2;
                        j = 0;
                    }
                    try {
                        if (i == 0) {
                            l9j l9j = l9j.f6673a;
                            List<Integer> list = aVar.e;
                            l9j.getClass();
                            l9j.c(list);
                            l9j.d(aVar.f6674a);
                        } else {
                            e01.f().v();
                        }
                        e01.c().t("sync_incr", "sync_type_move_to_safe_box");
                        e01.o().v(aVar.f6674a);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        ov7.a(context, "menu_move_to_encrypt", aVar.f6674a);
                        HashMap hashMap = new HashMap();
                        hashMap.put("failed_count", Integer.valueOf(i));
                        hashMap.put("filtered_count", Integer.valueOf(aVar2.c));
                        handler.post(new aic(3, w9d, hashMap));
                        Binder.restoreCallingIdentity(j);
                        aaj.d();
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("failed_count", Integer.valueOf(i));
                        hashMap2.put("filtered_count", Integer.valueOf(aVar2.c));
                        handler.post(new d05(1, w9d, hashMap2));
                        Binder.restoreCallingIdentity(j);
                        aaj.d();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0511a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(v9d v9d, w9d w9d, List<String> list, CountDownLatch countDownLatch) {
            this.f11153a = v9d;
            this.b = w9d;
            this.c = list;
            this.d = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void a() {
            this.b.m = false;
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onFinished(int i, int i2) {
            w9d w9d = this.b;
            boolean z = w9d.l;
            v9d v9d = this.f11153a;
            if (z) {
                int i3 = v9d.d;
                w9d.k = i3 - (RangesKt.coerceAtMost(v9d.f * 500, i3) - i2);
            } else {
                w9d.k += i2;
            }
            int i4 = w9d.k;
            if (i == 0) {
                mq.b("printSafeBoxResultLog, result = SUCCESS, failedCount = ", i4, "MoveToSafeBoxOperation", 3);
            } else if (i == 1) {
                mq.b("printSafeBoxResultLog, result = FAILED_PERMISSION_DENIED, failedCount = ", i4, "MoveToSafeBoxOperation", 3);
            } else if (i == 2) {
                mq.b("printSafeBoxResultLog, result = FAILED_OTHER_REASON, failedCount = ", i4, "MoveToSafeBoxOperation", 3);
            } else if (i == 3) {
                mq.b("printSafeBoxResultLog, result = MOVE_RESULT_FAILED_GUIDE, failedCount = ", i4, "MoveToSafeBoxOperation", 3);
            }
            CountDownLatch countDownLatch = this.d;
            if (i == 3) {
                w9d.e.post(new qim(w9d, 2));
                w9d.k = 0;
                w9d.l = false;
                w9d.m = false;
                countDownLatch.countDown();
                v9d.c = true;
                return;
            }
            if (v9d.f == v9d.e || w9d.l) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO().plus(tfj.f10336a), null, new C0511a(w9d, w9d.j.a(), w9d.k, null), 2, null);
                w9d.k = 0;
                w9d.l = false;
                w9d.m = false;
                v9d.c = true;
            }
            w9d.m = false;
            countDownLatch.countDown();
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onProgress(int i) {
            v9d v9d = this.f11153a;
            int i2 = v9d.e;
            w9d w9d = this.b;
            if (i2 > 1) {
                v9d.h = i;
                int size = this.c.size();
                int i3 = v9d.g + ((size * (i - v9d.h)) / 100);
                v9d.g = i3;
                int i4 = (i3 * 100) / v9d.d;
                Function1<Integer, Unit> function1 = w9d.d;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i4));
                    return;
                }
                return;
            }
            Function1<Integer, Unit> function12 = w9d.d;
            if (function12 != null) {
                function12.invoke(Integer.valueOf(i));
            }
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onStarted() {
            this.f11153a.h = 0;
            this.b.m = true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v9d(w9d w9d, List<String> list) {
        super(list, 500);
        this.i = w9d;
        int size = w9d.j.f6674a.size();
        this.d = size;
        this.e = ((size + 500) - 1) / 500;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.f++;
        w9d w9d = this.i;
        int[] intArray = CollectionsKt.toIntArray(ArraysKt___ArraysKt.take(w9d.j.b, 500));
        l9j.a aVar = w9d.j;
        int[] intArray2 = CollectionsKt.toIntArray(ArraysKt___ArraysKt.drop(aVar.b, 500));
        Intrinsics.checkNotNullParameter(intArray2, "<set-?>");
        aVar.b = intArray2;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Lazy lazy = aaj.f1841a;
        a aVar2 = new a(this, w9d, list, countDownLatch);
        Intrinsics.checkNotNullParameter(list, "sources");
        Intrinsics.checkNotNullParameter(intArray, "imageTypes");
        aaj.b().f(list, intArray, aVar2);
        countDownLatch.await();
        return CollectionsKt.emptyList();
    }
}
