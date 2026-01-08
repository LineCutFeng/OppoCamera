package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuBeautyProcessor.kt */
/* loaded from: classes10.dex */
public final class z9b extends Lambda implements Function0<String> {
    final /* synthetic */ BeautyEntry $entry;
    final /* synthetic */ int $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z9b(BeautyEntry beautyEntry, int i) {
        super(0);
        this.$entry = beautyEntry;
        this.$value = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getIpuBeautyValueList, entry=" + this.$entry + ",value=" + this.$value;
    }
}
