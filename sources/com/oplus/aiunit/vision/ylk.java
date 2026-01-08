package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import com.coloros.gallery3d.app.sidepane.SidePaneEventType;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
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

/* compiled from: SidePaneFragment.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment$startRecycleFragmentIfNeed$1", f = "SidePaneFragment.kt", i = {}, l = {588}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ylk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AlbumViewData $viewData;
    int label;
    final /* synthetic */ SidePaneFragment this$0;

    /* compiled from: SidePaneFragment.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needVerifyPassword;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$needVerifyPassword = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needVerifyPassword = " + this.$needVerifyPassword;
        }
    }

    /* compiled from: SidePaneFragment.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment$startRecycleFragmentIfNeed$1$2", f = "SidePaneFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSidePaneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneFragment.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneFragment$startRecycleFragmentIfNeed$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,711:1\n1#2:712\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $needVerifyPassword;
        final /* synthetic */ AlbumViewData $viewData;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, SidePaneFragment sidePaneFragment, AlbumViewData albumViewData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$needVerifyPassword = z;
            this.this$0 = sidePaneFragment;
            this.$viewData = albumViewData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$needVerifyPassword, this.this$0, this.$viewData, continuation);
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
                    SidePaneFragment sidePaneFragment = this.this$0;
                    AlbumViewData albumViewData = this.$viewData;
                    try {
                        Result.Companion companion = Result.Companion;
                        sidePaneFragment.S0 = albumViewData;
                        ActivityResultLauncher<Intent> activityResultLauncher = sidePaneFragment.V0;
                        Context context = sidePaneFragment.getContext();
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
                    if (Result.m102exceptionOrNullimpl(obj2) != null) {
                        kg8.o("SidePaneFragment", "makeDecryptIntent fail", null);
                    }
                } else {
                    jma jma = this.this$0.C0;
                    if (jma != null) {
                        SidePaneEventType sidePaneEventType = SidePaneEventType.ITEM_CLICK;
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("viewData", this.$viewData);
                        Unit unit = Unit.INSTANCE;
                        jma.c(sidePaneEventType, bundle);
                    }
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
    public ylk(SidePaneFragment sidePaneFragment, AlbumViewData albumViewData, Continuation<? super ylk> continuation) {
        super(2, continuation);
        this.this$0 = sidePaneFragment;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ylk(this.this$0, this.$viewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean d = kh0.d(this.this$0.getContext());
            kg8.c("SidePaneFragment", 3, new a(d));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            b bVar = new b(d, this.this$0, this.$viewData, null);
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
        return ((ylk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
