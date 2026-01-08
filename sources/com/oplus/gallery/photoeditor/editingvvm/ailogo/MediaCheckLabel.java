package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MediaAigcMetaInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailogo/MediaCheckLabel;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "YES", "MAYBE", "LIKELY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MediaCheckLabel extends Enum<MediaCheckLabel> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaCheckLabel[] $VALUES;
    private final int value;
    public static final MediaCheckLabel YES = new MediaCheckLabel("YES", 0, 1);
    public static final MediaCheckLabel MAYBE = new MediaCheckLabel("MAYBE", 1, 2);
    public static final MediaCheckLabel LIKELY = new MediaCheckLabel("LIKELY", 2, 3);

    private static final /* synthetic */ MediaCheckLabel[] $values() {
        return new MediaCheckLabel[]{YES, MAYBE, LIKELY};
    }

    static {
        MediaCheckLabel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MediaCheckLabel(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<MediaCheckLabel> getEntries() {
        return $ENTRIES;
    }

    public static MediaCheckLabel valueOf(String str) {
        return (MediaCheckLabel) Enum.valueOf(MediaCheckLabel.class, str);
    }

    public static MediaCheckLabel[] values() {
        return (MediaCheckLabel[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
