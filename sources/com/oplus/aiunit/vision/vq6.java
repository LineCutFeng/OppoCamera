package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: EditorSaveUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController$copyImage$1$1", f = "EditorSaveUIController.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class vq6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ EditorSaveUIController this$0;

    /* compiled from: EditorSaveUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController$copyImage$1$1$1", f = "EditorSaveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $blurred;
        int label;
        final /* synthetic */ EditorSaveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorSaveUIController editorSaveUIController, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editorSaveUIController;
            this.$blurred = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$blurred, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((ImageView) this.this$0.t.getValue()).isAttachedToWindow()) {
                    kg8.l("EditorSaveUIController", 3, "[copyImage] backgroundView is not attached to window", null);
                    return Unit.INSTANCE;
                }
                ((ImageView) this.this$0.t.getValue()).setImageBitmap(this.$blurred);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorSaveUIController.kt */
    @SourceDebugExtension({"SMAP\nEditorSaveUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSaveUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/EditorSaveUIController$copyImage$1$1$blurred$1\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,228:1\n76#2,2:229\n*S KotlinDebug\n*F\n+ 1 EditorSaveUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/EditorSaveUIController$copyImage$1$1$blurred$1\n*L\n142#1:229,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ EditorSaveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, EditorSaveUIController editorSaveUIController) {
            super(0);
            this.$bitmap = bitmap;
            this.this$0 = editorSaveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            try {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.$bitmap, ((Number) this.this$0.w.getValue()).intValue(), (((Number) this.this$0.w.getValue()).intValue() * this.$bitmap.getHeight()) / this.$bitmap.getWidth(), true);
                mr7.a(50, createScaledBitmap);
                return createScaledBitmap;
            } catch (ArithmeticException e) {
                kg8.l("EditorSaveUIController", 3, "[copyImage] arithmeticException = " + e, null);
                return Unit.INSTANCE;
            } catch (IllegalArgumentException e2) {
                kg8.l("EditorSaveUIController", 3, "[copyImage] illegalArgumentException = " + e2, null);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vq6(Bitmap bitmap, EditorSaveUIController editorSaveUIController, Continuation<? super vq6> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = editorSaveUIController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vq6(this.$bitmap, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object a2 = kg8.a("EditorSaveUIController", "copyImage", "createBlurBitmap", new b(this.$bitmap, this.this$0));
            if (a2 instanceof Bitmap) {
                bitmap = (Bitmap) a2;
            } else {
                bitmap = null;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, bitmap, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
        return ((vq6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
