package com.oplus.deepthinker.sdk.app.awareness.fence;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kjd;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AwarenessFenceState.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\b\u0018\u0000 :2\u00020\u0001:\u0001;BG\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b7\u00108B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b7\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\t\u0010\u000f\u001a\u00020\rHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R\"\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\u0016\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/fence/AwarenessFenceState;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "component1", "component2", "component3", "", "component4", "component5", "Landroid/os/Bundle;", "component6", "fenceName", "currentState", "lastState", "currentUpdateTime", "lastUpdateTime", "extra", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getFenceName", "()Ljava/lang/String;", "setFenceName", "(Ljava/lang/String;)V", "I", "getCurrentState", "()I", "setCurrentState", "(I)V", "getLastState", "setLastState", "J", "getCurrentUpdateTime", "()J", "setCurrentUpdateTime", "(J)V", "getLastUpdateTime", "setLastUpdateTime", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(Ljava/lang/String;IIJJLandroid/os/Bundle;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class AwarenessFenceState implements Parcelable {
    public static final String BUNDLE_KEY_FENCE_STATE = "awareness_fence_state";
    public static final String BUNDLE_KEY_TRIGGERED_STATE = "fence_trigger_state";
    public static final a CREATOR = new a();
    public static final int FALSE = 1;
    public static final int TRUE = 0;
    public static final int UNKNOWN = -1;
    private int currentState;
    private long currentUpdateTime;
    private Bundle extra;
    private String fenceName;
    private int lastState;
    private long lastUpdateTime;

    /* compiled from: AwarenessFenceState.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AwarenessFenceState> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwarenessFenceState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AwarenessFenceState(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwarenessFenceState[] newArray(int i) {
            return new AwarenessFenceState[i];
        }
    }

    public AwarenessFenceState() {
        this(null, 0, 0, 0, 0, null, 63, null);
    }

    public static /* synthetic */ AwarenessFenceState copy$default(AwarenessFenceState awarenessFenceState, String str, int i, int i2, long j, long j2, Bundle bundle, int i3, Object obj) {
        String str2;
        int i4;
        int i5;
        long j3;
        long j4;
        Bundle bundle2;
        if ((i3 & 1) != 0) {
            str2 = awarenessFenceState.fenceName;
        } else {
            str2 = str;
        }
        if ((i3 & 2) != 0) {
            i4 = awarenessFenceState.currentState;
        } else {
            i4 = i;
        }
        if ((i3 & 4) != 0) {
            i5 = awarenessFenceState.lastState;
        } else {
            i5 = i2;
        }
        if ((i3 & 8) != 0) {
            j3 = awarenessFenceState.currentUpdateTime;
        } else {
            j3 = j;
        }
        if ((i3 & 16) != 0) {
            j4 = awarenessFenceState.lastUpdateTime;
        } else {
            j4 = j2;
        }
        if ((i3 & 32) != 0) {
            bundle2 = awarenessFenceState.extra;
        } else {
            bundle2 = bundle;
        }
        return awarenessFenceState.copy(str2, i4, i5, j3, j4, bundle2);
    }

    public final String component1() {
        return this.fenceName;
    }

    public final int component2() {
        return this.currentState;
    }

    public final int component3() {
        return this.lastState;
    }

    public final long component4() {
        return this.currentUpdateTime;
    }

    public final long component5() {
        return this.lastUpdateTime;
    }

    public final Bundle component6() {
        return this.extra;
    }

    public final AwarenessFenceState copy(String str, int i, int i2, long j, long j2, Bundle bundle) {
        return new AwarenessFenceState(str, i, i2, j, j2, bundle);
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
        if (!(obj instanceof AwarenessFenceState)) {
            return false;
        }
        AwarenessFenceState awarenessFenceState = (AwarenessFenceState) obj;
        if (Intrinsics.areEqual(this.fenceName, awarenessFenceState.fenceName) && this.currentState == awarenessFenceState.currentState && this.lastState == awarenessFenceState.lastState && this.currentUpdateTime == awarenessFenceState.currentUpdateTime && this.lastUpdateTime == awarenessFenceState.lastUpdateTime && Intrinsics.areEqual(this.extra, awarenessFenceState.extra)) {
            return true;
        }
        return false;
    }

    public final int getCurrentState() {
        return this.currentState;
    }

    public final long getCurrentUpdateTime() {
        return this.currentUpdateTime;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getFenceName() {
        return this.fenceName;
    }

    public final int getLastState() {
        return this.lastState;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.fenceName;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = u8b.a(this.lastUpdateTime, u8b.a(this.currentUpdateTime, l65.a(this.lastState, l65.a(this.currentState, i * 31, 31), 31), 31), 31);
        Bundle bundle = this.extra;
        if (bundle != null) {
            i2 = bundle.hashCode();
        }
        return a2 + i2;
    }

    public final void setCurrentState(int i) {
        this.currentState = i;
    }

    public final void setCurrentUpdateTime(long j) {
        this.currentUpdateTime = j;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    public final void setFenceName(String str) {
        this.fenceName = str;
    }

    public final void setLastState(int i) {
        this.lastState = i;
    }

    public final void setLastUpdateTime(long j) {
        this.lastUpdateTime = j;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("AwarenessFenceState(fenceName=");
        sb.append((Object) this.fenceName);
        sb.append(", currentState=");
        sb.append(this.currentState);
        sb.append(", lastState=");
        sb.append(this.lastState);
        sb.append(", currentUpdateTime=");
        sb.append(this.currentUpdateTime);
        sb.append(", lastUpdateTime=");
        sb.append(this.lastUpdateTime);
        sb.append(", extra=");
        return kjd.a(sb, this.extra, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.fenceName);
        parcel.writeInt(this.currentState);
        parcel.writeInt(this.lastState);
        parcel.writeLong(this.currentUpdateTime);
        parcel.writeLong(this.lastUpdateTime);
        parcel.writeBundle(this.extra);
    }

    public AwarenessFenceState(String str, int i, int i2, long j, long j2, Bundle bundle) {
        this.fenceName = str;
        this.currentState = i;
        this.lastState = i2;
        this.currentUpdateTime = j;
        this.lastUpdateTime = j2;
        this.extra = bundle;
    }

    public /* synthetic */ AwarenessFenceState(String str, int i, int i2, long j, long j2, Bundle bundle, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? 0 : j, (i3 & 16) != 0 ? 0 : j2, (i3 & 32) != 0 ? null : bundle);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AwarenessFenceState(Parcel parcel) {
        this(null, 0, 0, 0, 0, null, 63, null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.fenceName = parcel.readString();
        this.currentState = parcel.readInt();
        this.lastState = parcel.readInt();
        this.currentUpdateTime = parcel.readLong();
        this.lastUpdateTime = parcel.readLong();
        this.extra = parcel.readBundle(AwarenessFenceState.class.getClassLoader());
    }
}
