package com.oplus.ipemanager.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface ISDKAidlCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ipemanager.sdk.ISDKAidlCallback";

    void onConnectionChanged(int i);

    void onDemoModeEnableChange(boolean z);

    void onFunctionFeedbackStateChange(boolean z);

    void onVibrationSwitchStateChange(boolean z);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements ISDKAidlCallback {
        static final int TRANSACTION_onConnectionChanged = 1;
        static final int TRANSACTION_onDemoModeEnableChange = 4;
        static final int TRANSACTION_onFunctionFeedbackStateChange = 3;
        static final int TRANSACTION_onVibrationSwitchStateChange = 2;

        /* loaded from: classes11.dex */
        public static class Proxy implements ISDKAidlCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISDKAidlCallback.DESCRIPTOR;
            }

            @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
            public void onConnectionChanged(int i) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISDKAidlCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
            public void onDemoModeEnableChange(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISDKAidlCallback.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
            public void onFunctionFeedbackStateChange(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISDKAidlCallback.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
            public void onVibrationSwitchStateChange(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISDKAidlCallback.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISDKAidlCallback.DESCRIPTOR);
        }

        public static ISDKAidlCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISDKAidlCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISDKAidlCallback)) {
                return new Proxy(iBinder);
            }
            return (ISDKAidlCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISDKAidlCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i != 1) {
                    boolean z = false;
                    if (i == 2) {
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        onVibrationSwitchStateChange(z);
                    } else if (i == 3) {
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        onFunctionFeedbackStateChange(z);
                    } else if (i != 4) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    } else {
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        onDemoModeEnableChange(z);
                    }
                } else {
                    onConnectionChanged(parcel.readInt());
                }
                return true;
            }
            parcel2.writeString(ISDKAidlCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static class Default implements ISDKAidlCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onConnectionChanged(int i) {
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onDemoModeEnableChange(boolean z) {
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onFunctionFeedbackStateChange(boolean z) {
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onVibrationSwitchStateChange(boolean z) {
        }
    }
}
