package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import kotlin.Lazy;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorStickerUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$onSelectionFinished$2", f = "EditorStickerUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xs6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $resultBundle;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EditorStickerUIController this$0;

    /* compiled from: EditorStickerUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmap] getLocalMediaItem is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xs6(Bundle bundle, EditorStickerUIController editorStickerUIController, Continuation<? super xs6> continuation) {
        super(2, continuation);
        this.$resultBundle = bundle;
        this.this$0 = editorStickerUIController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xs6 xs6 = new xs6(this.$resultBundle, this.this$0, continuation);
        xs6.L$0 = obj;
        return xs6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            fue b = fue.b(this.$resultBundle.getString("result_data"));
            EditorStickerUIController editorStickerUIController = this.this$0;
            qlc i = fwb.i(b, true, false);
            if (i != null) {
                String w = i.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                String H = i.H();
                Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                int R = i.R();
                Lazy lazy = cbl.f2714a;
                Intrinsics.checkNotNullParameter(w, "filePath");
                Intrinsics.checkNotNullParameter(H, "mimeType");
                cbl.a("2006025018", new dbl(w, H, (long) (i.y() * R)));
                String w2 = i.w();
                Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
                int K = i.K();
                int i2 = EditorStickerUIController.a0;
                editorStickerUIController.A0(null, K, w2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("EditorStickerUIController", null, a.INSTANCE, 2);
            }
            Unit unit2 = Unit.INSTANCE;
            if (unit2 == null) {
                kg8.K("EditorStickerUIController", "onSelectionFinished: result data is null.", null);
            }
            return unit2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xs6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
