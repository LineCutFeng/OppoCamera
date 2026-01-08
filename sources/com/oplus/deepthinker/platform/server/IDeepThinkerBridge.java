package com.oplus.deepthinker.platform.server;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.Event;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventConfig;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener;
import com.oplus.deepthinker.sdk.app.aidl.proton.appactionpredict.PredictAABResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.appactionpredict.PredictResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.deepsleep.DeepSleepPredictResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.deepsleep.SleepRecord;
import com.oplus.deepthinker.sdk.app.aidl.proton.deepsleep.TotalPredictResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.AppResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.IntentResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.ModelResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.ServiceResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.periodtopapps.PeriodTopAppsResult;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IDeepThinkerBridge extends IInterface {
    int availableState(int i, String str);

    Bundle call(String str, String str2, Bundle bundle);

    List capability();

    Map checkPermission(int i, String str);

    IBinder exchange(String str, String str2, IBinder iBinder);

    List<PeriodTopAppsResult> getAllPeriodDurationTopApps(int i);

    List<PeriodTopAppsResult> getAllPeriodFrequencyTopApps(int i);

    ModelResult getAppModelResult();

    PredictResult getAppPredictResult(String str);

    List<PredictResult> getAppPredictResultMap(String str);

    List<String> getAppQueueSortedByComplex();

    List<String> getAppQueueSortedByCount();

    List<String> getAppQueueSortedByTime();

    int getAppType(String str);

    Map getAppTypeMap(List<String> list);

    PeriodTopAppsResult getCertainPeriodDurationTopApps(float f, int i);

    PeriodTopAppsResult getCertainPeriodFrequencyTopApps(float f, int i);

    DeepSleepPredictResult getDeepSleepPredictResult();

    String getDeepSleepPredictResultWithPercentile();

    TotalPredictResult getDeepSleepTotalPredictResult();

    int getIdleScreenResultInLongTime();

    int getIdleScreenResultInMiddleTime();

    int getIdleScreenResultInShortTime();

    ModelResult getIntentModelResult();

    SleepRecord getLastDeepSleepRecord();

    int getPlatformVersion();

    PredictAABResult getPredictAABResult();

    DeepSleepPredictResult getPredictResultWithFeedBack();

    ModelResult getServiceModelResult();

    List<String> getSmartGpsBssidList();

    void onewayCall(String str, String str2, Bundle bundle);

    AppResult queryAwarenessApp();

    IntentResult queryAwarenessIntent(int i);

    ServiceResult queryAwarenessService(int i);

    ServiceResult queryAwarenessServiceByIntents(List<String> list);

    void queryEvent(Event event, IEventQueryListener iEventQueryListener);

    void queryEvents(EventConfig eventConfig, IEventQueryListener iEventQueryListener);

    int registerEventCallback(String str, IEventCallback iEventCallback, EventConfig eventConfig);

    void requestGrantPermission(String str);

    IntentResult sortAwarenessIntent(IntentResult intentResult, boolean z);

    ServiceResult sortAwarenessService(ServiceResult serviceResult, boolean z);

    int unregisterEventCallback(String str);

    int unregisterEventCallbackWithArgs(String str, EventConfig eventConfig);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IDeepThinkerBridge {
        private static final String DESCRIPTOR = "com.oplus.deepthinker.platform.server.IDeepThinkerBridge";
        static final int TRANSACTION_availableState = 4;
        static final int TRANSACTION_call = 7;
        static final int TRANSACTION_capability = 5;
        static final int TRANSACTION_checkPermission = 9;
        static final int TRANSACTION_exchange = 8;
        static final int TRANSACTION_getAllPeriodDurationTopApps = 1007;
        static final int TRANSACTION_getAllPeriodFrequencyTopApps = 1006;
        static final int TRANSACTION_getAppModelResult = 5009;
        static final int TRANSACTION_getAppPredictResult = 1010;
        static final int TRANSACTION_getAppPredictResultMap = 1009;
        static final int TRANSACTION_getAppQueueSortedByComplex = 1003;
        static final int TRANSACTION_getAppQueueSortedByCount = 1002;
        static final int TRANSACTION_getAppQueueSortedByTime = 1001;
        static final int TRANSACTION_getAppType = 1011;
        static final int TRANSACTION_getAppTypeMap = 1012;
        static final int TRANSACTION_getCertainPeriodDurationTopApps = 1005;
        static final int TRANSACTION_getCertainPeriodFrequencyTopApps = 1004;
        static final int TRANSACTION_getDeepSleepPredictResult = 3001;
        static final int TRANSACTION_getDeepSleepPredictResultWithPercentile = 3008;
        static final int TRANSACTION_getDeepSleepTotalPredictResult = 3003;
        static final int TRANSACTION_getIdleScreenResultInLongTime = 3007;
        static final int TRANSACTION_getIdleScreenResultInMiddleTime = 3006;
        static final int TRANSACTION_getIdleScreenResultInShortTime = 3005;
        static final int TRANSACTION_getIntentModelResult = 5006;
        static final int TRANSACTION_getLastDeepSleepRecord = 3002;
        static final int TRANSACTION_getPlatformVersion = 2;
        static final int TRANSACTION_getPredictAABResult = 1008;
        static final int TRANSACTION_getPredictResultWithFeedBack = 3004;
        static final int TRANSACTION_getServiceModelResult = 5007;
        static final int TRANSACTION_getSmartGpsBssidList = 4001;
        static final int TRANSACTION_onewayCall = 10;
        static final int TRANSACTION_queryAwarenessApp = 5008;
        static final int TRANSACTION_queryAwarenessIntent = 5001;
        static final int TRANSACTION_queryAwarenessService = 5003;
        static final int TRANSACTION_queryAwarenessServiceByIntents = 5005;
        static final int TRANSACTION_queryEvent = 2004;
        static final int TRANSACTION_queryEvents = 2005;
        static final int TRANSACTION_registerEventCallback = 2001;
        static final int TRANSACTION_requestGrantPermission = 6;
        static final int TRANSACTION_sortAwarenessIntent = 5002;
        static final int TRANSACTION_sortAwarenessService = 5004;
        static final int TRANSACTION_unregisterEventCallback = 2002;
        static final int TRANSACTION_unregisterEventCallbackWithArgs = 2003;

        /* loaded from: classes7.dex */
        public static class Proxy implements IDeepThinkerBridge {
            public static IDeepThinkerBridge sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int availableState(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().availableState(i, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public Bundle call(String str, String str2, Bundle bundle) {
                Bundle bundle2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(7, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().call(str, str2, bundle);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(obtain2);
                    } else {
                        bundle2 = null;
                    }
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List capability() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().capability();
                    }
                    obtain2.readException();
                    return obtain2.readArrayList(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public Map checkPermission(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(9, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkPermission(i, str);
                    }
                    obtain2.readException();
                    return obtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public IBinder exchange(String str, String str2, IBinder iBinder) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(8, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().exchange(str, str2, iBinder);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<PeriodTopAppsResult> getAllPeriodDurationTopApps(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(1007, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAllPeriodDurationTopApps(i);
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(PeriodTopAppsResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<PeriodTopAppsResult> getAllPeriodFrequencyTopApps(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(1006, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAllPeriodFrequencyTopApps(i);
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(PeriodTopAppsResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ModelResult getAppModelResult() {
                ModelResult modelResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getAppModelResult, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppModelResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        modelResult = ModelResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        modelResult = null;
                    }
                    return modelResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public PredictResult getAppPredictResult(String str) {
                PredictResult predictResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1010, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppPredictResult(str);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        predictResult = PredictResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        predictResult = null;
                    }
                    return predictResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<PredictResult> getAppPredictResultMap(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1009, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppPredictResultMap(str);
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(PredictResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<String> getAppQueueSortedByComplex() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1003, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppQueueSortedByComplex();
                    }
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<String> getAppQueueSortedByCount() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1002, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppQueueSortedByCount();
                    }
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<String> getAppQueueSortedByTime() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1001, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppQueueSortedByTime();
                    }
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int getAppType(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1011, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppType(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public Map getAppTypeMap(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (!this.mRemote.transact(1012, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAppTypeMap(list);
                    }
                    obtain2.readException();
                    return obtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public PeriodTopAppsResult getCertainPeriodDurationTopApps(float f, int i) {
                PeriodTopAppsResult periodTopAppsResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeFloat(f);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(1005, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCertainPeriodDurationTopApps(f, i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        periodTopAppsResult = PeriodTopAppsResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        periodTopAppsResult = null;
                    }
                    return periodTopAppsResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public PeriodTopAppsResult getCertainPeriodFrequencyTopApps(float f, int i) {
                PeriodTopAppsResult periodTopAppsResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeFloat(f);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(1004, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCertainPeriodFrequencyTopApps(f, i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        periodTopAppsResult = PeriodTopAppsResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        periodTopAppsResult = null;
                    }
                    return periodTopAppsResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public DeepSleepPredictResult getDeepSleepPredictResult() {
                DeepSleepPredictResult deepSleepPredictResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3001, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getDeepSleepPredictResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        deepSleepPredictResult = DeepSleepPredictResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        deepSleepPredictResult = null;
                    }
                    return deepSleepPredictResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public String getDeepSleepPredictResultWithPercentile() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getDeepSleepPredictResultWithPercentile, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getDeepSleepPredictResultWithPercentile();
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public TotalPredictResult getDeepSleepTotalPredictResult() {
                TotalPredictResult totalPredictResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3003, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getDeepSleepTotalPredictResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        totalPredictResult = TotalPredictResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        totalPredictResult = null;
                    }
                    return totalPredictResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int getIdleScreenResultInLongTime() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getIdleScreenResultInLongTime, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIdleScreenResultInLongTime();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int getIdleScreenResultInMiddleTime() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getIdleScreenResultInMiddleTime, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIdleScreenResultInMiddleTime();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int getIdleScreenResultInShortTime() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getIdleScreenResultInShortTime, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIdleScreenResultInShortTime();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ModelResult getIntentModelResult() {
                ModelResult modelResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5006, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getIntentModelResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        modelResult = ModelResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        modelResult = null;
                    }
                    return modelResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public SleepRecord getLastDeepSleepRecord() {
                SleepRecord sleepRecord;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3002, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getLastDeepSleepRecord();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        sleepRecord = SleepRecord.CREATOR.createFromParcel(obtain2);
                    } else {
                        sleepRecord = null;
                    }
                    return sleepRecord;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int getPlatformVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPlatformVersion();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public PredictAABResult getPredictAABResult() {
                PredictAABResult predictAABResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1008, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPredictAABResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        predictAABResult = PredictAABResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        predictAABResult = null;
                    }
                    return predictAABResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public DeepSleepPredictResult getPredictResultWithFeedBack() {
                DeepSleepPredictResult deepSleepPredictResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3004, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPredictResultWithFeedBack();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        deepSleepPredictResult = DeepSleepPredictResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        deepSleepPredictResult = null;
                    }
                    return deepSleepPredictResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ModelResult getServiceModelResult() {
                ModelResult modelResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_getServiceModelResult, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getServiceModelResult();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        modelResult = ModelResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        modelResult = null;
                    }
                    return modelResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public List<String> getSmartGpsBssidList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4001, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSmartGpsBssidList();
                    }
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public void onewayCall(String str, String str2, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(10, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onewayCall(str, str2, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public AppResult queryAwarenessApp() {
                AppResult appResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(Stub.TRANSACTION_queryAwarenessApp, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryAwarenessApp();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        appResult = AppResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        appResult = null;
                    }
                    return appResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public IntentResult queryAwarenessIntent(int i) {
                IntentResult intentResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(5001, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryAwarenessIntent(i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        intentResult = IntentResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        intentResult = null;
                    }
                    return intentResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ServiceResult queryAwarenessService(int i) {
                ServiceResult serviceResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(5003, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryAwarenessService(i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        serviceResult = ServiceResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        serviceResult = null;
                    }
                    return serviceResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ServiceResult queryAwarenessServiceByIntents(List<String> list) {
                ServiceResult serviceResult;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (!this.mRemote.transact(5005, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryAwarenessServiceByIntents(list);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        serviceResult = ServiceResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        serviceResult = null;
                    }
                    return serviceResult;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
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
                    if (!this.mRemote.transact(2004, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryEvent(event, iEventQueryListener);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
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
                    if (!this.mRemote.transact(2005, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryEvents(eventConfig, iEventQueryListener);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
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
                    if (!this.mRemote.transact(2001, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().registerEventCallback(str, iEventCallback, eventConfig);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public void requestGrantPermission(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().requestGrantPermission(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public IntentResult sortAwarenessIntent(IntentResult intentResult, boolean z) {
                IntentResult intentResult2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    if (intentResult != null) {
                        obtain.writeInt(1);
                        intentResult.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!z) {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(5002, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sortAwarenessIntent(intentResult, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        intentResult2 = IntentResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        intentResult2 = null;
                    }
                    return intentResult2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public ServiceResult sortAwarenessService(ServiceResult serviceResult, boolean z) {
                ServiceResult serviceResult2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    if (serviceResult != null) {
                        obtain.writeInt(1);
                        serviceResult.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!z) {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(5004, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sortAwarenessService(serviceResult, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        serviceResult2 = ServiceResult.CREATOR.createFromParcel(obtain2);
                    } else {
                        serviceResult2 = null;
                    }
                    return serviceResult2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
            public int unregisterEventCallback(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(2002, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().unregisterEventCallback(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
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
                    if (!this.mRemote.transact(2003, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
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

        public static IDeepThinkerBridge asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDeepThinkerBridge)) {
                return new Proxy(iBinder);
            }
            return (IDeepThinkerBridge) queryLocalInterface;
        }

        public static IDeepThinkerBridge getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDeepThinkerBridge iDeepThinkerBridge) {
            if (Proxy.sDefaultImpl != null || iDeepThinkerBridge == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDeepThinkerBridge;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            boolean z2;
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                int platformVersion = getPlatformVersion();
                parcel2.writeNoException();
                parcel2.writeInt(platformVersion);
                return true;
            } else if (i == 4001) {
                parcel.enforceInterface(DESCRIPTOR);
                List<String> smartGpsBssidList = getSmartGpsBssidList();
                parcel2.writeNoException();
                parcel2.writeStringList(smartGpsBssidList);
                return true;
            } else if (i != 1598968902) {
                Bundle bundle = null;
                ServiceResult serviceResult = null;
                IntentResult intentResult = null;
                EventConfig eventConfig = null;
                Event event = null;
                EventConfig eventConfig2 = null;
                EventConfig eventConfig3 = null;
                Bundle bundle2 = null;
                switch (i) {
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        int availableState = availableState(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(availableState);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        List capability = capability();
                        parcel2.writeNoException();
                        parcel2.writeList(capability);
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        requestGrantPermission(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        Bundle call = call(readString, readString2, bundle);
                        parcel2.writeNoException();
                        if (call != null) {
                            parcel2.writeInt(1);
                            call.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        IBinder exchange = exchange(parcel.readString(), parcel.readString(), parcel.readStrongBinder());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(exchange);
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        Map checkPermission = checkPermission(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeMap(checkPermission);
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString3 = parcel.readString();
                        String readString4 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        onewayCall(readString3, readString4, bundle2);
                        return true;
                    default:
                        switch (i) {
                            case 1001:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<String> appQueueSortedByTime = getAppQueueSortedByTime();
                                parcel2.writeNoException();
                                parcel2.writeStringList(appQueueSortedByTime);
                                return true;
                            case 1002:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<String> appQueueSortedByCount = getAppQueueSortedByCount();
                                parcel2.writeNoException();
                                parcel2.writeStringList(appQueueSortedByCount);
                                return true;
                            case 1003:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<String> appQueueSortedByComplex = getAppQueueSortedByComplex();
                                parcel2.writeNoException();
                                parcel2.writeStringList(appQueueSortedByComplex);
                                return true;
                            case 1004:
                                parcel.enforceInterface(DESCRIPTOR);
                                PeriodTopAppsResult certainPeriodFrequencyTopApps = getCertainPeriodFrequencyTopApps(parcel.readFloat(), parcel.readInt());
                                parcel2.writeNoException();
                                if (certainPeriodFrequencyTopApps != null) {
                                    parcel2.writeInt(1);
                                    certainPeriodFrequencyTopApps.writeToParcel(parcel2, 1);
                                } else {
                                    parcel2.writeInt(0);
                                }
                                return true;
                            case 1005:
                                parcel.enforceInterface(DESCRIPTOR);
                                PeriodTopAppsResult certainPeriodDurationTopApps = getCertainPeriodDurationTopApps(parcel.readFloat(), parcel.readInt());
                                parcel2.writeNoException();
                                if (certainPeriodDurationTopApps != null) {
                                    parcel2.writeInt(1);
                                    certainPeriodDurationTopApps.writeToParcel(parcel2, 1);
                                } else {
                                    parcel2.writeInt(0);
                                }
                                return true;
                            case 1006:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<PeriodTopAppsResult> allPeriodFrequencyTopApps = getAllPeriodFrequencyTopApps(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeTypedList(allPeriodFrequencyTopApps);
                                return true;
                            case 1007:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<PeriodTopAppsResult> allPeriodDurationTopApps = getAllPeriodDurationTopApps(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeTypedList(allPeriodDurationTopApps);
                                return true;
                            case 1008:
                                parcel.enforceInterface(DESCRIPTOR);
                                PredictAABResult predictAABResult = getPredictAABResult();
                                parcel2.writeNoException();
                                if (predictAABResult != null) {
                                    parcel2.writeInt(1);
                                    predictAABResult.writeToParcel(parcel2, 1);
                                } else {
                                    parcel2.writeInt(0);
                                }
                                return true;
                            case 1009:
                                parcel.enforceInterface(DESCRIPTOR);
                                List<PredictResult> appPredictResultMap = getAppPredictResultMap(parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeTypedList(appPredictResultMap);
                                return true;
                            case 1010:
                                parcel.enforceInterface(DESCRIPTOR);
                                PredictResult appPredictResult = getAppPredictResult(parcel.readString());
                                parcel2.writeNoException();
                                if (appPredictResult != null) {
                                    parcel2.writeInt(1);
                                    appPredictResult.writeToParcel(parcel2, 1);
                                } else {
                                    parcel2.writeInt(0);
                                }
                                return true;
                            case 1011:
                                parcel.enforceInterface(DESCRIPTOR);
                                int appType = getAppType(parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(appType);
                                return true;
                            case 1012:
                                parcel.enforceInterface(DESCRIPTOR);
                                Map appTypeMap = getAppTypeMap(parcel.createStringArrayList());
                                parcel2.writeNoException();
                                parcel2.writeMap(appTypeMap);
                                return true;
                            default:
                                switch (i) {
                                    case 2001:
                                        parcel.enforceInterface(DESCRIPTOR);
                                        String readString5 = parcel.readString();
                                        IEventCallback asInterface = IEventCallback.Stub.asInterface(parcel.readStrongBinder());
                                        if (parcel.readInt() != 0) {
                                            eventConfig3 = EventConfig.CREATOR.createFromParcel(parcel);
                                        }
                                        int registerEventCallback = registerEventCallback(readString5, asInterface, eventConfig3);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(registerEventCallback);
                                        return true;
                                    case 2002:
                                        parcel.enforceInterface(DESCRIPTOR);
                                        int unregisterEventCallback = unregisterEventCallback(parcel.readString());
                                        parcel2.writeNoException();
                                        parcel2.writeInt(unregisterEventCallback);
                                        return true;
                                    case 2003:
                                        parcel.enforceInterface(DESCRIPTOR);
                                        String readString6 = parcel.readString();
                                        if (parcel.readInt() != 0) {
                                            eventConfig2 = EventConfig.CREATOR.createFromParcel(parcel);
                                        }
                                        int unregisterEventCallbackWithArgs = unregisterEventCallbackWithArgs(readString6, eventConfig2);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(unregisterEventCallbackWithArgs);
                                        return true;
                                    case 2004:
                                        parcel.enforceInterface(DESCRIPTOR);
                                        if (parcel.readInt() != 0) {
                                            event = Event.CREATOR.createFromParcel(parcel);
                                        }
                                        queryEvent(event, IEventQueryListener.Stub.asInterface(parcel.readStrongBinder()));
                                        return true;
                                    case 2005:
                                        parcel.enforceInterface(DESCRIPTOR);
                                        if (parcel.readInt() != 0) {
                                            eventConfig = EventConfig.CREATOR.createFromParcel(parcel);
                                        }
                                        queryEvents(eventConfig, IEventQueryListener.Stub.asInterface(parcel.readStrongBinder()));
                                        return true;
                                    default:
                                        switch (i) {
                                            case 3001:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                DeepSleepPredictResult deepSleepPredictResult = getDeepSleepPredictResult();
                                                parcel2.writeNoException();
                                                if (deepSleepPredictResult != null) {
                                                    parcel2.writeInt(1);
                                                    deepSleepPredictResult.writeToParcel(parcel2, 1);
                                                } else {
                                                    parcel2.writeInt(0);
                                                }
                                                return true;
                                            case 3002:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                SleepRecord lastDeepSleepRecord = getLastDeepSleepRecord();
                                                parcel2.writeNoException();
                                                if (lastDeepSleepRecord != null) {
                                                    parcel2.writeInt(1);
                                                    lastDeepSleepRecord.writeToParcel(parcel2, 1);
                                                } else {
                                                    parcel2.writeInt(0);
                                                }
                                                return true;
                                            case 3003:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                TotalPredictResult deepSleepTotalPredictResult = getDeepSleepTotalPredictResult();
                                                parcel2.writeNoException();
                                                if (deepSleepTotalPredictResult != null) {
                                                    parcel2.writeInt(1);
                                                    deepSleepTotalPredictResult.writeToParcel(parcel2, 1);
                                                } else {
                                                    parcel2.writeInt(0);
                                                }
                                                return true;
                                            case 3004:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                DeepSleepPredictResult predictResultWithFeedBack = getPredictResultWithFeedBack();
                                                parcel2.writeNoException();
                                                if (predictResultWithFeedBack != null) {
                                                    parcel2.writeInt(1);
                                                    predictResultWithFeedBack.writeToParcel(parcel2, 1);
                                                } else {
                                                    parcel2.writeInt(0);
                                                }
                                                return true;
                                            case TRANSACTION_getIdleScreenResultInShortTime /* 3005 */:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                int idleScreenResultInShortTime = getIdleScreenResultInShortTime();
                                                parcel2.writeNoException();
                                                parcel2.writeInt(idleScreenResultInShortTime);
                                                return true;
                                            case TRANSACTION_getIdleScreenResultInMiddleTime /* 3006 */:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                int idleScreenResultInMiddleTime = getIdleScreenResultInMiddleTime();
                                                parcel2.writeNoException();
                                                parcel2.writeInt(idleScreenResultInMiddleTime);
                                                return true;
                                            case TRANSACTION_getIdleScreenResultInLongTime /* 3007 */:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                int idleScreenResultInLongTime = getIdleScreenResultInLongTime();
                                                parcel2.writeNoException();
                                                parcel2.writeInt(idleScreenResultInLongTime);
                                                return true;
                                            case TRANSACTION_getDeepSleepPredictResultWithPercentile /* 3008 */:
                                                parcel.enforceInterface(DESCRIPTOR);
                                                String deepSleepPredictResultWithPercentile = getDeepSleepPredictResultWithPercentile();
                                                parcel2.writeNoException();
                                                parcel2.writeString(deepSleepPredictResultWithPercentile);
                                                return true;
                                            default:
                                                switch (i) {
                                                    case 5001:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        IntentResult queryAwarenessIntent = queryAwarenessIntent(parcel.readInt());
                                                        parcel2.writeNoException();
                                                        if (queryAwarenessIntent != null) {
                                                            parcel2.writeInt(1);
                                                            queryAwarenessIntent.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case 5002:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        if (parcel.readInt() != 0) {
                                                            intentResult = IntentResult.CREATOR.createFromParcel(parcel);
                                                        }
                                                        if (parcel.readInt() != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        IntentResult sortAwarenessIntent = sortAwarenessIntent(intentResult, z);
                                                        parcel2.writeNoException();
                                                        if (sortAwarenessIntent != null) {
                                                            parcel2.writeInt(1);
                                                            sortAwarenessIntent.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case 5003:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        ServiceResult queryAwarenessService = queryAwarenessService(parcel.readInt());
                                                        parcel2.writeNoException();
                                                        if (queryAwarenessService != null) {
                                                            parcel2.writeInt(1);
                                                            queryAwarenessService.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case 5004:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        if (parcel.readInt() != 0) {
                                                            serviceResult = ServiceResult.CREATOR.createFromParcel(parcel);
                                                        }
                                                        if (parcel.readInt() != 0) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        ServiceResult sortAwarenessService = sortAwarenessService(serviceResult, z2);
                                                        parcel2.writeNoException();
                                                        if (sortAwarenessService != null) {
                                                            parcel2.writeInt(1);
                                                            sortAwarenessService.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case 5005:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        ServiceResult queryAwarenessServiceByIntents = queryAwarenessServiceByIntents(parcel.createStringArrayList());
                                                        parcel2.writeNoException();
                                                        if (queryAwarenessServiceByIntents != null) {
                                                            parcel2.writeInt(1);
                                                            queryAwarenessServiceByIntents.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case 5006:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        ModelResult intentModelResult = getIntentModelResult();
                                                        parcel2.writeNoException();
                                                        if (intentModelResult != null) {
                                                            parcel2.writeInt(1);
                                                            intentModelResult.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case TRANSACTION_getServiceModelResult /* 5007 */:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        ModelResult serviceModelResult = getServiceModelResult();
                                                        parcel2.writeNoException();
                                                        if (serviceModelResult != null) {
                                                            parcel2.writeInt(1);
                                                            serviceModelResult.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case TRANSACTION_queryAwarenessApp /* 5008 */:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        AppResult queryAwarenessApp = queryAwarenessApp();
                                                        parcel2.writeNoException();
                                                        if (queryAwarenessApp != null) {
                                                            parcel2.writeInt(1);
                                                            queryAwarenessApp.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    case TRANSACTION_getAppModelResult /* 5009 */:
                                                        parcel.enforceInterface(DESCRIPTOR);
                                                        ModelResult appModelResult = getAppModelResult();
                                                        parcel2.writeNoException();
                                                        if (appModelResult != null) {
                                                            parcel2.writeInt(1);
                                                            appModelResult.writeToParcel(parcel2, 1);
                                                        } else {
                                                            parcel2.writeInt(0);
                                                        }
                                                        return true;
                                                    default:
                                                        return super.onTransact(i, parcel, parcel2, i2);
                                                }
                                        }
                                }
                        }
                }
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static class Default implements IDeepThinkerBridge {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int availableState(int i, String str) {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public Bundle call(String str, String str2, Bundle bundle) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List capability() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public Map checkPermission(int i, String str) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public IBinder exchange(String str, String str2, IBinder iBinder) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<PeriodTopAppsResult> getAllPeriodDurationTopApps(int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<PeriodTopAppsResult> getAllPeriodFrequencyTopApps(int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ModelResult getAppModelResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public PredictResult getAppPredictResult(String str) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<PredictResult> getAppPredictResultMap(String str) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<String> getAppQueueSortedByComplex() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<String> getAppQueueSortedByCount() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<String> getAppQueueSortedByTime() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int getAppType(String str) {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public Map getAppTypeMap(List<String> list) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public PeriodTopAppsResult getCertainPeriodDurationTopApps(float f, int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public PeriodTopAppsResult getCertainPeriodFrequencyTopApps(float f, int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public DeepSleepPredictResult getDeepSleepPredictResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public String getDeepSleepPredictResultWithPercentile() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public TotalPredictResult getDeepSleepTotalPredictResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int getIdleScreenResultInLongTime() {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int getIdleScreenResultInMiddleTime() {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int getIdleScreenResultInShortTime() {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ModelResult getIntentModelResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public SleepRecord getLastDeepSleepRecord() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int getPlatformVersion() {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public PredictAABResult getPredictAABResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public DeepSleepPredictResult getPredictResultWithFeedBack() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ModelResult getServiceModelResult() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public List<String> getSmartGpsBssidList() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public AppResult queryAwarenessApp() {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public IntentResult queryAwarenessIntent(int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ServiceResult queryAwarenessService(int i) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ServiceResult queryAwarenessServiceByIntents(List<String> list) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int registerEventCallback(String str, IEventCallback iEventCallback, EventConfig eventConfig) {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public IntentResult sortAwarenessIntent(IntentResult intentResult, boolean z) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public ServiceResult sortAwarenessService(ServiceResult serviceResult, boolean z) {
            return null;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int unregisterEventCallback(String str) {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public int unregisterEventCallbackWithArgs(String str, EventConfig eventConfig) {
            return 0;
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public void requestGrantPermission(String str) {
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public void queryEvent(Event event, IEventQueryListener iEventQueryListener) {
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public void queryEvents(EventConfig eventConfig, IEventQueryListener iEventQueryListener) {
        }

        @Override // com.oplus.deepthinker.platform.server.IDeepThinkerBridge
        public void onewayCall(String str, String str2, Bundle bundle) {
        }
    }
}
