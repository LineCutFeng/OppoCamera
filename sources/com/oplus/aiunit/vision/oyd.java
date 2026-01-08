package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class oyd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oyd(zxd zxd, qlc qlc) {
        super(0);
        this.this$0 = zxd;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (zxd.g(this.this$0) && zxd.f(this.this$0)) {
            zzd zzd = zzd.f13201a;
            qlc qlc = this.$mediaItem;
            zzd.getClass();
            if (zzd.a(qlc)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
