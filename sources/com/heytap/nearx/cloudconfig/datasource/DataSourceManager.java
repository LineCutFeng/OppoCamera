package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.heytap.env.TestEnv;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.AreaHost;
import com.heytap.nearx.cloudconfig.api.Callback;
import com.heytap.nearx.cloudconfig.api.IHardcodeSources;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.LocalSourceCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher;
import com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.SourceDownRet;
import com.heytap.nearx.cloudconfig.device.MatchConditions;
import com.heytap.nearx.cloudconfig.impl.CloudConfigStateListener;
import com.heytap.nearx.cloudconfig.retry.DefaultRetryPolicy;
import com.heytap.nearx.cloudconfig.retry.IRetryPolicy;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.p6a;
import com.oplus.aiunit.vision.sn4;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataSourceManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001UB1\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ%\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0002\b!J\u0015\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\tH\u0000¢\u0006\u0002\b#J\u001c\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070)J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)2\u0006\u0010&\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0)H\u0002J\r\u0010-\u001a\u00020\u001bH\u0000¢\u0006\u0002\b.J\u0019\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000700H\u0000¢\u0006\u0002\b1J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\u001b\u00106\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070)H\u0000¢\u0006\u0002\b8J\u0010\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u0002H\u0016J\u0018\u0010>\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020;H\u0016J'\u0010A\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010B\u001a\u00020%H\u0000¢\u0006\u0002\bCJ4\u0010D\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000700H\u0016J\u0010\u0010H\u001a\n I*\u0004\u0018\u00010\u00070\u0007H\u0002J\u0018\u0010J\u001a\n I*\u0004\u0018\u00010K0K2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u000e\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0002JW\u0010L\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0)2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00070)2$\u0010N\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0P\u0012\u0004\u0012\u00020\u001b0OH\u0000¢\u0006\u0002\bQJ\u0016\u0010R\u001a\u00020\u001b*\u00020S2\b\b\u0002\u0010T\u001a\u00020\u0007H\u0002R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006V"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "Lcom/heytap/nearx/cloudconfig/api/Callback;", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "Lcom/heytap/nearx/cloudconfig/datasource/ILogic;", "controller", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "productId", "", "sampleRatio", "", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "matchConditions", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;ILcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/heytap/nearx/cloudconfig/device/MatchConditions;)V", "configsLogic", "Lcom/heytap/nearx/cloudconfig/datasource/ConfigsUpdateLogic;", "getConfigsLogic", "()Lcom/heytap/nearx/cloudconfig/datasource/ConfigsUpdateLogic;", "configsLogic$delegate", "Lkotlin/Lazy;", "dimen", "stateListener", "Lcom/heytap/nearx/cloudconfig/impl/CloudConfigStateListener;", "getStateListener$com_heytap_nearx_cloudconfig", "()Lcom/heytap/nearx/cloudconfig/impl/CloudConfigStateListener;", "callOnCheckFailed", "", "callOnCheckFailed$com_heytap_nearx_cloudconfig", "callOnConfigChecked", "configId", "configType", "version", "callOnConfigChecked$com_heytap_nearx_cloudconfig", "changeConditions", "changeConditions$com_heytap_nearx_cloudconfig", "checkUpdate", "", "context", "Landroid/content/Context;", "keyList", "", "copyAssetsConfigs", "localConfigs", "Lcom/heytap/nearx/cloudconfig/api/IHardcodeSources;", Action.LIFE_CIRCLE_VALUE_DESTROY, "destroy$com_heytap_nearx_cloudconfig", "matchConditionsMap", "", "matchConditionsMap$com_heytap_nearx_cloudconfig", "newStat", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "configItem", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "onConfigBuild", "configList", "onConfigBuild$com_heytap_nearx_cloudconfig", "onFailure", "t", "", "onResult", "result", "onUnexpectedException", NotificationCompat.CATEGORY_MESSAGE, "throwable", "preloadIfConfigUnExists", "networkEnable", "preloadIfConfigUnExists$com_heytap_nearx_cloudconfig", "recordCustomEvent", "categoryId", "eventId", "map", "signatureKey", "kotlin.jvm.PlatformType", "trace", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "validateLocalConfigs", "defaultConfigs", Constants.METHOD_CALLBACK, "Lkotlin/Function2;", "Lkotlin/Function0;", "validateLocalConfigs$com_heytap_nearx_cloudconfig", "print", "", TriggerEvent.NOTIFICATION_TAG, "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class DataSourceManager implements Callback<ConfigData>, ILogic {
    public static final Companion Companion = new Companion(null);
    private final Lazy configsLogic$delegate;
    private final CloudConfigCtrl controller;
    private int dimen;
    private final DirConfig dirConfig;
    private final MatchConditions matchConditions;
    private final String productId;
    private final int sampleRatio;
    private final CloudConfigStateListener stateListener;

    /* compiled from: DataSourceManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager$Companion;", "", "()V", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "controller", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "productId", "", "sampleRatio", "", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "matchConditions", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "create$com_heytap_nearx_cloudconfig", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ DataSourceManager create$com_heytap_nearx_cloudconfig$default(Companion companion, CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            return companion.create$com_heytap_nearx_cloudconfig(cloudConfigCtrl, str, i, dirConfig, matchConditions);
        }

        public final DataSourceManager create$com_heytap_nearx_cloudconfig(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "controller");
            Intrinsics.checkParameterIsNotNull(str, "productId");
            Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
            Intrinsics.checkParameterIsNotNull(matchConditions, "matchConditions");
            return new DataSourceManager(cloudConfigCtrl, str, i, dirConfig, matchConditions, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private DataSourceManager(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions) {
        this.controller = cloudConfigCtrl;
        this.productId = str;
        this.sampleRatio = i;
        this.dirConfig = dirConfig;
        this.matchConditions = matchConditions;
        this.stateListener = new CloudConfigStateListener(this, dirConfig, cloudConfigCtrl.getLogger());
        this.configsLogic$delegate = LazyKt.lazy(new Function0<ConfigsUpdateLogic>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$configsLogic$2
            final /* synthetic */ DataSourceManager this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ConfigsUpdateLogic invoke() {
                p6a p6a = (p6a) this.this$0.controller.getComponent(p6a.class);
                if (p6a == null) {
                    p6a = p6a.a.f8356a;
                }
                AreaHost areaHost = (AreaHost) this.this$0.controller.getComponent(AreaHost.class);
                IRetryPolicy iRetryPolicy = (IRetryPolicy) this.this$0.controller.getComponent(IRetryPolicy.class);
                if (iRetryPolicy == null) {
                    iRetryPolicy = new DefaultRetryPolicy();
                }
                if (areaHost == null) {
                    return null;
                }
                DirConfig dirConfig2 = this.this$0.dirConfig;
                CloudConfigCtrl cloudConfigCtrl2 = this.this$0.controller;
                CloudConfigStateListener stateListener$com_heytap_nearx_cloudconfig = this.this$0.getStateListener$com_heytap_nearx_cloudconfig();
                CheckUpdateRequest checkUpdateRequest = new CheckUpdateRequest(p6a, this.this$0.controller, this.this$0.productId, this.this$0.matchConditions);
                String str2 = this.this$0.signatureKey();
                Intrinsics.checkExpressionValueIsNotNull(str2, "signatureKey()");
                return new ConfigsUpdateLogic(dirConfig2, cloudConfigCtrl2, stateListener$com_heytap_nearx_cloudconfig, p6a, areaHost, iRetryPolicy, checkUpdateRequest, str2, this.this$0);
            }
        });
    }

    private final List<ConfigData> copyAssetsConfigs(Context context, List<? extends IHardcodeSources> list) {
        String str;
        String str2;
        String str3;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (IHardcodeSources iHardcodeSources : list) {
            try {
                DirConfig dirConfig = this.dirConfig;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(iHardcodeSources.sourceBytes());
                String signatureKey = signatureKey();
                Intrinsics.checkExpressionValueIsNotNull(signatureKey, "signatureKey()");
                SourceDownRet execute = new LocalSourceCloudTask(dirConfig, byteArrayInputStream, signatureKey, new Function1<String, ConfigTrace>(this, copyOnWriteArrayList) { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$copyAssetsConfigs$$inlined$forEach$lambda$1
                    final /* synthetic */ CopyOnWriteArrayList $successConfigs$inlined;
                    final /* synthetic */ DataSourceManager this$0;

                    {
                        this.this$0 = r1;
                        this.$successConfigs$inlined = r2;
                    }

                    public final ConfigTrace invoke(String str4) {
                        Intrinsics.checkParameterIsNotNull(str4, "configId");
                        ConfigTrace configTrace = this.this$0.trace(str4);
                        Intrinsics.checkExpressionValueIsNotNull(configTrace, "trace(configId)");
                        return configTrace;
                    }
                }).execute();
                String str4 = null;
                if (execute.isDataValid()) {
                    ConfigData updateConfig = execute.getUpdateConfig();
                    if (updateConfig == null) {
                        Intrinsics.throwNpe();
                    }
                    int configType = updateConfig.getConfigType();
                    if (configType == 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Local unzip ConfigItem[");
                        ConfigData updateConfig2 = execute.getUpdateConfig();
                        if (updateConfig2 != null) {
                            str = updateConfig2.getConfigId();
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append("] and copy to database dir: ");
                        sb.append(execute);
                        print(sb.toString(), "Asset");
                        new DatabaseHandleCloudTask(this.dirConfig, execute, null).execute();
                    } else if (configType == 2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Local unzip ConfigItem[");
                        ConfigData updateConfig3 = execute.getUpdateConfig();
                        if (updateConfig3 != null) {
                            str2 = updateConfig3.getConfigId();
                        } else {
                            str2 = null;
                        }
                        sb2.append(str2);
                        sb2.append("] and copy to file dir: ");
                        sb2.append(execute);
                        print(sb2.toString(), "Asset");
                        new FileHandleCloudTask(this.dirConfig, execute, null).execute();
                    } else if (configType == 3) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Local unzip ConfigItem[");
                        ConfigData updateConfig4 = execute.getUpdateConfig();
                        if (updateConfig4 != null) {
                            str3 = updateConfig4.getConfigId();
                        } else {
                            str3 = null;
                        }
                        sb3.append(str3);
                        sb3.append("] and copy to ZipFile dir: ");
                        sb3.append(execute);
                        print(sb3.toString(), "Asset");
                        new PluginFileHandlerCloudTask(this.dirConfig, execute, null).execute();
                    }
                    ConfigData updateConfig5 = execute.getUpdateConfig();
                    if (updateConfig5 == null) {
                        Intrinsics.throwNpe();
                    }
                    copyOnWriteArrayList.add(updateConfig5);
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Local ConfigItem[");
                    ConfigData updateConfig6 = execute.getUpdateConfig();
                    if (updateConfig6 != null) {
                        str4 = updateConfig6.getConfigId();
                    }
                    sb4.append(str4);
                    sb4.append("] ,");
                    sb4.append(execute);
                    sb4.append(" taskName:LocalSourceCloudTask checkFileFailed");
                    print(sb4.toString(), "Asset");
                }
            } catch (Exception e) {
                String str5 = "copy default assetConfigs failed: ";
                print(sn4.a(str5, e), "Asset");
                CloudConfigCtrl cloudConfigCtrl = this.controller;
                String message = e.getMessage();
                if (message != null) {
                    str5 = message;
                }
                cloudConfigCtrl.onUnexpectedException(str5, e);
            }
        }
        return copyOnWriteArrayList;
    }

    private final ConfigsUpdateLogic getConfigsLogic() {
        return (ConfigsUpdateLogic) this.configsLogic$delegate.getValue();
    }

    public static /* synthetic */ void preloadIfConfigUnExists$com_heytap_nearx_cloudconfig$default(DataSourceManager dataSourceManager, Context context, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        dataSourceManager.preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(context, str, z);
    }

    /* access modifiers changed from: private */
    public final void print(Object obj, String str) {
        j0c.b(this.controller.getLogger(), str, String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void print$default(DataSourceManager dataSourceManager, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "DataSource";
        }
        dataSourceManager.print(obj, str);
    }

    /* access modifiers changed from: private */
    public final String signatureKey() {
        if (this.controller.debuggable()) {
            return TestEnv.cloudConfigSignatureKey();
        }
        return "3059301306072a8648ce3d020106082a8648ce3d0301070342000458cb8f2f16eb356643b9bc7b7251091dc62d40bebe6daedc0572f93faaeeaa30d0972756dae4e181a450e195e3c41aecdafdcb9bfef9739427edeb5eec8d39da";
    }

    /* access modifiers changed from: private */
    public final ConfigTrace trace(String str) {
        return this.stateListener.trace(str);
    }

    private final List<ConfigData> validateLocalConfigs() {
        List<ConfigData> list;
        print("start checkout local configFiles and do merge when duplicated.", "DataSource");
        try {
            list = this.dirConfig.validateLocalConfigs();
        } catch (Exception e) {
            print(sn4.a("checkUpdateRequest failed, reason is ", e), "Request");
            CloudConfigCtrl cloudConfigCtrl = this.controller;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            cloudConfigCtrl.onUnexpectedException(message, e);
            list = new CopyOnWriteArrayList<>();
        }
        print("refresh local configs and newConfigList is " + list, "DataSource");
        return list;
    }

    public final synchronized void callOnCheckFailed$com_heytap_nearx_cloudconfig() {
        for (String str : this.stateListener.checkingList()) {
            CloudConfigStateListener cloudConfigStateListener = this.stateListener;
            Intrinsics.checkExpressionValueIsNotNull(str, "it");
            cloudConfigStateListener.onConfigLoadFailed(0, str, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
        }
    }

    public final void callOnConfigChecked$com_heytap_nearx_cloudconfig(String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        this.controller.onConfigItemChecked(i, str, i2);
    }

    public final void changeConditions$com_heytap_nearx_cloudconfig(int i) {
        int dimen$com_heytap_nearx_cloudconfig = this.dirConfig.dimen$com_heytap_nearx_cloudconfig();
        this.dimen = dimen$com_heytap_nearx_cloudconfig;
        if (dimen$com_heytap_nearx_cloudconfig != i) {
            this.dimen = i;
            this.dirConfig.updateDimen$com_heytap_nearx_cloudconfig(i);
        }
    }

    public final boolean checkUpdate(Context context, List<String> list) {
        boolean z;
        ConfigsUpdateLogic configsLogic;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(list, "keyList");
        List plus = CollectionsKt.plus((Collection) list, (Iterable) this.stateListener.checkingList());
        List list2 = plus;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (configsLogic = getConfigsLogic()) != null) {
            return configsLogic.requestUpdateConfigs(context, this.productId, CollectionsKt.distinct(plus));
        }
        return false;
    }

    public final void destroy$com_heytap_nearx_cloudconfig() {
        ConfigsUpdateLogic configsLogic = getConfigsLogic();
        if (configsLogic != null) {
            configsLogic.clear();
        }
    }

    public final CloudConfigStateListener getStateListener$com_heytap_nearx_cloudconfig() {
        return this.stateListener;
    }

    public final Map<String, String> matchConditionsMap$com_heytap_nearx_cloudconfig() {
        return this.matchConditions.toMap();
    }

    @Override // com.heytap.nearx.cloudconfig.datasource.ILogic
    public TaskStat newStat(UpdateConfigItem updateConfigItem) {
        Intrinsics.checkParameterIsNotNull(updateConfigItem, "configItem");
        TaskStat.Companion companion = TaskStat.Companion;
        int i = this.sampleRatio;
        String str = this.productId;
        String config_code = updateConfigItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        Integer type = updateConfigItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int intValue = type.intValue();
        Integer version = updateConfigItem.getVersion();
        if (version == null) {
            Intrinsics.throwNpe();
        }
        return companion.newStat(i, str, config_code, intValue, version.intValue(), this.matchConditions.getPackage_name(), this.matchConditions.toMap(), this.controller, this.stateListener, new Function1<String, Unit>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$newStat$1
            final /* synthetic */ DataSourceManager this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke(str2);
                return Unit.INSTANCE;
            }

            public final void invoke(String str2) {
                Intrinsics.checkParameterIsNotNull(str2, "it");
                this.this$0.print(str2, "TASK");
            }
        });
    }

    public final void onConfigBuild$com_heytap_nearx_cloudconfig(List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "configList");
        this.stateListener.onConfigBuild(list);
    }

    @Override // com.heytap.nearx.cloudconfig.api.Callback
    public void onFailure(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "t");
        print$default(this, "on config Data loaded failure: " + th, null, 1, null);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ExceptionHandler
    public void onUnexpectedException(String str, Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "throwable");
        this.controller.onUnexpectedException(str, th);
    }

    public final void preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(Context context, String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (DirConfig.configVersion$com_heytap_nearx_cloudconfig$default(this.dirConfig, str, 0, 2, null) <= 0 && !LogicDispatcher.Companion.getInstance().existRunningLogic(str)) {
            if (!z) {
                this.stateListener.onConfigLoadFailed(0, str, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
            } else if (!this.controller.isGatewayUpdate() || this.dirConfig.productVersion$com_heytap_nearx_cloudconfig() == 0) {
                this.controller.innerForceUpdate(false, CollectionsKt.listOf(str));
            } else {
                LogUtils.d$default(LogUtils.INSTANCE, "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, new Object[0], 4, null);
            }
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.StatHandler
    public void recordCustomEvent(Context context, String str, String str2, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "categoryId");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.controller.recordCustomEvent(context, str, str2, map);
    }

    public final void validateLocalConfigs$com_heytap_nearx_cloudconfig(Context context, List<? extends IHardcodeSources> list, List<String> list2, Function2<? super List<ConfigData>, ? super Function0<Unit>, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(list, "localConfigs");
        Intrinsics.checkParameterIsNotNull(list2, "defaultConfigs");
        Intrinsics.checkParameterIsNotNull(function2, Constants.METHOD_CALLBACK);
        this.stateListener.onConfigBuild(list2);
        this.stateListener.onHardCodeLoaded(copyAssetsConfigs(context, list));
        List<ConfigData> validateLocalConfigs = validateLocalConfigs();
        function2.invoke(validateLocalConfigs, new Function0<Unit>(validateLocalConfigs, this, function2) { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$validateLocalConfigs$$inlined$apply$lambda$1
            final /* synthetic */ Function2 $callback$inlined;
            final /* synthetic */ List $this_apply;
            final /* synthetic */ DataSourceManager this$0;

            {
                this.$this_apply = r1;
                this.this$0 = r2;
                this.$callback$inlined = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.getStateListener$com_heytap_nearx_cloudconfig().onCacheConfigLoaded(this.$this_apply);
            }
        });
    }

    public void onResult(ConfigData configData) {
        Intrinsics.checkParameterIsNotNull(configData, "result");
        ConfigsUpdateLogic configsLogic = getConfigsLogic();
        if (configsLogic != null) {
            configsLogic.callConfigItemLoaded(configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion());
        }
    }

    public /* synthetic */ DataSourceManager(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudConfigCtrl, str, i, dirConfig, matchConditions);
    }

    public /* synthetic */ DataSourceManager(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudConfigCtrl, str, (i2 & 4) != 0 ? 0 : i, dirConfig, matchConditions);
    }
}
