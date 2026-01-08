package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment;
import kotlin.Result;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: NotifyJumpToRecyclerFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment$showDialog$1$1$2$1", f = "NotifyJumpToRecyclerFragment.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class mmd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotifyJumpToRecyclerFragment this$0;

    /* compiled from: NotifyJumpToRecyclerFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needVerifyPassword;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$needVerifyPassword = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showDialog : needVerifyPassword = " + this.$needVerifyPassword;
        }
    }

    /* compiled from: NotifyJumpToRecyclerFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment$showDialog$1$1$2$1$2", f = "NotifyJumpToRecyclerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nNotifyJumpToRecyclerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyJumpToRecyclerFragment.kt\ncom/oplus/gallery/photo_page/ui/NotifyJumpToRecyclerFragment$showDialog$1$1$2$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $needVerifyPassword;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NotifyJumpToRecyclerFragment this$0;

        /* compiled from: NotifyJumpToRecyclerFragment.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return hb5.b(this.$it, new StringBuilder("showDialog : jumpDecryptConfirm fail "));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$needVerifyPassword = z;
            this.this$0 = notifyJumpToRecyclerFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$needVerifyPassword, this.this$0, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Intent intent;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (this.$needVerifyPassword) {
                    NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment = this.this$0;
                    try {
                        Result.Companion companion = Result.Companion;
                        ActivityResultLauncher<Intent> activityResultLauncher = notifyJumpToRecyclerFragment.D;
                        Context context = notifyJumpToRecyclerFragment.getContext();
                        if (context != null) {
                            Intrinsics.checkNotNull(context);
                            intent = kh0.c(context);
                        } else {
                            intent = null;
                        }
                        activityResultLauncher.launch(intent);
                        obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                    if (r1 != null) {
                        kg8.c("NotifyJumpToRecyclerFragment", 3, new a(r1));
                    }
                } else {
                    NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment2 = this.this$0;
                    int i = NotifyJumpToRecyclerFragment.E;
                    notifyJumpToRecyclerFragment2.G2();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mmd(NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment, Continuation<? super mmd> continuation) {
        super(2, continuation);
        this.this$0 = notifyJumpToRecyclerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mmd(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean d = kh0.d(this.this$0.getContext());
            kg8.c("NotifyJumpToRecyclerFragment", 3, new a(d));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            b bVar = new b(d, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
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
        return ((mmd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
