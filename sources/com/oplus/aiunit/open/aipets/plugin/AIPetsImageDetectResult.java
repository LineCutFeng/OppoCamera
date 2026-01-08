package com.oplus.aiunit.open.aipets.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.open.aipets.plugin.AIPetsResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

@Parcelize
/* loaded from: classes7.dex */
public final class AIPetsImageDetectResult implements AIPetsResult<List<? extends AIPetsInfo>>, Parcelable {
    public static final Parcelable.Creator<AIPetsImageDetectResult> CREATOR = new Creator();
    private final List<AIPetsInfo> data;
    private final int error;

    /* loaded from: classes7.dex */
    public static final class Creator implements Parcelable.Creator<AIPetsImageDetectResult> {
        @Override // android.os.Parcelable.Creator
        public final AIPetsImageDetectResult createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt2);
                for (int i = 0; i != readInt2; i++) {
                    arrayList2.add(AIPetsInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new AIPetsImageDetectResult(readInt, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final AIPetsImageDetectResult[] newArray(int i) {
            return new AIPetsImageDetectResult[i];
        }
    }

    public AIPetsImageDetectResult(int i, List<AIPetsInfo> list) {
        this.error = i;
        this.data = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.open.aipets.plugin.AIPetsImageDetectResult */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIPetsImageDetectResult copy$default(AIPetsImageDetectResult aIPetsImageDetectResult, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aIPetsImageDetectResult.getError();
        }
        if ((i2 & 2) != 0) {
            list = aIPetsImageDetectResult.getData();
        }
        return aIPetsImageDetectResult.copy(i, list);
    }

    public final int component1() {
        return getError();
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends com.oplus.aiunit.open.aipets.plugin.AIPetsInfo>, java.util.List<com.oplus.aiunit.open.aipets.plugin.AIPetsInfo> */
    public final List<AIPetsInfo> component2() {
        return getData();
    }

    public final AIPetsImageDetectResult copy(int i, List<AIPetsInfo> list) {
        return new AIPetsImageDetectResult(i, list);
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
        if (!(obj instanceof AIPetsImageDetectResult)) {
            return false;
        }
        AIPetsImageDetectResult aIPetsImageDetectResult = (AIPetsImageDetectResult) obj;
        if (getError() == aIPetsImageDetectResult.getError() && Intrinsics.areEqual(getData(), aIPetsImageDetectResult.getData())) {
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
            i = getData().hashCode();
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
        List<? extends AIPetsInfo> data = getData();
        return "AIPetsImageDetectResult(error=" + error + ", data=" + data + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.error);
        List<AIPetsInfo> list = this.data;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (AIPetsInfo aIPetsInfo : list) {
            aIPetsInfo.writeToParcel(parcel, i);
        }
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aipets.plugin.AIPetsInfo>' to match base method */
    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public List<? extends AIPetsInfo> getData() {
        return this.data;
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.open.aipets.plugin.AIPetsInfo>' to match base method */
    @Override // com.oplus.aiunit.open.aipets.plugin.AIPetsResult
    public List<? extends AIPetsInfo> requireData() {
        return (List) AIPetsResult.DefaultImpls.requireData(this);
    }
}
