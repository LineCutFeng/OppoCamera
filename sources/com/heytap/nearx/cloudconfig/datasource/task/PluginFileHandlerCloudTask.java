package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.api.Callback;
import com.heytap.nearx.cloudconfig.api.ICloudStepTask;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.cloudconfig.bean.TapManifest;
import com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$logic$2;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.GzipSource;

/* compiled from: PluginFileHandlerCloudTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u0014\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"J\u0006\u0010#\u001a\u00020\u0003J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u0018H\u0002R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0002X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask;", "Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;", "Lcom/heytap/nearx/cloudconfig/datasource/task/SourceDownRet;", "Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/api/IFilePath;", "data", "stat", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "(Lcom/heytap/nearx/cloudconfig/api/IFilePath;Lcom/heytap/nearx/cloudconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/cloudconfig/stat/TaskStat;)V", "configItem", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "getConfigItem", "()Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "configItem$delegate", "Lkotlin/Lazy;", "isInitializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "logic", "com/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1", "getLogic", "()Lcom/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$1;", "logic$delegate", "configId", "", "configName", "convertTapManifest", BusinessConstants.AI_RECALL_RESOURCE_FILE, "Ljava/io/File;", "decompress", "inData", "enqueue", "", Constants.METHOD_CALLBACK, "Lcom/heytap/nearx/cloudconfig/api/Callback;", "execute", "onConfigure", "configFile", "process", "zipFileName", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class PluginFileHandlerCloudTask implements ICloudStepTask<SourceDownRet, TapManifest> {
    private final Lazy configItem$delegate;
    private final SourceDownRet data;
    private final IFilePath dirConfig;
    private AtomicBoolean isInitializing;
    private final Lazy logic$delegate;
    private final TaskStat stat;

    public PluginFileHandlerCloudTask(IFilePath iFilePath, SourceDownRet sourceDownRet, TaskStat taskStat) {
        Intrinsics.checkParameterIsNotNull(iFilePath, "dirConfig");
        Intrinsics.checkParameterIsNotNull(sourceDownRet, "data");
        this.dirConfig = iFilePath;
        this.data = sourceDownRet;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem$delegate = LazyKt.lazy(new Function0<ConfigData>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$configItem$2
            final /* synthetic */ PluginFileHandlerCloudTask this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ConfigData invoke() {
                ConfigData updateConfig = this.this$0.data.getUpdateConfig();
                if (updateConfig == null) {
                    Intrinsics.throwNpe();
                }
                return updateConfig;
            }
        });
        this.logic$delegate = LazyKt.lazy(new PluginFileHandlerCloudTask$logic$2(this));
    }

    private final String configName() {
        IFilePath iFilePath = this.dirConfig;
        return IFilePath.DefaultImpls.filePath$default(iFilePath, getConfigItem().getConfigId() + "_plugin_temp", getConfigItem().getConfigVersion(), 2, null, 8, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0181  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.heytap.nearx.cloudconfig.bean.TapManifest convertTapManifest(java.io.File r24) {
        /*
        // Method dump skipped, instructions count: 425
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask.convertTapManifest(java.io.File):com.heytap.nearx.cloudconfig.bean.TapManifest");
    }

    private final File decompress(SourceDownRet sourceDownRet) {
        File file = new File(configName());
        File file2 = new File(zipFileName());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (sourceDownRet.isDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, 2, null, 2, null);
            }
            if (this.isInitializing.compareAndSet(false, true) || !file.exists()) {
                try {
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file));
                    String tempConfigFile = sourceDownRet.getTempConfigFile();
                    if (tempConfigFile == null) {
                        Intrinsics.throwNpe();
                    }
                    GzipSource gzip = Okio_api_250Kt.toGzip(Okio_api_250Kt.toSource(new File(tempConfigFile)));
                    buffer.writeAll(gzip);
                    buffer.flush();
                    buffer.close();
                    gzip.close();
                    new File(sourceDownRet.getTempConfigFile()).delete();
                    if (UtilsKt.unzip(file, file2, this.stat)) {
                        file.delete();
                    }
                } catch (Exception e) {
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        taskStat2.onException(e);
                    }
                }
            } else {
                File file3 = new File(sourceDownRet.getTempConfigFile());
                if (file3.exists()) {
                    file3.delete();
                }
                return file;
            }
        }
        return file2;
    }

    private final ConfigData getConfigItem() {
        return (ConfigData) this.configItem$delegate.getValue();
    }

    private final PluginFileHandlerCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (PluginFileHandlerCloudTask$logic$2.AnonymousClass1) this.logic$delegate.getValue();
    }

    private final void onConfigure(File file) {
        TaskStat taskStat;
        if (file.exists()) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                TaskStat.setStep$default(taskStat2, 3, null, 2, null);
            }
            try {
                file.setWritable(true);
                this.isInitializing.set(false);
                if (file.canRead() && (taskStat = this.stat) != null) {
                    taskStat.setStep(4, file.getAbsolutePath());
                }
            } catch (SQLException e) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.onException(e);
                }
            }
        }
    }

    private final String zipFileName() {
        return IFilePath.DefaultImpls.filePath$default(this.dirConfig, getConfigItem().getConfigId(), getConfigItem().getConfigVersion(), 3, null, 8, null);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudStepTask
    public String configId() {
        return getConfigItem().getConfigId();
    }

    public final void enqueue(Callback<TapManifest> callback) {
        Intrinsics.checkParameterIsNotNull(callback, Constants.METHOD_CALLBACK);
        getLogic().enqueue(callback);
    }

    public final TapManifest execute() {
        return getLogic().execute();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudStepTask
    public TapManifest process() {
        File decompress = decompress(this.data);
        TapManifest convertTapManifest = convertTapManifest(decompress);
        if (!convertTapManifest.getPluginList().isEmpty()) {
            onConfigure(decompress);
        }
        return convertTapManifest;
    }

    public /* synthetic */ PluginFileHandlerCloudTask(IFilePath iFilePath, SourceDownRet sourceDownRet, TaskStat taskStat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iFilePath, sourceDownRet, (i & 4) != 0 ? null : taskStat);
    }
}
