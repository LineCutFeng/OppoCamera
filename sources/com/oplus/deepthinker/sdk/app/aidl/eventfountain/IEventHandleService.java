package com.oplus.deepthinker.sdk.app.aidl.eventfountain;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener;
import java.util.List;

/* loaded from: classes7.dex */
public interface IEventHandleService extends IInterface {
    List<Event> getAvailableEvent();

    boolean isAvailableEvent(Event event);

    void queryEvent(Event event, IEventQueryListener iEventQueryListener);

    void queryEvents(EventConfig eventConfig, IEventQueryListener iEventQueryListener);

    int registerEventCallback(String str, IEventCallback iEventCallback, EventConfig eventConfig);

    void triggerHookEvent(TriggerEvent triggerEvent);

    int unregisterEventCallback(String str);

    int unregisterEventCallbackWithArgs(String str, EventConfig eventConfig);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IEventHandleService {
        private static final String DESCRIPTOR = "com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService";
        static final int TRANSACTION_getAvailableEvent = 6;
        static final int TRANSACTION_isAvailableEvent = 7;
        static final int TRANSACTION_queryEvent = 10;
        static final int TRANSACTION_queryEvents = 11;
        static final int TRANSACTION_registerEventCallback = 4;
        static final int TRANSACTION_triggerHookEvent = 1;
        static final int TRANSACTION_unregisterEventCallback = 5;
        static final int TRANSACTION_unregisterEventCallbackWithArgs = 9;

        /* loaded from: classes7.dex */
        public static class Proxy implements IEventHandleService {
            public static IEventHandleService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public List<Event> getAvailableEvent() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAvailableEvent();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(Event.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public boolean isAvailableEvent(Event event) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = true;
                    if (event != null) {
                        obtain.writeInt(1);
                        event.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(7, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isAvailableEvent(event);
                    }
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

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public void queryEvent(Event event, IEventQueryListener iEventQueryListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (event != null) {
                        obtain.writeInt(1);
                        event.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iEventQueryListener != null) {
                        iBinder = iEventQueryListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(10, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryEvent(event, iEventQueryListener);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public void queryEvents(EventConfig eventConfig, IEventQueryListener iEventQueryListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (eventConfig != null) {
                        obtain.writeInt(1);
                        eventConfig.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iEventQueryListener != null) {
                        iBinder = iEventQueryListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(11, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryEvents(eventConfig, iEventQueryListener);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public int registerEventCallback(String str, IEventCallback iEventCallback, EventConfig eventConfig) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (iEventCallback != null) {
                        iBinder = iEventCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (eventConfig != null) {
                        obtain.writeInt(1);
                        eventConfig.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().registerEventCallback(str, iEventCallback, eventConfig);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public void triggerHookEvent(TriggerEvent triggerEvent) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (triggerEvent != null) {
                        obtain.writeInt(1);
                        triggerEvent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().triggerHookEvent(triggerEvent);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public int unregisterEventCallback(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().unregisterEventCallback(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
            public int unregisterEventCallbackWithArgs(String str, EventConfig eventConfig) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (eventConfig != null) {
                        obtain.writeInt(1);
                        eventConfig.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(9, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().unregisterEventCallbackWithArgs(str, eventConfig);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IEventHandleService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IEventHandleService)) {
                return new Proxy(iBinder);
            }
            return (IEventHandleService) queryLocalInterface;
        }

        public static IEventHandleService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IEventHandleService iEventHandleService) {
            if (Proxy.sDefaultImpl != null || iEventHandleService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iEventHandleService;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            TriggerEvent triggerEvent = null;
            EventConfig eventConfig = null;
            Event event = null;
            EventConfig eventConfig2 = null;
            Event event2 = null;
            EventConfig eventConfig3 = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    triggerEvent = TriggerEvent.CREATOR.createFromParcel(parcel);
                }
                triggerHookEvent(triggerEvent);
                return true;
            } else if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                IEventCallback asInterface = IEventCallback.Stub.asInterface(parcel.readStrongBinder());
                if (parcel.readInt() != 0) {
                    eventConfig3 = EventConfig.CREATOR.createFromParcel(parcel);
                }
                int registerEventCallback = registerEventCallback(readString, asInterface, eventConfig3);
                parcel2.writeNoException();
                parcel2.writeInt(registerEventCallback);
                return true;
            } else if (i == 5) {
                parcel.enforceInterface(DESCRIPTOR);
                int unregisterEventCallback = unregisterEventCallback(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(unregisterEventCallback);
                return true;
            } else if (i == 6) {
                parcel.enforceInterface(DESCRIPTOR);
                List<Event> availableEvent = getAvailableEvent();
                parcel2.writeNoException();
                parcel2.writeTypedList(availableEvent);
                return true;
            } else if (i != 7) {
                switch (i) {
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            eventConfig2 = EventConfig.CREATOR.createFromParcel(parcel);
                        }
                        int unregisterEventCallbackWithArgs = unregisterEventCallbackWithArgs(readString2, eventConfig2);
                        parcel2.writeNoException();
                        parcel2.writeInt(unregisterEventCallbackWithArgs);
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            event = Event.CREATOR.createFromParcel(parcel);
                        }
                        queryEvent(event, IEventQueryListener.Stub.asInterface(parcel.readStrongBinder()));
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            eventConfig = EventConfig.CREATOR.createFromParcel(parcel);
                        }
                        queryEvents(eventConfig, IEventQueryListener.Stub.asInterface(parcel.readStrongBinder()));
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    event2 = Event.CREATOR.createFromParcel(parcel);
                }
                boolean isAvailableEvent = isAvailableEvent(event2);
                parcel2.writeNoException();
                parcel2.writeInt(isAvailableEvent ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static class Default implements IEventHandleService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public List<Event> getAvailableEvent() {
            return null;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public boolean isAvailableEvent(Event event) {
            return false;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public int registerEventCallback(String str, IEventCallback iEventCallback, EventConfig eventConfig) {
            return 0;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public int unregisterEventCallback(String str) {
            return 0;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public int unregisterEventCallbackWithArgs(String str, EventConfig eventConfig) {
            return 0;
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public void triggerHookEvent(TriggerEvent triggerEvent) {
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public void queryEvent(Event event, IEventQueryListener iEventQueryListener) {
        }

        @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventHandleService
        public void queryEvents(EventConfig eventConfig, IEventQueryListener iEventQueryListener) {
        }
    }
}
