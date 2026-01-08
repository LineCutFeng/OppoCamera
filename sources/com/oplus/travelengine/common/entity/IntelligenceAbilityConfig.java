package com.oplus.travelengine.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.q15;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: IntelligenceAbilityConfig.kt */
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u001d\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R.\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/oplus/travelengine/common/entity/IntelligenceAbilityConfig;", "Landroid/os/Parcelable;", "appSwitchMap", "", "", "", "(Ljava/util/Map;)V", "getAppSwitchMap", "()Ljava/util/Map;", "setAppSwitchMap", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class IntelligenceAbilityConfig implements Parcelable {
    public static final Parcelable.Creator<IntelligenceAbilityConfig> CREATOR = new a();
    private Map<String, List<String>> appSwitchMap;

    /* compiled from: IntelligenceAbilityConfig.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<IntelligenceAbilityConfig> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IntelligenceAbilityConfig createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(readInt);
                for (int i = 0; i != readInt; i++) {
                    linkedHashMap2.put(parcel.readString(), parcel.createStringArrayList());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new IntelligenceAbilityConfig(linkedHashMap);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IntelligenceAbilityConfig[] newArray(int i) {
            return new IntelligenceAbilityConfig[i];
        }
    }

    public IntelligenceAbilityConfig() {
        this(null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.travelengine.common.entity.IntelligenceAbilityConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IntelligenceAbilityConfig copy$default(IntelligenceAbilityConfig intelligenceAbilityConfig, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = intelligenceAbilityConfig.appSwitchMap;
        }
        return intelligenceAbilityConfig.copy(map);
    }

    public final Map<String, List<String>> component1() {
        return this.appSwitchMap;
    }

    public final IntelligenceAbilityConfig copy(Map<String, List<String>> map) {
        return new IntelligenceAbilityConfig(map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof IntelligenceAbilityConfig) && Intrinsics.areEqual(this.appSwitchMap, ((IntelligenceAbilityConfig) obj).appSwitchMap)) {
            return true;
        }
        return false;
    }

    public final Map<String, List<String>> getAppSwitchMap() {
        return this.appSwitchMap;
    }

    @Override // java.lang.Object
    public int hashCode() {
        Map<String, List<String>> map = this.appSwitchMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final void setAppSwitchMap(Map<String, List<String>> map) {
        this.appSwitchMap = map;
    }

    @Override // java.lang.Object
    public String toString() {
        return q15.b(new StringBuilder("IntelligenceAbilityConfig(appSwitchMap="), this.appSwitchMap, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Map<String, List<String>> map = this.appSwitchMap;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeStringList(entry.getValue());
        }
    }

    public IntelligenceAbilityConfig(Map<String, List<String>> map) {
        this.appSwitchMap = map;
    }

    public /* synthetic */ IntelligenceAbilityConfig(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map);
    }
}
