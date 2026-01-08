package com.oplus.gallery.cobox.solutions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SolutionType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/solutions/SolutionType;", "", "(Ljava/lang/String;I)V", "Template", "Poster", "Join", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SolutionType extends Enum<SolutionType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SolutionType[] $VALUES;
    public static final SolutionType Template = new SolutionType("Template", 0);
    public static final SolutionType Poster = new SolutionType("Poster", 1);
    public static final SolutionType Join = new SolutionType("Join", 2);

    private static final /* synthetic */ SolutionType[] $values() {
        return new SolutionType[]{Template, Poster, Join};
    }

    static {
        SolutionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SolutionType(String str, int i) {
    }

    public static EnumEntries<SolutionType> getEntries() {
        return $ENTRIES;
    }

    public static SolutionType valueOf(String str) {
        return (SolutionType) Enum.valueOf(SolutionType.class, str);
    }

    public static SolutionType[] values() {
        return (SolutionType[]) $VALUES.clone();
    }
}
