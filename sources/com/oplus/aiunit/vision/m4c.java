package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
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

/* compiled from: MainTabAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$startRecyclerAlbumDecryptIfNeed$1", f = "MainTabAlbumSetFragment.kt", i = {}, l = {749}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m4c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $clickType;
    final /* synthetic */ View $itemView;
    final /* synthetic */ float $radius;
    final /* synthetic */ AlbumViewData $viewData;
    int label;
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* compiled from: MainTabAlbumSetFragment.kt */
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

    /* compiled from: MainTabAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$startRecyclerAlbumDecryptIfNeed$1$2", f = "MainTabAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMainTabAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment$startRecyclerAlbumDecryptIfNeed$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1351:1\n1#2:1352\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $clickType;
        final /* synthetic */ View $itemView;
        final /* synthetic */ boolean $needVerifyPassword;
        final /* synthetic */ float $radius;
        final /* synthetic */ AlbumViewData $viewData;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, MainTabAlbumSetFragment mainTabAlbumSetFragment, AlbumViewData albumViewData, int i, View view, float f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$needVerifyPassword = z;
            this.this$0 = mainTabAlbumSetFragment;
            this.$viewData = albumViewData;
            this.$clickType = i;
            this.$itemView = view;
            this.$radius = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$needVerifyPassword, this.this$0, this.$viewData, this.$clickType, this.$itemView, this.$radius, continuation);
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
                    MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
                    AlbumViewData albumViewData = this.$viewData;
                    try {
                        Result.Companion companion = Result.Companion;
                        mainTabAlbumSetFragment.q0 = albumViewData;
                        ActivityResultLauncher<Intent> activityResultLauncher = mainTabAlbumSetFragment.r0;
                        Context context = mainTabAlbumSetFragment.getContext();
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
                    Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
                    if (r8 != null) {
                        n4c.b(r8, new StringBuilder("makeDecryptIntent fail "), "MainTabAlbumSetFragment", null);
                    }
                } else {
                    MainTabAlbumSetFragment mainTabAlbumSetFragment2 = this.this$0;
                    AlbumViewData albumViewData2 = this.$viewData;
                    int i = this.$clickType;
                    View view = this.$itemView;
                    float f = this.$radius;
                    int i2 = MainTabAlbumSetFragment.I0;
                    mainTabAlbumSetFragment2.G3(albumViewData2, i, view, false, f);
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
    public m4c(MainTabAlbumSetFragment mainTabAlbumSetFragment, AlbumViewData albumViewData, int i, View view, float f, Continuation<? super m4c> continuation) {
        super(2, continuation);
        this.this$0 = mainTabAlbumSetFragment;
        this.$viewData = albumViewData;
        this.$clickType = i;
        this.$itemView = view;
        this.$radius = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m4c(this.this$0, this.$viewData, this.$clickType, this.$itemView, this.$radius, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean d = kh0.d(this.this$0.getContext());
            kg8.c("MainTabAlbumSetFragment", 3, new a(d));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            b bVar = new b(d, this.this$0, this.$viewData, this.$clickType, this.$itemView, this.$radius, null);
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
        return ((m4c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
