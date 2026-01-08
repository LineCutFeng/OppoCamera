package com.oplus.gallery.pictureeditorpage;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.oplus.aiunit.vision.dsa;
import com.oplus.aiunit.vision.qja;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CropImageFragment.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<dsa> {
    final /* synthetic */ qja $decoder;
    final /* synthetic */ BitmapFactory.Options $options;
    final /* synthetic */ Rect $rect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(qja qja, Rect rect, BitmapFactory.Options options) {
        super(0);
        this.$decoder = qja;
        this.$rect = rect;
        this.$options = options;
    }

    @Override // kotlin.jvm.functions.Function0
    public final dsa invoke() {
        return this.$decoder.e(this.$rect, this.$options, false);
    }
}
