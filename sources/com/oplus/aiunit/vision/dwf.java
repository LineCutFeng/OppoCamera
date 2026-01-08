package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class dwf extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ rxi $loadOptions;
    final /* synthetic */ sxi $mediaResKey;
    final /* synthetic */ dka $resourcingAbility;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dwf(dka dka, sxi sxi, rxi rxi) {
        super(0);
        this.$resourcingAbility = dka;
        this.$mediaResKey = sxi;
        this.$loadOptions = rxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        pxa a2;
        dka dka = this.$resourcingAbility;
        if (dka == null || (a2 = dka.a.a(dka, this.$mediaResKey, this.$loadOptions, null, 12)) == null) {
            return null;
        }
        return (Bitmap) a2.f8733a;
    }
}
