package com.oplus.gallery.foundation.codec.extend.portraitblur;

import android.graphics.RectF;
import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropRegionStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/CropRegionStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/CropRegionData;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CropRegionStruct extends ExtendStruct<CropRegionData> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13965a = new pel.c();
    public final pel.g b = new pel.g();
    public final pel.g c = new pel.g();
    public final pel.g d = new pel.g();
    public final pel.g e = new pel.g();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CropRegionStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
    }

    @Override // com.oplus.aiunit.vision.hna
    public final Object a() {
        CropRegionData cropRegionData = new CropRegionData(0.0f, null, 3, null);
        cropRegionData.setVersion(this.f13965a.c());
        cropRegionData.setClipRectF(new RectF((float) this.b.c(), (float) this.c.c(), (float) this.d.c(), (float) this.e.c()));
        return cropRegionData;
    }
}
