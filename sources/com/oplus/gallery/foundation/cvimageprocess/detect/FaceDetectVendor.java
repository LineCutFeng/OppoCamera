package com.oplus.gallery.foundation.cvimageprocess.detect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FaceDetectorProxy.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/cvimageprocess/detect/FaceDetectVendor;", "", "(Ljava/lang/String;I)V", "IPU_BEAUTY", "libcvimageprocess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FaceDetectVendor extends Enum<FaceDetectVendor> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceDetectVendor[] $VALUES;
    public static final FaceDetectVendor IPU_BEAUTY = new FaceDetectVendor("IPU_BEAUTY", 0);

    private static final /* synthetic */ FaceDetectVendor[] $values() {
        return new FaceDetectVendor[]{IPU_BEAUTY};
    }

    static {
        FaceDetectVendor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FaceDetectVendor(String str, int i) {
    }

    public static EnumEntries<FaceDetectVendor> getEntries() {
        return $ENTRIES;
    }

    public static FaceDetectVendor valueOf(String str) {
        return (FaceDetectVendor) Enum.valueOf(FaceDetectVendor.class, str);
    }

    public static FaceDetectVendor[] values() {
        return (FaceDetectVendor[]) $VALUES.clone();
    }
}
