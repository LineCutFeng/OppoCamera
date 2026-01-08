package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.gallery.basebiz.widget.GestureType;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoLnSInterceptTouchEventListener.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSInterceptTouchEventListener$processTouchEvent$1", f = "PhotoLnSInterceptTouchEventListener.kt", i = {}, l = {169, TsExtractor.TS_STREAM_TYPE_AC4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class hxf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ Function1<MotionEvent, Unit> $listener;
    int label;
    final /* synthetic */ jxf this$0;

    /* compiled from: PhotoLnSInterceptTouchEventListener.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ jxf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jxf jxf, MotionEvent motionEvent) {
            super(0);
            this.this$0 = jxf;
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[processTouchEvent] customGestureType=" + this.this$0.q + " event=" + this.$event;
        }
    }

    /* compiled from: PhotoLnSInterceptTouchEventListener.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSInterceptTouchEventListener$processTouchEvent$1$2", f = "PhotoLnSInterceptTouchEventListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ Function1<MotionEvent, Unit> $listener;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super MotionEvent, Unit> function1, MotionEvent motionEvent, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$listener = function1;
            this.$event = motionEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$listener, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$listener.invoke(this.$event);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hxf(jxf jxf, MotionEvent motionEvent, Function1<? super MotionEvent, Unit> function1, Continuation<? super hxf> continuation) {
        super(2, continuation);
        this.this$0 = jxf;
        this.$event = motionEvent;
        this.$listener = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hxf(this.this$0, this.$event, this.$listener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = jxf.s;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jxf jxf = this.this$0;
        jxf.q = GestureType.LONG_PRESS;
        kg8.i("PhotoLnSInterceptTouchEventListener", new a(jxf, this.$event), 2);
        MainCoroutineDispatcher immediate = tfj.i(Dispatchers.INSTANCE).getImmediate();
        b bVar = new b(this.$listener, this.$event, null);
        this.label = 2;
        if (BuildersKt.withContext(immediate, bVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hxf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
