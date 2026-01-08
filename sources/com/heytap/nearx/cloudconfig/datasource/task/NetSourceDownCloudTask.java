package com.heytap.nearx.cloudconfig.datasource.task;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.nearx.cloudconfig.api.Callback;
import com.heytap.nearx.cloudconfig.api.ICloudStepTask;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.NetSourceDownCloudTask$logic$2;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.eka;
import com.oplus.aiunit.vision.p6a;
import com.oplus.aiunit.vision.yja;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.File;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.BufferedSource;

/* compiled from: NetSourceDownCloudTask.kt */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0011\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001)B?\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0004\u0012\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J \u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0006\u0010\u000b\u001a\u00020\u0003J\u0014\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fJ\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask;", "Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "Lcom/heytap/nearx/cloudconfig/datasource/task/SourceDownRet;", "", "downloadFile", "filePath", "Lkotlin/Pair;", "", "checkAndCopyFile", "configId", "execute", "Lcom/heytap/nearx/cloudconfig/api/Callback;", Constants.METHOD_CALLBACK, "", "enqueue", "process", "com/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$logic$2$1", "logic$delegate", "Lkotlin/Lazy;", "getLogic", "()Lcom/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$logic$2$1;", "logic", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/oplus/aiunit/vision/p6a;", "client", "Lcom/oplus/aiunit/vision/p6a;", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "stat", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "configItem", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "publicKey", "Ljava/lang/String;", "", "retryTimeOut", "I", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/p6a;Lcom/heytap/nearx/cloudconfig/stat/TaskStat;Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;Ljava/lang/String;I)V", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class NetSourceDownCloudTask implements ICloudStepTask<UpdateConfigItem, SourceDownRet> {
    public static final int CONFIG_CODE_LEN_BYTES = 2;
    public static final int CONFIG_CODE_VERSION_BYTES = 4;
    public static final int CONFIG_TYPE_BYTES = 1;
    public static final Companion Companion = new Companion(null);
    private final p6a client;
    private final UpdateConfigItem configItem;
    private final DirConfig dirConfig;
    private final Lazy logic$delegate;
    private final String publicKey;
    private final int retryTimeOut;
    private final TaskStat stat;

    /* compiled from: NetSourceDownCloudTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$Companion;", "", "()V", "CONFIG_CODE_LEN_BYTES", "", "CONFIG_CODE_VERSION_BYTES", "CONFIG_TYPE_BYTES", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public NetSourceDownCloudTask(DirConfig dirConfig, p6a p6a, TaskStat taskStat, UpdateConfigItem updateConfigItem, String str, int i) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(p6a, "client");
        Intrinsics.checkParameterIsNotNull(updateConfigItem, "configItem");
        Intrinsics.checkParameterIsNotNull(str, "publicKey");
        this.dirConfig = dirConfig;
        this.client = p6a;
        this.stat = taskStat;
        this.configItem = updateConfigItem;
        this.publicKey = str;
        this.retryTimeOut = i;
        this.logic$delegate = LazyKt.lazy(new NetSourceDownCloudTask$logic$2(this));
    }

    private final Pair<Boolean, String> checkAndCopyFile(String str) {
        if (str != null) {
            try {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.setStep$default(taskStat, 1, null, 2, null);
                }
                BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(new File(str)));
                buffer.readShort();
                buffer.readShort();
                int readInt = buffer.readInt();
                short readShort = buffer.readShort();
                buffer.readByteArray((long) readShort);
                int readInt2 = buffer.readInt();
                buffer.readByte();
                byte[] readByteArray = buffer.readByteArray((long) ((((readInt - 2) - readShort) - 4) - 1));
                byte[] readByteArray2 = buffer.readByteArray();
                buffer.close();
                String str2 = this.publicKey;
                Intrinsics.checkParameterIsNotNull(readByteArray2, "data");
                Intrinsics.checkParameterIsNotNull(readByteArray, BuildHeader.SIGN);
                Intrinsics.checkParameterIsNotNull(str2, "publicKey");
                try {
                    PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bd2.d(str2)));
                    Signature instance = Signature.getInstance("SHA1withECDSA");
                    instance.initVerify(generatePublic);
                    instance.update(readByteArray2);
                    if (!instance.verify(readByteArray)) {
                        TaskStat taskStat2 = this.stat;
                        if (taskStat2 != null) {
                            TaskStat.setStep$default(taskStat2, Const.STEP_CHECK_UPDATE_FAILED, null, 2, null);
                        }
                        TaskStat taskStat3 = this.stat;
                        if (taskStat3 != null) {
                            taskStat3.onException(new IllegalArgumentException("配置项文件头部签名校验失败....请检查下载配置项文件是否正常"));
                        }
                        return new Pair<>(Boolean.FALSE, null);
                    }
                    String filePath$default = IFilePath.DefaultImpls.filePath$default(this.dirConfig, configId(), readInt2, 0, "temp_config", 4, null);
                    BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(filePath$default)));
                    buffer2.write(readByteArray2);
                    buffer2.flush();
                    buffer2.close();
                    new File(str).delete();
                    return new Pair<>(Boolean.TRUE, filePath$default);
                } catch (Exception e) {
                    throw new RuntimeException("verify sign with ecdsa error", e);
                }
            } catch (Exception e2) {
                TaskStat taskStat4 = this.stat;
                if (taskStat4 != null) {
                    taskStat4.onException(e2);
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    private final String downloadFile() {
        try {
            String url = this.configItem.getUrl();
            if (url != null) {
                TaskStat taskStat = this.stat;
                boolean z = false;
                if (taskStat != null) {
                    TaskStat.setStep$default(taskStat, 0, null, 2, null);
                }
                yja.a aVar = new yja.a();
                Intrinsics.checkParameterIsNotNull(url, MapBundleKey.MapObjKey.OBJ_URL);
                aVar.f12578a = url;
                int i = this.retryTimeOut;
                if (i > 30000) {
                    i = 30000;
                }
                aVar.c(10000, i, -1);
                eka a2 = this.client.a(aVar.b());
                if (a2.f3725a == 200) {
                    z = true;
                }
                if (z) {
                    DirConfig dirConfig = this.dirConfig;
                    String config_code = this.configItem.getConfig_code();
                    if (config_code == null) {
                        Intrinsics.throwNpe();
                    }
                    Integer version = this.configItem.getVersion();
                    if (version == null) {
                        Intrinsics.throwNpe();
                    }
                    String filePath$default = IFilePath.DefaultImpls.filePath$default(dirConfig, config_code, version.intValue(), 0, "temp_file", 4, null);
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(filePath$default)));
                    byte[] invoke = a2.d.invoke();
                    if (invoke != null) {
                        buffer.write(invoke);
                    }
                    buffer.flush();
                    buffer.close();
                    return filePath$default;
                }
            }
        } catch (Exception e) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                taskStat2.onException(e);
            }
        }
        return null;
    }

    private final NetSourceDownCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (NetSourceDownCloudTask$logic$2.AnonymousClass1) this.logic$delegate.getValue();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudStepTask
    public String configId() {
        return String.valueOf(this.configItem.getConfig_code());
    }

    public final void enqueue(Callback<SourceDownRet> callback) {
        Intrinsics.checkParameterIsNotNull(callback, Constants.METHOD_CALLBACK);
        getLogic().enqueue(callback);
    }

    public final SourceDownRet execute() {
        return getLogic().execute();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudStepTask
    public SourceDownRet process() {
        Pair<Boolean, String> checkAndCopyFile = checkAndCopyFile(downloadFile());
        boolean booleanValue = checkAndCopyFile.component1().booleanValue();
        String component2 = checkAndCopyFile.component2();
        String config_code = this.configItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        Integer type = this.configItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int intValue = type.intValue();
        Integer version = this.configItem.getVersion();
        if (version == null) {
            Intrinsics.throwNpe();
        }
        return new SourceDownRet(booleanValue, component2, new ConfigData(config_code, intValue, version.intValue()));
    }

    public /* synthetic */ NetSourceDownCloudTask(DirConfig dirConfig, p6a p6a, TaskStat taskStat, UpdateConfigItem updateConfigItem, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dirConfig, p6a, (i2 & 4) != 0 ? null : taskStat, updateConfigItem, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? 30000 : i);
    }
}
