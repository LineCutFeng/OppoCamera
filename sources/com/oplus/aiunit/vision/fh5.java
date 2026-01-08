package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DetectingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$requestTextureBtimap$1", f = "DetectingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fh5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Bitmap, Unit> $onBitmapReceive;
    final /* synthetic */ float $thumbialSize;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ioa, Boolean> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Function1<Bitmap, Unit> $onBitmapReceive;
        final /* synthetic */ float $thumbialSize;
        final /* synthetic */ vg5 this$0;

        /* compiled from: DetectingVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$requestTextureBtimap$1$1$1", f = "DetectingVM.kt", i = {0}, l = {587}, m = "invokeSuspend", n = {"$this$inner"}, s = {"L$0"})
        /* renamed from: com.oplus.aiunit.vision.fh5$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0186a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Bitmap, Unit> $onBitmapReceive;
            final /* synthetic */ ioa $texture;
            final /* synthetic */ float $thumbialSize;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ vg5 this$0;

            /* compiled from: DetectingVM.kt */
            /* renamed from: com.oplus.aiunit.vision.fh5$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0187a extends Lambda implements Function0<String> {
                public static final C0187a INSTANCE = new C0187a();

                public C0187a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[requestTextureBtimap]: texture to bitmap is null.";
                }
            }

            /* compiled from: DetectingVM.kt */
            /* renamed from: com.oplus.aiunit.vision.fh5$a$a$b */
            /* loaded from: classes10.dex */
            public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Function0<? extends Bitmap>, Continuation<? super Bitmap>, Object>, SuspendFunction {
                public b(Object obj) {
                    super(2, obj, EditingVM.class, "doOnGL", "doOnGL(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                }

                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Function0<? extends Bitmap> function0, Continuation<? super Bitmap> continuation) {
                    return invoke((Function0<Bitmap>) function0, continuation);
                }

                public final Object invoke(Function0<Bitmap> function0, Continuation<? super Bitmap> continuation) {
                    return ((EditingVM) this.receiver).y(function0, continuation);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0186a(float f, ioa ioa, vg5 vg5, Function1<? super Bitmap, Unit> function1, Continuation<? super C0186a> continuation) {
                super(2, continuation);
                this.$thumbialSize = f;
                this.$texture = ioa;
                this.this$0 = vg5;
                this.$onBitmapReceive = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0186a aVar = new C0186a(this.$thumbialSize, this.$texture, this.this$0, this.$onBitmapReceive, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    float coerceAtMost = RangesKt.coerceAtMost(this.$thumbialSize / ((float) Math.max(this.$texture.getWidth(), this.$texture.getHeight())), 1.0f);
                    ioa ioa = this.$texture;
                    b bVar = new b(this.this$0.f9810a);
                    this.L$0 = (CoroutineScope) this.L$0;
                    this.label = 1;
                    obj = loa.b(ioa, coerceAtMost, bVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null) {
                    kg8.c("DetectingVM", 3, C0187a.INSTANCE);
                    return Unit.INSTANCE;
                }
                this.$onBitmapReceive.invoke(bitmap);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0186a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vg5 vg5, CoroutineScope coroutineScope, float f, Function1<? super Bitmap, Unit> function1) {
            super(1);
            this.this$0 = vg5;
            this.$$this$launch = coroutineScope;
            this.$thumbialSize = f;
            this.$onBitmapReceive = function1;
        }

        public final Boolean invoke(ioa ioa) {
            Intrinsics.checkNotNullParameter(ioa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            kg8.b("DetectingVM", 3, "[requestTextureBtimap] subscribeUntilConsumed , texture:" + ioa);
            if (!this.this$0.e) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, tfj.b(Dispatchers.INSTANCE), null, new C0186a(this.$thumbialSize, ioa, this.this$0, this.$onBitmapReceive, null), 2, null);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fh5(vg5 vg5, float f, Function1<? super Bitmap, Unit> function1, Continuation<? super fh5> continuation) {
        super(2, continuation);
        this.this$0 = vg5;
        this.$thumbialSize = f;
        this.$onBitmapReceive = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        fh5 fh5 = new fh5(this.this$0, this.$thumbialSize, this.$onBitmapReceive, continuation);
        fh5.L$0 = obj;
        return fh5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            vg5 vg5 = this.this$0;
            xpa xpa = vg5.c;
            if (xpa != null) {
                han.m(xpa, "Pipeline/MainTexture", true, new a(vg5, coroutineScope, this.$thumbialSize, this.$onBitmapReceive));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fh5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
