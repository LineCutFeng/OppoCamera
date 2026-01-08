package com.oplus.aiunit.core.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u0013\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\u0006\u0010\u001d\u001a\u00020\u0006J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\u0006\u0010\u001f\u001a\u00020\fJ\u0006\u0010 \u001a\u00020\fJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\fJ\u000e\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\fJ\b\u0010'\u001a\u00020\bH\u0016J\u0018\u0010(\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0006H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u000e\u0010\u0012\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "id", "", "name", "", "state", "(ILjava/lang/String;I)V", "availableInner", "", "getId", "()I", "getName", "()Ljava/lang/String;", "getState", "type", "unsupportedBySelfInner", "component1", "component2", "component3", "copy", "defaultType", "describeContents", "equals", "other", "", "getRunType", "hashCode", "isAvailable", "isUnsupportedBySelf", "setAvailable", "", "b", "setRunType", "t", "setUnsupportedBySelf", "toString", "writeToParcel", Downloads.Impl.COLUMN_FLAGS, "CREATOR", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SimpleUnitInfo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private boolean availableInner;
    private final int id;
    private final String name;
    private final int state;
    private int type;
    private boolean unsupportedBySelfInner;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/core/data/SimpleUnitInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class CREATOR implements Parcelable.Creator<SimpleUnitInfo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public SimpleUnitInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SimpleUnitInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SimpleUnitInfo[] newArray(int i) {
            return new SimpleUnitInfo[i];
        }
    }

    public SimpleUnitInfo(int i, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.id = i;
        this.name = str;
        this.state = i2;
        this.type = -1;
        boolean z = false;
        this.availableInner = i2 >= 1 && i2 <= 4;
        this.unsupportedBySelfInner = (i2 == 0 || i2 == 12 || i2 == 13) ? true : z;
        this.type = defaultType();
    }

    public static /* synthetic */ SimpleUnitInfo copy$default(SimpleUnitInfo simpleUnitInfo, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = simpleUnitInfo.id;
        }
        if ((i3 & 2) != 0) {
            str = simpleUnitInfo.name;
        }
        if ((i3 & 4) != 0) {
            i2 = simpleUnitInfo.state;
        }
        return simpleUnitInfo.copy(i, str, i2);
    }

    private final int defaultType() {
        if (Intrinsics.areEqual(this.name, "cloud_aigc_article_summary") || Intrinsics.areEqual(this.name, "cloud_aigc_call_summary") || Intrinsics.areEqual(this.name, "cloud_aigc_sdinpainting") || Intrinsics.areEqual(this.name, "cloud_aigc_segmentation") || Intrinsics.areEqual(this.name, "cloud_audio_asr")) {
            return 1;
        }
        return 0;
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.state;
    }

    public final SimpleUnitInfo copy(int i, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new SimpleUnitInfo(i, str, i2);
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
        if (!(obj instanceof SimpleUnitInfo)) {
            return false;
        }
        SimpleUnitInfo simpleUnitInfo = (SimpleUnitInfo) obj;
        if (this.id == simpleUnitInfo.id && Intrinsics.areEqual(this.name, simpleUnitInfo.name) && this.state == simpleUnitInfo.state) {
            return true;
        }
        return false;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRunType() {
        return this.type;
    }

    public final int getState() {
        return this.state;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Integer.hashCode(this.state) + nl.b(this.name, Integer.hashCode(this.id) * 31, 31);
    }

    public final boolean isAvailable() {
        return this.availableInner;
    }

    public final boolean isUnsupportedBySelf() {
        return this.unsupportedBySelfInner;
    }

    public final void setAvailable(boolean z) {
        this.availableInner = z;
    }

    public final void setRunType(int i) {
        this.type = i;
    }

    public final void setUnsupportedBySelf(boolean z) {
        this.unsupportedBySelfInner = z;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SimpleUnitInfo[");
        sb.append(this.id);
        sb.append("=id, name=");
        sb.append(this.name);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", available=");
        sb.append(this.availableInner);
        sb.append(", unsupportedBySelf=");
        sb.append(this.unsupportedBySelfInner);
        sb.append(", type=");
        return kj1.a(sb, this.type, ']');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.state);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SimpleUnitInfo(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.readInt()
            java.lang.String r1 = r3.readString()
            if (r1 != 0) goto L_0x0011
            java.lang.String r1 = ""
        L_0x0011:
            int r3 = r3.readInt()
            r2.<init>(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.core.data.SimpleUnitInfo.<init>(android.os.Parcel):void");
    }
}
