package com.oplus.gallery.framework.abilities.caching;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ResultCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/ResultCode;", "", "(Ljava/lang/String;I)V", "isSuccess", "", "SUCCESS", "KEY_NOT_SUPPORT", "OPTION_NOT_SUPPORT", "INTERNAL_ERROR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ResultCode extends Enum<ResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResultCode[] $VALUES;
    public static final ResultCode SUCCESS = new ResultCode("SUCCESS", 0);
    public static final ResultCode KEY_NOT_SUPPORT = new ResultCode("KEY_NOT_SUPPORT", 1);
    public static final ResultCode OPTION_NOT_SUPPORT = new ResultCode("OPTION_NOT_SUPPORT", 2);
    public static final ResultCode INTERNAL_ERROR = new ResultCode("INTERNAL_ERROR", 3);

    private static final /* synthetic */ ResultCode[] $values() {
        return new ResultCode[]{SUCCESS, KEY_NOT_SUPPORT, OPTION_NOT_SUPPORT, INTERNAL_ERROR};
    }

    static {
        ResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ResultCode(String str, int i) {
    }

    public static EnumEntries<ResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ResultCode valueOf(String str) {
        return (ResultCode) Enum.valueOf(ResultCode.class, str);
    }

    public static ResultCode[] values() {
        return (ResultCode[]) $VALUES.clone();
    }

    public final boolean isSuccess() {
        if (this == SUCCESS) {
            return true;
        }
        return false;
    }
}
