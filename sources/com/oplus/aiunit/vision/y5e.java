package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$saveExportedBitmapResult$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class y5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $resultBitmap;
    final /* synthetic */ Integer $resultCode;
    final /* synthetic */ laj $saveData;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y5e(laj laj, h hVar, Bitmap bitmap, Integer num, Continuation<? super y5e> continuation) {
        super(2, continuation);
        this.$saveData = laj;
        this.this$0 = hVar;
        this.$resultBitmap = bitmap;
        this.$resultCode = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y5e(this.$saveData, this.this$0, this.$resultBitmap, this.$resultCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        k8i<laj> k8i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SaveType saveType = SaveType.OLIVE_EXPORT_IMAGE;
            laj laj = this.$saveData;
            Intrinsics.checkNotNullParameter(saveType, "saveType");
            Intrinsics.checkNotNullParameter(laj, "saveData");
            ((tka) qi8.b("SaveFileTaskFactory.createTask", new mbj(saveType, laj))).run();
            Uri uri = (Uri) this.$saveData.a("KEY_RESULT_URI", "OutputVM");
            if (!(uri == null || (k8i = this.this$0.l) == null)) {
                k8i.a(this.$saveData);
            }
            h hVar = this.this$0;
            if (uri != null) {
                z = true;
            } else {
                z = false;
            }
            List<String> list = h.Q;
            hVar.I(z);
            this.this$0.J(this.$saveData, this.$resultBitmap, uri, this.$resultCode);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
