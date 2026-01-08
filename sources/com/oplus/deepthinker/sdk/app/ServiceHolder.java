package com.oplus.deepthinker.sdk.app;

import android.os.Bundle;
import android.os.IBinder;
import com.oplus.deepthinker.platform.server.IDeepThinkerBridge;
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
import java.util.function.Supplier;

/* loaded from: classes7.dex */
public final class ServiceHolder {
    public static final IDeepThinkerBridge b = new IDeepThinkerBridge() { // from class: com.oplus.deepthinker.sdk.app.ServiceHolder.1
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
    };

    /* renamed from: a  reason: collision with root package name */
    public Supplier<IDeepThinkerBridge> f13288a;
}
