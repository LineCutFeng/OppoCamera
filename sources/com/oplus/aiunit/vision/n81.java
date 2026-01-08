package com.oplus.aiunit.vision;

import android.graphics.ImageDecoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class n81 implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h3b f7483a;

    public /* synthetic */ n81(h3b h3b) {
        this.f7483a = h3b;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        h3b h3b = this.f7483a;
        Intrinsics.checkNotNullParameter(h3b, "$bestResolution");
        Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        Intrinsics.checkNotNullParameter(source, "<anonymous parameter 2>");
        int max = Math.max(h3b.b(), h3b.a());
        int max2 = Math.max(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight());
        if (max2 > 0) {
            float f = ((float) max) / ((float) max2);
            imageDecoder.setTargetSize(RangesKt.coerceAtLeast((int) (((float) imageInfo.getSize().getWidth()) * f), 1), RangesKt.coerceAtLeast((int) (((float) imageInfo.getSize().getHeight()) * f), 1));
        }
    }
}
