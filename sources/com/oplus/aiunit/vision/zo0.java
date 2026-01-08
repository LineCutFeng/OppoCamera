package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AllAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$dealCardCaseBanner$2", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zo0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isCreate;
    final /* synthetic */ Function0<Unit> $uiFunc;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AllAlbumSetViewModel this$0;

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$dealCardCaseBanner$2$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $uiFunc;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$uiFunc = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$uiFunc, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$uiFunc.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zo0(boolean z, AllAlbumSetViewModel allAlbumSetViewModel, Function0<Unit> function0, Continuation<? super zo0> continuation) {
        super(2, continuation);
        this.$isCreate = z;
        this.this$0 = allAlbumSetViewModel;
        this.$uiFunc = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        zo0 zo0 = new zo0(this.$isCreate, this.this$0, this.$uiFunc, continuation);
        zo0.L$0 = obj;
        return zo0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            boolean z2 = this.$isCreate;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            SharedPreferences f = r8j.f(context, "sp_name_card_case");
            if (z2) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                w63.g(context2, true);
                s8j.a(f, r53.INSTANCE);
            } else {
                s8j.a(f, new s53(f.getInt("sp_key_card_case_banner_ignore_count", 0) + 1));
            }
            t53 value = this.this$0.C.getValue();
            if (value != null) {
                z = value.a();
            } else {
                z = false;
            }
            if (this.$isCreate) {
                ynm.c(kom.b, "200600217", "2006002", null, false, new l63(z, "2"), 12);
            } else {
                b63.f2224a.getClass();
                b63.i(false);
                ynm.c(kom.b, "200600217", "2006002", null, false, new l63(z, "1"), 12);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, tfj.i(Dispatchers.INSTANCE), null, new a(this.$uiFunc, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zo0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
