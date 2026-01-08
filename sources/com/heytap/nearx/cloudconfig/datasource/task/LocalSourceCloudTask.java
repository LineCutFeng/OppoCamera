package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.api.Callback;
import com.heytap.nearx.cloudconfig.api.ICloudStepTask;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.LocalSourceCloudTask$logic$2;
import com.oplus.aiunit.vision.bd2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.File;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.BufferedSink;
import okio.BufferedSource;

/* compiled from: LocalSourceCloudTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018J\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u000e\u0010\r\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0002X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask;", "Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;", "Ljava/io/InputStream;", "Lcom/heytap/nearx/cloudconfig/datasource/task/SourceDownRet;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "inputStream", "publicKey", "", "newTrace", "Lkotlin/Function1;", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Ljava/io/InputStream;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "configId", "logic", "com/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask$logic$2$1", "getLogic", "()Lcom/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask$logic$2$1;", "logic$delegate", "Lkotlin/Lazy;", "checkAndCopyStream", "enqueue", "", Constants.METHOD_CALLBACK, "Lcom/heytap/nearx/cloudconfig/api/Callback;", "execute", "process", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class LocalSourceCloudTask implements ICloudStepTask<InputStream, SourceDownRet> {
    private String configId;
    private final DirConfig dirConfig;
    private final InputStream inputStream;
    private final Lazy logic$delegate;
    private final Function1<String, ConfigTrace> newTrace;
    private final String publicKey;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, com.heytap.nearx.cloudconfig.bean.ConfigTrace> */
    /* JADX WARN: Multi-variable type inference failed */
    public LocalSourceCloudTask(DirConfig dirConfig, InputStream inputStream, String str, Function1<? super String, ConfigTrace> function1) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "publicKey");
        Intrinsics.checkParameterIsNotNull(function1, "newTrace");
        this.dirConfig = dirConfig;
        this.inputStream = inputStream;
        this.publicKey = str;
        this.newTrace = function1;
        this.configId = "";
        this.logic$delegate = LazyKt.lazy(new LocalSourceCloudTask$logic$2(this));
    }

    private final ConfigTrace checkAndCopyStream(InputStream inputStream) {
        if (inputStream != null) {
            try {
                try {
                    BufferedSource buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSource(inputStream));
                    buffer.readShort();
                    buffer.readShort();
                    int readInt = buffer.readInt();
                    short readShort = buffer.readShort();
                    byte[] readByteArray = buffer.readByteArray((long) readShort);
                    int readInt2 = buffer.readInt();
                    byte readByte = buffer.readByte();
                    byte[] readByteArray2 = buffer.readByteArray((long) ((((readInt - 2) - readShort) - 4) - 1));
                    byte[] readByteArray3 = buffer.readByteArray();
                    buffer.close();
                    String str = new String(readByteArray, Charsets.UTF_8);
                    this.configId = str;
                    if (this.dirConfig.isAssetsHandled$com_heytap_nearx_cloudconfig(str, readInt2)) {
                        return null;
                    }
                    int configVersion$com_heytap_nearx_cloudconfig$default = DirConfig.configVersion$com_heytap_nearx_cloudconfig$default(this.dirConfig, this.configId, 0, 2, null);
                    String filePath$default = IFilePath.DefaultImpls.filePath$default(this.dirConfig, this.configId, configVersion$com_heytap_nearx_cloudconfig$default, readByte, null, 8, null);
                    if (configVersion$com_heytap_nearx_cloudconfig$default < readInt2 || !new File(filePath$default).exists()) {
                        String str2 = this.publicKey;
                        Intrinsics.checkParameterIsNotNull(readByteArray3, "data");
                        Intrinsics.checkParameterIsNotNull(readByteArray2, BuildHeader.SIGN);
                        Intrinsics.checkParameterIsNotNull(str2, "publicKey");
                        try {
                            PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bd2.d(str2)));
                            Signature instance = Signature.getInstance("SHA1withECDSA");
                            instance.initVerify(generatePublic);
                            instance.update(readByteArray3);
                            if (!instance.verify(readByteArray2)) {
                                return null;
                            }
                            String filePath$default2 = IFilePath.DefaultImpls.filePath$default(this.dirConfig, this.configId, readInt2, 0, "temp_config", 4, null);
                            BufferedSink buffer2 = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(new File(filePath$default2)));
                            buffer2.write(readByteArray3);
                            buffer2.flush();
                            buffer2.close();
                            ConfigTrace invoke = this.newTrace.invoke(this.configId);
                            ConfigTrace configTrace = invoke;
                            configTrace.setConfigType(readByte);
                            configTrace.setConfigVersion(readInt2);
                            configTrace.setConfigPath(filePath$default2);
                            configTrace.getDirConfig().markAssetsHandled$com_heytap_nearx_cloudconfig(configTrace.getConfigId(), readInt2);
                            return invoke;
                        } catch (Exception e) {
                            throw new RuntimeException("verify sign with ecdsa error", e);
                        }
                    } else {
                        ConfigTrace invoke2 = this.newTrace.invoke(this.configId);
                        invoke2.setConfigType(readByte);
                        invoke2.setConfigVersion(configVersion$com_heytap_nearx_cloudconfig$default);
                        invoke2.setConfigPath(filePath$default);
                        return null;
                    }
                } finally {
                    inputStream.close();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final LocalSourceCloudTask$logic$2.AnonymousClass1 getLogic() {
        return (LocalSourceCloudTask$logic$2.AnonymousClass1) this.logic$delegate.getValue();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudStepTask
    public String configId() {
        return this.configId;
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
        ConfigTrace checkAndCopyStream = checkAndCopyStream(this.inputStream);
        if (checkAndCopyStream == null) {
            return new SourceDownRet(false, "", null);
        }
        return new SourceDownRet(true, checkAndCopyStream.getConfigPath(), new ConfigData(checkAndCopyStream.getConfigId(), checkAndCopyStream.getConfigType(), checkAndCopyStream.getConfigVersion()));
    }

    public /* synthetic */ LocalSourceCloudTask(DirConfig dirConfig, InputStream inputStream, String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dirConfig, inputStream, (i & 4) != 0 ? "" : str, function1);
    }
}
