package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class ul extends Lambda implements Function0<dsa> {
    final /* synthetic */ k5a $cancelable;
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ BitmapFactory.Options $options;
    final /* synthetic */ int $targetSize;
    final /* synthetic */ int $type;
    final /* synthetic */ sl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ul(k5a k5a, gm.h hVar, BitmapFactory.Options options, int i, int i2, sl slVar) {
        super(0);
        this.$cancelable = k5a;
        this.$decodeOption = hVar;
        this.$options = options;
        this.$targetSize = i;
        this.$type = i2;
        this.this$0 = slVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final dsa invoke() {
        k5a k5a = this.$cancelable;
        boolean z = false;
        if (k5a != null && k5a.isCancelled()) {
            z = true;
        }
        if (z) {
            return null;
        }
        lyi lyi = new lyi(this.$cancelable);
        gm.h hVar = this.$decodeOption;
        String str = hVar.f4641a;
        String valueOf = String.valueOf(hVar.c);
        BitmapFactory.Options options = this.$options;
        int i = this.$targetSize;
        int i2 = this.$type;
        return q64.e(lyi, str, valueOf, options, i, i2, this.$decodeOption.e.invoke(Integer.valueOf(i2)).booleanValue(), this.this$0.b.b(), false);
    }
}
