package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerIconView;
import kotlin.Pair;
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

/* compiled from: StickerAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter$StickerViewHolder$bindView$1$1", f = "StickerAdapter.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerIconView $it;
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ StickerAdapter.StickerViewHolder this$0;

    /* compiled from: StickerAdapter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter$StickerViewHolder$bindView$1$1$1", f = "StickerAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0959a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<String, Bitmap> $bitmapToPath;
        final /* synthetic */ StickerIconView $it;
        final /* synthetic */ StickerItem $stickerItem;
        int label;
        final /* synthetic */ StickerAdapter.StickerViewHolder this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0959a(StickerIconView stickerIconView, StickerItem stickerItem, Pair<String, Bitmap> pair, StickerAdapter.StickerViewHolder stickerViewHolder, Continuation<? super C0959a> continuation) {
            super(2, continuation);
            this.$it = stickerIconView;
            this.$stickerItem = stickerItem;
            this.$bitmapToPath = pair;
            this.this$0 = stickerViewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0959a(this.$it, this.$stickerItem, this.$bitmapToPath, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$it.getTag(R$id.picture_editor_sticker_item_view_id), Boxing.boxInt(this.$stickerItem.getId()))) {
                    StickerIconView stickerIconView = this.$it;
                    String first = this.$bitmapToPath.getFirst();
                    Bitmap second = this.$bitmapToPath.getSecond();
                    stickerIconView.getClass();
                    if (first == null || first.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        if (second == null) {
                            if (stickerIconView.y == null) {
                                stickerIconView.y = BitmapFactory.decodeResource(stickerIconView.getResources(), R$drawable.picture3d_editor_ic_sticker_default_thumbnail);
                            }
                            stickerIconView.x = stickerIconView.y;
                        } else {
                            stickerIconView.x = second;
                        }
                        stickerIconView.a();
                        stickerIconView.invalidate();
                    } else {
                        kg8.I("StickerIconView", "setThumbnailFilePath,filePath is null");
                    }
                    String str = null;
                    if (Intrinsics.areEqual(this.$stickerItem.getName(), "sticker-enter-custom")) {
                        StickerIconView stickerIconView2 = this.$it;
                        Context context = this.this$0.b.getContext();
                        if (context != null) {
                            str = context.getString(R$string.talkback_new_editor_picture);
                        }
                        stickerIconView2.setContentDescription(str);
                    } else {
                        StickerIconView stickerIconView3 = this.$it;
                        Context context2 = this.this$0.b.getContext();
                        if (context2 != null) {
                            str = context2.getString(R$string.talkback_common_custom_editor_picture);
                        }
                        stickerIconView3.setContentDescription(str);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0959a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(StickerAdapter.StickerViewHolder stickerViewHolder, StickerItem stickerItem, StickerIconView stickerIconView, Continuation<? super a> continuation) {
        super(2, continuation);
        this.this$0 = stickerViewHolder;
        this.$stickerItem = stickerItem;
        this.$it = stickerIconView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.this$0, this.$stickerItem, this.$it, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c0 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x00c1
        L_0x0010:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r10)
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter$StickerViewHolder r10 = r9.this$0
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r1 = r9.$stickerItem
            int r3 = com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter.StickerViewHolder.e
            r10.getClass()
            java.lang.String r3 = r1.getThumbnailPath()
            if (r3 == 0) goto L_0x0096
            int r4 = r1.getBuildIn()
            r5 = 2
            java.lang.String r6 = "getContext(...)"
            com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerItemAnimRelativeLayout r7 = r10.f15018a
            if (r4 != r5) goto L_0x0085
            java.lang.String r1 = r1.getName()
            java.lang.String r4 = "sticker-enter-custom"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L_0x0058
            kotlin.Pair r10 = new kotlin.Pair
            android.content.Context r1 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            com.oplus.gallery.basebiz.dfm.PluginName r4 = com.oplus.gallery.basebiz.dfm.PluginName.PICTURE_EDITOR
            java.lang.String r4 = r4.getPluginName()
            android.graphics.Bitmap r1 = com.oplus.aiunit.vision.p42.c(r1, r3, r4)
            r10.<init>(r3, r1)
            goto L_0x00a4
        L_0x0058:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter r10 = r10.d
            android.content.Context r10 = r10.f15016a
            java.io.File r10 = r10.getFilesDir()
            java.lang.String r10 = r10.getPath()
            r1.append(r10)
            r10 = 47
            r1.append(r10)
            r1.append(r3)
            java.lang.String r10 = r1.toString()
            kotlin.Pair r1 = new kotlin.Pair
            r4 = 150(0x96, float:2.1E-43)
            android.graphics.Bitmap r10 = com.oplus.aiunit.vision.p42.a(r4, r4, r10)
            r1.<init>(r3, r10)
            r6 = r1
            goto L_0x00a5
        L_0x0085:
            kotlin.Pair r10 = new kotlin.Pair
            android.content.Context r1 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            android.graphics.Bitmap r1 = com.oplus.aiunit.vision.p42.b(r1, r3)
            r10.<init>(r3, r1)
            goto L_0x00a4
        L_0x0096:
            java.lang.String r10 = "StickerAdapter"
            r1 = 5
            java.lang.String r3 = "decodeStickerItemBitmap fail!,stickerItem.thumbnailPath is null"
            com.oplus.aiunit.vision.kg8.G(r1, r10, r3)
            kotlin.Pair r10 = new kotlin.Pair
            r1 = 0
            r10.<init>(r1, r1)
        L_0x00a4:
            r6 = r10
        L_0x00a5:
            kotlinx.coroutines.Dispatchers r10 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r10 = com.oplus.aiunit.vision.tfj.i(r10)
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.a$a r1 = new com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.a$a
            com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerIconView r4 = r9.$it
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r5 = r9.$stickerItem
            com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter$StickerViewHolder r7 = r9.this$0
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r9.label = r2
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9)
            if (r9 != r0) goto L_0x00c1
            return r0
        L_0x00c1:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
