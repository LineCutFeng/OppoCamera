package com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PlayType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/PlayType;", "", "(Ljava/lang/String;I)V", "SOURCE", "SLOW", "TEMP", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PlayType extends Enum<PlayType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayType[] $VALUES;
    public static final PlayType SOURCE = new PlayType("SOURCE", 0);
    public static final PlayType SLOW = new PlayType("SLOW", 1);
    public static final PlayType TEMP = new PlayType("TEMP", 2);

    private static final /* synthetic */ PlayType[] $values() {
        return new PlayType[]{SOURCE, SLOW, TEMP};
    }

    static {
        PlayType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayType(String str, int i) {
    }

    public static EnumEntries<PlayType> getEntries() {
        return $ENTRIES;
    }

    public static PlayType valueOf(String str) {
        return (PlayType) Enum.valueOf(PlayType.class, str);
    }

    public static PlayType[] values() {
        return (PlayType[]) $VALUES.clone();
    }
}
