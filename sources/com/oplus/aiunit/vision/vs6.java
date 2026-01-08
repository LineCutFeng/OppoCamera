package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.apache.commons.io.IOUtils;

/* compiled from: EditorStickerUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$initData$6$2", f = "EditorStickerUIController.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class vs6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerItem $stickItem;
    int label;
    final /* synthetic */ EditorStickerUIController this$0;

    /* compiled from: EditorStickerUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$initData$6$2$1", f = "EditorStickerUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ StickerItem $stickItem;
        int label;
        final /* synthetic */ EditorStickerUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorStickerUIController editorStickerUIController, Drawable drawable, StickerItem stickerItem, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editorStickerUIController;
            this.$drawable = drawable;
            this.$stickItem = stickerItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$drawable, this.$stickItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EditorStickerUIController editorStickerUIController = this.this$0;
                Drawable drawable = this.$drawable;
                StickerItem stickerItem = this.$stickItem;
                int i = EditorStickerUIController.a0;
                editorStickerUIController.z0(drawable, stickerItem);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vs6(StickerItem stickerItem, EditorStickerUIController editorStickerUIController, Continuation<? super vs6> continuation) {
        super(2, continuation);
        this.$stickItem = stickerItem;
        this.this$0 = editorStickerUIController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vs6(this.$stickItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BitmapDrawable bitmapDrawable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$stickItem.getBuildIn() == 2) {
                StringBuilder sb = new StringBuilder();
                EditorStickerUIController editorStickerUIController = this.this$0;
                int i2 = EditorStickerUIController.a0;
                sb.append(editorStickerUIController.c.getFilesDir().getPath());
                sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                sb.append(this.$stickItem.getFilePath());
                bitmapDrawable = new BitmapDrawable(this.this$0.c.getResources(), w85.g(sb.toString()));
            } else {
                EditorStickerUIController editorStickerUIController2 = this.this$0;
                int i3 = EditorStickerUIController.a0;
                Context context = editorStickerUIController2.c;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1544297408(...)");
                bitmapDrawable = p42.d(context, this.$stickItem.getFilePath());
            }
            MainCoroutineDispatcher i4 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, bitmapDrawable, this.$stickItem, null);
            this.label = 1;
            if (BuildersKt.withContext(i4, aVar, this) == coroutine_suspended) {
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
        return ((vs6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
