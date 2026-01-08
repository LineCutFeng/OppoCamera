package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocrservice.IClassifyObserver;
import com.oplus.ocrservice.ClassifyLabel;

/* loaded from: classes5.dex */
public interface IClassifyEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IClassifyEngine";

    void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver);

    ClassifyLabel[] classifyImageBlocking(Bitmap bitmap);

    void classifyImagePath(String str, IClassifyObserver iClassifyObserver);

    ClassifyLabel[] classifyImagePathBlocking(String str);

    String getVersion();

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IClassifyEngine {
        static final int TRANSACTION_classifyImage = 1;
        static final int TRANSACTION_classifyImageBlocking = 2;
        static final int TRANSACTION_classifyImagePath = 3;
        static final int TRANSACTION_classifyImagePathBlocking = 4;
        static final int TRANSACTION_getVersion = 5;

        /* loaded from: classes5.dex */
        public static class Proxy implements IClassifyEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongInterface(iClassifyObserver);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public ClassifyLabel[] classifyImageBlocking(Bitmap bitmap) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return (ClassifyLabel[]) obtain2.createTypedArray(ClassifyLabel.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public void classifyImagePath(String str, IClassifyObserver iClassifyObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(iClassifyObserver);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public ClassifyLabel[] classifyImagePathBlocking(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return (ClassifyLabel[]) obtain2.createTypedArray(ClassifyLabel.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IClassifyEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public String getVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClassifyEngine.DESCRIPTOR);
        }

        public static IClassifyEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IClassifyEngine.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IClassifyEngine)) {
                return new Proxy(iBinder);
            }
            return (IClassifyEngine) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IClassifyEngine.DESCRIPTOR);
            }
            if (i != 1598968902) {
                Object obj = null;
                if (i == 1) {
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator.createFromParcel(parcel);
                    }
                    classifyImage((Bitmap) obj, IClassifyObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i == 2) {
                    Parcelable.Creator creator2 = Bitmap.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator2.createFromParcel(parcel);
                    }
                    ClassifyLabel[] classifyImageBlocking = classifyImageBlocking((Bitmap) obj);
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(classifyImageBlocking, 1);
                } else if (i == 3) {
                    classifyImagePath(parcel.readString(), IClassifyObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i == 4) {
                    ClassifyLabel[] classifyImagePathBlocking = classifyImagePathBlocking(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(classifyImagePathBlocking, 1);
                } else if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    String version = getVersion();
                    parcel2.writeNoException();
                    parcel2.writeString(version);
                }
                return true;
            }
            parcel2.writeString(IClassifyEngine.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IClassifyEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public ClassifyLabel[] classifyImageBlocking(Bitmap bitmap) {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public ClassifyLabel[] classifyImagePathBlocking(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public String getVersion() {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver) {
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public void classifyImagePath(String str, IClassifyObserver iClassifyObserver) {
        }
    }
}
