package com.oplus.gallery.photoeditor.constant;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiUnitErrorCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/constant/AiUnitErrorCode;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "ERROR_REACH_DAY_LIMIT", "CONTENT_DOUBTFUL", "CONTENT_REFUSE", "SERVER_UNKNOWN_ERROR", "ERROR_SERVICE_BUSY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AiUnitErrorCode extends Enum<AiUnitErrorCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiUnitErrorCode[] $VALUES;
    private final int code;
    public static final AiUnitErrorCode ERROR_REACH_DAY_LIMIT = new AiUnitErrorCode("ERROR_REACH_DAY_LIMIT", 0, 3000429);
    public static final AiUnitErrorCode CONTENT_DOUBTFUL = new AiUnitErrorCode("CONTENT_DOUBTFUL", 1, 3000602);
    public static final AiUnitErrorCode CONTENT_REFUSE = new AiUnitErrorCode("CONTENT_REFUSE", 2, 3000603);
    public static final AiUnitErrorCode SERVER_UNKNOWN_ERROR = new AiUnitErrorCode("SERVER_UNKNOWN_ERROR", 3, 3000500);
    public static final AiUnitErrorCode ERROR_SERVICE_BUSY = new AiUnitErrorCode("ERROR_SERVICE_BUSY", 4, CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT);

    private static final /* synthetic */ AiUnitErrorCode[] $values() {
        return new AiUnitErrorCode[]{ERROR_REACH_DAY_LIMIT, CONTENT_DOUBTFUL, CONTENT_REFUSE, SERVER_UNKNOWN_ERROR, ERROR_SERVICE_BUSY};
    }

    static {
        AiUnitErrorCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiUnitErrorCode(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<AiUnitErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static AiUnitErrorCode valueOf(String str) {
        return (AiUnitErrorCode) Enum.valueOf(AiUnitErrorCode.class, str);
    }

    public static AiUnitErrorCode[] values() {
        return (AiUnitErrorCode[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
