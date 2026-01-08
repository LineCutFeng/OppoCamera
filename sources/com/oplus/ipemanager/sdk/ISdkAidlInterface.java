package com.oplus.ipemanager.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ipemanager.sdk.ISDKAidlCallback;
import java.util.List;

/* loaded from: classes11.dex */
public interface ISdkAidlInterface extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ipemanager.sdk.ISdkAidlInterface";

    int getPencilConnectState();

    int getSuportSdkVersion();

    List<IpeFeature> getSupportFeatures();

    boolean getVibrationSwitchState();

    boolean isDemoModeEnable();

    boolean isFunctionVibrationEnable();

    void setISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback);

    void setVibrationType(int i);

    void startVibration(int i);

    void unsetISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements ISdkAidlInterface {
        static final int TRANSACTION_getPencilConnectState = 3;
        static final int TRANSACTION_getSuportSdkVersion = 6;
        static final int TRANSACTION_getSupportFeatures = 7;
        static final int TRANSACTION_getVibrationSwitchState = 2;
        static final int TRANSACTION_isDemoModeEnable = 8;
        static final int TRANSACTION_isFunctionVibrationEnable = 9;
        static final int TRANSACTION_setISdkAidlCallback = 1;
        static final int TRANSACTION_setVibrationType = 4;
        static final int TRANSACTION_startVibration = 5;
        static final int TRANSACTION_unsetISdkAidlCallback = 10;

        /* loaded from: classes11.dex */
        public static class Proxy implements ISdkAidlInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISdkAidlInterface.DESCRIPTOR;
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public int getPencilConnectState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public int getSuportSdkVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public List<IpeFeature> getSupportFeatures() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(IpeFeature.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public boolean getVibrationSwitchState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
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

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public boolean isDemoModeEnable() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(8, obtain, obtain2, 0);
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

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public boolean isFunctionVibrationEnable() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(9, obtain, obtain2, 0);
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

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public void setISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    obtain.writeStrongInterface(iSDKAidlCallback);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public void setVibrationType(int i) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public void startVibration(int i) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
            public void unsetISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISdkAidlInterface.DESCRIPTOR);
                    obtain.writeStrongInterface(iSDKAidlCallback);
                    this.mRemote.transact(10, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISdkAidlInterface.DESCRIPTOR);
        }

        public static ISdkAidlInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISdkAidlInterface.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISdkAidlInterface)) {
                return new Proxy(iBinder);
            }
            return (ISdkAidlInterface) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISdkAidlInterface.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        setISdkAidlCallback(ISDKAidlCallback.Stub.asInterface(parcel.readStrongBinder()));
                        break;
                    case 2:
                        boolean vibrationSwitchState = getVibrationSwitchState();
                        parcel2.writeNoException();
                        parcel2.writeInt(vibrationSwitchState ? 1 : 0);
                        break;
                    case 3:
                        int pencilConnectState = getPencilConnectState();
                        parcel2.writeNoException();
                        parcel2.writeInt(pencilConnectState);
                        break;
                    case 4:
                        setVibrationType(parcel.readInt());
                        break;
                    case 5:
                        startVibration(parcel.readInt());
                        break;
                    case 6:
                        int suportSdkVersion = getSuportSdkVersion();
                        parcel2.writeNoException();
                        parcel2.writeInt(suportSdkVersion);
                        break;
                    case 7:
                        List<IpeFeature> supportFeatures = getSupportFeatures();
                        parcel2.writeNoException();
                        if (supportFeatures == null) {
                            parcel2.writeInt(-1);
                            break;
                        } else {
                            int size = supportFeatures.size();
                            parcel2.writeInt(size);
                            for (int i3 = 0; i3 < size; i3++) {
                                parcel2.writeTypedObject(supportFeatures.get(i3), 1);
                            }
                            break;
                        }
                    case 8:
                        boolean isDemoModeEnable = isDemoModeEnable();
                        parcel2.writeNoException();
                        parcel2.writeInt(isDemoModeEnable ? 1 : 0);
                        break;
                    case 9:
                        boolean isFunctionVibrationEnable = isFunctionVibrationEnable();
                        parcel2.writeNoException();
                        parcel2.writeInt(isFunctionVibrationEnable ? 1 : 0);
                        break;
                    case 10:
                        unsetISdkAidlCallback(ISDKAidlCallback.Stub.asInterface(parcel.readStrongBinder()));
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(ISdkAidlInterface.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static class Default implements ISdkAidlInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public int getPencilConnectState() {
            return 0;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public int getSuportSdkVersion() {
            return 0;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public List<IpeFeature> getSupportFeatures() {
            return null;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public boolean getVibrationSwitchState() {
            return false;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public boolean isDemoModeEnable() {
            return false;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public boolean isFunctionVibrationEnable() {
            return false;
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public void setISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback) {
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public void setVibrationType(int i) {
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public void startVibration(int i) {
        }

        @Override // com.oplus.ipemanager.sdk.ISdkAidlInterface
        public void unsetISdkAidlCallback(ISDKAidlCallback iSDKAidlCallback) {
        }
    }
}
