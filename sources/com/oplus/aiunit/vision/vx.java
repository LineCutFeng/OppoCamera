package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.backup.sdk.common.utils.ModuleType;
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
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: AiCompositionProxyImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$execute$2", f = "AiCompositionProxyImpl.kt", i = {}, l = {ModuleType.TYPE_CALLRECORD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class vx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Boolean, Bitmap, Unit> $sourceBitmapListener;
    int label;
    final /* synthetic */ px this$0;

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "execute. wait enter Animation Prepared, start";
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$execute$2$2", f = "AiCompositionProxyImpl.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ px this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(px pxVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = pxVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred<Unit> completableDeferred = this.this$0.j;
                this.label = 1;
                if (completableDeferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Boolean, Bitmap, Unit> {
        final /* synthetic */ Function2<Boolean, Bitmap, Unit> $sourceBitmapListener;
        final /* synthetic */ px this$0;

        /* compiled from: AiCompositionProxyImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function2<Bitmap, cz, Unit> {
            final /* synthetic */ px this$0;

            /* compiled from: AiCompositionProxyImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.vx$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0517a extends Lambda implements Function0<String> {
                final /* synthetic */ px this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0517a(px pxVar) {
                    super(0);
                    this.this$0 = pxVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("AiCompositionTimeline. End algo call. algoCostTime=");
                    long j = this.this$0.k;
                    kg8 kg8 = kg8.f6299a;
                    return wr3.a(j, sb);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(px pxVar) {
                super(2);
                this.this$0 = pxVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, cz czVar) {
                invoke(bitmap, czVar);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, cz czVar) {
                kg8.c("AiCompositionProxy", 3, new C0517a(this.this$0));
                if (czVar != null) {
                    czVar.d = bitmap;
                }
                px.b(czVar, this.this$0);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(px pxVar, Function2<? super Boolean, ? super Bitmap, Unit> function2) {
            super(2);
            this.this$0 = pxVar;
            this.$sourceBitmapListener = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap) {
            invoke(bool.booleanValue(), bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "nonParametricBitmap");
            this.this$0.r = bitmap;
            this.$sourceBitmapListener.invoke(Boolean.valueOf(z), bitmap);
            px pxVar = this.this$0;
            if (!pxVar.i) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(pxVar.f8725a, null, null, new wx(pxVar, bitmap, new a(pxVar), null), 3, null);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vx(px pxVar, Function2<? super Boolean, ? super Bitmap, Unit> function2, Continuation<? super vx> continuation) {
        super(2, continuation);
        this.this$0 = pxVar;
        this.$sourceBitmapListener = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vx(this.this$0, this.$sourceBitmapListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("AiCompositionProxy", 3, a.INSTANCE);
            b bVar = new b(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(300, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Unit unit = (Unit) obj;
        px pxVar = this.this$0;
        pxVar.g.a(new c(pxVar, this.$sourceBitmapListener));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
