package com.oplus.gallery.collagepage.viewmodel.popout;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PopoutResultState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/popout/PopoutResultState;", "", "(Ljava/lang/String;I)V", IndexProtocol.ERROR_MSG_SUCCESS, "SensitiveContentError", "ServiceRequestTimeoutError", "PopoutTimeoutError", "NetworkError", "NetworkDisconnected", "DailyRequestLimitError", "BusyError", "LabelNotSupportError", "OtherError", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PopoutResultState extends Enum<PopoutResultState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PopoutResultState[] $VALUES;
    public static final PopoutResultState Success = new PopoutResultState(IndexProtocol.ERROR_MSG_SUCCESS, 0);
    public static final PopoutResultState SensitiveContentError = new PopoutResultState("SensitiveContentError", 1);
    public static final PopoutResultState ServiceRequestTimeoutError = new PopoutResultState("ServiceRequestTimeoutError", 2);
    public static final PopoutResultState PopoutTimeoutError = new PopoutResultState("PopoutTimeoutError", 3);
    public static final PopoutResultState NetworkError = new PopoutResultState("NetworkError", 4);
    public static final PopoutResultState NetworkDisconnected = new PopoutResultState("NetworkDisconnected", 5);
    public static final PopoutResultState DailyRequestLimitError = new PopoutResultState("DailyRequestLimitError", 6);
    public static final PopoutResultState BusyError = new PopoutResultState("BusyError", 7);
    public static final PopoutResultState LabelNotSupportError = new PopoutResultState("LabelNotSupportError", 8);
    public static final PopoutResultState OtherError = new PopoutResultState("OtherError", 9);

    private static final /* synthetic */ PopoutResultState[] $values() {
        return new PopoutResultState[]{Success, SensitiveContentError, ServiceRequestTimeoutError, PopoutTimeoutError, NetworkError, NetworkDisconnected, DailyRequestLimitError, BusyError, LabelNotSupportError, OtherError};
    }

    static {
        PopoutResultState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PopoutResultState(String str, int i) {
    }

    public static EnumEntries<PopoutResultState> getEntries() {
        return $ENTRIES;
    }

    public static PopoutResultState valueOf(String str) {
        return (PopoutResultState) Enum.valueOf(PopoutResultState.class, str);
    }

    public static PopoutResultState[] values() {
        return (PopoutResultState[]) $VALUES.clone();
    }
}
