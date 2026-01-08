package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoInputArgumentsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$updateSlotByNewDataSource$2", f = "PhotoInputArgumentsViewModel.kt", i = {}, l = {607}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class jwf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $editSkill;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ Boolean $isUseNewDataSource;
    final /* synthetic */ fue $sourceAlbumPath;
    final /* synthetic */ Function4<Intent, Boolean, fue, fue, Unit> $updateSlotAction;
    final /* synthetic */ Uri $uri;
    int label;

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fue $sourceAlbumPath;
        final /* synthetic */ fue $targetAlbumPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fue fue, fue fue2) {
            super(0);
            this.$sourceAlbumPath = fue;
            this.$targetAlbumPath = fue2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateNewSlotForResult, sourceAlbumPath=" + this.$sourceAlbumPath + ", targetAlbumPath=" + this.$targetAlbumPath;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$updateSlotByNewDataSource$2$2", f = "PhotoInputArgumentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $editSkill;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ Boolean $isUseNewDataSource;
        final /* synthetic */ fue $itemPath;
        final /* synthetic */ fue $sourceAlbumPath;
        final /* synthetic */ fue $targetAlbumPath;
        final /* synthetic */ Function4<Intent, Boolean, fue, fue, Unit> $updateSlotAction;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Intent, ? super java.lang.Boolean, ? super com.oplus.aiunit.vision.fue, ? super com.oplus.aiunit.vision.fue, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function4<? super Intent, ? super Boolean, ? super fue, ? super fue, Unit> function4, Intent intent, Boolean bool, fue fue, fue fue2, String str, fue fue3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$updateSlotAction = function4;
            this.$intent = intent;
            this.$isUseNewDataSource = bool;
            this.$sourceAlbumPath = fue;
            this.$targetAlbumPath = fue2;
            this.$editSkill = str;
            this.$itemPath = fue3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$updateSlotAction, this.$intent, this.$isUseNewDataSource, this.$sourceAlbumPath, this.$targetAlbumPath, this.$editSkill, this.$itemPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function4<Intent, Boolean, fue, fue, Unit> function4 = this.$updateSlotAction;
                Intent intent = this.$intent;
                Boolean bool = this.$isUseNewDataSource;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    fue fue = this.$sourceAlbumPath;
                    Intrinsics.checkNotNullExpressionValue(fue, "$sourceAlbumPath");
                    z = c65.b(fue, this.$targetAlbumPath, this.$editSkill);
                }
                function4.invoke(intent, Boxing.boxBoolean(z), this.$itemPath, this.$targetAlbumPath);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function4<? super android.content.Intent, ? super java.lang.Boolean, ? super com.oplus.aiunit.vision.fue, ? super com.oplus.aiunit.vision.fue, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jwf(Uri uri, Intent intent, fue fue, Function4<? super Intent, ? super Boolean, ? super fue, ? super fue, Unit> function4, Boolean bool, String str, Continuation<? super jwf> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.$intent = intent;
        this.$sourceAlbumPath = fue;
        this.$updateSlotAction = function4;
        this.$isUseNewDataSource = bool;
        this.$editSkill = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jwf(this.$uri, this.$intent, this.$sourceAlbumPath, this.$updateSlotAction, this.$isUseNewDataSource, this.$editSkill, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, get path by uri", null);
            fue c = j45.c(this.$uri, this.$intent.getType());
            if (c == null) {
                kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, path is null!", null);
                return Unit.INSTANCE;
            }
            fue e = j45.e(c);
            if (e == null) {
                kg8.e("PhotoInputArgumentsViewModel", "updateSlotByNewDataSource, targetAlbumPath is null!", null);
                return Unit.INSTANCE;
            }
            kg8.i("PhotoInputArgumentsViewModel", new a(this.$sourceAlbumPath, e), 2);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            b bVar = new b(this.$updateSlotAction, this.$intent, this.$isUseNewDataSource, this.$sourceAlbumPath, e, this.$editSkill, c, null);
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
        return ((jwf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
