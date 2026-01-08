package com.oplus.gallery.framework.abilities.search.dmp;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DMPAnalyzer.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"com/oplus/gallery/framework/abilities/search/dmp/DMPAnalyzer$Category", "", "Lcom/oplus/gallery/framework/abilities/search/dmp/DMPAnalyzer$Category;", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Word", "Time", "Festival", "Location", "Tags", "Sensitive", "Scene", "searchability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DMPAnalyzer$Category extends Enum<DMPAnalyzer$Category> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DMPAnalyzer$Category[] $VALUES;
    private final String value;
    public static final DMPAnalyzer$Category Word = new DMPAnalyzer$Category("Word", 0, "word");
    public static final DMPAnalyzer$Category Time = new DMPAnalyzer$Category("Time", 1, "time");
    public static final DMPAnalyzer$Category Festival = new DMPAnalyzer$Category("Festival", 2, "festival");
    public static final DMPAnalyzer$Category Location = new DMPAnalyzer$Category("Location", 3, "location");
    public static final DMPAnalyzer$Category Tags = new DMPAnalyzer$Category("Tags", 4, GalleryOpenProvider.COLUMN_TAGS);
    public static final DMPAnalyzer$Category Sensitive = new DMPAnalyzer$Category("Sensitive", 5, TrackHelper.KEY_IS_SENSITIVE);
    public static final DMPAnalyzer$Category Scene = new DMPAnalyzer$Category("Scene", 6, "scene");

    private static final /* synthetic */ DMPAnalyzer$Category[] $values() {
        return new DMPAnalyzer$Category[]{Word, Time, Festival, Location, Tags, Sensitive, Scene};
    }

    static {
        DMPAnalyzer$Category[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DMPAnalyzer$Category(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<DMPAnalyzer$Category> getEntries() {
        return $ENTRIES;
    }

    public static DMPAnalyzer$Category valueOf(String str) {
        return (DMPAnalyzer$Category) Enum.valueOf(DMPAnalyzer$Category.class, str);
    }

    public static DMPAnalyzer$Category[] values() {
        return (DMPAnalyzer$Category[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
