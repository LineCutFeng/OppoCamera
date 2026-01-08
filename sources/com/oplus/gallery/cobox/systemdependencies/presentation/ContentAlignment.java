package com.oplus.gallery.cobox.systemdependencies.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PresentationTransformManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/presentation/ContentAlignment;", "", "(Ljava/lang/String;I)V", "START", "CENTER", "END", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ContentAlignment extends Enum<ContentAlignment> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContentAlignment[] $VALUES;
    public static final ContentAlignment START = new ContentAlignment("START", 0);
    public static final ContentAlignment CENTER = new ContentAlignment("CENTER", 1);
    public static final ContentAlignment END = new ContentAlignment("END", 2);

    private static final /* synthetic */ ContentAlignment[] $values() {
        return new ContentAlignment[]{START, CENTER, END};
    }

    static {
        ContentAlignment[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ContentAlignment(String str, int i) {
    }

    public static EnumEntries<ContentAlignment> getEntries() {
        return $ENTRIES;
    }

    public static ContentAlignment valueOf(String str) {
        return (ContentAlignment) Enum.valueOf(ContentAlignment.class, str);
    }

    public static ContentAlignment[] values() {
        return (ContentAlignment[]) $VALUES.clone();
    }
}
