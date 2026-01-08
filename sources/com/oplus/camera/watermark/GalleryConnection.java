package com.oplus.camera.watermark;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface GalleryConnection extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.camera.watermark.GalleryConnection";

    /* loaded from: classes7.dex */
    public static class Default implements GalleryConnection {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.camera.watermark.GalleryConnection
        public int sendResData(String str, String str2, String str3, String[] strArr, String[] strArr2) {
            return 0;
        }
    }

    int sendResData(String str, String str2, String str3, String[] strArr, String[] strArr2);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements GalleryConnection {
        static final int TRANSACTION_sendResData = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements GalleryConnection {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return GalleryConnection.DESCRIPTOR;
            }

            @Override // com.oplus.camera.watermark.GalleryConnection
            public int sendResData(String str, String str2, String str3, String[] strArr, String[] strArr2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(GalleryConnection.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeStringArray(strArr);
                    obtain.writeStringArray(strArr2);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, GalleryConnection.DESCRIPTOR);
        }

        public static GalleryConnection asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(GalleryConnection.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof GalleryConnection)) {
                return new Proxy(iBinder);
            }
            return (GalleryConnection) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(GalleryConnection.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(GalleryConnection.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int sendResData = sendResData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArray(), parcel.createStringArray());
                parcel2.writeNoException();
                parcel2.writeInt(sendResData);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
