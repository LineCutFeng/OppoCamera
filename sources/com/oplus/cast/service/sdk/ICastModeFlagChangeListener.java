package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface ICastModeFlagChangeListener extends IInterface {
    void onMirageWindConfigChanged(CastModeFlagInfo castModeFlagInfo);

    void onMirageWindowDied(String str);

    void onMirageWindowExit(CastModeFlagInfo castModeFlagInfo);

    void onMirageWindowShow(CastModeFlagInfo castModeFlagInfo);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements ICastModeFlagChangeListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.ICastModeFlagChangeListener";
        static final int TRANSACTION_onMirageWindConfigChanged = 4;
        static final int TRANSACTION_onMirageWindowDied = 3;
        static final int TRANSACTION_onMirageWindowExit = 2;
        static final int TRANSACTION_onMirageWindowShow = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements ICastModeFlagChangeListener {
            public static ICastModeFlagChangeListener sDefaultImpl;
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

            @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
            public void onMirageWindConfigChanged(CastModeFlagInfo castModeFlagInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (castModeFlagInfo != null) {
                        obtain.writeInt(1);
                        castModeFlagInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMirageWindConfigChanged(castModeFlagInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
            public void onMirageWindowDied(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMirageWindowDied(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
            public void onMirageWindowExit(CastModeFlagInfo castModeFlagInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (castModeFlagInfo != null) {
                        obtain.writeInt(1);
                        castModeFlagInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMirageWindowExit(castModeFlagInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
            public void onMirageWindowShow(CastModeFlagInfo castModeFlagInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (castModeFlagInfo != null) {
                        obtain.writeInt(1);
                        castModeFlagInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMirageWindowShow(castModeFlagInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICastModeFlagChangeListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICastModeFlagChangeListener)) {
                return new Proxy(iBinder);
            }
            return (ICastModeFlagChangeListener) queryLocalInterface;
        }

        public static ICastModeFlagChangeListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICastModeFlagChangeListener iCastModeFlagChangeListener) {
            if (Proxy.sDefaultImpl != null || iCastModeFlagChangeListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCastModeFlagChangeListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CastModeFlagInfo castModeFlagInfo = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    castModeFlagInfo = CastModeFlagInfo.CREATOR.createFromParcel(parcel);
                }
                onMirageWindowShow(castModeFlagInfo);
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    castModeFlagInfo = CastModeFlagInfo.CREATOR.createFromParcel(parcel);
                }
                onMirageWindowExit(castModeFlagInfo);
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                onMirageWindowDied(parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    castModeFlagInfo = CastModeFlagInfo.CREATOR.createFromParcel(parcel);
                }
                onMirageWindConfigChanged(castModeFlagInfo);
                parcel2.writeNoException();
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

    /* loaded from: classes7.dex */
    public static class Default implements ICastModeFlagChangeListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
        public void onMirageWindConfigChanged(CastModeFlagInfo castModeFlagInfo) {
        }

        @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
        public void onMirageWindowDied(String str) {
        }

        @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
        public void onMirageWindowExit(CastModeFlagInfo castModeFlagInfo) {
        }

        @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
        public void onMirageWindowShow(CastModeFlagInfo castModeFlagInfo) {
        }
    }
}
