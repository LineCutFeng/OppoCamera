package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.yz4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.LogUploadApi;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.interfaces.IAcTraceStorage;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcDeviceUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcMD5Util;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.RandomKt;

/* compiled from: AcChainManager.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Ju\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0002\u0010-J(\u0010.\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020,H\u0002J\u0018\u00103\u001a\u00020,2\u0006\u0010\"\u001a\u00020#2\u0006\u00102\u001a\u00020,H\u0002J\b\u00104\u001a\u00020,H\u0002J\u0018\u00105\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u000200H\u0007J(\u00106\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u0002002\u0006\u0010!\u001a\u00020\t2\u0006\u00102\u001a\u00020,H\u0007J\"\u00107\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tH\u0007J\u0014\u0010:\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\tH\u0007J\b\u0010;\u001a\u00020 H\u0002J\u0010\u0010<\u001a\u00020 2\u0006\u0010!\u001a\u00020\tH\u0007J\u000e\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020\u001cJ\b\u0010?\u001a\u00020 H\u0002J&\u0010@\u001a\u00020 2\u0006\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020 0BH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u00178BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/AcChainManager;", "", "()V", "MAX_FAIL_COUNT_ONE_DAY", "", "MAX_SIZE", "REQUEST_INTERVAL", "", AcChainManager.SP_KEY_UPLOAD_FAIL_COUNT, "", AcChainManager.SP_KEY_UPLOAD_FAIL_TIME, AcChainManager.SP_KEY_UPLOAD_TIME, "TAG", "UPLOAD_SIZE", "chainList", "", "Lcom/platform/usercenter/account/ams/trace/Chain;", "getChainList", "()Ljava/util/List;", "chainList$delegate", "Lkotlin/Lazy;", "curFailCount", "currentChainMap", "", "getCurrentChainMap", "()Ljava/util/Map;", "currentChainMap$delegate", "mTraceStorage", "Lcom/platform/usercenter/account/ams/interfaces/IAcTraceStorage;", "preFailTime", "preUploadTime", "addChainNode", "", "traceId", "context", "Landroid/content/Context;", "map", "startMillis", "endMillis", "methodId", "eventId", "requestBody", "responseBody", "result", "", "(Ljava/lang/String;Landroid/content/Context;Ljava/util/Map;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "addChainStr", "networkManager", "Lcom/platform/usercenter/common/net/AcNetworkBase;", "chain", "forceUpload", "checkCondition", "checkSwitchOn", "checkUpload", "closeChain", "createChain", EventType.EventAssociationExtra.BUSINESS_ID, "logParentId", "getChain", "initChainStrList", "removeChain", "setTraceStorage", "traceStorage", "trimSize", "uploadChains", "onFail", "Lkotlin/Function0;", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAcChainManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AcChainManager.kt\ncom/platform/usercenter/account/ams/trace/AcChainManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1002#2,2:516\n1855#2,2:518\n*S KotlinDebug\n*F\n+ 1 AcChainManager.kt\ncom/platform/usercenter/account/ams/trace/AcChainManager\n*L\n282#1:516,2\n363#1:518,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AcChainManager {
    private static final int MAX_FAIL_COUNT_ONE_DAY;
    private static final int MAX_SIZE;
    private static final long REQUEST_INTERVAL;
    private static final String SP_KEY_UPLOAD_FAIL_COUNT;
    private static final String SP_KEY_UPLOAD_FAIL_TIME;
    private static final String SP_KEY_UPLOAD_TIME;
    private static final String TAG;
    private static final int UPLOAD_SIZE;
    private static long curFailCount;
    private static IAcTraceStorage mTraceStorage;
    public static final AcChainManager INSTANCE = new AcChainManager();
    private static final Lazy chainList$delegate = LazyKt.lazy(AcChainManager$chainList$2.INSTANCE);
    private static final Lazy currentChainMap$delegate = LazyKt.lazy(AcChainManager$currentChainMap$2.INSTANCE);
    private static long preUploadTime = -1;
    private static long preFailTime = -1;

    private AcChainManager() {
    }

    @JvmStatic
    public static final void addChainNode(String str, Context context, Map<String, Object> map, long j, long j2, String str2, String str3, String str4, String str5, Boolean bool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(str2, "methodId");
        Chain chain = getChain(str);
        if (chain != null) {
            chain.add(context, map, j, j2, str2, str3, str4, str5, bool);
        }
    }

    public static /* synthetic */ void addChainNode$default(String str, Context context, Map map, long j, long j2, String str2, String str3, String str4, String str5, Boolean bool, int i, Object obj) {
        Boolean bool2;
        if ((i & 512) != 0) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        addChainNode(str, context, map, j, j2, str2, str3, str4, str5, bool2);
    }

    private final void addChainStr(Context context, AcNetworkBase acNetworkBase, Chain chain, boolean z) {
        if (checkSwitchOn()) {
            AcThreadPoolUtils.Companion.runOnIoThread(new Runnable(z, context, acNetworkBase) { // from class: com.oplus.aiunit.vision.xq
                public final /* synthetic */ boolean b;
                public final /* synthetic */ Context c;
                public final /* synthetic */ AcNetworkBase d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AcChainManager.addChainStr$lambda$3(Chain.this, this.b, this.c, this.d);
                }
            });
        }
    }

    public static final void addChainStr$lambda$3(Chain chain, boolean z, Context context, AcNetworkBase acNetworkBase) {
        Intrinsics.checkNotNullParameter(chain, "$chain");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(acNetworkBase, "$networkManager");
        AcChainManager acChainManager = INSTANCE;
        acChainManager.initChainStrList();
        AcLogUtil.s(TAG, "add chain " + chain);
        acChainManager.getChainList().add(chain);
        acChainManager.trimSize();
        AcLogUtil.i(TAG, "add chain, size: " + acChainManager.getChainList().size() + ", forceUpload: " + z);
        if (acChainManager.checkCondition(context, z)) {
            acChainManager.uploadChains(acNetworkBase, context, new Function0<Unit>(chain) { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$addChainStr$1$1
                final /* synthetic */ Chain $chain;

                {
                    this.$chain = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    IAcTraceStorage iAcTraceStorage = AcChainManager.mTraceStorage;
                    if (iAcTraceStorage != null) {
                        iAcTraceStorage.saveTraceChain(this.$chain);
                    }
                }
            });
            return;
        }
        IAcTraceStorage iAcTraceStorage = mTraceStorage;
        if (iAcTraceStorage != null) {
            iAcTraceStorage.saveTraceChain(chain);
        }
    }

    private final boolean checkCondition(Context context, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (preFailTime == -1) {
            IAcTraceStorage iAcTraceStorage = mTraceStorage;
            if (iAcTraceStorage != null) {
                preFailTime = iAcTraceStorage.getTraceConfig(SP_KEY_UPLOAD_FAIL_TIME, -1);
            }
            IAcTraceStorage iAcTraceStorage2 = mTraceStorage;
            if (iAcTraceStorage2 != null) {
                curFailCount = iAcTraceStorage2.getTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT, 0);
            }
        }
        long j = preFailTime;
        if (j > 0 && currentTimeMillis - j >= TextUtil.ONE_DAY) {
            IAcTraceStorage iAcTraceStorage3 = mTraceStorage;
            if (iAcTraceStorage3 != null) {
                iAcTraceStorage3.removeTraceConfig(SP_KEY_UPLOAD_FAIL_TIME);
            }
            IAcTraceStorage iAcTraceStorage4 = mTraceStorage;
            if (iAcTraceStorage4 != null) {
                iAcTraceStorage4.removeTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT);
            }
            preFailTime = -1;
            curFailCount = 0;
        }
        if (curFailCount > 5) {
            AcLogUtil.e(TAG, "failed counts bigger than MAX_FAIL_COUNT_ONE_DAY");
            return false;
        }
        if (!z && getChainList().size() <= 10) {
            if (preUploadTime == -1) {
                IAcTraceStorage iAcTraceStorage5 = mTraceStorage;
                if (iAcTraceStorage5 != null) {
                    preUploadTime = iAcTraceStorage5.getTraceConfig(SP_KEY_UPLOAD_TIME, -1);
                }
                if (preUploadTime == -1) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    preUploadTime = currentTimeMillis2;
                    IAcTraceStorage iAcTraceStorage6 = mTraceStorage;
                    if (iAcTraceStorage6 != null) {
                        iAcTraceStorage6.saveTraceConfig(SP_KEY_UPLOAD_TIME, currentTimeMillis2);
                    }
                }
            }
            if (currentTimeMillis - preUploadTime <= REQUEST_INTERVAL) {
                return false;
            }
        }
        return true;
    }

    private final boolean checkSwitchOn() {
        return Intrinsics.areEqual("CN", AcDeviceUtil.getRegionMark());
    }

    @JvmStatic
    public static final void checkUpload(Context context, AcNetworkBase acNetworkBase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acNetworkBase, "networkManager");
        if (INSTANCE.checkSwitchOn()) {
            AcThreadPoolUtils.Companion.runOnIoThread(new yz4(4, context, acNetworkBase));
        }
    }

    public static final void checkUpload$lambda$2(Context context, AcNetworkBase acNetworkBase) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(acNetworkBase, "$networkManager");
        AcChainManager acChainManager = INSTANCE;
        acChainManager.initChainStrList();
        if (acChainManager.checkCondition(context, false)) {
            AcLogUtil.i(TAG, "checkUpload -> upload");
            acChainManager.uploadChains(acNetworkBase, context, AcChainManager$checkUpload$1$1.INSTANCE);
        }
    }

    @JvmStatic
    public static final void closeChain(Context context, AcNetworkBase acNetworkBase, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acNetworkBase, "networkManager");
        Intrinsics.checkNotNullParameter(str, "traceId");
        AcChainManager acChainManager = INSTANCE;
        Chain remove = acChainManager.getCurrentChainMap().remove(str);
        if (remove != null) {
            acChainManager.addChainStr(context, acNetworkBase, remove, z);
        }
    }

    @JvmStatic
    public static final Chain createChain(String str, String str2, String str3) {
        cx7.a(str, "traceId", str2, EventType.EventAssociationExtra.BUSINESS_ID, str3, "logParentId");
        AcChainManager acChainManager = INSTANCE;
        Chain chain = acChainManager.getCurrentChainMap().get(str);
        if (chain != null) {
            return chain;
        }
        Chain chain2 = new Chain(str, str2, str3);
        acChainManager.getCurrentChainMap().put(str, chain2);
        return chain2;
    }

    public static /* synthetic */ Chain createChain$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "0";
        }
        return createChain(str, str2, str3);
    }

    @JvmStatic
    public static final Chain getChain(String str) {
        if (str != null) {
            return INSTANCE.getCurrentChainMap().get(str);
        }
        return null;
    }

    private final List<Chain> getChainList() {
        return (List) chainList$delegate.getValue();
    }

    private final Map<String, Chain> getCurrentChainMap() {
        return (Map) currentChainMap$delegate.getValue();
    }

    private final void initChainStrList() {
        List<Chain> list;
        if (getChainList().isEmpty()) {
            IAcTraceStorage iAcTraceStorage = mTraceStorage;
            if (iAcTraceStorage != null) {
                list = iAcTraceStorage.getTraceChainAll();
            } else {
                list = null;
            }
            if (list != null) {
                if (list.size() > 1) {
                    CollectionsKt.sortWith(list, new Comparator() { // from class: com.platform.usercenter.account.ams.trace.AcChainManager$initChainStrList$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((Chain) t).getTimestamp()), Long.valueOf(((Chain) t2).getTimestamp()));
                        }
                    });
                }
                getChainList().addAll(list);
                AcLogUtil.i(TAG, "read all cache in sp, size " + getChainList().size());
            }
        }
    }

    @JvmStatic
    public static final void removeChain(String str) {
        Intrinsics.checkNotNullParameter(str, "traceId");
        INSTANCE.getCurrentChainMap().remove(str);
    }

    private final void trimSize() {
        if (getChainList().size() > 30) {
            AcLogUtil.i(TAG, "trimSize from " + getChainList().size() + " to 30");
            int size = getChainList().size() - 30;
            int i = 1;
            if (1 <= size) {
                while (true) {
                    Chain remove = getChainList().remove(0);
                    IAcTraceStorage iAcTraceStorage = mTraceStorage;
                    if (iAcTraceStorage != null) {
                        iAcTraceStorage.removeTraceChain(remove.getTraceId());
                    }
                    if (i != size) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private final void uploadChains(AcNetworkBase acNetworkBase, Context context, Function0<Unit> function0) {
        xv2<CoreResponse<Object>> xv2;
        if (getChainList().isEmpty()) {
            AcLogUtil.e(TAG, "uploadChains failed, chainStrList is empty");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int nextInt = RandomKt.Random(currentTimeMillis).nextInt();
        String packageName = context.getPackageName();
        String md5Hex = AcMD5Util.md5Hex("v1.0," + packageName + FileHighlighter.PARAMS_DIVIDER + currentTimeMillis);
        try {
            u4j retrofit = acNetworkBase.getRetrofit(null);
            if (retrofit != null) {
                Object b = retrofit.b(LogUploadApi.class);
                Intrinsics.checkNotNullExpressionValue(b, "retrofit.create(LogUploadApi::class.java)");
                LogUploadApi logUploadApi = (LogUploadApi) b;
                ArrayList arrayList = new ArrayList();
                for (Chain chain : getChainList()) {
                    arrayList.add(chain.toString());
                }
                if (acNetworkBase.isOpen()) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkg");
                    Intrinsics.checkNotNullExpressionValue(md5Hex, BuildHeader.SIGN);
                    xv2 = logUploadApi.uploadByDynamicHost(currentTimeMillis, nextInt, packageName, md5Hex, arrayList);
                } else {
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkg");
                    Intrinsics.checkNotNullExpressionValue(md5Hex, BuildHeader.SIGN);
                    xv2 = logUploadApi.uploadByNoDynamicHost(currentTimeMillis, nextInt, packageName, md5Hex, arrayList);
                }
                AcLogUtil.i(TAG, "uploadChains at " + currentTimeMillis);
                AcApiResponse retrofitCallSync = acNetworkBase.retrofitCallSync(xv2, null);
                if (retrofitCallSync.isSuccess()) {
                    AcLogUtil.i(TAG, "uploadChains success");
                    long currentTimeMillis2 = System.currentTimeMillis();
                    preUploadTime = currentTimeMillis2;
                    IAcTraceStorage iAcTraceStorage = mTraceStorage;
                    if (iAcTraceStorage != null) {
                        iAcTraceStorage.saveTraceConfig(SP_KEY_UPLOAD_TIME, currentTimeMillis2);
                    }
                    getChainList().clear();
                    IAcTraceStorage iAcTraceStorage2 = mTraceStorage;
                    if (iAcTraceStorage2 != null) {
                        iAcTraceStorage2.clearTraceChain();
                        return;
                    }
                    return;
                }
                long j = curFailCount + 1;
                curFailCount = j;
                IAcTraceStorage iAcTraceStorage3 = mTraceStorage;
                if (iAcTraceStorage3 != null) {
                    iAcTraceStorage3.saveTraceConfig(SP_KEY_UPLOAD_FAIL_COUNT, j);
                }
                if (preFailTime == -1) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    preFailTime = currentTimeMillis3;
                    IAcTraceStorage iAcTraceStorage4 = mTraceStorage;
                    if (iAcTraceStorage4 != null) {
                        iAcTraceStorage4.saveTraceConfig(SP_KEY_UPLOAD_FAIL_TIME, currentTimeMillis3);
                    }
                }
                AcLogUtil.e(TAG, "uploadChains error, code " + retrofitCallSync.getCode() + ", msg " + retrofitCallSync.getMsg() + " , curFailCount " + curFailCount + ", preFailTime " + preFailTime);
                function0.invoke();
            }
        } catch (Exception unused) {
            AcLogUtil.i(TAG, "create logUpLoadApi error");
        }
    }

    public final void setTraceStorage(IAcTraceStorage iAcTraceStorage) {
        Intrinsics.checkNotNullParameter(iAcTraceStorage, "traceStorage");
        mTraceStorage = iAcTraceStorage;
    }
}
