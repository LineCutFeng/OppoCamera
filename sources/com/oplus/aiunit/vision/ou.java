package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: AddWatermarkDecoratorCallback.kt */
/* loaded from: classes10.dex */
public final class ou extends Lambda implements Function2<yyl, Bitmap, Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ yyl $texture;
    final /* synthetic */ pu this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ou(pu puVar, Bitmap bitmap, yyl yyl) {
        super(2);
        this.this$0 = puVar;
        this.$bitmap = bitmap;
        this.$texture = yyl;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(yyl yyl, Bitmap bitmap) {
        invoke(yyl, bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(yyl yyl, Bitmap bitmap) {
        if (yyl == null || bitmap == null) {
            this.this$0.c.invoke(this.$texture, this.$bitmap);
            return;
        }
        pu puVar = this.this$0;
        ewn ewn = puVar.f8687a.f11337a;
        OperationType operationType = OperationType.WATERMARK_OPERATION_NONE;
        isn isn = puVar.d;
        ewn.b(operationType, isn != null ? isn.c() : null, this.$bitmap);
        this.this$0.c.invoke(yyl, bitmap);
    }
}
