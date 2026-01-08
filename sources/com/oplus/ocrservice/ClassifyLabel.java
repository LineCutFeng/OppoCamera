package com.oplus.ocrservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes11.dex */
public class ClassifyLabel implements Parcelable {
    public static final Parcelable.Creator<ClassifyLabel> CREATOR = new Parcelable.Creator<ClassifyLabel>() { // from class: com.oplus.ocrservice.ClassifyLabel.1
        @Override // android.os.Parcelable.Creator
        public ClassifyLabel createFromParcel(Parcel parcel) {
            ClassifyLabel classifyLabel = new ClassifyLabel();
            classifyLabel.mId = parcel.readInt();
            classifyLabel.mScore = parcel.readFloat();
            classifyLabel.mLabel = parcel.readString();
            return classifyLabel;
        }

        @Override // android.os.Parcelable.Creator
        public ClassifyLabel[] newArray(int i) {
            return new ClassifyLabel[i];
        }
    };
    public int mId = 0;
    public float mScore = 0.0f;
    public String mLabel = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ClassifyLabel [mId=");
        sb.append(this.mId);
        sb.append(", mScore=");
        sb.append(this.mScore);
        sb.append(", mLabel=");
        return vdo.a(sb, this.mLabel, "]");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mId);
        parcel.writeFloat(this.mScore);
        parcel.writeString(this.mLabel);
    }
}
