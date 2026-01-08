package com.oplus.ocs.gallery.thumbnail;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public interface IOpenCapabilityProvider extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ocs.gallery.thumbnail.IOpenCapabilityProvider";

    /* loaded from: classes11.dex */
    public static class Default implements IOpenCapabilityProvider {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.ocs.gallery.thumbnail.IOpenCapabilityProvider
        public Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable) {
            return null;
        }
    }

    Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IOpenCapabilityProvider {
        static final int TRANSACTION_getThumbnail = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IOpenCapabilityProvider {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOpenCapabilityProvider.DESCRIPTOR;
            }

            @Override // com.oplus.ocs.gallery.thumbnail.IOpenCapabilityProvider
            public Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable) {
                Object obj;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapabilityProvider.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (optionsParcelable != null) {
                        obtain.writeInt(1);
                        optionsParcelable.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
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
        }

        public Stub() {
            attachInterface(this, IOpenCapabilityProvider.DESCRIPTOR);
        }

        public static IOpenCapabilityProvider asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOpenCapabilityProvider.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IOpenCapabilityProvider)) {
                return new Proxy(iBinder);
            }
            return (IOpenCapabilityProvider) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            OptionsParcelable optionsParcelable;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOpenCapabilityProvider.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOpenCapabilityProvider.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                long readLong = parcel.readLong();
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                Parcelable.Creator<OptionsParcelable> creator = OptionsParcelable.CREATOR;
                if (parcel.readInt() != 0) {
                    optionsParcelable = creator.createFromParcel(parcel);
                } else {
                    optionsParcelable = null;
                }
                Bitmap thumbnail = getThumbnail(readInt, readString, readLong, readInt2, readInt3, optionsParcelable);
                parcel2.writeNoException();
                if (thumbnail != null) {
                    parcel2.writeInt(1);
                    thumbnail.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
