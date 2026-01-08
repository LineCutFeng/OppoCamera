package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: CardCaseUtils.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cardcase.utils.CardCaseUtils$deleteCardCaseAlbum$1", f = "CardCaseUtils.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class u63 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $path;
    int label;

    /* compiled from: CardCaseUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.cardcase.utils.CardCaseUtils$deleteCardCaseAlbum$1$1$1", f = "CardCaseUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                kim.h(context.getString(R$string.base_card_case_toast_switch_off));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u63(List<fue> list, Continuation<? super u63> continuation) {
        super(2, continuation);
        this.$path = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u63(this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<fue> list = this.$path;
            if (list != null) {
                if (!ps7.j()) {
                    kg8.e("CardCaseUtils", "deleteCardCaseAlbum no isSupportCardCase", null);
                    return Unit.INSTANCE;
                }
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (!w63.f(context)) {
                    kg8.e("CardCaseUtils", "deleteCardCaseAlbum no isOpenCardCase", null);
                    return Unit.INSTANCE;
                } else if (!list.contains(t1l.G1)) {
                    kg8.e("CardCaseUtils", "deleteCardCaseAlbum no card case album", null);
                    return Unit.INSTANCE;
                } else {
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    w63.g(context2, false);
                    o63.b(false, false);
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    a aVar = new a(null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u63) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
