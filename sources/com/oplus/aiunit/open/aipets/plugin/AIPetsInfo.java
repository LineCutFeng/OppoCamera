package com.oplus.aiunit.open.aipets.plugin;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ym4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

@Parcelize
/* loaded from: classes7.dex */
public final class AIPetsInfo implements Parcelable {
    public static final int INVALID_GROUP_ID = 0;
    private final int appearMul;
    private final int groupId;
    private final float petCoverScore;
    private final float petCoverWeight;
    private final byte[] petsFeature;
    private PointF[] petsPoints;
    private Rect petsRect;
    private final float score;
    private String tag;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<AIPetsInfo> CREATOR = new Creator();

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes7.dex */
    public static final class Creator implements Parcelable.Creator<AIPetsInfo> {
        @Override // android.os.Parcelable.Creator
        public final AIPetsInfo createFromParcel(Parcel parcel) {
            PointF[] pointFArr;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            byte[] createByteArray = parcel.createByteArray();
            Rect rect = (Rect) parcel.readParcelable(AIPetsInfo.class.getClassLoader());
            if (parcel.readInt() == 0) {
                pointFArr = null;
            } else {
                int readInt = parcel.readInt();
                pointFArr = new PointF[readInt];
                for (int i = 0; i != readInt; i++) {
                    pointFArr[i] = (PointF) parcel.readParcelable(AIPetsInfo.class.getClassLoader());
                }
            }
            return new AIPetsInfo(createByteArray, rect, pointFArr, parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final AIPetsInfo[] newArray(int i) {
            return new AIPetsInfo[i];
        }
    }

    public AIPetsInfo() {
        this(null, null, null, 0, 0.0f, 0.0f, 0.0f, null, 0, 511, null);
    }

    public static /* synthetic */ AIPetsInfo copy$default(AIPetsInfo aIPetsInfo, byte[] bArr, Rect rect, PointF[] pointFArr, int i, float f, float f2, float f3, String str, int i2, int i3, Object obj) {
        byte[] bArr2;
        Rect rect2;
        PointF[] pointFArr2;
        int i4;
        float f4;
        float f5;
        float f6;
        String str2;
        int i5;
        if ((i3 & 1) != 0) {
            bArr2 = aIPetsInfo.petsFeature;
        } else {
            bArr2 = bArr;
        }
        if ((i3 & 2) != 0) {
            rect2 = aIPetsInfo.petsRect;
        } else {
            rect2 = rect;
        }
        if ((i3 & 4) != 0) {
            pointFArr2 = aIPetsInfo.petsPoints;
        } else {
            pointFArr2 = pointFArr;
        }
        if ((i3 & 8) != 0) {
            i4 = aIPetsInfo.appearMul;
        } else {
            i4 = i;
        }
        if ((i3 & 16) != 0) {
            f4 = aIPetsInfo.petCoverScore;
        } else {
            f4 = f;
        }
        if ((i3 & 32) != 0) {
            f5 = aIPetsInfo.petCoverWeight;
        } else {
            f5 = f2;
        }
        if ((i3 & 64) != 0) {
            f6 = aIPetsInfo.score;
        } else {
            f6 = f3;
        }
        if ((i3 & 128) != 0) {
            str2 = aIPetsInfo.tag;
        } else {
            str2 = str;
        }
        if ((i3 & 256) != 0) {
            i5 = aIPetsInfo.groupId;
        } else {
            i5 = i2;
        }
        return aIPetsInfo.copy(bArr2, rect2, pointFArr2, i4, f4, f5, f6, str2, i5);
    }

    public final byte[] component1() {
        return this.petsFeature;
    }

    public final Rect component2() {
        return this.petsRect;
    }

    public final PointF[] component3() {
        return this.petsPoints;
    }

    public final int component4() {
        return this.appearMul;
    }

    public final float component5() {
        return this.petCoverScore;
    }

    public final float component6() {
        return this.petCoverWeight;
    }

    public final float component7() {
        return this.score;
    }

    public final String component8() {
        return this.tag;
    }

    public final int component9() {
        return this.groupId;
    }

    public final AIPetsInfo copy(byte[] bArr, Rect rect, PointF[] pointFArr, int i, float f, float f2, float f3, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        return new AIPetsInfo(bArr, rect, pointFArr, i, f, f2, f3, str, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AIPetsInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.plugin.AIPetsInfo");
        AIPetsInfo aIPetsInfo = (AIPetsInfo) obj;
        byte[] bArr = this.petsFeature;
        if (bArr != null) {
            byte[] bArr2 = aIPetsInfo.petsFeature;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (aIPetsInfo.petsFeature != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.petsRect, aIPetsInfo.petsRect)) {
            return false;
        }
        PointF[] pointFArr = this.petsPoints;
        if (pointFArr != null) {
            PointF[] pointFArr2 = aIPetsInfo.petsPoints;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (aIPetsInfo.petsPoints != null) {
            return false;
        }
        if (this.appearMul != aIPetsInfo.appearMul) {
            return false;
        }
        if (this.petCoverScore == aIPetsInfo.petCoverScore) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.petCoverWeight == aIPetsInfo.petCoverWeight) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (this.score == aIPetsInfo.score) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        return true;
    }

    public final int getAppearMul() {
        return this.appearMul;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final float getPetCoverScore() {
        return this.petCoverScore;
    }

    public final float getPetCoverWeight() {
        return this.petCoverWeight;
    }

    public final byte[] getPetsFeature() {
        return this.petsFeature;
    }

    public final PointF[] getPetsPoints() {
        return this.petsPoints;
    }

    public final Rect getPetsRect() {
        return this.petsRect;
    }

    public final float getScore() {
        return this.score;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        byte[] bArr = this.petsFeature;
        int i3 = 0;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        Rect rect = this.petsRect;
        if (rect != null) {
            i2 = rect.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        PointF[] pointFArr = this.petsPoints;
        if (pointFArr != null) {
            i3 = Arrays.hashCode(pointFArr);
        }
        return Float.hashCode(this.score) + ym4.a(this.petCoverWeight, ym4.a(this.petCoverScore, l65.a(this.appearMul, (i5 + i3) * 31, 31), 31), 31);
    }

    public final void setPetsPoints(PointF[] pointFArr) {
        this.petsPoints = pointFArr;
    }

    public final void setPetsRect(Rect rect) {
        this.petsRect = rect;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final String simpleString() {
        float f = this.petCoverScore;
        float f2 = this.petCoverWeight;
        float f3 = this.score;
        StringBuilder a2 = d0f.a("petCoverScore=", f, "\npetCoverWeight=", f2, "\nscore=");
        a2.append(f3);
        return a2.toString();
    }

    @Override // java.lang.Object
    public String toString() {
        String str;
        Rect rect = this.petsRect;
        PointF[] pointFArr = this.petsPoints;
        if (pointFArr != null) {
            str = ArraysKt___ArraysKt.joinToString$default(pointFArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        } else {
            str = null;
        }
        int i = this.appearMul;
        float f = this.petCoverScore;
        float f2 = this.petCoverWeight;
        float f3 = this.score;
        return "AIPetsInfo(petsRect=" + rect + ", petsPoints=" + str + ", appearMul=" + i + ", petCoverScore=" + f + ", petCoverWeight=" + f2 + ", score=" + f3 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeByteArray(this.petsFeature);
        parcel.writeParcelable(this.petsRect, i);
        PointF[] pointFArr = this.petsPoints;
        if (pointFArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int length = pointFArr.length;
            parcel.writeInt(length);
            for (int i2 = 0; i2 != length; i2++) {
                parcel.writeParcelable(pointFArr[i2], i);
            }
        }
        parcel.writeInt(this.appearMul);
        parcel.writeFloat(this.petCoverScore);
        parcel.writeFloat(this.petCoverWeight);
        parcel.writeFloat(this.score);
        parcel.writeString(this.tag);
        parcel.writeInt(this.groupId);
    }

    public AIPetsInfo(byte[] bArr, Rect rect, PointF[] pointFArr, int i, float f, float f2, float f3, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.petsFeature = bArr;
        this.petsRect = rect;
        this.petsPoints = pointFArr;
        this.appearMul = i;
        this.petCoverScore = f;
        this.petCoverWeight = f2;
        this.score = f3;
        this.tag = str;
        this.groupId = i2;
    }

    public /* synthetic */ AIPetsInfo(byte[] bArr, Rect rect, PointF[] pointFArr, int i, float f, float f2, float f3, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : bArr, (i3 & 2) != 0 ? null : rect, (i3 & 4) != 0 ? null : pointFArr, (i3 & 8) != 0 ? 1 : i, (i3 & 16) != 0 ? 0.0f : f, (i3 & 32) != 0 ? 0.0f : f2, (i3 & 64) != 0 ? 0.0f : f3, (i3 & 128) != 0 ? "" : str, (i3 & 256) != 0 ? 0 : i2);
    }
}
