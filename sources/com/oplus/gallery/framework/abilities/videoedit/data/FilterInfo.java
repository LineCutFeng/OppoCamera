package com.oplus.gallery.framework.abilities.videoedit.data;

import com.oplus.aiunit.vision.tue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterInfo.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/FilterInfo;", "", "filePath", "", "defaultStrength", "", "(Ljava/lang/String;F)V", "getDefaultStrength", "()F", "getFilePath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FilterInfo {
    private final float defaultStrength;
    private final String filePath;

    public FilterInfo() {
        this(null, 0.0f, 3, null);
    }

    public static /* synthetic */ FilterInfo copy$default(FilterInfo filterInfo, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterInfo.filePath;
        }
        if ((i & 2) != 0) {
            f = filterInfo.defaultStrength;
        }
        return filterInfo.copy(str, f);
    }

    public final String component1() {
        return this.filePath;
    }

    public final float component2() {
        return this.defaultStrength;
    }

    public final FilterInfo copy(String str, float f) {
        return new FilterInfo(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterInfo)) {
            return false;
        }
        FilterInfo filterInfo = (FilterInfo) obj;
        if (Intrinsics.areEqual(this.filePath, filterInfo.filePath) && Float.compare(this.defaultStrength, filterInfo.defaultStrength) == 0) {
            return true;
        }
        return false;
    }

    public final float getDefaultStrength() {
        return this.defaultStrength;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public int hashCode() {
        int i;
        String str = this.filePath;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Float.hashCode(this.defaultStrength) + (i * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FilterInfo(filePath=");
        sb.append(this.filePath);
        sb.append(", defaultStrength=");
        return tue.b(sb, this.defaultStrength, ')');
    }

    public FilterInfo(String str, float f) {
        this.filePath = str;
        this.defaultStrength = f;
    }

    public /* synthetic */ FilterInfo(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0.8f : f);
    }
}
