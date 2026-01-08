package com.oplus.gallery.framework.abilities.download;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ProcessResultCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/download/ProcessResultCode;", "", "(Ljava/lang/String;I)V", "NO_NEED_PROCESS", "SUCCESS", "FAIL", "FAIL_DOWNLOAD_WIFI_ONLY", "FAIL_DOWNLOAD_MISSING_INFO", "FAIL_DOWNLOAD_RESULT_ERROR", "FAIL_DOWNLOAD_NO_FINISH", "FAIL_UNPACK_UNZIP", "FAIL_UNPACK_FILE_NOT_EXIST", "FAIL_UNPACK_DECRYPT", "FAIL_CHECK_CONFIG", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ProcessResultCode extends Enum<ProcessResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProcessResultCode[] $VALUES;
    public static final ProcessResultCode NO_NEED_PROCESS = new ProcessResultCode("NO_NEED_PROCESS", 0);
    public static final ProcessResultCode SUCCESS = new ProcessResultCode("SUCCESS", 1);
    public static final ProcessResultCode FAIL = new ProcessResultCode("FAIL", 2);
    public static final ProcessResultCode FAIL_DOWNLOAD_WIFI_ONLY = new ProcessResultCode("FAIL_DOWNLOAD_WIFI_ONLY", 3);
    public static final ProcessResultCode FAIL_DOWNLOAD_MISSING_INFO = new ProcessResultCode("FAIL_DOWNLOAD_MISSING_INFO", 4);
    public static final ProcessResultCode FAIL_DOWNLOAD_RESULT_ERROR = new ProcessResultCode("FAIL_DOWNLOAD_RESULT_ERROR", 5);
    public static final ProcessResultCode FAIL_DOWNLOAD_NO_FINISH = new ProcessResultCode("FAIL_DOWNLOAD_NO_FINISH", 6);
    public static final ProcessResultCode FAIL_UNPACK_UNZIP = new ProcessResultCode("FAIL_UNPACK_UNZIP", 7);
    public static final ProcessResultCode FAIL_UNPACK_FILE_NOT_EXIST = new ProcessResultCode("FAIL_UNPACK_FILE_NOT_EXIST", 8);
    public static final ProcessResultCode FAIL_UNPACK_DECRYPT = new ProcessResultCode("FAIL_UNPACK_DECRYPT", 9);
    public static final ProcessResultCode FAIL_CHECK_CONFIG = new ProcessResultCode("FAIL_CHECK_CONFIG", 10);

    private static final /* synthetic */ ProcessResultCode[] $values() {
        return new ProcessResultCode[]{NO_NEED_PROCESS, SUCCESS, FAIL, FAIL_DOWNLOAD_WIFI_ONLY, FAIL_DOWNLOAD_MISSING_INFO, FAIL_DOWNLOAD_RESULT_ERROR, FAIL_DOWNLOAD_NO_FINISH, FAIL_UNPACK_UNZIP, FAIL_UNPACK_FILE_NOT_EXIST, FAIL_UNPACK_DECRYPT, FAIL_CHECK_CONFIG};
    }

    static {
        ProcessResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ProcessResultCode(String str, int i) {
    }

    public static EnumEntries<ProcessResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ProcessResultCode valueOf(String str) {
        return (ProcessResultCode) Enum.valueOf(ProcessResultCode.class, str);
    }

    public static ProcessResultCode[] values() {
        return (ProcessResultCode[]) $VALUES.clone();
    }
}
