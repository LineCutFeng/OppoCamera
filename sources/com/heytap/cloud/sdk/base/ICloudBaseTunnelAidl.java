package com.heytap.cloud.sdk.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloud.sdk.base.ICloudBaseCallBack;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public interface ICloudBaseTunnelAidl extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl";

    /* loaded from: classes6.dex */
    public static class Default implements ICloudBaseTunnelAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
        public boolean execute(String str, int i, Map map) {
            return false;
        }

        @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
        public boolean execute1(String str, int i, Map map, Map map2) {
            return false;
        }

        @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
        public boolean execute2(String str, int i, Map map, ICloudBaseCallBack iCloudBaseCallBack) {
            return false;
        }
    }

    boolean execute(String str, int i, Map map);

    boolean execute1(String str, int i, Map map, Map map2);

    boolean execute2(String str, int i, Map map, ICloudBaseCallBack iCloudBaseCallBack);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudBaseTunnelAidl {
        static final int TRANSACTION_execute = 1;
        static final int TRANSACTION_execute1 = 2;
        static final int TRANSACTION_execute2 = 3;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudBaseTunnelAidl {
            public static ICloudBaseTunnelAidl sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
            public boolean execute(String str, int i, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICloudBaseTunnelAidl.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    boolean z = false;
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute(str, i, map);
                    }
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

            @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
            public boolean execute1(String str, int i, Map map, Map map2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICloudBaseTunnelAidl.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    obtain.writeMap(map2);
                    boolean z = false;
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute1(str, i, map, map2);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    obtain2.readHashMap(getClass().getClassLoader());
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloud.sdk.base.ICloudBaseTunnelAidl
            public boolean execute2(String str, int i, Map map, ICloudBaseCallBack iCloudBaseCallBack) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICloudBaseTunnelAidl.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    if (iCloudBaseCallBack != null) {
                        iBinder = iCloudBaseCallBack.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    boolean z = false;
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute2(str, i, map, iCloudBaseCallBack);
                    }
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

            public String getInterfaceDescriptor() {
                return ICloudBaseTunnelAidl.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ICloudBaseTunnelAidl.DESCRIPTOR);
        }

        public static ICloudBaseTunnelAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ICloudBaseTunnelAidl.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudBaseTunnelAidl)) {
                return new Proxy(iBinder);
            }
            return (ICloudBaseTunnelAidl) queryLocalInterface;
        }

        public static ICloudBaseTunnelAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudBaseTunnelAidl iCloudBaseTunnelAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudBaseTunnelAidl == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudBaseTunnelAidl;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(ICloudBaseTunnelAidl.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                parcel.enforceInterface(ICloudBaseTunnelAidl.DESCRIPTOR);
                boolean execute = execute(parcel.readString(), parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()));
                parcel2.writeNoException();
                parcel2.writeInt(execute ? 1 : 0);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(ICloudBaseTunnelAidl.DESCRIPTOR);
                String readString = parcel.readString();
                int readInt = parcel.readInt();
                ClassLoader classLoader = getClass().getClassLoader();
                HashMap readHashMap = parcel.readHashMap(classLoader);
                HashMap readHashMap2 = parcel.readHashMap(classLoader);
                boolean execute1 = execute1(readString, readInt, readHashMap, readHashMap2);
                parcel2.writeNoException();
                parcel2.writeInt(execute1 ? 1 : 0);
                parcel2.writeMap(readHashMap2);
                return true;
            } else if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel.enforceInterface(ICloudBaseTunnelAidl.DESCRIPTOR);
                boolean execute2 = execute2(parcel.readString(), parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()), ICloudBaseCallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(execute2 ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
