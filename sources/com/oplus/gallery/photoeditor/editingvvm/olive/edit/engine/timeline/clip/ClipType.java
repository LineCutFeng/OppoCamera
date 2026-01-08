package com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip;

import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ClipType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/clip/ClipType;", "", "playType", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/PlayType;", "(Ljava/lang/String;ILcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/PlayType;)V", "getPlayType", "()Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/PlayType;", "SOURCE", "SLOW_SOURCE", "SLOW_AI", "TEMP", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ClipType extends Enum<ClipType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClipType[] $VALUES;
    public static final ClipType SLOW_AI;
    public static final ClipType SLOW_SOURCE;
    public static final ClipType SOURCE = new ClipType("SOURCE", 0, PlayType.SOURCE);
    public static final ClipType TEMP = new ClipType("TEMP", 3, PlayType.TEMP);
    private final PlayType playType;

    private static final /* synthetic */ ClipType[] $values() {
        return new ClipType[]{SOURCE, SLOW_SOURCE, SLOW_AI, TEMP};
    }

    static {
        PlayType playType = PlayType.SLOW;
        SLOW_SOURCE = new ClipType("SLOW_SOURCE", 1, playType);
        SLOW_AI = new ClipType("SLOW_AI", 2, playType);
        ClipType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ClipType(String str, int i, PlayType playType) {
        this.playType = playType;
    }

    public static EnumEntries<ClipType> getEntries() {
        return $ENTRIES;
    }

    public static ClipType valueOf(String str) {
        return (ClipType) Enum.valueOf(ClipType.class, str);
    }

    public static ClipType[] values() {
        return (ClipType[]) $VALUES.clone();
    }

    public final PlayType getPlayType() {
        return this.playType;
    }
}
