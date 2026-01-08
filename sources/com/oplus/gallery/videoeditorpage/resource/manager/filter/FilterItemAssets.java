package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterProcessor.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J;\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterItemAssets;", "", "fxKey", "", "fxIndex", "fxPath", "fxSuffix", "isBuiltIn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFxIndex", "()Ljava/lang/String;", "getFxKey", "getFxPath", "getFxSuffix", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FilterItemAssets {
    @SerializedName("mFxIndex")
    private final String fxIndex;
    @SerializedName("mFxKey")
    private final String fxKey;
    @SerializedName("mFxPath")
    private final String fxPath;
    @SerializedName("mFxSuffix")
    private final String fxSuffix;
    @SerializedName("mIsBuiltIn")
    private final String isBuiltIn;

    public FilterItemAssets() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ FilterItemAssets copy$default(FilterItemAssets filterItemAssets, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterItemAssets.fxKey;
        }
        if ((i & 2) != 0) {
            str2 = filterItemAssets.fxIndex;
        }
        if ((i & 4) != 0) {
            str3 = filterItemAssets.fxPath;
        }
        if ((i & 8) != 0) {
            str4 = filterItemAssets.fxSuffix;
        }
        if ((i & 16) != 0) {
            str5 = filterItemAssets.isBuiltIn;
        }
        return filterItemAssets.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.fxKey;
    }

    public final String component2() {
        return this.fxIndex;
    }

    public final String component3() {
        return this.fxPath;
    }

    public final String component4() {
        return this.fxSuffix;
    }

    public final String component5() {
        return this.isBuiltIn;
    }

    public final FilterItemAssets copy(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "fxKey");
        Intrinsics.checkNotNullParameter(str2, "fxIndex");
        Intrinsics.checkNotNullParameter(str3, "fxPath");
        Intrinsics.checkNotNullParameter(str4, "fxSuffix");
        Intrinsics.checkNotNullParameter(str5, "isBuiltIn");
        return new FilterItemAssets(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterItemAssets)) {
            return false;
        }
        FilterItemAssets filterItemAssets = (FilterItemAssets) obj;
        if (Intrinsics.areEqual(this.fxKey, filterItemAssets.fxKey) && Intrinsics.areEqual(this.fxIndex, filterItemAssets.fxIndex) && Intrinsics.areEqual(this.fxPath, filterItemAssets.fxPath) && Intrinsics.areEqual(this.fxSuffix, filterItemAssets.fxSuffix) && Intrinsics.areEqual(this.isBuiltIn, filterItemAssets.isBuiltIn)) {
            return true;
        }
        return false;
    }

    public final String getFxIndex() {
        return this.fxIndex;
    }

    public final String getFxKey() {
        return this.fxKey;
    }

    public final String getFxPath() {
        return this.fxPath;
    }

    public final String getFxSuffix() {
        return this.fxSuffix;
    }

    public int hashCode() {
        return this.isBuiltIn.hashCode() + nl.b(this.fxSuffix, nl.b(this.fxPath, nl.b(this.fxIndex, this.fxKey.hashCode() * 31, 31), 31), 31);
    }

    public final String isBuiltIn() {
        return this.isBuiltIn;
    }

    public String toString() {
        return "fxKey= " + this.fxKey + ", fxIndex = " + this.fxIndex + ", fxPath = " + this.fxPath + ", fxSuffix = " + this.fxSuffix + ", isBuiltIn = " + this.isBuiltIn;
    }

    public FilterItemAssets(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "fxKey");
        Intrinsics.checkNotNullParameter(str2, "fxIndex");
        Intrinsics.checkNotNullParameter(str3, "fxPath");
        Intrinsics.checkNotNullParameter(str4, "fxSuffix");
        Intrinsics.checkNotNullParameter(str5, "isBuiltIn");
        this.fxKey = str;
        this.fxIndex = str2;
        this.fxPath = str3;
        this.fxSuffix = str4;
        this.isBuiltIn = str5;
    }

    public /* synthetic */ FilterItemAssets(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }
}
