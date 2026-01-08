package com.oplus.travelengine.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import com.oplus.travelengine.common.entity.EngineAppEnterInfo;
import com.oplus.travelengine.common.entity.EngineAppExitInfo;
import com.oplus.travelengine.common.entity.IntelligenceAbilityConfig;

/* loaded from: classes4.dex */
public interface IIntelligenceAbilityInterface extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.core.IIntelligenceAbilityInterface";

    /* loaded from: classes4.dex */
    public static class a {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    IntelligenceAbilityConfig getIntelligenceAbilityConfig();

    void onActivityEnter(EngineAppEnterInfo engineAppEnterInfo);

    void onActivityExit(EngineAppExitInfo engineAppExitInfo);

    void onNewAppNotification(StatusBarNotification statusBarNotification);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IIntelligenceAbilityInterface {
        static final int TRANSACTION_getIntelligenceAbilityConfig = 1;
        static final int TRANSACTION_onActivityEnter = 3;
        static final int TRANSACTION_onActivityExit = 4;
        static final int TRANSACTION_onNewAppNotification = 2;

        /* loaded from: classes4.dex */
        public static class Proxy implements IIntelligenceAbilityInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
            public IntelligenceAbilityConfig getIntelligenceAbilityConfig() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IIntelligenceAbilityInterface.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return (IntelligenceAbilityConfig) a.a(obtain2, IntelligenceAbilityConfig.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IIntelligenceAbilityInterface.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
            public void onActivityEnter(EngineAppEnterInfo engineAppEnterInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IIntelligenceAbilityInterface.DESCRIPTOR);
                    a.b(obtain, engineAppEnterInfo, 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
            public void onActivityExit(EngineAppExitInfo engineAppExitInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IIntelligenceAbilityInterface.DESCRIPTOR);
                    a.b(obtain, engineAppExitInfo, 0);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
            public void onNewAppNotification(StatusBarNotification statusBarNotification) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IIntelligenceAbilityInterface.DESCRIPTOR);
                    a.b(obtain, statusBarNotification, 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IIntelligenceAbilityInterface.DESCRIPTOR);
        }

        public static IIntelligenceAbilityInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IIntelligenceAbilityInterface.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IIntelligenceAbilityInterface)) {
                return new Proxy(iBinder);
            }
            return (IIntelligenceAbilityInterface) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IIntelligenceAbilityInterface.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    IntelligenceAbilityConfig intelligenceAbilityConfig = getIntelligenceAbilityConfig();
                    parcel2.writeNoException();
                    a.b(parcel2, intelligenceAbilityConfig, 1);
                } else if (i == 2) {
                    onNewAppNotification((StatusBarNotification) a.a(parcel, StatusBarNotification.CREATOR));
                    parcel2.writeNoException();
                } else if (i == 3) {
                    onActivityEnter((EngineAppEnterInfo) a.a(parcel, EngineAppEnterInfo.CREATOR));
                    parcel2.writeNoException();
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onActivityExit((EngineAppExitInfo) a.a(parcel, EngineAppExitInfo.CREATOR));
                    parcel2.writeNoException();
                }
                return true;
            }
            parcel2.writeString(IIntelligenceAbilityInterface.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IIntelligenceAbilityInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
        public IntelligenceAbilityConfig getIntelligenceAbilityConfig() {
            return null;
        }

        @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
        public void onActivityEnter(EngineAppEnterInfo engineAppEnterInfo) {
        }

        @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
        public void onActivityExit(EngineAppExitInfo engineAppExitInfo) {
        }

        @Override // com.oplus.travelengine.core.IIntelligenceAbilityInterface
        public void onNewAppNotification(StatusBarNotification statusBarNotification) {
        }
    }
}
