package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$disbandPersonPetGroups$1", f = "PersonPetAlbumSetHeaderViewDataBinding.kt", i = {0}, l = {Constant.CODE_COMPLETE_RESULT_NULL}, m = "invokeSuspend", n = {"groupIdList"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class uye extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ vye this$0;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$disbandPersonPetGroups$1$1", f = "PersonPetAlbumSetHeaderViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vye vye, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = vye;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.w();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uye(vye vye, Continuation<? super uye> continuation) {
        super(2, continuation);
        this.this$0 = vye;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uye(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Context context = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vye vye = this.this$0;
            int i2 = vye.A;
            ArrayList C = vye.y().C();
            if (C.isEmpty()) {
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, null);
            this.L$0 = C;
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = C;
        } else if (i == 1) {
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        IScanDM i3 = e01.i();
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        i3.d(list, context);
        Function1<? super Boolean, Unit> function1 = this.this$0.p;
        if (function1 != null) {
            function1.invoke(Boxing.boxBoolean(false));
        }
        fn0.h(null, null, "", null, null, null, 59);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uye) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
