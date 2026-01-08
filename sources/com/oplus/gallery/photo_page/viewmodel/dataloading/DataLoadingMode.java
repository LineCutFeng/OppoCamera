package com.oplus.gallery.photo_page.viewmodel.dataloading;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DataLoadingMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0006\u0010\u0005j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/dataloading/DataLoadingMode;", "", "", "isForegroundSupported", "Z", "()Z", "isBackgroundSupported", "<init>", "(Ljava/lang/String;IZZ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ReloadForever", "ReloadInForeground", "ReloadInBackground", "ForbiddenForever", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class DataLoadingMode extends Enum<DataLoadingMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataLoadingMode[] $VALUES;
    private final boolean isBackgroundSupported;
    private final boolean isForegroundSupported;
    public static final DataLoadingMode ReloadForever = new DataLoadingMode("ReloadForever", 0, true, true);
    public static final DataLoadingMode ReloadInForeground = new DataLoadingMode("ReloadInForeground", 1, true, false);
    public static final DataLoadingMode ReloadInBackground = new DataLoadingMode("ReloadInBackground", 2, false, true);
    public static final DataLoadingMode ForbiddenForever = new DataLoadingMode("ForbiddenForever", 3, false, false);
    public static final a Companion = new a();

    /* compiled from: DataLoadingMode.kt */
    /* loaded from: classes7.dex */
    public static final class a {
    }

    private static final /* synthetic */ DataLoadingMode[] $values() {
        return new DataLoadingMode[]{ReloadForever, ReloadInForeground, ReloadInBackground, ForbiddenForever};
    }

    static {
        DataLoadingMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DataLoadingMode(String str, int i, boolean z, boolean z2) {
        this.isForegroundSupported = z;
        this.isBackgroundSupported = z2;
    }

    public static EnumEntries<DataLoadingMode> getEntries() {
        return $ENTRIES;
    }

    public static DataLoadingMode valueOf(String str) {
        return (DataLoadingMode) Enum.valueOf(DataLoadingMode.class, str);
    }

    public static DataLoadingMode[] values() {
        return (DataLoadingMode[]) $VALUES.clone();
    }

    public final boolean isBackgroundSupported() {
        return this.isBackgroundSupported;
    }

    public final boolean isForegroundSupported() {
        return this.isForegroundSupported;
    }
}
