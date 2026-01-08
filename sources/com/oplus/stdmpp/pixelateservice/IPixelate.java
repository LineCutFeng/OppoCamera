package com.oplus.stdmpp.pixelateservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface IPixelate extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.stdmpp.pixelateservice.IPixelate";

    void cancel();

    String request(Bitmap bitmap, String str);

    /* loaded from: classes11.dex */
    public static class Default implements IPixelate {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.stdmpp.pixelateservice.IPixelate
        public String request(Bitmap bitmap, String str) {
            return null;
        }

        @Override // com.oplus.stdmpp.pixelateservice.IPixelate
        public void cancel() {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IPixelate {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_request = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IPixelate {
            public static IPixelate sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.stdmpp.pixelateservice.IPixelate
            public void cancel() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPixelate.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancel();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPixelate.DESCRIPTOR;
            }

            @Override // com.oplus.stdmpp.pixelateservice.IPixelate
            public String request(Bitmap bitmap, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPixelate.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().request(bitmap, str);
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPixelate.DESCRIPTOR);
        }

        public static IPixelate asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IPixelate.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPixelate)) {
                return new Proxy(iBinder);
            }
            return (IPixelate) queryLocalInterface;
        }

        public static IPixelate getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPixelate iPixelate) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iPixelate == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iPixelate;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bitmap bitmap;
            if (i == 1598968902) {
                parcel2.writeString(IPixelate.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                parcel.enforceInterface(IPixelate.DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    bitmap = (Bitmap) Bitmap.CREATOR.createFromParcel(parcel);
                } else {
                    bitmap = null;
                }
                String request = request(bitmap, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(request);
                return true;
            } else if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel.enforceInterface(IPixelate.DESCRIPTOR);
                cancel();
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
