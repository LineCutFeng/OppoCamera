package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocrservice.IDetObserver;
import com.oplus.ocrservice.DetResult;

/* loaded from: classes5.dex */
public interface IDetEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IDetEngine";

    void predictImage(Bitmap bitmap, IDetObserver iDetObserver);

    DetResult predictImageBlocking(Bitmap bitmap);

    void predictImagePath(String str, IDetObserver iDetObserver);

    DetResult predictImagePathBlocking(String str);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IDetEngine {
        static final int TRANSACTION_predictImage = 1;
        static final int TRANSACTION_predictImageBlocking = 2;
        static final int TRANSACTION_predictImagePath = 3;
        static final int TRANSACTION_predictImagePathBlocking = 4;

        /* loaded from: classes5.dex */
        public static class Proxy implements IDetEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDetEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IDetEngine
            public void predictImage(Bitmap bitmap, IDetObserver iDetObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDetEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongInterface(iDetObserver);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IDetEngine
            public DetResult predictImageBlocking(Bitmap bitmap) {
                DetResult detResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDetEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<DetResult> creator = DetResult.CREATOR;
                    if (obtain2.readInt() != 0) {
                        detResult = creator.createFromParcel(obtain2);
                    } else {
                        detResult = null;
                    }
                    return detResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IDetEngine
            public void predictImagePath(String str, IDetObserver iDetObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDetEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(iDetObserver);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IDetEngine
            public DetResult predictImagePathBlocking(String str) {
                DetResult detResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDetEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<DetResult> creator = DetResult.CREATOR;
                    if (obtain2.readInt() != 0) {
                        detResult = creator.createFromParcel(obtain2);
                    } else {
                        detResult = null;
                    }
                    return detResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDetEngine.DESCRIPTOR);
        }

        public static IDetEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDetEngine.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDetEngine)) {
                return new Proxy(iBinder);
            }
            return (IDetEngine) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDetEngine.DESCRIPTOR);
            }
            if (i != 1598968902) {
                Object obj = null;
                if (i == 1) {
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator.createFromParcel(parcel);
                    }
                    predictImage((Bitmap) obj, IDetObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i == 2) {
                    Parcelable.Creator creator2 = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator2.createFromParcel(parcel);
                    }
                    DetResult predictImageBlocking = predictImageBlocking((Bitmap) obj);
                    parcel2.writeNoException();
                    if (predictImageBlocking != null) {
                        parcel2.writeInt(1);
                        predictImageBlocking.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                } else if (i == 3) {
                    predictImagePath(parcel.readString(), IDetObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    DetResult predictImagePathBlocking = predictImagePathBlocking(parcel.readString());
                    parcel2.writeNoException();
                    if (predictImagePathBlocking != null) {
                        parcel2.writeInt(1);
                        predictImagePathBlocking.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                }
                return true;
            }
            parcel2.writeString(IDetEngine.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IDetEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IDetEngine
        public DetResult predictImageBlocking(Bitmap bitmap) {
            return null;
        }

        @Override // com.coloros.ocrservice.IDetEngine
        public DetResult predictImagePathBlocking(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IDetEngine
        public void predictImage(Bitmap bitmap, IDetObserver iDetObserver) {
        }

        @Override // com.coloros.ocrservice.IDetEngine
        public void predictImagePath(String str, IDetObserver iDetObserver) {
        }
    }
}
