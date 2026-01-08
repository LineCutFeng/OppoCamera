package com.oplus.travelengine.api;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.travelengine.IApiCallback;
import com.oplus.travelengine.IFeatureCallback;
import com.oplus.travelengine.IImNaviMessageListener;
import com.oplus.travelengine.common.entity.ImNotificationConfig;

/* loaded from: classes4.dex */
public interface IOCarService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.api.IOCarService";

    void addressCollectFeatureAvailable(IFeatureCallback iFeatureCallback);

    void addressToCarFeatureAvailable(IFeatureCallback iFeatureCallback);

    void apiCall(String str, Bundle bundle, IApiCallback iApiCallback);

    int checkOCarCastStatus();

    void getImNaviMessageDetails(IImNaviMessageListener iImNaviMessageListener);

    ImNotificationConfig getImNotificationConfig();

    String getPreferredMapApp();

    void naviFeatureAvailable(IFeatureCallback iFeatureCallback);

    void registerImNaviMessageListener(IImNaviMessageListener iImNaviMessageListener);

    void travelEngineFeatureAvailable(IFeatureCallback iFeatureCallback);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IOCarService {
        static final int TRANSACTION_addressCollectFeatureAvailable = 8;
        static final int TRANSACTION_addressToCarFeatureAvailable = 5;
        static final int TRANSACTION_apiCall = 10;
        static final int TRANSACTION_checkOCarCastStatus = 2;
        static final int TRANSACTION_getImNaviMessageDetails = 7;
        static final int TRANSACTION_getImNotificationConfig = 9;
        static final int TRANSACTION_getPreferredMapApp = 1;
        static final int TRANSACTION_naviFeatureAvailable = 3;
        static final int TRANSACTION_registerImNaviMessageListener = 6;
        static final int TRANSACTION_travelEngineFeatureAvailable = 4;

        /* loaded from: classes4.dex */
        public static class Proxy implements IOCarService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void addressCollectFeatureAvailable(IFeatureCallback iFeatureCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iFeatureCallback);
                    this.mRemote.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void addressToCarFeatureAvailable(IFeatureCallback iFeatureCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iFeatureCallback);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void apiCall(String str, Bundle bundle, IApiCallback iApiCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongInterface(iApiCallback);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public int checkOCarCastStatus() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void getImNaviMessageDetails(IImNaviMessageListener iImNaviMessageListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iImNaviMessageListener);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public ImNotificationConfig getImNotificationConfig() {
                ImNotificationConfig imNotificationConfig;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator<ImNotificationConfig> creator = ImNotificationConfig.CREATOR;
                    if (obtain2.readInt() != 0) {
                        imNotificationConfig = creator.createFromParcel(obtain2);
                    } else {
                        imNotificationConfig = null;
                    }
                    return imNotificationConfig;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IOCarService.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public String getPreferredMapApp() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void naviFeatureAvailable(IFeatureCallback iFeatureCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iFeatureCallback);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void registerImNaviMessageListener(IImNaviMessageListener iImNaviMessageListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iImNaviMessageListener);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.api.IOCarService
            public void travelEngineFeatureAvailable(IFeatureCallback iFeatureCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOCarService.DESCRIPTOR);
                    obtain.writeStrongInterface(iFeatureCallback);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOCarService.DESCRIPTOR);
        }

        public static IOCarService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOCarService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IOCarService)) {
                return new Proxy(iBinder);
            }
            return (IOCarService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Object obj;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOCarService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        String preferredMapApp = getPreferredMapApp();
                        parcel2.writeNoException();
                        parcel2.writeString(preferredMapApp);
                        break;
                    case 2:
                        int checkOCarCastStatus = checkOCarCastStatus();
                        parcel2.writeNoException();
                        parcel2.writeInt(checkOCarCastStatus);
                        break;
                    case 3:
                        naviFeatureAvailable(IFeatureCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 4:
                        travelEngineFeatureAvailable(IFeatureCallback.Stub.asInterface(parcel.readStrongBinder()));
                        break;
                    case 5:
                        addressToCarFeatureAvailable(IFeatureCallback.Stub.asInterface(parcel.readStrongBinder()));
                        break;
                    case 6:
                        registerImNaviMessageListener(IImNaviMessageListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 7:
                        getImNaviMessageDetails(IImNaviMessageListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 8:
                        addressCollectFeatureAvailable(IFeatureCallback.Stub.asInterface(parcel.readStrongBinder()));
                        break;
                    case 9:
                        ImNotificationConfig imNotificationConfig = getImNotificationConfig();
                        parcel2.writeNoException();
                        if (imNotificationConfig == null) {
                            parcel2.writeInt(0);
                            break;
                        } else {
                            parcel2.writeInt(1);
                            imNotificationConfig.writeToParcel(parcel2, 1);
                            break;
                        }
                    case 10:
                        String readString = parcel.readString();
                        Parcelable.Creator creator = Bundle.CREATOR;
                        if (parcel.readInt() != 0) {
                            obj = creator.createFromParcel(parcel);
                        } else {
                            obj = null;
                        }
                        apiCall(readString, (Bundle) obj, IApiCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(IOCarService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IOCarService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public int checkOCarCastStatus() {
            return 0;
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public ImNotificationConfig getImNotificationConfig() {
            return null;
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public String getPreferredMapApp() {
            return null;
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void addressCollectFeatureAvailable(IFeatureCallback iFeatureCallback) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void addressToCarFeatureAvailable(IFeatureCallback iFeatureCallback) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void getImNaviMessageDetails(IImNaviMessageListener iImNaviMessageListener) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void naviFeatureAvailable(IFeatureCallback iFeatureCallback) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void registerImNaviMessageListener(IImNaviMessageListener iImNaviMessageListener) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void travelEngineFeatureAvailable(IFeatureCallback iFeatureCallback) {
        }

        @Override // com.oplus.travelengine.api.IOCarService
        public void apiCall(String str, Bundle bundle, IApiCallback iApiCallback) {
        }
    }
}
