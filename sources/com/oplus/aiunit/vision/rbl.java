package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerUiEventId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$notifyCreateStickerFocus$1", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class rbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rbl(StickerItem stickerItem, ibl ibl, Continuation<? super rbl> continuation) {
        super(2, continuation);
        this.$stickerItem = stickerItem;
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rbl(this.$stickerItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        BitmapDrawable bitmapDrawable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StickerItem stickerItem = this.$stickerItem;
            if (stickerItem == null || stickerItem.getBuildIn() != 2) {
                z = false;
            } else {
                z = true;
            }
            String str = null;
            if (z) {
                StringBuilder sb = new StringBuilder();
                File filesDir = this.this$0.d.getApplicationContext().getFilesDir();
                if (filesDir != null) {
                    str = filesDir.getPath();
                }
                sb.append(str);
                sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                sb.append(this.$stickerItem.getFilePath());
                bitmapDrawable = new BitmapDrawable(this.this$0.d.getResources(), w85.g(sb.toString()));
            } else {
                Context applicationContext = this.this$0.d.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                StickerItem stickerItem2 = this.$stickerItem;
                if (stickerItem2 != null) {
                    str = stickerItem2.getFilePath();
                }
                bitmapDrawable = p42.d(applicationContext, str);
            }
            k8i<hbl> k8i = this.this$0.o;
            if (k8i != null) {
                k8i.a(new hbl(StickerUiEventId.CREATE_STICKER_FOCUS, 0, this.$stickerItem, bitmapDrawable, false, Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
