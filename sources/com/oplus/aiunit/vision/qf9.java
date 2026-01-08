package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class qf9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qf9(Bitmap bitmap) {
        super(0);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[startMainFramePreHandleProcess] mainFrame preHandle start... width=");
        Bitmap bitmap = this.$bitmap;
        Integer num = null;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(", height=");
        Bitmap bitmap2 = this.$bitmap;
        if (bitmap2 != null) {
            num = Integer.valueOf(bitmap2.getHeight());
        }
        sb.append(num);
        return sb.toString();
    }
}
