package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocrservice.IOcrObserver;

/* loaded from: classes5.dex */
public interface IOcrEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IOcrEngine";

    int getOcrVersionCode();

    void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver);

    void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver);

    String ocrPathZiyanOffline(String str, int i);

    void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver);

    void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver);

    String ocrZiyanOffline(Bitmap bitmap, int i);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IOcrEngine {
        static final int TRANSACTION_getOcrVersionCode = 3;
        static final int TRANSACTION_ocr = 1;
        static final int TRANSACTION_ocrPathWithPriority = 5;
        static final int TRANSACTION_ocrPathZiyanOffline = 7;
        static final int TRANSACTION_ocrWithPath = 2;
        static final int TRANSACTION_ocrWithPriority = 4;
        static final int TRANSACTION_ocrZiyanOffline = 6;

        /* loaded from: classes5.dex */
        public static class Proxy implements IOcrEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOcrEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public int getOcrVersionCode() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public String ocrPathZiyanOffline(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public String ocrZiyanOffline(Bitmap bitmap, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOcrEngine.DESCRIPTOR);
        }

        public static IOcrEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOcrEngine.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IOcrEngine)) {
                return new Proxy(iBinder);
            }
            return (IOcrEngine) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOcrEngine.DESCRIPTOR);
            }
            if (i != 1598968902) {
                Object obj = null;
                boolean z = false;
                switch (i) {
                    case 1:
                        Parcelable.Creator creator = Bitmap.CREATOR;
                        if (parcel.readInt() != 0) {
                            obj = creator.createFromParcel(parcel);
                        }
                        Bitmap bitmap = (Bitmap) obj;
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        ocr(bitmap, readInt, z, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 2:
                        String readString = parcel.readString();
                        int readInt2 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        ocrWithPath(readString, readInt2, z, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 3:
                        int ocrVersionCode = getOcrVersionCode();
                        parcel2.writeNoException();
                        parcel2.writeInt(ocrVersionCode);
                        break;
                    case 4:
                        Parcelable.Creator creator2 = Bitmap.CREATOR;
                        if (parcel.readInt() != 0) {
                            obj = creator2.createFromParcel(parcel);
                        }
                        Bitmap bitmap2 = (Bitmap) obj;
                        int readInt3 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        ocrWithPriority(bitmap2, readInt3, z, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 5:
                        String readString2 = parcel.readString();
                        int readInt4 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        ocrPathWithPriority(readString2, readInt4, z, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 6:
                        Parcelable.Creator creator3 = Bitmap.CREATOR;
                        if (parcel.readInt() != 0) {
                            obj = creator3.createFromParcel(parcel);
                        }
                        String ocrZiyanOffline = ocrZiyanOffline((Bitmap) obj, parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeString(ocrZiyanOffline);
                        break;
                    case 7:
                        String ocrPathZiyanOffline = ocrPathZiyanOffline(parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeString(ocrPathZiyanOffline);
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(IOcrEngine.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IOcrEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public int getOcrVersionCode() {
            return 0;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public String ocrPathZiyanOffline(String str, int i) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public String ocrZiyanOffline(Bitmap bitmap, int i) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
        }
    }
}
