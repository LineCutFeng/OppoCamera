package com.oplus.gallery.foundation.codec.extend;

import com.oplus.aiunit.vision.pel;
import com.oplus.aiunit.vision.ujn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransformStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/VideoTransformStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/aiunit/vision/ujn;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class VideoTransformStruct extends ExtendStruct<ujn> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.g[] f13964a;
    public final pel.g[] b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTransformStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        pel.e[] array = array(new pel.g[257]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.f13964a = (pel.g[]) array;
        pel.e[] array2 = array(new pel.g[257]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.b = (pel.g[]) array2;
    }

    @Override // com.oplus.aiunit.vision.hna
    public final Object a() {
        return new ujn(ExtendStruct.c(this.f13964a), ExtendStruct.c(this.b));
    }
}
