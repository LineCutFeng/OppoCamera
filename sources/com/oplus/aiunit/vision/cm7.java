package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.BaseLoadingViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: ExtendFunction.kt */
/* loaded from: classes10.dex */
public final class cm7 {

    /* compiled from: ExtendFunction.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ext.ExtendFunctionKt$requestDecodeAllSelectionPhoto$2", f = "ExtendFunction.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ dw4 $coroutineParameter;
        final /* synthetic */ String $loadingMessage;
        final /* synthetic */ Function1<Throwable, Unit> $onError;
        final /* synthetic */ Function1<Continuation<? super T>, Object> $onExecute;
        final /* synthetic */ Function1<T, Unit> $onSuccess;
        final /* synthetic */ boolean $shouldShowDialog;
        final /* synthetic */ BaseLoadingViewModel $this_requestDecodeAllSelectionPhoto;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: ExtendFunction.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ext.ExtendFunctionKt$requestDecodeAllSelectionPhoto$2$1$1", f = "ExtendFunction.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.cm7$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0136a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $onExecute;
            int label;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0136a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C0136a> continuation) {
                super(2, continuation);
                this.$onExecute = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0136a(this.$onExecute, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super T>, Object> function1 = this.$onExecute;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
                return ((C0136a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> */
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super T, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, BaseLoadingViewModel baseLoadingViewModel, String str, dw4 dw4, Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super T, Unit> function12, Function1<? super Throwable, Unit> function13, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$shouldShowDialog = z;
            this.$this_requestDecodeAllSelectionPhoto = baseLoadingViewModel;
            this.$loadingMessage = str;
            this.$coroutineParameter = dw4;
            this.$onExecute = function1;
            this.$onSuccess = function12;
            this.$onError = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$shouldShowDialog, this.$this_requestDecodeAllSelectionPhoto, this.$loadingMessage, this.$coroutineParameter, this.$onExecute, this.$onSuccess, this.$onError, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    boolean z = this.$shouldShowDialog;
                    BaseLoadingViewModel baseLoadingViewModel = this.$this_requestDecodeAllSelectionPhoto;
                    String str = this.$loadingMessage;
                    dw4 dw4 = this.$coroutineParameter;
                    Function1<Continuation<? super T>, Object> function1 = this.$onExecute;
                    Result.Companion companion = Result.Companion;
                    if (z) {
                        ((MutableLiveData) baseLoadingViewModel.C().f15280a.getValue()).postValue(str);
                    }
                    CoroutineContext plus = dw4.b.plus(new CoroutineName(dw4.f3443a));
                    C0136a aVar = new C0136a(function1, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(plus, aVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = Result.m99constructorimpl(obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            boolean z2 = this.$shouldShowDialog;
            BaseLoadingViewModel baseLoadingViewModel2 = this.$this_requestDecodeAllSelectionPhoto;
            Function1<T, Unit> function12 = this.$onSuccess;
            if (Result.m106isSuccessimpl(obj2)) {
                if (z2) {
                    ((MutableLiveData) baseLoadingViewModel2.C().b.getValue()).postValue(Boxing.boxBoolean(false));
                }
                function12.invoke(obj2);
            }
            boolean z3 = this.$shouldShowDialog;
            BaseLoadingViewModel baseLoadingViewModel3 = this.$this_requestDecodeAllSelectionPhoto;
            Function1<Throwable, Unit> function13 = this.$onError;
            Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
            if (r8 != null) {
                if (z3) {
                    ((MutableLiveData) baseLoadingViewModel3.C().b.getValue()).postValue(Boxing.boxBoolean(false));
                }
                function13.invoke(r8);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> Job a(BaseLoadingViewModel baseLoadingViewModel, dw4 dw4, boolean z, String str, Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super T, Unit> function12, Function1<? super Throwable, Unit> function13) {
        Intrinsics.checkNotNullParameter(baseLoadingViewModel, "<this>");
        Intrinsics.checkNotNullParameter(dw4, "coroutineParameter");
        Intrinsics.checkNotNullParameter(str, "loadingMessage");
        Intrinsics.checkNotNullParameter(function1, "onExecute");
        Intrinsics.checkNotNullParameter(function12, "onSuccess");
        Intrinsics.checkNotNullParameter(function13, "onError");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(baseLoadingViewModel), null, null, new a(z, baseLoadingViewModel, str, dw4, function1, function12, function13, null), 3, null);
    }

    public static void b(BaseLoadingViewModel baseLoadingViewModel, dw4 dw4, Function1 function1, Function1 function12, Function1 function13) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.common_msg_loading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        a(baseLoadingViewModel, dw4, false, string, function1, function12, function13);
    }
}
