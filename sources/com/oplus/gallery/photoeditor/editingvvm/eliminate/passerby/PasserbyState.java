package com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PasserbyListener.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/passerby/PasserbyState;", "", "(Ljava/lang/String;I)V", "DETECT_START", "DETECT_SUCCESS", "DETECT_CANCEL", "SHOW_LAYER", "HIDE_LAYER", "SHOW_TIPS", "HIDE_TIPS", "ERROR_NETWORK_UNAVAILABLE", "CONTENT_SENSITIVE", "NOT_SUPPORT_IMAGE_SIZE", "ERROR_LOW_MEMORY", "ERROR_HIGH_TEMPERATURE", "ERROR_UNKNOWN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PasserbyState extends Enum<PasserbyState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PasserbyState[] $VALUES;
    public static final PasserbyState DETECT_START = new PasserbyState("DETECT_START", 0);
    public static final PasserbyState DETECT_SUCCESS = new PasserbyState("DETECT_SUCCESS", 1);
    public static final PasserbyState DETECT_CANCEL = new PasserbyState("DETECT_CANCEL", 2);
    public static final PasserbyState SHOW_LAYER = new PasserbyState("SHOW_LAYER", 3);
    public static final PasserbyState HIDE_LAYER = new PasserbyState("HIDE_LAYER", 4);
    public static final PasserbyState SHOW_TIPS = new PasserbyState("SHOW_TIPS", 5);
    public static final PasserbyState HIDE_TIPS = new PasserbyState("HIDE_TIPS", 6);
    public static final PasserbyState ERROR_NETWORK_UNAVAILABLE = new PasserbyState("ERROR_NETWORK_UNAVAILABLE", 7);
    public static final PasserbyState CONTENT_SENSITIVE = new PasserbyState("CONTENT_SENSITIVE", 8);
    public static final PasserbyState NOT_SUPPORT_IMAGE_SIZE = new PasserbyState("NOT_SUPPORT_IMAGE_SIZE", 9);
    public static final PasserbyState ERROR_LOW_MEMORY = new PasserbyState("ERROR_LOW_MEMORY", 10);
    public static final PasserbyState ERROR_HIGH_TEMPERATURE = new PasserbyState("ERROR_HIGH_TEMPERATURE", 11);
    public static final PasserbyState ERROR_UNKNOWN = new PasserbyState("ERROR_UNKNOWN", 12);

    private static final /* synthetic */ PasserbyState[] $values() {
        return new PasserbyState[]{DETECT_START, DETECT_SUCCESS, DETECT_CANCEL, SHOW_LAYER, HIDE_LAYER, SHOW_TIPS, HIDE_TIPS, ERROR_NETWORK_UNAVAILABLE, CONTENT_SENSITIVE, NOT_SUPPORT_IMAGE_SIZE, ERROR_LOW_MEMORY, ERROR_HIGH_TEMPERATURE, ERROR_UNKNOWN};
    }

    static {
        PasserbyState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PasserbyState(String str, int i) {
    }

    public static EnumEntries<PasserbyState> getEntries() {
        return $ENTRIES;
    }

    public static PasserbyState valueOf(String str) {
        return (PasserbyState) Enum.valueOf(PasserbyState.class, str);
    }

    public static PasserbyState[] values() {
        return (PasserbyState[]) $VALUES.clone();
    }
}
