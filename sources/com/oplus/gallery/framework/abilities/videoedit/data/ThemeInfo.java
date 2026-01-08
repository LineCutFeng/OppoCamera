package com.oplus.gallery.framework.abilities.videoedit.data;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeInfo.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/ThemeInfo;", "", "filePath", "", "source", "", "category", "songId", "(Ljava/lang/String;III)V", "getCategory", "()I", "getFilePath", "()Ljava/lang/String;", "getSongId", "getSource", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ThemeInfo {
    public static final Companion Companion = new Companion(null);
    public static final int THEME_CATEGORY_MEMORY = 1;
    public static final int THEME_CATEGORY_VIDEO = 0;
    public static final int THEME_SOURCE_BUILTIN = 1;
    public static final int THEME_SOURCE_FILE = 0;
    private final int category;
    private final String filePath;
    private final int songId;
    private final int source;

    /* compiled from: ThemeInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/ThemeInfo$Companion;", "", "()V", "THEME_CATEGORY_MEMORY", "", "THEME_CATEGORY_VIDEO", "THEME_SOURCE_BUILTIN", "THEME_SOURCE_FILE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ThemeInfo(String str, int i, int i2, int i3) {
        this.filePath = str;
        this.source = i;
        this.category = i2;
        this.songId = i3;
    }

    public static /* synthetic */ ThemeInfo copy$default(ThemeInfo themeInfo, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = themeInfo.filePath;
        }
        if ((i4 & 2) != 0) {
            i = themeInfo.source;
        }
        if ((i4 & 4) != 0) {
            i2 = themeInfo.category;
        }
        if ((i4 & 8) != 0) {
            i3 = themeInfo.songId;
        }
        return themeInfo.copy(str, i, i2, i3);
    }

    public final String component1() {
        return this.filePath;
    }

    public final int component2() {
        return this.source;
    }

    public final int component3() {
        return this.category;
    }

    public final int component4() {
        return this.songId;
    }

    public final ThemeInfo copy(String str, int i, int i2, int i3) {
        return new ThemeInfo(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeInfo)) {
            return false;
        }
        ThemeInfo themeInfo = (ThemeInfo) obj;
        if (Intrinsics.areEqual(this.filePath, themeInfo.filePath) && this.source == themeInfo.source && this.category == themeInfo.category && this.songId == themeInfo.songId) {
            return true;
        }
        return false;
    }

    public final int getCategory() {
        return this.category;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getSongId() {
        return this.songId;
    }

    public final int getSource() {
        return this.source;
    }

    public int hashCode() {
        int i;
        String str = this.filePath;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.songId) + l65.a(this.category, l65.a(this.source, i * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ThemeInfo(filePath=");
        sb.append(this.filePath);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", songId=");
        return kj1.a(sb, this.songId, ')');
    }

    public /* synthetic */ ThemeInfo(String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
