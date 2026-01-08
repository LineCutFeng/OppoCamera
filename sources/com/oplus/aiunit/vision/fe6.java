package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.business_lib.supertext.convert.DocumentType;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorBaseSuperTextState.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.EditorBaseSuperTextState$convertDocument$1", f = "EditorBaseSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fe6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ ge6 $convertListener;
    final /* synthetic */ DocType $docType;
    final /* synthetic */ Function0<Unit> $onConvertStart;
    int label;
    final /* synthetic */ he6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fe6(Function0<Unit> function0, he6 he6, Bitmap bitmap, DocType docType, ge6 ge6, Continuation<? super fe6> continuation) {
        super(2, continuation);
        this.$onConvertStart = function0;
        this.this$0 = he6;
        this.$bitmap = bitmap;
        this.$docType = docType;
        this.$convertListener = ge6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fe6(this.$onConvertStart, this.this$0, this.$bitmap, this.$docType, this.$convertListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$onConvertStart.invoke();
            he6 he6 = this.this$0;
            a aVar = he6.v;
            BaseActivity r0 = he6.d.r0();
            Bitmap bitmap = this.$bitmap;
            DocumentType type = this.$docType.getType();
            String str = this.this$0.b.w;
            Intrinsics.checkNotNullExpressionValue(str, "getFilePath(...)");
            ge6 ge6 = this.$convertListener;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(r0, "activity");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(str, "imageFilePath");
            ygl ygl = new ygl(aVar, r0, bitmap, type, str, ge6);
            if (aVar.e == null) {
                Context applicationContext = aVar.f13600a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                aVar.e = new whl(applicationContext);
            }
            ygl.invoke();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fe6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
