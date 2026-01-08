package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.aicomposition.Constant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: AiCompositionProxyImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$resume$2", f = "AiCompositionProxyImpl.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ly extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ sy $record;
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
            return "resume. wait enter Animation Prepared, start";
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$resume$2$2", f = "AiCompositionProxyImpl.kt", i = {}, l = {EventType.SCENE_MODE_AUDIO_CALL}, m = "invokeSuspend", n = {}, s = {})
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
        final /* synthetic */ sy $record;
        final /* synthetic */ Function2<Boolean, Bitmap, Unit> $sourceBitmapListener;
        final /* synthetic */ px this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(px pxVar, Function2<? super Boolean, ? super Bitmap, Unit> function2, sy syVar) {
            super(2);
            this.this$0 = pxVar;
            this.$sourceBitmapListener = function2;
            this.$record = syVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap) {
            invoke(bool.booleanValue(), bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap) {
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(bitmap, "nonParametricBitmap");
            this.this$0.r = bitmap;
            this.$sourceBitmapListener.invoke(Boolean.valueOf(z), bitmap);
            sy syVar = this.$record;
            Intrinsics.checkNotNullParameter(syVar, "<this>");
            Object obj = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_TYPE_LIST);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            int i = 0;
            while (true) {
                z2 = true;
                if (i >= length) {
                    z3 = true;
                    break;
                } else if (!(objArr[i] instanceof String)) {
                    z3 = false;
                    break;
                } else {
                    i++;
                }
            }
            if (!z3) {
                objArr = new String[0];
            }
            String[] strArr = (String[]) objArr;
            Object obj2 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RECT_LIST);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj2;
            int length2 = objArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z4 = true;
                    break;
                } else if (!(objArr2[i2] instanceof RectF)) {
                    z4 = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z4) {
                objArr2 = new RectF[0];
            }
            RectF[] rectFArr = (RectF[]) objArr2;
            Object obj3 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RATIO_TYPE_LIST);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj3;
            int length3 = objArr3.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    break;
                } else if (!(objArr3[i3] instanceof Integer)) {
                    z2 = false;
                    break;
                } else {
                    i3++;
                }
            }
            if (!z2) {
                objArr3 = new Integer[0];
            }
            Object obj4 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_CODE);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj4).intValue();
            Object obj5 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_SPECIFY_CODE);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            int intValue2 = ((Integer) obj5).intValue();
            Object obj6 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_MSG);
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj6;
            Object obj7 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_ROTATION_ANGLE);
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Float");
            float floatValue = ((Float) obj7).floatValue();
            Object obj8 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_TILT_X_ANGLE);
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Float");
            float floatValue2 = ((Float) obj8).floatValue();
            Object obj9 = syVar.d().get(Constant.AI_COMPOSITION_KEY_RESPONSE_TILT_Y_ANGLE);
            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Float");
            cz czVar = new cz(intValue, intValue2, str, null, floatValue, floatValue2, ((Float) obj9).floatValue(), bx.a(ArraysKt.toList(strArr), ArraysKt.toList(rectFArr), ArraysKt.toList((Integer[]) objArr3)));
            czVar.d = bitmap;
            px.b(czVar, this.this$0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ly(px pxVar, Function2<? super Boolean, ? super Bitmap, Unit> function2, sy syVar, Continuation<? super ly> continuation) {
        super(2, continuation);
        this.this$0 = pxVar;
        this.$sourceBitmapListener = function2;
        this.$record = syVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ly(this.this$0, this.$sourceBitmapListener, this.$record, continuation);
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
        pxVar.g.a(new c(pxVar, this.$sourceBitmapListener, this.$record));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ly) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
