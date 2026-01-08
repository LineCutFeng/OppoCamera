package com.oplus.aiunit.open.aipets.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.open.aipets.plugin.AIPetsResult;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

@Parcelize
/* loaded from: classes7.dex */
public final class AIPetsClusterResult implements AIPetsResult<int[]>, Parcelable {
    public static final Parcelable.Creator<AIPetsClusterResult> CREATOR = new Creator();
    private final int[] data;
    private final int error;

    /* loaded from: classes7.dex */
    public static final class Creator implements Parcelable.Creator<AIPetsClusterResult> {
        @Override // android.os.Parcelable.Creator
        public final AIPetsClusterResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIPetsClusterResult(parcel.readInt(), parcel.createIntArray());
        }

        @Override // android.os.Parcelable.Creator
        public final AIPetsClusterResult[] newArray(int i) {
            return new AIPetsClusterResult[i];
        }
    }

    public AIPetsClusterResult(int i, int[] iArr) {
        this.error = i;
        this.data = iArr;
    }

    public static /* synthetic */ AIPetsClusterResult copy$default(AIPetsClusterResult aIPetsClusterResult, int i, int[] iArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aIPetsClusterResult.getError();
        }
        if ((i2 & 2) != 0) {
            iArr = aIPetsClusterResult.getData();
        }
        return aIPetsClusterResult.copy(i, iArr);
    }

    public final int component1() {
        return getError();
    }

    public final int[] component2() {
        return getData();
    }

    public final AIPetsClusterResult copy(int i, int[] iArr) {
        return new AIPetsClusterResult(i, iArr);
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
        if (!(obj instanceof AIPetsClusterResult)) {
            return false;
        }
        AIPetsClusterResult aIPetsClusterResult = (AIPetsClusterResult) obj;
        if (getError() == aIPetsClusterResult.getError() && Intrinsics.areEqual(getData(), aIPetsClusterResult.getData())) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public int getError() {
        return this.error;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(getError()) * 31;
        if (getData() == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(getData());
        }
        return hashCode + i;
    }

    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public boolean isSuccess() {
        return AIPetsResult.DefaultImpls.isSuccess(this);
    }

    @Override // java.lang.Object
    public String toString() {
        int error = getError();
        String arrays = Arrays.toString(getData());
        return "AIPetsClusterResult(error=" + error + ", data=" + arrays + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.error);
        parcel.writeIntArray(this.data);
    }

    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public int[] getData() {
        return this.data;
    }

    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public int[] requireData() {
        return (int[]) AIPetsResult.DefaultImpls.requireData(this);
    }
}
