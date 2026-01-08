package com.oplus.gallery.foundation.codec.extend.portraitblur;

import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceCoordStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FaceCoordStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FaceCoordData;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FaceCoordStruct extends ExtendStruct<FaceCoordData> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13966a;
    public final pel.g b = new pel.g();
    public final pel.g c;
    public final pel.g d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FaceCoordStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        pel.c cVar = new pel.c();
        this.f13966a = cVar;
        if (cVar.c() >= 2.0f) {
            this.c = new pel.g();
            this.d = new pel.g();
        }
    }

    @Override // com.oplus.aiunit.vision.hna
    public final Object a() {
        Integer num;
        FaceCoordData faceCoordData = new FaceCoordData(0.0f, 0, null, null, null, 31, null);
        faceCoordData.setVersion(this.f13966a.c());
        faceCoordData.setFaceNum(this.b.c());
        Integer num2 = null;
        pel.g gVar = this.c;
        if (gVar != null) {
            num = Integer.valueOf(gVar.c());
        } else {
            num = null;
        }
        faceCoordData.setType(num);
        pel.g gVar2 = this.d;
        if (gVar2 != null) {
            num2 = Integer.valueOf(gVar2.c());
        }
        faceCoordData.setTriangleNum(num2);
        return faceCoordData;
    }
}
