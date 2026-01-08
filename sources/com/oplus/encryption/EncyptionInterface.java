package com.oplus.encryption;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.encryption.CallbackInterface;
import com.oplus.encryption.IEncryptProgressListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public interface EncyptionInterface extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.encryption.EncyptionInterface";

    /* loaded from: classes5.dex */
    public static class a {
        public static <T extends Parcelable> void a(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    boolean deleteBackupRestoreData();

    void deleteTask(String str);

    int dencryptionTask(String str, String str2, String str3, String str4, String str5, int i, String str6, boolean z);

    int encryptionFoldersTasks(List<EncryptionFolderInfo> list, boolean z, IEncryptProgressListener iEncryptProgressListener);

    int encryptionTask(String str, int i, boolean z);

    int encryptionTasks(List<String> list, int[] iArr, boolean z, IEncryptProgressListener iEncryptProgressListener);

    Bitmap getBitmap(String str, String str2);

    Bitmap getBitmapForExternal(String str, int i, int i2, int i3);

    ImageInfo getSafeFile(String str, long j, long j2, String str2, String str3);

    boolean isConfigurationComplete();

    boolean mergeBackupRestoreData();

    void registerCallback(CallbackInterface callbackInterface);

    int restoreEditPhoto(String str);

    int saveEditPhoto(String str, String str2, int i);

    int saveEditVideo(String str, String str2);

    void savePasswordAndMode(int i, String str);

    void setStopEncryption(boolean z);

    String viewTask(String str);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements EncyptionInterface {
        static final int TRANSACTION_deleteBackupRestoreData = 12;
        static final int TRANSACTION_deleteTask = 6;
        static final int TRANSACTION_dencryptionTask = 5;
        static final int TRANSACTION_encryptionFoldersTasks = 15;
        static final int TRANSACTION_encryptionTask = 2;
        static final int TRANSACTION_encryptionTasks = 3;
        static final int TRANSACTION_getBitmap = 8;
        static final int TRANSACTION_getBitmapForExternal = 13;
        static final int TRANSACTION_getSafeFile = 10;
        static final int TRANSACTION_isConfigurationComplete = 14;
        static final int TRANSACTION_mergeBackupRestoreData = 11;
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_restoreEditPhoto = 18;
        static final int TRANSACTION_saveEditPhoto = 17;
        static final int TRANSACTION_saveEditVideo = 16;
        static final int TRANSACTION_savePasswordAndMode = 9;
        static final int TRANSACTION_setStopEncryption = 4;
        static final int TRANSACTION_viewTask = 7;

        /* loaded from: classes5.dex */
        public static class Proxy implements EncyptionInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public boolean deleteBackupRestoreData() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public void deleteTask(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int dencryptionTask(String str, String str2, String str3, String str4, String str5, int i, String str6, boolean z) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    obtain.writeString(str5);
                    obtain.writeInt(i);
                    obtain.writeString(str6);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int encryptionFoldersTasks(List<EncryptionFolderInfo> list, boolean z, IEncryptProgressListener iEncryptProgressListener) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    if (list == null) {
                        obtain.writeInt(-1);
                    } else {
                        int size = list.size();
                        obtain.writeInt(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            a.a(obtain, list.get(i2), 0);
                        }
                    }
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(iEncryptProgressListener);
                    this.mRemote.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int encryptionTask(String str, int i, boolean z) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int encryptionTasks(List<String> list, int[] iArr, boolean z, IEncryptProgressListener iEncryptProgressListener) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeStringList(list);
                    obtain.writeIntArray(iArr);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(iEncryptProgressListener);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public Bitmap getBitmap(String str, String str2) {
                Object obj;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (obtain2.readInt() != 0) {
                        obj = creator.createFromParcel(obtain2);
                    } else {
                        obj = null;
                    }
                    return (Bitmap) obj;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public Bitmap getBitmapForExternal(String str, int i, int i2, int i3) {
                Object obj;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (obtain2.readInt() != 0) {
                        obj = creator.createFromParcel(obtain2);
                    } else {
                        obj = null;
                    }
                    return (Bitmap) obj;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return EncyptionInterface.DESCRIPTOR;
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public ImageInfo getSafeFile(String str, long j, long j2, String str2, String str3) {
                ImageInfo imageInfo;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<ImageInfo> creator = ImageInfo.CREATOR;
                    if (obtain2.readInt() != 0) {
                        imageInfo = creator.createFromParcel(obtain2);
                    } else {
                        imageInfo = null;
                    }
                    return imageInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public boolean isConfigurationComplete() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public boolean mergeBackupRestoreData() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public void registerCallback(CallbackInterface callbackInterface) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeStrongInterface(callbackInterface);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int restoreEditPhoto(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int saveEditPhoto(String str, String str2, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    this.mRemote.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public int saveEditVideo(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public void savePasswordAndMode(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public void setStopEncryption(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.encryption.EncyptionInterface
            public String viewTask(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(EncyptionInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, EncyptionInterface.DESCRIPTOR);
        }

        public static EncyptionInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(EncyptionInterface.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof EncyptionInterface)) {
                return new Proxy(iBinder);
            }
            return (EncyptionInterface) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(EncyptionInterface.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(EncyptionInterface.DESCRIPTOR);
                return true;
            }
            boolean z2 = false;
            switch (i) {
                case 1:
                    registerCallback(CallbackInterface.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 2:
                    String readString = parcel.readString();
                    int readInt = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    int encryptionTask = encryptionTask(readString, readInt, z2);
                    parcel2.writeNoException();
                    parcel2.writeInt(encryptionTask);
                    break;
                case 3:
                    ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                    int[] createIntArray = parcel.createIntArray();
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    int encryptionTasks = encryptionTasks(createStringArrayList, createIntArray, z2, IEncryptProgressListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(encryptionTasks);
                    break;
                case 4:
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    setStopEncryption(z2);
                    parcel2.writeNoException();
                    break;
                case 5:
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    String readString4 = parcel.readString();
                    String readString5 = parcel.readString();
                    String readString6 = parcel.readString();
                    int readInt2 = parcel.readInt();
                    String readString7 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int dencryptionTask = dencryptionTask(readString2, readString3, readString4, readString5, readString6, readInt2, readString7, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(dencryptionTask);
                    break;
                case 6:
                    deleteTask(parcel.readString());
                    parcel2.writeNoException();
                    break;
                case 7:
                    String viewTask = viewTask(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(viewTask);
                    break;
                case 8:
                    Bitmap bitmap = getBitmap(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    a.a(parcel2, bitmap, 1);
                    break;
                case 9:
                    savePasswordAndMode(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    break;
                case 10:
                    ImageInfo safeFile = getSafeFile(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    a.a(parcel2, safeFile, 1);
                    break;
                case 11:
                    boolean mergeBackupRestoreData = mergeBackupRestoreData();
                    parcel2.writeNoException();
                    parcel2.writeInt(mergeBackupRestoreData ? 1 : 0);
                    break;
                case 12:
                    boolean deleteBackupRestoreData = deleteBackupRestoreData();
                    parcel2.writeNoException();
                    parcel2.writeInt(deleteBackupRestoreData ? 1 : 0);
                    break;
                case 13:
                    Bitmap bitmapForExternal = getBitmapForExternal(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    a.a(parcel2, bitmapForExternal, 1);
                    break;
                case 14:
                    boolean isConfigurationComplete = isConfigurationComplete();
                    parcel2.writeNoException();
                    parcel2.writeInt(isConfigurationComplete ? 1 : 0);
                    break;
                case 15:
                    ArrayList createTypedArrayList = parcel.createTypedArrayList(EncryptionFolderInfo.CREATOR);
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    int encryptionFoldersTasks = encryptionFoldersTasks(createTypedArrayList, z2, IEncryptProgressListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(encryptionFoldersTasks);
                    break;
                case 16:
                    int saveEditVideo = saveEditVideo(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(saveEditVideo);
                    break;
                case 17:
                    int saveEditPhoto = saveEditPhoto(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(saveEditPhoto);
                    break;
                case 18:
                    int restoreEditPhoto = restoreEditPhoto(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(restoreEditPhoto);
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements EncyptionInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public boolean deleteBackupRestoreData() {
            return false;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int dencryptionTask(String str, String str2, String str3, String str4, String str5, int i, String str6, boolean z) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int encryptionFoldersTasks(List<EncryptionFolderInfo> list, boolean z, IEncryptProgressListener iEncryptProgressListener) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int encryptionTask(String str, int i, boolean z) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int encryptionTasks(List<String> list, int[] iArr, boolean z, IEncryptProgressListener iEncryptProgressListener) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public Bitmap getBitmap(String str, String str2) {
            return null;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public Bitmap getBitmapForExternal(String str, int i, int i2, int i3) {
            return null;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public ImageInfo getSafeFile(String str, long j, long j2, String str2, String str3) {
            return null;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public boolean isConfigurationComplete() {
            return false;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public boolean mergeBackupRestoreData() {
            return false;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int restoreEditPhoto(String str) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int saveEditPhoto(String str, String str2, int i) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public int saveEditVideo(String str, String str2) {
            return 0;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public String viewTask(String str) {
            return null;
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public void deleteTask(String str) {
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public void registerCallback(CallbackInterface callbackInterface) {
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public void setStopEncryption(boolean z) {
        }

        @Override // com.oplus.encryption.EncyptionInterface
        public void savePasswordAndMode(int i, String str) {
        }
    }
}
