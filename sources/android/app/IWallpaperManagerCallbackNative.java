package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public interface IWallpaperManagerCallbackNative extends IInterface {
    public static final String DESCRIPTOR = "android.app.IWallpaperManagerCallbackNative";

    void onWallpaperChanged();

    void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i, int i2);

    /* loaded from: classes.dex */
    public static class Default implements IWallpaperManagerCallbackNative {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.app.IWallpaperManagerCallbackNative
        public void onWallpaperChanged() {
        }

        @Override // android.app.IWallpaperManagerCallbackNative
        public void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IWallpaperManagerCallbackNative {
        static final int TRANSACTION_onWallpaperChanged = 1;
        static final int TRANSACTION_onWallpaperColorsChanged = 2;

        /* loaded from: classes.dex */
        public static class Proxy implements IWallpaperManagerCallbackNative {
            public static IWallpaperManagerCallbackNative sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IWallpaperManagerCallbackNative.DESCRIPTOR;
            }

            @Override // android.app.IWallpaperManagerCallbackNative
            public void onWallpaperChanged() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IWallpaperManagerCallbackNative.DESCRIPTOR);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onWallpaperChanged();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.app.IWallpaperManagerCallbackNative
            public void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IWallpaperManagerCallbackNative.DESCRIPTOR);
                    if (wallpaperColors != null) {
                        obtain.writeInt(1);
                        wallpaperColors.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onWallpaperColorsChanged(wallpaperColors, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWallpaperManagerCallbackNative.DESCRIPTOR);
        }

        public static IWallpaperManagerCallbackNative asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IWallpaperManagerCallbackNative.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IWallpaperManagerCallbackNative)) {
                return new Proxy(iBinder);
            }
            return (IWallpaperManagerCallbackNative) queryLocalInterface;
        }

        public static IWallpaperManagerCallbackNative getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IWallpaperManagerCallbackNative iWallpaperManagerCallbackNative) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iWallpaperManagerCallbackNative == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iWallpaperManagerCallbackNative;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            WallpaperColors wallpaperColors;
            if (i == 1598968902) {
                parcel2.writeString(IWallpaperManagerCallbackNative.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                parcel.enforceInterface(IWallpaperManagerCallbackNative.DESCRIPTOR);
                onWallpaperChanged();
                parcel2.writeNoException();
                return true;
            } else if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel.enforceInterface(IWallpaperManagerCallbackNative.DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    wallpaperColors = (WallpaperColors) WallpaperColors.CREATOR.createFromParcel(parcel);
                } else {
                    wallpaperColors = null;
                }
                onWallpaperColorsChanged(wallpaperColors, parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
