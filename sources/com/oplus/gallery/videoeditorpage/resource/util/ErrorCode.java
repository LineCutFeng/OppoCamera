package com.oplus.gallery.videoeditorpage.resource.util;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ErrorCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/util/ErrorCode;", "", "(Ljava/lang/String;I)V", "SUCCESS", "DOWNLOAD_FILE_FAIL", "PARAM_INVALID", "DATABASE_QUERY_ERROR", "DATABASE_UPDATE_ERROR", "ID_INVALID", LanUtils.US.CANCEL, "GENERATE_KEY_ERROR", "FILE_URL_IS_NULL", "NO_ALLOW_OPEN_NETWORK", "NOT_PRIVACY_AUTHORIZATION", "NO_NETWORK", "NO_NETWORK_WHEN_DOWNLOADING", "DOWNLOAD_ABILITY_NOT_EXIST", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ErrorCode extends Enum<ErrorCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode SUCCESS = new ErrorCode("SUCCESS", 0);
    public static final ErrorCode DOWNLOAD_FILE_FAIL = new ErrorCode("DOWNLOAD_FILE_FAIL", 1);
    public static final ErrorCode PARAM_INVALID = new ErrorCode("PARAM_INVALID", 2);
    public static final ErrorCode DATABASE_QUERY_ERROR = new ErrorCode("DATABASE_QUERY_ERROR", 3);
    public static final ErrorCode DATABASE_UPDATE_ERROR = new ErrorCode("DATABASE_UPDATE_ERROR", 4);
    public static final ErrorCode ID_INVALID = new ErrorCode("ID_INVALID", 5);
    public static final ErrorCode CANCEL = new ErrorCode(LanUtils.US.CANCEL, 6);
    public static final ErrorCode GENERATE_KEY_ERROR = new ErrorCode("GENERATE_KEY_ERROR", 7);
    public static final ErrorCode FILE_URL_IS_NULL = new ErrorCode("FILE_URL_IS_NULL", 8);
    public static final ErrorCode NO_ALLOW_OPEN_NETWORK = new ErrorCode("NO_ALLOW_OPEN_NETWORK", 9);
    public static final ErrorCode NOT_PRIVACY_AUTHORIZATION = new ErrorCode("NOT_PRIVACY_AUTHORIZATION", 10);
    public static final ErrorCode NO_NETWORK = new ErrorCode("NO_NETWORK", 11);
    public static final ErrorCode NO_NETWORK_WHEN_DOWNLOADING = new ErrorCode("NO_NETWORK_WHEN_DOWNLOADING", 12);
    public static final ErrorCode DOWNLOAD_ABILITY_NOT_EXIST = new ErrorCode("DOWNLOAD_ABILITY_NOT_EXIST", 13);

    private static final /* synthetic */ ErrorCode[] $values() {
        return new ErrorCode[]{SUCCESS, DOWNLOAD_FILE_FAIL, PARAM_INVALID, DATABASE_QUERY_ERROR, DATABASE_UPDATE_ERROR, ID_INVALID, CANCEL, GENERATE_KEY_ERROR, FILE_URL_IS_NULL, NO_ALLOW_OPEN_NETWORK, NOT_PRIVACY_AUTHORIZATION, NO_NETWORK, NO_NETWORK_WHEN_DOWNLOADING, DOWNLOAD_ABILITY_NOT_EXIST};
    }

    static {
        ErrorCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ErrorCode(String str, int i) {
    }

    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }
}
