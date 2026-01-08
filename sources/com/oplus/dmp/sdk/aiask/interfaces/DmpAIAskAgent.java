package com.oplus.dmp.sdk.aiask.interfaces;

import android.content.Context;
import android.os.Bundle;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.data.QueryIntent;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: DmpAIAskAgent.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&JN\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0018H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u001fH&J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0012\u0010(\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006)"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskAgent;", "", "checkAIAskState", "", "getAIAskState", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAIAskVersion", "", "init", "jumpToDestination", "reference", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "windowing", "", "registerDmpAIAskCallback", Constants.METHOD_CALLBACK, "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "release", "shareReference", "sniffingAIAsk", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", AIAskManager.KEY_QUERY, "queryScope", "", "Lcom/oplus/dmp/sdk/aiask/data/QueryScope;", "startAIAsk", AIAskManager.KEY_AI_SEARCH_PROBE_ROUND, "", AIAskManager.KEY_AI_SEARCH_PREFER_SCOPE, "queryIntent", "statusHandle", "stateCode", "stopAIAsk", AIAskManager.ABILITY_NAME_TRACE_EVENT, "bundle", "Landroid/os/Bundle;", "unregisterDmpAIAskCallback", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface DmpAIAskAgent {

    /* compiled from: DmpAIAskAgent.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void jumpToDestination$default(DmpAIAskAgent dmpAIAskAgent, Reference reference, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                dmpAIAskAgent.jumpToDestination(reference, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpToDestination");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void sniffingAIAsk$default(DmpAIAskAgent dmpAIAskAgent, String str, String str2, List list, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    list = ArraysKt.toList(QueryScope.values());
                }
                dmpAIAskAgent.sniffingAIAsk(str, str2, list);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sniffingAIAsk");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startAIAsk$default(DmpAIAskAgent dmpAIAskAgent, String str, String str2, int i, List list, List list2, String str3, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    i = 0;
                }
                if ((i2 & 8) != 0) {
                    list = ArraysKt.toList(QueryScope.values());
                }
                if ((i2 & 16) != 0) {
                    list2 = CollectionsKt.emptyList();
                }
                if ((i2 & 32) != 0) {
                    str3 = null;
                }
                dmpAIAskAgent.startAIAsk(str, str2, i, list, list2, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAIAsk");
        }
    }

    void checkAIAskState();

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "DmpAIAskCallback.onAIAskStateChanged", imports = {}))
    Object getAIAskState(Context context, Continuation<? super AIAskState<?, ?>> continuation);

    long getAIAskVersion();

    void init(Context context);

    void jumpToDestination(Reference reference, boolean z);

    void registerDmpAIAskCallback(DmpAIAskCallback dmpAIAskCallback);

    void release();

    void shareReference(Reference reference);

    void sniffingAIAsk(String str, String str2, List<? extends QueryScope> list);

    void startAIAsk(String str, String str2, int i, List<? extends QueryScope> list, List<? extends QueryScope> list2, @QueryIntent String str3);

    void statusHandle(int i);

    boolean stopAIAsk(String str);

    void traceEvent(Bundle bundle);

    void unregisterDmpAIAskCallback(DmpAIAskCallback dmpAIAskCallback);
}
