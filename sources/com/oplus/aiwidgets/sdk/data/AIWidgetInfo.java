package com.oplus.aiwidgets.sdk.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.y8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: AIWidgetInfo.kt */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u00060"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetInfo;", "Landroid/os/Parcelable;", "aiWidgetId", "", "weight", "maxNum", "aiServicePkgName", "", "aiServiceComponent", "widgetType", "widgetIcon", "Lcom/oplus/aiwidgets/sdk/data/AIWidgetIcon;", "extra", "Landroid/os/Bundle;", "(IIILjava/lang/String;Ljava/lang/String;ILcom/oplus/aiwidgets/sdk/data/AIWidgetIcon;Landroid/os/Bundle;)V", "getAiServiceComponent", "()Ljava/lang/String;", "getAiServicePkgName", "getAiWidgetId", "()I", "getExtra", "()Landroid/os/Bundle;", "getMaxNum", "getWeight", "getWidgetIcon", "()Lcom/oplus/aiwidgets/sdk/data/AIWidgetIcon;", "getWidgetType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AIWidgetInfo implements Parcelable {
    public static final Parcelable.Creator<AIWidgetInfo> CREATOR = new a();
    private final String aiServiceComponent;
    private final String aiServicePkgName;
    private final int aiWidgetId;
    private final Bundle extra;
    private final int maxNum;
    private final int weight;
    private final AIWidgetIcon widgetIcon;
    private final int widgetType;

    /* compiled from: AIWidgetInfo.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIWidgetInfo(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), AIWidgetIcon.CREATOR.createFromParcel(parcel), parcel.readBundle(AIWidgetInfo.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetInfo[] newArray(int i) {
            return new AIWidgetInfo[i];
        }
    }

    public AIWidgetInfo(int i, int i2, int i3, String str, String str2, int i4, AIWidgetIcon aIWidgetIcon, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "aiServicePkgName");
        Intrinsics.checkNotNullParameter(aIWidgetIcon, "widgetIcon");
        this.aiWidgetId = i;
        this.weight = i2;
        this.maxNum = i3;
        this.aiServicePkgName = str;
        this.aiServiceComponent = str2;
        this.widgetType = i4;
        this.widgetIcon = aIWidgetIcon;
        this.extra = bundle;
    }

    public static /* synthetic */ AIWidgetInfo copy$default(AIWidgetInfo aIWidgetInfo, int i, int i2, int i3, String str, String str2, int i4, AIWidgetIcon aIWidgetIcon, Bundle bundle, int i5, Object obj) {
        int i6;
        int i7;
        int i8;
        String str3;
        String str4;
        int i9;
        AIWidgetIcon aIWidgetIcon2;
        Bundle bundle2;
        if ((i5 & 1) != 0) {
            i6 = aIWidgetInfo.aiWidgetId;
        } else {
            i6 = i;
        }
        if ((i5 & 2) != 0) {
            i7 = aIWidgetInfo.weight;
        } else {
            i7 = i2;
        }
        if ((i5 & 4) != 0) {
            i8 = aIWidgetInfo.maxNum;
        } else {
            i8 = i3;
        }
        if ((i5 & 8) != 0) {
            str3 = aIWidgetInfo.aiServicePkgName;
        } else {
            str3 = str;
        }
        if ((i5 & 16) != 0) {
            str4 = aIWidgetInfo.aiServiceComponent;
        } else {
            str4 = str2;
        }
        if ((i5 & 32) != 0) {
            i9 = aIWidgetInfo.widgetType;
        } else {
            i9 = i4;
        }
        if ((i5 & 64) != 0) {
            aIWidgetIcon2 = aIWidgetInfo.widgetIcon;
        } else {
            aIWidgetIcon2 = aIWidgetIcon;
        }
        if ((i5 & 128) != 0) {
            bundle2 = aIWidgetInfo.extra;
        } else {
            bundle2 = bundle;
        }
        return aIWidgetInfo.copy(i6, i7, i8, str3, str4, i9, aIWidgetIcon2, bundle2);
    }

    public final int component1() {
        return this.aiWidgetId;
    }

    public final int component2() {
        return this.weight;
    }

    public final int component3() {
        return this.maxNum;
    }

    public final String component4() {
        return this.aiServicePkgName;
    }

    public final String component5() {
        return this.aiServiceComponent;
    }

    public final int component6() {
        return this.widgetType;
    }

    public final AIWidgetIcon component7() {
        return this.widgetIcon;
    }

    public final Bundle component8() {
        return this.extra;
    }

    public final AIWidgetInfo copy(int i, int i2, int i3, String str, String str2, int i4, AIWidgetIcon aIWidgetIcon, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "aiServicePkgName");
        Intrinsics.checkNotNullParameter(aIWidgetIcon, "widgetIcon");
        return new AIWidgetInfo(i, i2, i3, str, str2, i4, aIWidgetIcon, bundle);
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
        if (!(obj instanceof AIWidgetInfo)) {
            return false;
        }
        AIWidgetInfo aIWidgetInfo = (AIWidgetInfo) obj;
        if (this.aiWidgetId == aIWidgetInfo.aiWidgetId && this.weight == aIWidgetInfo.weight && this.maxNum == aIWidgetInfo.maxNum && Intrinsics.areEqual(this.aiServicePkgName, aIWidgetInfo.aiServicePkgName) && Intrinsics.areEqual(this.aiServiceComponent, aIWidgetInfo.aiServiceComponent) && this.widgetType == aIWidgetInfo.widgetType && Intrinsics.areEqual(this.widgetIcon, aIWidgetInfo.widgetIcon) && Intrinsics.areEqual(this.extra, aIWidgetInfo.extra)) {
            return true;
        }
        return false;
    }

    public final String getAiServiceComponent() {
        return this.aiServiceComponent;
    }

    public final String getAiServicePkgName() {
        return this.aiServicePkgName;
    }

    public final int getAiWidgetId() {
        return this.aiWidgetId;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getMaxNum() {
        return this.maxNum;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final AIWidgetIcon getWidgetIcon() {
        return this.widgetIcon;
    }

    public final int getWidgetType() {
        return this.widgetType;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int b = nl.b(this.aiServicePkgName, l65.a(this.maxNum, l65.a(this.weight, Integer.hashCode(this.aiWidgetId) * 31, 31), 31), 31);
        String str = this.aiServiceComponent;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int hashCode = (this.widgetIcon.hashCode() + l65.a(this.widgetType, (b + i) * 31, 31)) * 31;
        Bundle bundle = this.extra;
        if (bundle != null) {
            i2 = bundle.hashCode();
        }
        return hashCode + i2;
    }

    @Override // java.lang.Object
    public String toString() {
        int i = this.aiWidgetId;
        int i2 = this.weight;
        int i3 = this.maxNum;
        String str = this.aiServicePkgName;
        String str2 = this.aiServiceComponent;
        int i4 = this.widgetType;
        AIWidgetIcon aIWidgetIcon = this.widgetIcon;
        Bundle bundle = this.extra;
        StringBuilder a2 = bl2.a("AIWidgetInfo(aiWidgetId=", i, ", weight=", i2, ", maxNum=");
        y8b.a(a2, i3, ", aiServicePkgName=", str, ", aiServiceComponent=");
        q2o.a(a2, str2, ", widgetType=", i4, ", widgetIcon=");
        a2.append(aIWidgetIcon);
        a2.append(", extra=");
        a2.append(bundle);
        a2.append(")");
        return a2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.aiWidgetId);
        parcel.writeInt(this.weight);
        parcel.writeInt(this.maxNum);
        parcel.writeString(this.aiServicePkgName);
        parcel.writeString(this.aiServiceComponent);
        parcel.writeInt(this.widgetType);
        this.widgetIcon.writeToParcel(parcel, i);
        parcel.writeBundle(this.extra);
    }

    public /* synthetic */ AIWidgetInfo(int i, int i2, int i3, String str, String str2, int i4, AIWidgetIcon aIWidgetIcon, Bundle bundle, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, str, str2, (i5 & 32) != 0 ? -1 : i4, aIWidgetIcon, (i5 & 128) != 0 ? null : bundle);
    }
}
