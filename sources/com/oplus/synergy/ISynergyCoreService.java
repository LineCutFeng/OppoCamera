package com.oplus.synergy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.synergy.ISynergyRequestCallback;
import com.oplus.synergy.bean.ManagerSessionWrapper;
import com.oplus.synergy.bean.SynergyRequest;
import java.util.List;

/* loaded from: classes9.dex */
public interface ISynergyCoreService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergy.ISynergyCoreService";

    /* loaded from: classes9.dex */
    public static class Default implements ISynergyCoreService {
        @Override // com.oplus.synergy.ISynergyCoreService
        public boolean addClients(List<ManagerSessionWrapper> list) {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergy.ISynergyCoreService
        public boolean setSynergyClient(IBinder iBinder) {
            return false;
        }

        @Override // com.oplus.synergy.ISynergyCoreService
        public boolean setSynergyRequest(SynergyRequest synergyRequest, Bundle bundle, ISynergyRequestCallback iSynergyRequestCallback) {
            return false;
        }
    }

    boolean addClients(List<ManagerSessionWrapper> list);

    boolean setSynergyClient(IBinder iBinder);

    boolean setSynergyRequest(SynergyRequest synergyRequest, Bundle bundle, ISynergyRequestCallback iSynergyRequestCallback);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISynergyCoreService {
        static final int TRANSACTION_addClients = 3;
        static final int TRANSACTION_setSynergyClient = 2;
        static final int TRANSACTION_setSynergyRequest = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISynergyCoreService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.synergy.ISynergyCoreService
            public boolean addClients(List<ManagerSessionWrapper> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyCoreService.DESCRIPTOR);
                    boolean z = false;
                    if (list == null) {
                        obtain.writeInt(-1);
                    } else {
                        int size = list.size();
                        obtain.writeInt(size);
                        for (int i = 0; i < size; i++) {
                            obtain.writeTypedObject(list.get(i), 0);
                        }
                    }
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynergyCoreService.DESCRIPTOR;
            }

            @Override // com.oplus.synergy.ISynergyCoreService
            public boolean setSynergyClient(IBinder iBinder) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyCoreService.DESCRIPTOR);
                    obtain.writeStrongBinder(iBinder);
                    boolean z = false;
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.synergy.ISynergyCoreService
            public boolean setSynergyRequest(SynergyRequest synergyRequest, Bundle bundle, ISynergyRequestCallback iSynergyRequestCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyCoreService.DESCRIPTOR);
                    boolean z = true;
                    if (synergyRequest != null) {
                        obtain.writeInt(1);
                        synergyRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongInterface(iSynergyRequestCallback);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynergyCoreService.DESCRIPTOR);
        }

        public static ISynergyCoreService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyCoreService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyCoreService)) {
                return new Proxy(iBinder);
            }
            return (ISynergyCoreService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            SynergyRequest synergyRequest;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyCoreService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    Parcelable.Creator<SynergyRequest> creator = SynergyRequest.CREATOR;
                    Object obj = null;
                    if (parcel.readInt() != 0) {
                        synergyRequest = creator.createFromParcel(parcel);
                    } else {
                        synergyRequest = null;
                    }
                    SynergyRequest synergyRequest2 = synergyRequest;
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator2.createFromParcel(parcel);
                    }
                    boolean synergyRequest3 = setSynergyRequest(synergyRequest2, (Bundle) obj, ISynergyRequestCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(synergyRequest3 ? 1 : 0);
                } else if (i == 2) {
                    boolean synergyClient = setSynergyClient(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(synergyClient ? 1 : 0);
                } else if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    boolean addClients = addClients(parcel.createTypedArrayList(ManagerSessionWrapper.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(addClients ? 1 : 0);
                }
                return true;
            }
            parcel2.writeString(ISynergyCoreService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
