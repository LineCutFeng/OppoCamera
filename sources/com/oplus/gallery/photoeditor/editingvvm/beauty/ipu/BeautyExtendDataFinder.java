package com.oplus.gallery.photoeditor.editingvvm.beauty.ipu;

import com.oplus.aiunit.vision.m9b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;

/* compiled from: BeautyExtendDataFinder.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/ipu/BeautyExtendDataFinder;", "", "", "beautyInfo", "Lcom/oplus/aiunit/vision/m9b;", "getBeautyExtendData", "", "EXTENSION_KEY_BEAUTY_INFO", "Ljava/lang/String;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BeautyExtendDataFinder {
    public static final String EXTENSION_KEY_BEAUTY_INFO = "fb.param";
    public static final BeautyExtendDataFinder INSTANCE = new BeautyExtendDataFinder();

    private BeautyExtendDataFinder() {
    }

    public final m9b getBeautyExtendData(byte[] bArr) {
        if (bArr == null) {
            return new m9b(0);
        }
        FaceBeautyInfoStruct faceBeautyInfoStruct = new FaceBeautyInfoStruct();
        faceBeautyInfoStruct.setByteBuffer(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN), 0);
        return faceBeautyInfoStruct.asBeautyExtendData();
    }
}
