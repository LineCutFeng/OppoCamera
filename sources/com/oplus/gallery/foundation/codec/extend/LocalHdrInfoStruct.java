package com.oplus.gallery.foundation.codec.extend;

import com.oplus.aiunit.vision.pel;
import com.oplus.aiunit.vision.qvb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalHdrInfoStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/LocalHdrInfoStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/aiunit/vision/qvb;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LocalHdrInfoStruct extends ExtendStruct<qvb> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13962a = new pel.c();
    public final pel.c b = new pel.c();
    public final pel.c c = new pel.c();
    public final pel.c d = new pel.c();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LocalHdrInfoStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
    }

    /* renamed from: e */
    public final qvb a() {
        qvb qvb = new qvb(0);
        qvb.f9184a = this.f13962a.c();
        qvb.b = this.b.c();
        qvb.c = this.c.c();
        qvb.d = this.d.c();
        return qvb;
    }
}
