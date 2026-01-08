package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AiCompositionVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionVM$updateAIUnitConfig$2", f = "AiCompositionVM.kt", i = {}, l = {822, 830}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAiCompositionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM$updateAIUnitConfig$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,871:1\n29#2:872\n81#3:873\n*S KotlinDebug\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM$updateAIUnitConfig$2\n*L\n823#1:872\n823#1:873\n*E\n"})
/* loaded from: classes10.dex */
public final class r00 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ long $delay;
    int label;
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionVM$updateAIUnitConfig$2$2", f = "AiCompositionVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r00(long j, sz szVar, Function0<Unit> function0, Continuation<? super r00> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.this$0 = szVar;
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r00(this.$delay, this.this$0, this.$block, continuation);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delay;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Context applicationContext = this.this$0.d.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.U6(this.this$0.d, "is_agree_ai_unit_privacy", "ai_composition_detect_state");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
        a aVar = new a(this.$block, th);
        this.label = 2;
        if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r00) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
