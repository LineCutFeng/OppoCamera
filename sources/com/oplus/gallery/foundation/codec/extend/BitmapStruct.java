package com.oplus.gallery.foundation.codec.extend;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/BitmapStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Landroid/graphics/Bitmap;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BitmapStruct extends ExtendStruct<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f13960a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        this.f13960a = bArr;
    }

    @Override // com.oplus.aiunit.vision.hna
    public final Object a() {
        byte[] bArr = this.f13960a;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }
}
