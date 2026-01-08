package com.oplus.gallery.foundation.codec.extend.portraitblur;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortraitBlurDepthStruct.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthStruct;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthData;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "byteArray", "", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public abstract class PortraitBlurDepthStruct<T extends PortraitBlurDepthData> extends ExtendStruct<T> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitBlurDepthStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
    }
}
