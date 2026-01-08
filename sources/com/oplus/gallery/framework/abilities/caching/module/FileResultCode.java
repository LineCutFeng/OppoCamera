package com.oplus.gallery.framework.abilities.caching.module;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CacheFileOperator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/module/FileResultCode;", "", "(Ljava/lang/String;I)V", IndexProtocol.INDEX_STATE_OK, "EXCEPTION", "ILLEGAL_PATH", "FILE_NOT_EXISTS", "FILE_IS_DIR", "ILLEGAL_ARGUMENT_EXCEPTION", "SECURITY_ERROR", "FILE_NOT_FOUND", "IO_ERROR", "OUT_OF_MEMORY", "cachingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FileResultCode extends Enum<FileResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FileResultCode[] $VALUES;
    public static final FileResultCode OK = new FileResultCode(IndexProtocol.INDEX_STATE_OK, 0);
    public static final FileResultCode EXCEPTION = new FileResultCode("EXCEPTION", 1);
    public static final FileResultCode ILLEGAL_PATH = new FileResultCode("ILLEGAL_PATH", 2);
    public static final FileResultCode FILE_NOT_EXISTS = new FileResultCode("FILE_NOT_EXISTS", 3);
    public static final FileResultCode FILE_IS_DIR = new FileResultCode("FILE_IS_DIR", 4);
    public static final FileResultCode ILLEGAL_ARGUMENT_EXCEPTION = new FileResultCode("ILLEGAL_ARGUMENT_EXCEPTION", 5);
    public static final FileResultCode SECURITY_ERROR = new FileResultCode("SECURITY_ERROR", 6);
    public static final FileResultCode FILE_NOT_FOUND = new FileResultCode("FILE_NOT_FOUND", 7);
    public static final FileResultCode IO_ERROR = new FileResultCode("IO_ERROR", 8);
    public static final FileResultCode OUT_OF_MEMORY = new FileResultCode("OUT_OF_MEMORY", 9);

    private static final /* synthetic */ FileResultCode[] $values() {
        return new FileResultCode[]{OK, EXCEPTION, ILLEGAL_PATH, FILE_NOT_EXISTS, FILE_IS_DIR, ILLEGAL_ARGUMENT_EXCEPTION, SECURITY_ERROR, FILE_NOT_FOUND, IO_ERROR, OUT_OF_MEMORY};
    }

    static {
        FileResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FileResultCode(String str, int i) {
    }

    public static EnumEntries<FileResultCode> getEntries() {
        return $ENTRIES;
    }

    public static FileResultCode valueOf(String str) {
        return (FileResultCode) Enum.valueOf(FileResultCode.class, str);
    }

    public static FileResultCode[] values() {
        return (FileResultCode[]) $VALUES.clone();
    }
}
