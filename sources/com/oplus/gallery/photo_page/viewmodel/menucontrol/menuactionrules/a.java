package com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuShareActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule$SafeShareCallback$handle$1$1", f = "PhotoMenuShareActionRule.kt", i = {0}, l = {264}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$1"})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LifecycleCoroutineScope $scopeIt;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PhotoMenuShareActionRule.SafeShareCallback this$0;

    /* compiled from: PhotoMenuShareActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule$SafeShareCallback$handle$1$1$1", f = "PhotoMenuShareActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0891a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LifecycleCoroutineScope $scopeIt;
        int label;
        final /* synthetic */ PhotoMenuShareActionRule.SafeShareCallback this$0;

        /* compiled from: PhotoMenuShareActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule$SafeShareCallback$handle$1$1$1$1", f = "PhotoMenuShareActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0892a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C0892a(Continuation<? super C0892a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0892a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0892a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: PhotoMenuShareActionRule.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.a$a$b */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<Throwable, Unit> {
            final /* synthetic */ PhotoMenuShareActionRule.SafeShareCallback this$0;

            /* compiled from: PhotoMenuShareActionRule.kt */
            /* renamed from: com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.a$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0893a extends Lambda implements Function0<String> {
                public static final C0893a INSTANCE = new C0893a();

                public C0893a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[SafeShareCallback:handle] viewModel Has been recycled by GC, weak reference returned.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(PhotoMenuShareActionRule.SafeShareCallback safeShareCallback) {
                super(1);
                this.this$0 = safeShareCallback;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke(th);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                Unit unit;
                PhotoPageManagementViewModel S;
                Function0<Unit> function0 = this.this$0.c.get();
                if (function0 != null) {
                    function0.invoke();
                }
                PhotoViewModel photoViewModel = this.this$0.b.get();
                if (photoViewModel == null || (S = photoViewModel.S()) == null) {
                    unit = null;
                } else {
                    PhotoPageManagementViewModel.I(S.h, PhotoPageManagementViewModel.JumpablePage.INTERNAL_SHARE_PAGE);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.s("PhotoMenuShareActionRule", 3, null, C0893a.INSTANCE, 4);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0891a(LifecycleCoroutineScope lifecycleCoroutineScope, PhotoMenuShareActionRule.SafeShareCallback safeShareCallback, Continuation<? super C0891a> continuation) {
            super(2, continuation);
            this.$scopeIt = lifecycleCoroutineScope;
            this.this$0 = safeShareCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0891a(this.$scopeIt, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$scopeIt.launchWhenResumed(new C0892a(null)).invokeOnCompletion(new b(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0891a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(LifecycleCoroutineScope lifecycleCoroutineScope, PhotoMenuShareActionRule.SafeShareCallback safeShareCallback, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$scopeIt = lifecycleCoroutineScope;
        this.this$0 = safeShareCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.$scopeIt, this.this$0, continuation);
        aVar.L$0 = obj;
        return aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job2 = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, CoroutineStart.LAZY, new C0891a(this.$scopeIt, this.this$0, null), 1, null);
            this.L$0 = job2;
            this.L$1 = job2;
            this.label = 1;
            if (DelayKt.delay(300, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            job = job2;
        } else if (i == 1) {
            job = (Job) this.L$1;
            Job job3 = (Job) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        job.start();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
