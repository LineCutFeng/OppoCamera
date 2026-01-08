package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: BytesBufferPool.kt */
@SourceDebugExtension({"SMAP\nBytesBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BytesBufferPool.kt\ncom/oplus/gallery/foundation/cache/memorycache/LruBytesBufferPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,464:1\n350#2,7:465\n350#2,7:472\n1855#2,2:480\n1#3:479\n*S KotlinDebug\n*F\n+ 1 BytesBufferPool.kt\ncom/oplus/gallery/foundation/cache/memorycache/LruBytesBufferPool\n*L\n368#1:465,7\n371#1:472,7\n452#1:480,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e2c extends a5a {
    public final lhh b;
    public final String c;
    public final long e;
    public long g;
    public long h;
    public final ArrayList d = new ArrayList();
    public final Lazy f = LazyKt.lazy(new b(this));

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ e2c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e2c e2c) {
            super(0);
            this.this$0 = e2c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.this$0.d, new StringBuilder("[clear] release buffer count:"));
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ e2c this$0;

        /* compiled from: BytesBufferPool.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ e2c f3520a;

            /* compiled from: BytesBufferPool.kt */
            @DebugMetadata(c = "com.oplus.gallery.foundation.cache.memorycache.LruBytesBufferPool$idleCheckHandler$2$1$handleMessage$1", f = "BytesBufferPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.e2c$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0158a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ e2c this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0158a(e2c e2c, Continuation<? super C0158a> continuation) {
                    super(2, continuation);
                    this.this$0 = e2c;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0158a(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        e2c e2c = this.this$0;
                        e2c.f(e2c.b.d, "idleCheck");
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0158a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e2c e2c, Looper looper) {
                super(looper);
                this.f3520a = e2c;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                e2c e2c = this.f3520a;
                if (e2c.h > e2c.b.d) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new C0158a(e2c, null), 3, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(e2c e2c) {
            super(0);
            this.this$0 = e2c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, Looper.getMainLooper());
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $targetSize;
        final /* synthetic */ String $trimReason;
        final /* synthetic */ e2c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, e2c e2c, long j) {
            super(0);
            this.$trimReason = str;
            this.this$0 = e2c;
            this.$targetSize = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trimToSize] [" + this.$trimReason + "] release buffer from " + this.this$0.h + " to " + this.$targetSize;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e2c(lhh lhh) {
        super(lhh.c);
        Intrinsics.checkNotNullParameter(lhh, "config");
        this.b = lhh;
        this.c = "LruBytesBufferPool." + lhh.f6773a;
        this.e = (long) lhh.f;
    }

    @Override // com.oplus.aiunit.vision.a5a
    public final synchronized void a() {
        kg8.c(this.c, 3, new a(this));
        f(0, IndexProtocol.METHOD_CLEAR);
    }

    @Override // com.oplus.aiunit.vision.a5a
    public final synchronized ai2 b(int i) {
        int i2;
        ai2 ai2;
        ai2 ai22;
        boolean z;
        Iterator it = this.d.iterator();
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            i2 = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (((ai2) it.next()).c.length == i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i3++;
        }
        if (i3 < 0 && i > 0) {
            Iterator it2 = this.d.iterator();
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (qxi.k(((ai2) it2.next()).c.length, i, ((int) this.b.e) * i)) {
                    i2 = i4;
                    break;
                } else {
                    i4++;
                }
            }
            i3 = i2;
        }
        ArrayList arrayList = this.d;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (i3 < 0 || i3 > arrayList.size() - 1) {
            z2 = true;
        }
        ai2 = null;
        if (!z2) {
            ai22 = (ai2) this.d.remove(i3);
        } else {
            ai22 = null;
        }
        if (ai22 != null) {
            this.h -= (long) ai22.c.length;
            e();
            ai2 = ai22;
        }
        return ai2;
    }

    @Override // com.oplus.aiunit.vision.a5a
    public final synchronized void c(int i) {
        try {
            if (i > 20) {
                a();
            } else {
                if (!(i == 15 || i == 20)) {
                    long j = this.b.d;
                    f(j, "onTrimMemory-" + i);
                }
                f(this.b.b / ((long) 2), "onTrimMemory-" + i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.a5a
    public final synchronized void d(ai2 ai2) {
        Intrinsics.checkNotNullParameter(ai2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        ArrayList arrayList = this.d;
        ai2.f1940a = 0;
        ai2.b = 0;
        ai2.d = true;
        arrayList.add(ai2);
        this.h += (long) ai2.c.length;
        f(this.b.b, "evict");
        if (this.g <= 0 && this.h > this.b.d) {
            this.g = SystemClock.elapsedRealtime();
            ((Handler) this.f.getValue()).sendEmptyMessageDelayed(0, this.e);
        }
    }

    public final void e() {
        if (this.g > 0 && this.h <= this.b.d) {
            this.g = 0;
            ((Handler) this.f.getValue()).removeMessages(0);
        }
    }

    public final synchronized void f(long j, String str) {
        if (this.h > j) {
            kg8.c(this.c, 3, new c(str, this, j));
            while (true) {
                long j2 = this.h;
                if (j2 > j) {
                    ai2 ai2 = (ai2) this.d.remove(0);
                    int length = ai2.c.length;
                    ai2.f1940a = 0;
                    ai2.b = 0;
                    this.h = j2 - ((long) length);
                } else {
                    e();
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [('[' char), (wrap: com.oplus.aiunit.vision.ai2 : 0x0016: CHECK_CAST (r2v11 com.oplus.aiunit.vision.ai2 A[REMOVE]) = (com.oplus.aiunit.vision.ai2) (wrap: java.lang.Object : 0x0012: INVOKE  (r2v10 java.lang.Object A[REMOVE]) = (r1v1 java.util.Iterator) type: INTERFACE call: java.util.Iterator.next():java.lang.Object)), (']' char)] */
    public final synchronized String toString() {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('[');
            sb3.append((ai2) it.next());
            sb3.append(']');
            sb2.append(sb3.toString());
        }
        sb = new StringBuilder();
        sb.append("LruBytesBufferPool(listSize=");
        sb.append(this.d.size());
        sb.append(", config=");
        sb.append(this.b);
        sb.append(", memoryUsage:");
        Iterator it2 = this.d.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((ai2) it2.next()).c.length;
        }
        sb.append(i);
        sb.append(" \n details:");
        sb.append((Object) sb2);
        sb.append(')');
        return sb.toString();
    }
}
