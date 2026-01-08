package com.oplus.gallery.standard_lib.codec;

import com.oplus.tbluniformeditor.plugins.transform.Const;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ImageData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/ImageCode;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "UNKNOWN", "SUCCESS", "FAILED", "FAILED_JUST_BOUNDS", "FAILED_SIZE_ERROR", "FAILED_CATCH_EXCEPTION", "FAILED_DECODER_RECYCLED", "FAILED_TASK_CANCELED", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ImageCode extends Enum<ImageCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageCode[] $VALUES;
    private final int code;
    public static final ImageCode UNKNOWN = new ImageCode("UNKNOWN", 0, -1);
    public static final ImageCode SUCCESS = new ImageCode("SUCCESS", 1, 200);
    public static final ImageCode FAILED = new ImageCode("FAILED", 2, 404);
    public static final ImageCode FAILED_JUST_BOUNDS = new ImageCode("FAILED_JUST_BOUNDS", 3, 401);
    public static final ImageCode FAILED_SIZE_ERROR = new ImageCode("FAILED_SIZE_ERROR", 4, 402);
    public static final ImageCode FAILED_CATCH_EXCEPTION = new ImageCode("FAILED_CATCH_EXCEPTION", 5, 403);
    public static final ImageCode FAILED_DECODER_RECYCLED = new ImageCode("FAILED_DECODER_RECYCLED", 6, Const.TRANSFORM_CODE_ROAD_COUNT_INVALID);
    public static final ImageCode FAILED_TASK_CANCELED = new ImageCode("FAILED_TASK_CANCELED", 7, 406);

    private static final /* synthetic */ ImageCode[] $values() {
        return new ImageCode[]{UNKNOWN, SUCCESS, FAILED, FAILED_JUST_BOUNDS, FAILED_SIZE_ERROR, FAILED_CATCH_EXCEPTION, FAILED_DECODER_RECYCLED, FAILED_TASK_CANCELED};
    }

    static {
        ImageCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ImageCode(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<ImageCode> getEntries() {
        return $ENTRIES;
    }

    public static ImageCode valueOf(String str) {
        return (ImageCode) Enum.valueOf(ImageCode.class, str);
    }

    public static ImageCode[] values() {
        return (ImageCode[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
