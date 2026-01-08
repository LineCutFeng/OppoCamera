package com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Reason.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/statemachine/Reason;", "", "(Ljava/lang/String;I)V", "EXCESSIVE_USAGE", "SERVER_MORE_USAGE", "NETWORK_ERROR", "NETWORK_DISCONNECT", "WEAK_NETWORK", "PHOTOS_POSE_RISKS", "CANCELLED_BY_USER", "LIGHTING_OFFLINE", "NO_PERSON", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Reason extends Enum<Reason> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Reason[] $VALUES;
    public static final Reason EXCESSIVE_USAGE = new Reason("EXCESSIVE_USAGE", 0);
    public static final Reason SERVER_MORE_USAGE = new Reason("SERVER_MORE_USAGE", 1);
    public static final Reason NETWORK_ERROR = new Reason("NETWORK_ERROR", 2);
    public static final Reason NETWORK_DISCONNECT = new Reason("NETWORK_DISCONNECT", 3);
    public static final Reason WEAK_NETWORK = new Reason("WEAK_NETWORK", 4);
    public static final Reason PHOTOS_POSE_RISKS = new Reason("PHOTOS_POSE_RISKS", 5);
    public static final Reason CANCELLED_BY_USER = new Reason("CANCELLED_BY_USER", 6);
    public static final Reason LIGHTING_OFFLINE = new Reason("LIGHTING_OFFLINE", 7);
    public static final Reason NO_PERSON = new Reason("NO_PERSON", 8);

    private static final /* synthetic */ Reason[] $values() {
        return new Reason[]{EXCESSIVE_USAGE, SERVER_MORE_USAGE, NETWORK_ERROR, NETWORK_DISCONNECT, WEAK_NETWORK, PHOTOS_POSE_RISKS, CANCELLED_BY_USER, LIGHTING_OFFLINE, NO_PERSON};
    }

    static {
        Reason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Reason(String str, int i) {
    }

    public static EnumEntries<Reason> getEntries() {
        return $ENTRIES;
    }

    public static Reason valueOf(String str) {
        return (Reason) Enum.valueOf(Reason.class, str);
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }
}
