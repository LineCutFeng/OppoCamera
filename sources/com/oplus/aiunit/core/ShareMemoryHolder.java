package com.oplus.aiunit.core;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.system.ErrnoException;
import androidx.annotation.Keep;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.be8;
import java.util.UUID;

@Keep
/* loaded from: classes6.dex */
public class ShareMemoryHolder implements Parcelable {
    public static final int SHM_HOLDER_FLAG_CLOSED = 2;
    public static final int SHM_HOLDER_FLAG_OCCUPY = 1;
    public static final int SHM_HOLDER_FLAG_VACANT = 0;
    private static final String TAG = "ShareMemoryHolder";
    private SharedMemory sharedMemory;
    private String strUUID;
    private int useFlag;
    private static int[] FRAME_SIZE_ARRAY = {512, 1024, 2048, ConfigPackage.FRAME_SIZE_4, 4096, 8192};
    public static final Parcelable.Creator<ShareMemoryHolder> CREATOR = new Parcelable.Creator<ShareMemoryHolder>() { // from class: com.oplus.aiunit.core.ShareMemoryHolder.1
        @Override // android.os.Parcelable.Creator
        public ShareMemoryHolder createFromParcel(Parcel parcel) {
            return new ShareMemoryHolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ShareMemoryHolder[] newArray(int i) {
            return new ShareMemoryHolder[i];
        }
    };

    private ShareMemoryHolder() {
        this.useFlag = 1;
    }

    public static ShareMemoryHolder create(int i) {
        if (i != 512 && i != 1024 && i != 2048 && i != 3072 && i != 4096 && i != 8192) {
            return null;
        }
        try {
            ShareMemoryHolder shareMemoryHolder = new ShareMemoryHolder();
            String uuid = UUID.randomUUID().toString();
            shareMemoryHolder.sharedMemory = SharedMemory.create(uuid, i * i * 4);
            shareMemoryHolder.useFlag = 0;
            shareMemoryHolder.strUUID = uuid;
            return shareMemoryHolder;
        } catch (ErrnoException unused) {
            AILog.e(TAG, "create SharedMemory failed. frameFlag: " + i);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    public static ShareMemoryHolder createBigDataShareMemory(int i) {
        try {
            String uuid = UUID.randomUUID().toString();
            ShareMemoryHolder shareMemoryHolder = new ShareMemoryHolder();
            shareMemoryHolder.sharedMemory = SharedMemory.create(uuid, i);
            shareMemoryHolder.useFlag = 0;
            shareMemoryHolder.strUUID = uuid;
            AILog.i(TAG, "createBigDataShareMemory " + i);
            return shareMemoryHolder;
        } catch (Throwable th) {
            StringBuilder a2 = be8.a("createBigDataShareMemory ", i, " err. ");
            a2.append(th.getMessage());
            AILog.e(TAG, a2.toString());
            return null;
        }
    }

    public void close() {
        AILog.d(TAG, "close share memory");
        SharedMemory sharedMemory = this.sharedMemory;
        if (sharedMemory != null) {
            sharedMemory.close();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SharedMemory getSharedMemory() {
        return this.sharedMemory;
    }

    public String getUUID() {
        return this.strUUID;
    }

    public int getUseFlag() {
        return this.useFlag;
    }

    public void readFromParcel(Parcel parcel) {
        this.useFlag = parcel.readInt();
        this.strUUID = parcel.readString();
        if (this.useFlag != 2) {
            this.sharedMemory = (SharedMemory) parcel.readParcelable(SharedMemory.class.getClassLoader());
        } else {
            this.sharedMemory = null;
        }
    }

    public void setUseFlag(int i) {
        AILog.d(TAG, "set flag " + i);
        this.useFlag = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.useFlag);
        parcel.writeString(this.strUUID);
        if (this.useFlag != 2) {
            parcel.writeParcelable(this.sharedMemory, i);
        }
    }

    public ShareMemoryHolder(Parcel parcel) {
        readFromParcel(parcel);
    }
}
