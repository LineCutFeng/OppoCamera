package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.business_lib.supertext.a;
import com.youtu.ocr.ximage.DocDetector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class ahl extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ int $type;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ahl(a aVar, Bitmap bitmap, int i) {
        super(0);
        this.this$0 = aVar;
        this.$bitmap = bitmap;
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        DocDetector docDetector;
        lhl lhl = this.this$0.c;
        if (lhl == null) {
            return null;
        }
        Bitmap bitmap = this.$bitmap;
        int i = this.$type;
        if (!lhl.c || (docDetector = lhl.b) == null || bitmap == null) {
            return null;
        }
        return docDetector.xnnEnhance(bitmap, i);
    }
}
