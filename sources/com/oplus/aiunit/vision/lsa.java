package com.oplus.aiunit.vision;

import android.graphics.ImageDecoder;
import com.oplus.aiunit.vision.ksa;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lsa implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ksa f6897a;

    public /* synthetic */ lsa(ksa ksa) {
        this.f6897a = ksa;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ksa.b.invoke$lambda$3(this.f6897a, imageDecoder, imageInfo, source);
    }
}
