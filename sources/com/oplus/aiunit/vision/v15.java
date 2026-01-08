package com.oplus.aiunit.vision;

import android.text.TextUtils;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CutVideoTask.kt */
/* loaded from: classes11.dex */
public final class v15<T> {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f11064a;
    public final wcj b;
    public final String c;
    public final ii7<T> d;

    /* compiled from: CutVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] outputTmpVideoPath is null";
        }
    }

    /* compiled from: CutVideoTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.CutVideoTask$run$2", f = "CutVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ v15<T> this$0;

        /* compiled from: CutVideoTask.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[run] save video fail";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v15<T> v15, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = v15;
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
                v15<T> v15 = this.this$0;
                if (!v15.f11064a.Z(v15.b, v15.c)) {
                    kg8.s("CutVideoTask", 3, null, a.INSTANCE, 4);
                    this.this$0.d.b(new eme<>(4, v3j.a(4), null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public v15(ch6 ch6, wcj wcj, String str, ii7<T> ii7) {
        Intrinsics.checkNotNullParameter(ch6, "videoEngine");
        Intrinsics.checkNotNullParameter(wcj, "saveVideoData");
        Intrinsics.checkNotNullParameter(str, "outputTmpVideoPath");
        Intrinsics.checkNotNullParameter(ii7, "exportListener");
        this.f11064a = ch6;
        this.b = wcj;
        this.c = str;
        this.d = ii7;
    }

    public final void a() {
        if (TextUtils.isEmpty(this.c)) {
            kg8.s("CutVideoTask", 3, null, a.INSTANCE, 4);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new b(this, null), 2, null);
        }
    }
}
