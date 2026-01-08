package com.oppo.gallery3d.bitmap;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.i5a;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

/* loaded from: classes4.dex */
public interface ICameraTransBitmap extends IInterface {
    public static final String DESCRIPTOR = "com.oppo.gallery3d.bitmap.ICameraTransBitmap";

    /* loaded from: classes4.dex */
    public static class Default implements ICameraTransBitmap {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oppo.gallery3d.bitmap.ICameraTransBitmap
        public Map<String, Bitmap> getCameraBitmap() {
            return null;
        }
    }

    Map<String, Bitmap> getCameraBitmap();

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements ICameraTransBitmap {
        static final int TRANSACTION_getCameraBitmap = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements ICameraTransBitmap {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* access modifiers changed from: private */
            public static void lambda$getCameraBitmap$0(Parcel parcel, Map map, int i) {
                Object obj;
                String readString = parcel.readString();
                Parcelable.Creator creator = Bitmap.CREATOR;
                if (parcel.readInt() != 0) {
                    obj = creator.createFromParcel(parcel);
                } else {
                    obj = null;
                }
                map.put(readString, (Bitmap) obj);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oppo.gallery3d.bitmap.ICameraTransBitmap
            public Map<String, Bitmap> getCameraBitmap() {
                HashMap hashMap;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICameraTransBitmap.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    if (readInt < 0) {
                        hashMap = null;
                    } else {
                        hashMap = new HashMap();
                    }
                    IntStream.range(0, readInt).forEach(new a(obtain2, hashMap));
                    return hashMap;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ICameraTransBitmap.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ICameraTransBitmap.DESCRIPTOR);
        }

        public static ICameraTransBitmap asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ICameraTransBitmap.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICameraTransBitmap)) {
                return new Proxy(iBinder);
            }
            return (ICameraTransBitmap) queryLocalInterface;
        }

        /* access modifiers changed from: private */
        public static void lambda$onTransact$0(Parcel parcel, String str, Bitmap bitmap) {
            parcel.writeString(str);
            if (bitmap != null) {
                parcel.writeInt(1);
                bitmap.writeToParcel(parcel, 1);
                return;
            }
            parcel.writeInt(0);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ICameraTransBitmap.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ICameraTransBitmap.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Map<String, Bitmap> cameraBitmap = getCameraBitmap();
                parcel2.writeNoException();
                if (cameraBitmap == null) {
                    parcel2.writeInt(-1);
                } else {
                    parcel2.writeInt(cameraBitmap.size());
                    cameraBitmap.forEach(new i5a(parcel2));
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
