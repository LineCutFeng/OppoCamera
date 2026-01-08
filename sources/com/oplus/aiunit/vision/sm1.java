package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment;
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

/* compiled from: BaseAlbumSetTabFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$startRecyclerAlbumDecryptIfNeed$1", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {756}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class sm1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $fileCount;
    final /* synthetic */ int $typeIndex;
    int label;
    final /* synthetic */ BaseAlbumSetTabFragment this$0;

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needVerifyPassword;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$needVerifyPassword = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startRecyclerAlbumDecryptIfNeed, needVerifyPassword = " + this.$needVerifyPassword;
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$startRecyclerAlbumDecryptIfNeed$1$2", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment$startRecyclerAlbumDecryptIfNeed$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1#2:1156\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $fileCount;
        final /* synthetic */ boolean $needVerifyPassword;
        final /* synthetic */ int $typeIndex;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, BaseAlbumSetTabFragment baseAlbumSetTabFragment, int i, int i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$needVerifyPassword = z;
            this.this$0 = baseAlbumSetTabFragment;
            this.$typeIndex = i;
            this.$fileCount = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$needVerifyPassword, this.this$0, this.$typeIndex, this.$fileCount, continuation);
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
                    BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
                    try {
                        Result.Companion companion = Result.Companion;
                        ActivityResultLauncher<Intent> activityResultLauncher = baseAlbumSetTabFragment.O0;
                        Context context = baseAlbumSetTabFragment.getContext();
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
                    Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
                    if (r2 != null) {
                        n4c.b(r2, new StringBuilder("makeDecryptIntent fail "), "BaseAlbumSetTabFragment", null);
                    }
                } else {
                    BaseAlbumSetTabFragment baseAlbumSetTabFragment2 = this.this$0;
                    int i = this.$typeIndex;
                    int i2 = this.$fileCount;
                    int i3 = BaseAlbumSetTabFragment.V0;
                    baseAlbumSetTabFragment2.I4(i, i2);
                    baseAlbumSetTabFragment2.M4(i);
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
    public sm1(BaseAlbumSetTabFragment baseAlbumSetTabFragment, int i, int i2, Continuation<? super sm1> continuation) {
        super(2, continuation);
        this.this$0 = baseAlbumSetTabFragment;
        this.$typeIndex = i;
        this.$fileCount = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sm1(this.this$0, this.$typeIndex, this.$fileCount, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean d = kh0.d(this.this$0.getContext());
            kg8.c("BaseAlbumSetTabFragment", 3, new a(d));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            b bVar = new b(d, this.this$0, this.$typeIndex, this.$fileCount, null);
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
        return ((sm1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
