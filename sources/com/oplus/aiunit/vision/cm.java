package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class cm extends Lambda implements Function0<dsa> {
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ String $path;
    final /* synthetic */ rxi $resourceOptions;
    final /* synthetic */ int $targetSize;
    final /* synthetic */ sl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cm(String str, int i, rxi rxi, sl slVar, gm.h hVar) {
        super(0);
        this.$path = str;
        this.$targetSize = i;
        this.$resourceOptions = rxi;
        this.this$0 = slVar;
        this.$decodeOption = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final dsa invoke() {
        Bitmap decodeFile = BitmapFactory.decodeFile(this.$path);
        if (decodeFile == null) {
            return null;
        }
        int i = this.$targetSize;
        rxi rxi = this.$resourceOptions;
        sl slVar = this.this$0;
        gm.h hVar = this.$decodeOption;
        float f = ((float) i) * 0.66f;
        boolean z = ((float) decodeFile.getWidth()) < f || ((float) decodeFile.getHeight()) < f;
        rxi.o = z;
        if (!z) {
            int i2 = sl.w;
            slVar.getClass();
            sl.l(decodeFile, hVar);
        }
        return new dsa(decodeFile, null);
    }
}
