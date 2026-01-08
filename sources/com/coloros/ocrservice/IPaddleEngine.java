package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocrservice.IPaddleObserver;
import com.oplus.ocrservice.PaddleResult;

/* loaded from: classes5.dex */
public interface IPaddleEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IPaddleEngine";

    void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver);

    PaddleResult predictImageBlocking(Bitmap bitmap);

    void predictImagePath(String str, IPaddleObserver iPaddleObserver);

    PaddleResult predictImagePathBlocking(String str);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IPaddleEngine {
        static final int TRANSACTION_predictImage = 1;
        static final int TRANSACTION_predictImageBlocking = 2;
        static final int TRANSACTION_predictImagePath = 3;
        static final int TRANSACTION_predictImagePathBlocking = 4;

        /* loaded from: classes5.dex */
        public static class Proxy implements IPaddleEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPaddleEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongInterface(iPaddleObserver);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public PaddleResult predictImageBlocking(Bitmap bitmap) {
                PaddleResult paddleResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<PaddleResult> creator = PaddleResult.CREATOR;
                    if (obtain2.readInt() != 0) {
                        paddleResult = creator.createFromParcel(obtain2);
                    } else {
                        paddleResult = null;
                    }
                    return paddleResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public void predictImagePath(String str, IPaddleObserver iPaddleObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(iPaddleObserver);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public PaddleResult predictImagePathBlocking(String str) {
                PaddleResult paddleResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<PaddleResult> creator = PaddleResult.CREATOR;
                    if (obtain2.readInt() != 0) {
                        paddleResult = creator.createFromParcel(obtain2);
                    } else {
                        paddleResult = null;
                    }
                    return paddleResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPaddleEngine.DESCRIPTOR);
        }

        public static IPaddleEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IPaddleEngine.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPaddleEngine)) {
                return new Proxy(iBinder);
            }
            return (IPaddleEngine) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPaddleEngine.DESCRIPTOR);
            }
            if (i != 1598968902) {
                Object obj = null;
                if (i == 1) {
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator.createFromParcel(parcel);
                    }
                    predictImage((Bitmap) obj, IPaddleObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i == 2) {
                    Parcelable.Creator creator2 = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator2.createFromParcel(parcel);
                    }
                    PaddleResult predictImageBlocking = predictImageBlocking((Bitmap) obj);
                    parcel2.writeNoException();
                    if (predictImageBlocking != null) {
                        parcel2.writeInt(1);
                        predictImageBlocking.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                } else if (i == 3) {
                    predictImagePath(parcel.readString(), IPaddleObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    PaddleResult predictImagePathBlocking = predictImagePathBlocking(parcel.readString());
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
            parcel2.writeString(IPaddleEngine.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IPaddleEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public PaddleResult predictImageBlocking(Bitmap bitmap) {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public PaddleResult predictImagePathBlocking(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver) {
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public void predictImagePath(String str, IPaddleObserver iPaddleObserver) {
        }
    }
}
