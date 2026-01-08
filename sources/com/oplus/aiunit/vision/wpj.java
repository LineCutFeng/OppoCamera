package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SecurityViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$updateSendOptionInfo$1", f = "SecurityViewModel.kt", i = {0}, l = {267, 268}, m = "invokeSuspend", n = {"selectedItemsSet"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class wpj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isNeedSendOption;
    Object L$0;
    int label;
    final /* synthetic */ rpj this$0;

    /* compiled from: SecurityViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$updateSendOptionInfo$1$1", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<fue> $selectedItemsSet;
        final /* synthetic */ pwj $sendOptionData;
        int label;
        final /* synthetic */ rpj this$0;

        /* compiled from: SecurityViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.wpj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0540a extends Lambda implements Function0<String> {
            final /* synthetic */ rpj this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0540a(rpj rpj) {
                super(0);
                this.this$0 = rpj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateSendOptionInfo] locationStatus = " + this.this$0.c() + ", shotInfoStatus = " + this.this$0.d() + " , imageFormatStatus = " + this.this$0.b() + " , videoFormatStatus = " + this.this$0.e();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pwj pwj, Set<fue> set, rpj rpj, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$sendOptionData = pwj;
            this.$selectedItemsSet = set;
            this.this$0 = rpj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$sendOptionData, this.$selectedItemsSet, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pwj pwj = this.$sendOptionData;
                if (pwj != null) {
                    rpj rpj = this.this$0;
                    rpj.c().f3469a = pwj.f8723a;
                    rpj.d().f3469a = pwj.b;
                    rpj.b().f2906a = pwj.c;
                    rpj.e().f2906a = pwj.d;
                }
                kg8.c("SecurityViewModel", 3, new C0540a(this.this$0));
                if (!this.$selectedItemsSet.isEmpty()) {
                    this.this$0.g("GetSelectItemSendOptionInfo");
                    this.this$0.i("GetSelectItemSendOptionInfo");
                    rpj rpj2 = this.this$0;
                    rpj2.i.setValue(Boxing.boxBoolean(rpj2.f()));
                    rpj rpj3 = this.this$0;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(rpj3.f9568a), tfj.f(Dispatchers.INSTANCE), null, new vpj(rpj3, null), 2, null);
                } else {
                    this.this$0.i.setValue(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpj(boolean z, rpj rpj, Continuation<? super wpj> continuation) {
        super(2, continuation);
        this.$isNeedSendOption = z;
        this.this$0 = rpj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wpj(this.$isNeedSendOption, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        pwj pwj;
        Set<fue> set;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$isNeedSendOption) {
                rpj rpj = this.this$0;
                if (!rpj.g) {
                    rpj.g = true;
                    dxh c = rpj.c();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    boolean z = false;
                    c.b = zn4.b(context, "pref_security_share_send_erase_location", false);
                    dxh d = rpj.d();
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    d.b = zn4.b(context2, "pref_security_share_send_erase_take_photo", false);
                    cn4 b = rpj.b();
                    if (ax9.e() && ax9.c()) {
                        z = true;
                    }
                    b.b = z;
                    rpj.e().b = xl9.b();
                }
                set = this.this$0.f9568a.getSelectedItems();
                cpj cpj = this.this$0.o;
                if (cpj != null) {
                    this.L$0 = set;
                    this.label = 1;
                    obj = cpj.g(set, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pwj = (pwj) obj;
                } else {
                    pwj = null;
                }
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            set = (Set) this.L$0;
            ResultKt.throwOnFailure(obj);
            pwj = (pwj) obj;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
        a aVar = new a(pwj, set, this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wpj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
