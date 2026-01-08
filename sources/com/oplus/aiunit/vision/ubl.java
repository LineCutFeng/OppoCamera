package com.oplus.aiunit.vision;

import android.os.Bundle;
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

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$onSelectionFinished$2", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ubl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $resultBundle;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ibl this$0;

    /* compiled from: StickerVM.kt */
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
    public ubl(Bundle bundle, ibl ibl, Continuation<? super ubl> continuation) {
        super(2, continuation);
        this.$resultBundle = bundle;
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ubl ubl = new ubl(this.$resultBundle, this.this$0, continuation);
        ubl.L$0 = obj;
        return ubl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            fue b = fue.b(this.$resultBundle.getString("result_data"));
            ibl ibl = this.this$0;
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
                ibl.getClass();
                ucj ucj = new ucj();
                Intrinsics.checkNotNullParameter(w2, "path");
                ucj.d = w2;
                ucj.f = Integer.valueOf(K);
                jxc.f(46, ucj.a(), new mbl(ibl), 8);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("StickerVM", null, a.INSTANCE, 2);
            }
            Unit unit2 = Unit.INSTANCE;
            if (unit2 == null) {
                kg8.K("StickerVM", "onSelectionFinished: result data is null.", null);
            }
            return unit2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ubl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
