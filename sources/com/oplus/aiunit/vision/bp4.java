package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConciseMaskTipsActivity.kt */
/* loaded from: classes8.dex */
public final class bp4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $background;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bp4(Bitmap bitmap) {
        super(0);
        this.$background = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onHandleRemoteMessage] setBackground, bg=" + this.$background;
    }
}
