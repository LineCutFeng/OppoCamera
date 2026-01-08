package com.oplus.travelengine.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.travelengine.IGetNotionCallback;
import com.oplus.travelengine.IRoamNotionCallback;
import com.oplus.travelengine.common.entity.Notion;

/* loaded from: classes4.dex */
public interface INotionService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.api.INotionService";

    void getNotion(String str, IGetNotionCallback iGetNotionCallback);

    void roamNotion(IRoamNotionCallback iRoamNotionCallback, Notion notion);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements INotionService {
        static final int TRANSACTION_getNotion = 1;
        static final int TRANSACTION_roamNotion = 2;

        /* loaded from: classes4.dex */
        public static class Proxy implements INotionService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INotionService.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.api.INotionService
            public void getNotion(String str, IGetNotionCallback iGetNotionCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(INotionService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(iGetNotionCallback);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.INotionService
            public void roamNotion(IRoamNotionCallback iRoamNotionCallback, Notion notion) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(INotionService.DESCRIPTOR);
                    obtain.writeStrongInterface(iRoamNotionCallback);
                    if (notion != null) {
                        obtain.writeInt(1);
                        notion.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, INotionService.DESCRIPTOR);
        }

        public static INotionService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(INotionService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof INotionService)) {
                return new Proxy(iBinder);
            }
            return (INotionService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Notion notion;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(INotionService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    getNotion(parcel.readString(), IGetNotionCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    IRoamNotionCallback asInterface = IRoamNotionCallback.Stub.asInterface(parcel.readStrongBinder());
                    Parcelable.Creator<Notion> creator = Notion.CREATOR;
                    if (parcel.readInt() != 0) {
                        notion = creator.createFromParcel(parcel);
                    } else {
                        notion = null;
                    }
                    roamNotion(asInterface, notion);
                    parcel2.writeNoException();
                }
                return true;
            }
            parcel2.writeString(INotionService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements INotionService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.api.INotionService
        public void getNotion(String str, IGetNotionCallback iGetNotionCallback) {
        }

        @Override // com.oplus.travelengine.api.INotionService
        public void roamNotion(IRoamNotionCallback iRoamNotionCallback, Notion notion) {
        }
    }
}
