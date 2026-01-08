package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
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

/* compiled from: FragmentState.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.fragment.base.FragmentState$doChangeLifecycle$1", f = "FragmentState.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class k58 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<String> $copyChildState;
    final /* synthetic */ String $excludeTag;
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ FragmentManager $fragmentManager;
    final /* synthetic */ Lifecycle.State $lifecycleState;
    int label;
    final /* synthetic */ l58 this$0;

    /* compiled from: FragmentState.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.fragment.base.FragmentState$doChangeLifecycle$1$1", f = "FragmentState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFragmentState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentState.kt\ncom/oplus/gallery/basebiz/uikit/fragment/base/FragmentState$doChangeLifecycle$1$1\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n51#2,8:137\n1855#3,2:145\n*S KotlinDebug\n*F\n+ 1 FragmentState.kt\ncom/oplus/gallery/basebiz/uikit/fragment/base/FragmentState$doChangeLifecycle$1$1\n*L\n68#1:137,8\n71#1:145,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<String> $copyChildState;
        final /* synthetic */ String $excludeTag;
        final /* synthetic */ Fragment $fragment;
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ Lifecycle.State $lifecycleState;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ l58 this$0;

        /* compiled from: FragmentState.kt */
        /* renamed from: com.oplus.aiunit.vision.k58$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0283a extends Lambda implements Function0<String> {
            final /* synthetic */ ArrayList<String> $copyChildState;
            final /* synthetic */ Lifecycle.State $lifecycleState;
            final /* synthetic */ l58 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0283a(l58 l58, ArrayList<String> arrayList, Lifecycle.State state) {
                super(0);
                this.this$0 = l58;
                this.$copyChildState = arrayList;
                this.$lifecycleState = state;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doChangeLifecycle] tag = " + this.this$0.d + ", childStateList = " + this.$copyChildState + ", lifecycleState=" + this.$lifecycleState;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment, FragmentManager fragmentManager, ArrayList<String> arrayList, l58 l58, Lifecycle.State state, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$fragment = fragment;
            this.$fragmentManager = fragmentManager;
            this.$copyChildState = arrayList;
            this.this$0 = l58;
            this.$lifecycleState = state;
            this.$excludeTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$fragment, this.$fragmentManager, this.$copyChildState, this.this$0, this.$lifecycleState, this.$excludeTag, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Fragment fragment = this.$fragment;
                FragmentManager fragmentManager = this.$fragmentManager;
                ArrayList<String> arrayList = this.$copyChildState;
                l58 l58 = this.this$0;
                Lifecycle.State state = this.$lifecycleState;
                String str = this.$excludeTag;
                try {
                    Result.Companion companion = Result.Companion;
                    if (fragment.getLifecycle().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                        kg8.i("FragmentState", new C0283a(l58, arrayList, state), 2);
                        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
                        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
                        beginTransaction.setMaxLifecycle(fragment, state);
                        beginTransaction.commitNowAllowingStateLoss();
                        for (String str2 : arrayList) {
                            l58 l582 = l58.b.get(str2);
                            if (l582 != null) {
                                l582.a(state, str);
                            }
                        }
                    }
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
                if (r7 != null) {
                    jq.a("doChangeLifecycle. onFailure=", r7, "FragmentState", null);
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
    public k58(Fragment fragment, FragmentManager fragmentManager, ArrayList<String> arrayList, l58 l58, Lifecycle.State state, String str, Continuation<? super k58> continuation) {
        super(2, continuation);
        this.$fragment = fragment;
        this.$fragmentManager = fragmentManager;
        this.$copyChildState = arrayList;
        this.this$0 = l58;
        this.$lifecycleState = state;
        this.$excludeTag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k58(this.$fragment, this.$fragmentManager, this.$copyChildState, this.this$0, this.$lifecycleState, this.$excludeTag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$fragment, this.$fragmentManager, this.$copyChildState, this.this$0, this.$lifecycleState, this.$excludeTag, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
        return ((k58) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
