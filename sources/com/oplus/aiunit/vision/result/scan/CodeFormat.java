package com.oplus.aiunit.vision.result.scan;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CodeFormat.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "", "format", "", "(Ljava/lang/String;II)V", "getFormat", "()I", "ONE_BAR_CODE", "QR_CODE", "WX_CODE", "DY_CODE", "ZFB_CODE", "TB_CODE", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CodeFormat extends Enum<CodeFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CodeFormat[] $VALUES;
    private final int format;
    public static final CodeFormat ONE_BAR_CODE = new CodeFormat("ONE_BAR_CODE", 0, 0);
    public static final CodeFormat QR_CODE = new CodeFormat("QR_CODE", 1, 1);
    public static final CodeFormat WX_CODE = new CodeFormat("WX_CODE", 2, 2);
    public static final CodeFormat DY_CODE = new CodeFormat("DY_CODE", 3, 3);
    public static final CodeFormat ZFB_CODE = new CodeFormat("ZFB_CODE", 4, 4);
    public static final CodeFormat TB_CODE = new CodeFormat("TB_CODE", 5, 5);

    private static final /* synthetic */ CodeFormat[] $values() {
        return new CodeFormat[]{ONE_BAR_CODE, QR_CODE, WX_CODE, DY_CODE, ZFB_CODE, TB_CODE};
    }

    static {
        CodeFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CodeFormat(String str, int i, int i2) {
        this.format = i2;
    }

    public static EnumEntries<CodeFormat> getEntries() {
        return $ENTRIES;
    }

    public static CodeFormat valueOf(String str) {
        return (CodeFormat) Enum.valueOf(CodeFormat.class, str);
    }

    public static CodeFormat[] values() {
        return (CodeFormat[]) $VALUES.clone();
    }

    public final int getFormat() {
        return this.format;
    }
}
