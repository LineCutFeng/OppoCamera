package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerManagementAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter$StickerViewHolder$bindView$1", f = "StickerManagementAdapter.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ StickerManagementAdapter this$0;
    final /* synthetic */ StickerManagementAdapter.StickerViewHolder this$1;

    /* compiled from: StickerManagementAdapter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter$StickerViewHolder$bindView$1$1", f = "StickerManagementAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StickerItem $stickerItem;
        final /* synthetic */ Drawable $thumbnailDrawable;
        int label;
        final /* synthetic */ StickerManagementAdapter.StickerViewHolder this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(StickerManagementAdapter.StickerViewHolder stickerViewHolder, StickerItem stickerItem, Drawable drawable, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = stickerViewHolder;
            this.$stickerItem = stickerItem;
            this.$thumbnailDrawable = drawable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$stickerItem, this.$thumbnailDrawable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.this$0.b.getTag(R$id.picture_editor_sticker_item_view_id), Boxing.boxInt(this.$stickerItem.getId()))) {
                    this.this$0.b.setImageDrawable(this.$thumbnailDrawable);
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
    public b(StickerItem stickerItem, StickerManagementAdapter stickerManagementAdapter, StickerManagementAdapter.StickerViewHolder stickerViewHolder, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$stickerItem = stickerItem;
        this.this$0 = stickerManagementAdapter;
        this.this$1 = stickerViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.$stickerItem, this.this$0, this.this$1, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00a5 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x00a6
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r8 = r7.$stickerItem
            int r8 = r8.getBuildIn()
            r1 = 2
            r3 = 0
            if (r8 != r1) goto L_0x006d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter r1 = r7.this$0
            android.content.Context r1 = r1.f15022a
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r1 = r1.getPath()
            r8.append(r1)
            r1 = 47
            r8.append(r1)
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r1 = r7.$stickerItem
            java.lang.String r1 = r1.getFilePath()
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter$StickerViewHolder r1 = r7.this$1
            com.oplus.gallery.photoeditor.common.FilePathImageView r1 = r1.b
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter r4 = r7.this$0
            android.content.Context r4 = r4.f15022a
            r1.getClass()
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 == 0) goto L_0x005d
            goto L_0x0084
        L_0x005d:
            r1 = 150(0x96, float:2.1E-43)
            android.graphics.Bitmap r8 = com.oplus.aiunit.vision.p42.a(r1, r1, r8)
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r4 = r4.getResources()
            r1.<init>(r4, r8)
            goto L_0x008e
        L_0x006d:
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter$StickerViewHolder r8 = r7.this$1
            com.oplus.gallery.photoeditor.common.FilePathImageView r8 = r8.b
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter r1 = r7.this$0
            android.content.Context r1 = r1.f15022a
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r4 = r7.$stickerItem
            java.lang.String r4 = r4.getThumbnailPath()
            r8.getClass()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x0086
        L_0x0084:
            r1 = r3
            goto L_0x008e
        L_0x0086:
            android.graphics.Bitmap r4 = com.oplus.aiunit.vision.p42.b(r1, r4)
            android.graphics.drawable.BitmapDrawable r1 = r8.c(r1, r4)
        L_0x008e:
            kotlinx.coroutines.Dispatchers r8 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r8 = com.oplus.aiunit.vision.tfj.i(r8)
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.b$a r4 = new com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.b$a
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter$StickerViewHolder r5 = r7.this$1
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r6 = r7.$stickerItem
            r4.<init>(r5, r6, r1, r3)
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r4, r7)
            if (r7 != r0) goto L_0x00a6
            return r0
        L_0x00a6:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
