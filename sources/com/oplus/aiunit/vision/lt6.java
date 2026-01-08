package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSuperTextState.kt */
/* loaded from: classes10.dex */
public final class lt6 implements yil {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ jt6 f6911a;

    /* compiled from: EditorSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$ocrWithPath$1$onError$1", f = "EditorSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $errorCode;
        int label;
        final /* synthetic */ jt6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jt6 jt6, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = jt6;
            this.$errorCode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$errorCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                jt6.Y(this.this$0);
                kg8.K("EditorSuperTextState", "[ocrWithPath], ocrPathWithCache error, errorCode:" + this.$errorCode, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$ocrWithPath$1$onSuccess$1", f = "EditorSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ o90 $resultWrap;
        int label;
        final /* synthetic */ jt6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o90 o90, jt6 jt6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$resultWrap = o90;
            this.this$0 = jt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$resultWrap, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                o90 o90 = this.$resultWrap;
                n90 n90 = o90.b;
                if (n90 != null) {
                    jt6 jt6 = this.this$0;
                    if (o90.b()) {
                        ohl ohl = jt6.O;
                        ohl.getClass();
                        Intrinsics.checkNotNullParameter(n90, "aiUnitOCRResult");
                        SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
                        if (superTextSelectionLayout != null) {
                            superTextSelectionLayout.setData(n90.a());
                        }
                    }
                }
                jt6 jt62 = this.this$0;
                if (jt62.b.c0.left < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jt62.z = true;
                } else {
                    jt62.O.b(true);
                    jt6.Y(this.this$0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public lt6(jt6 jt6) {
        this.f6911a = jt6;
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void a(o90 o90) {
        Intrinsics.checkNotNullParameter(o90, "resultWrap");
        jt6 jt6 = this.f6911a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(jt6.u, tfj.i(Dispatchers.INSTANCE), null, new b(o90, jt6, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void onError(int i) {
        jt6 jt6 = this.f6911a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(jt6.u, tfj.i(Dispatchers.INSTANCE), null, new a(jt6, i, null), 2, null);
    }
}
