package com.oplus.gallery.basebiz.olive.util;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSaveSpec.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ long $duration;
    final /* synthetic */ double $durationInSec;
    final /* synthetic */ float $fps;
    final /* synthetic */ Size $resolution;
    final /* synthetic */ double $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j, Size size, float f, double d, double d2) {
        super(0);
        this.$duration = j;
        this.$resolution = size;
        this.$fps = f;
        this.$durationInSec = d;
        this.$value = d2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "estimatedVideoFileSize, duration:" + this.$duration + ", resolution:" + this.$resolution + ", fps:" + this.$fps + ", durationInSec:" + this.$durationInSec + ", value:" + this.$value;
    }
}
