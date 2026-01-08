package com.oplus.aiunit.vision.result.scan;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BarcodeFormat.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;", "", "(Ljava/lang/String;I)V", "AZTEC", "CODABAR", "CODE_39", "CODE_93", "CODE_128", "DATA_MATRIX", "EAN_8", "EAN_13", "ITF", "MAXICODE", "PDF_417", "QR_CODE", "RSS_14", "RSS_EXPANDED", "UPC_A", "UPC_E", "UPC_EAN_EXTENSION", "PRIVATE_CODE_WX", "PRIVATE_CODE_ALIPAY", "PRIVATE_CODE_TB", "PRIVATE_CODE_DY", "MAYBE_ONE_FORMAT", "MAYBE_TWO_FORMAT", "MAYBE_PRIVATE_FORMAT", "ERROR_FORMAT", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BarcodeFormat extends Enum<BarcodeFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BarcodeFormat[] $VALUES;
    public static final BarcodeFormat AZTEC = new BarcodeFormat("AZTEC", 0);
    public static final BarcodeFormat CODABAR = new BarcodeFormat("CODABAR", 1);
    public static final BarcodeFormat CODE_39 = new BarcodeFormat("CODE_39", 2);
    public static final BarcodeFormat CODE_93 = new BarcodeFormat("CODE_93", 3);
    public static final BarcodeFormat CODE_128 = new BarcodeFormat("CODE_128", 4);
    public static final BarcodeFormat DATA_MATRIX = new BarcodeFormat("DATA_MATRIX", 5);
    public static final BarcodeFormat EAN_8 = new BarcodeFormat("EAN_8", 6);
    public static final BarcodeFormat EAN_13 = new BarcodeFormat("EAN_13", 7);
    public static final BarcodeFormat ITF = new BarcodeFormat("ITF", 8);
    public static final BarcodeFormat MAXICODE = new BarcodeFormat("MAXICODE", 9);
    public static final BarcodeFormat PDF_417 = new BarcodeFormat("PDF_417", 10);
    public static final BarcodeFormat QR_CODE = new BarcodeFormat("QR_CODE", 11);
    public static final BarcodeFormat RSS_14 = new BarcodeFormat("RSS_14", 12);
    public static final BarcodeFormat RSS_EXPANDED = new BarcodeFormat("RSS_EXPANDED", 13);
    public static final BarcodeFormat UPC_A = new BarcodeFormat("UPC_A", 14);
    public static final BarcodeFormat UPC_E = new BarcodeFormat("UPC_E", 15);
    public static final BarcodeFormat UPC_EAN_EXTENSION = new BarcodeFormat("UPC_EAN_EXTENSION", 16);
    public static final BarcodeFormat PRIVATE_CODE_WX = new BarcodeFormat("PRIVATE_CODE_WX", 17);
    public static final BarcodeFormat PRIVATE_CODE_ALIPAY = new BarcodeFormat("PRIVATE_CODE_ALIPAY", 18);
    public static final BarcodeFormat PRIVATE_CODE_TB = new BarcodeFormat("PRIVATE_CODE_TB", 19);
    public static final BarcodeFormat PRIVATE_CODE_DY = new BarcodeFormat("PRIVATE_CODE_DY", 20);
    public static final BarcodeFormat MAYBE_ONE_FORMAT = new BarcodeFormat("MAYBE_ONE_FORMAT", 21);
    public static final BarcodeFormat MAYBE_TWO_FORMAT = new BarcodeFormat("MAYBE_TWO_FORMAT", 22);
    public static final BarcodeFormat MAYBE_PRIVATE_FORMAT = new BarcodeFormat("MAYBE_PRIVATE_FORMAT", 23);
    public static final BarcodeFormat ERROR_FORMAT = new BarcodeFormat("ERROR_FORMAT", 24);

    private static final /* synthetic */ BarcodeFormat[] $values() {
        return new BarcodeFormat[]{AZTEC, CODABAR, CODE_39, CODE_93, CODE_128, DATA_MATRIX, EAN_8, EAN_13, ITF, MAXICODE, PDF_417, QR_CODE, RSS_14, RSS_EXPANDED, UPC_A, UPC_E, UPC_EAN_EXTENSION, PRIVATE_CODE_WX, PRIVATE_CODE_ALIPAY, PRIVATE_CODE_TB, PRIVATE_CODE_DY, MAYBE_ONE_FORMAT, MAYBE_TWO_FORMAT, MAYBE_PRIVATE_FORMAT, ERROR_FORMAT};
    }

    static {
        BarcodeFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BarcodeFormat(String str, int i) {
    }

    public static EnumEntries<BarcodeFormat> getEntries() {
        return $ENTRIES;
    }

    public static BarcodeFormat valueOf(String str) {
        return (BarcodeFormat) Enum.valueOf(BarcodeFormat.class, str);
    }

    public static BarcodeFormat[] values() {
        return (BarcodeFormat[]) $VALUES.clone();
    }
}
