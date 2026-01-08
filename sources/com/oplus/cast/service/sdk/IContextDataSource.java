package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IContextDataSource extends IInterface {

    /* loaded from: classes7.dex */
    public static class Default implements IContextDataSource {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IContextDataSource
        public MediaSource getNextPhoto(MediaSource mediaSource, boolean z) {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IContextDataSource
        public MediaSource getPrevPhoto(MediaSource mediaSource, boolean z) {
            return null;
        }
    }

    MediaSource getNextPhoto(MediaSource mediaSource, boolean z);

    MediaSource getPrevPhoto(MediaSource mediaSource, boolean z);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IContextDataSource {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IContextDataSource";
        static final int TRANSACTION_getNextPhoto = 2;
        static final int TRANSACTION_getPrevPhoto = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements IContextDataSource {
            public static IContextDataSource sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.IContextDataSource
            public MediaSource getNextPhoto(MediaSource mediaSource, boolean z) {
                MediaSource mediaSource2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    if (mediaSource != null) {
                        obtain.writeInt(1);
                        mediaSource.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!z) {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getNextPhoto(mediaSource, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        mediaSource2 = MediaSource.CREATOR.createFromParcel(obtain2);
                    } else {
                        mediaSource2 = null;
                    }
                    return mediaSource2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IContextDataSource
            public MediaSource getPrevPhoto(MediaSource mediaSource, boolean z) {
                int i;
                MediaSource mediaSource2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (mediaSource != null) {
                        obtain.writeInt(1);
                        mediaSource.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPrevPhoto(mediaSource, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        mediaSource2 = MediaSource.CREATOR.createFromParcel(obtain2);
                    } else {
                        mediaSource2 = null;
                    }
                    return mediaSource2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IContextDataSource asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IContextDataSource)) {
                return new Proxy(iBinder);
            }
            return (IContextDataSource) queryLocalInterface;
        }

        public static IContextDataSource getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IContextDataSource iContextDataSource) {
            if (Proxy.sDefaultImpl != null || iContextDataSource == null) {
                return false;
            }
            Proxy.sDefaultImpl = iContextDataSource;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            boolean z2;
            MediaSource mediaSource = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    mediaSource = MediaSource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                MediaSource prevPhoto = getPrevPhoto(mediaSource, z);
                parcel2.writeNoException();
                if (prevPhoto != null) {
                    parcel2.writeInt(1);
                    prevPhoto.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    mediaSource = MediaSource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                MediaSource nextPhoto = getNextPhoto(mediaSource, z2);
                parcel2.writeNoException();
                if (nextPhoto != null) {
                    parcel2.writeInt(1);
                    nextPhoto.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
