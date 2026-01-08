package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.heytap.nearx.cloudconfig.util.ProcessProperties;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.zv7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DirConfig.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 k2\u00020\u0001:\u0001kBO\u0012\u0006\u0010\\\u001a\u00020[\u0012\b\b\u0002\u0010d\u001a\u00020c\u0012\u0006\u0010e\u001a\u00020\t\u0012\u0006\u0010f\u001a\u00020\t\u0012\u0006\u0010g\u001a\u00020\t\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^\u0012\u0006\u0010a\u001a\u00020\u0007\u0012\b\b\u0002\u0010h\u001a\u00020\t¢\u0006\u0004\bi\u0010jJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001a\u0010\u0010J!\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b \u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\"\u0010\u0017J'\u0010(\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J(\u0010*\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\tH\u0016J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+J\u0006\u0010.\u001a\u00020\u0004J\b\u0010/\u001a\u00020$H\u0002J$\u00103\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002022\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020$H\u0002J&\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00022\f\u00105\u001a\b\u0012\u0004\u0012\u00020,042\u0006\u00106\u001a\u00020$H\u0002J\u0018\u00108\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\tH\u0002J\u0010\u0010;\u001a\u00020\u00042\u0006\u00106\u001a\u00020$H\u0002J\u0016\u0010=\u001a\u00020\u0004*\u00020\t2\b\b\u0002\u0010<\u001a\u00020\tH\u0002R\u0014\u0010>\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010A\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010B\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010?R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001d\u0010N\u001a\u0004\u0018\u00010$8BX\u0002¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010MR\u001b\u0010Q\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\bO\u0010G\u001a\u0004\bP\u0010MR\u001b\u0010T\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\bR\u0010G\u001a\u0004\bS\u0010MR\u001b\u0010W\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\bU\u0010G\u001a\u0004\bV\u0010MR\u001b\u0010Z\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\bX\u0010G\u001a\u0004\bY\u0010MR\u0014\u0010\\\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u0004\u0018\u00010^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010a\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006l"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/heytap/nearx/cloudconfig/api/IFilePath;", "", "code", "", "setNetWorkChangeState", "getNetWorkChangeState", "", "getNetWorkChangeSettingState", "", "configId", "configVersion", "isAssetsHandled$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;I)Z", "isAssetsHandled", "markAssetsHandled$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;I)V", "markAssetsHandled", "productMaxVersion", "updateProductVersion$com_heytap_nearx_cloudconfig", "(I)V", "updateProductVersion", "productVersion$com_heytap_nearx_cloudconfig", "()I", "productVersion", "versionCode", "updateConfigVersion$com_heytap_nearx_cloudconfig", "updateConfigVersion", "defaultVersion", "configVersion$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;I)I", "dimen", "updateDimen$com_heytap_nearx_cloudconfig", "updateDimen", "dimen$com_heytap_nearx_cloudconfig", "configType", "Ljava/io/File;", "configFile", "clearConfig$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;ILjava/io/File;)V", "clearConfig", "endfix", "filePath", "", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "validateLocalConfigs", "clearOtherConditionsConfig", "createTempConfigDir", "type", "config", "Lkotlin/Pair;", "configInfo", "", "configList", BusinessConstants.AI_RECALL_RESOURCE_FILE, "validateConfig", "deleteConfig", "name", "clearSharePreferenceCache", "deleteFile", TriggerEvent.NOTIFICATION_TAG, "print", "configDirName", "Ljava/lang/String;", "conditionDirName", "databasePrefix", "sharePreferenceKey", "networkChangeState", "I", "Landroid/content/SharedPreferences;", "spConfig$delegate", "Lkotlin/Lazy;", "getSpConfig", "()Landroid/content/SharedPreferences;", "spConfig", "sharedPreferenceDir$delegate", "getSharedPreferenceDir", "()Ljava/io/File;", "sharedPreferenceDir", "configDir$delegate", "getConfigDir", "configDir", "conditionDir$delegate", "getConditionDir", "conditionDir", "fileConfigDir$delegate", "getFileConfigDir", "fileConfigDir", "tempConfigDir$delegate", "getTempConfigDir", "tempConfigDir", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "networkChangeUpdateSwitch", "Z", "Lcom/heytap/nearx/cloudconfig/Env;", "env", "productId", "configRootDir", "conditions", "processName", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/Env;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/j0c;ZLjava/lang/String;)V", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class DirConfig implements IFilePath {
    private static final String CONFIG_DEFAULT;
    private static final String DIMEN_KEY;
    private static final String DIR_DATABASE;
    private static final String DIR_FILE;
    private static final String DIR_TEMP;
    private static final String NEARX;
    private static final String PRODUCT_KEY;
    private static final String SHARED_PREF;
    private final Lazy conditionDir$delegate;
    private final String conditionDirName;
    private final Lazy configDir$delegate;
    private final String configDirName;
    private final Context context;
    private final String databasePrefix;
    private final Lazy fileConfigDir$delegate;
    private final j0c logger;
    private int networkChangeState;
    private final boolean networkChangeUpdateSwitch;
    private final String sharePreferenceKey;
    private final Lazy sharedPreferenceDir$delegate;
    private final Lazy spConfig$delegate;
    private final Lazy tempConfigDir$delegate;
    public static final Companion Companion = new Companion(null);
    private static final Regex REGEX = new Regex("^Nearx_[A-Za-z0-9_-]+@\\d+$");

    /* compiled from: DirConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DirConfig$Companion;", "", "()V", "CONFIG_DEFAULT", "", "DIMEN_KEY", "DIR_DATABASE", "DIR_FILE", "DIR_TEMP", "NEARX", "PRODUCT_KEY", "REGEX", "Lkotlin/text/Regex;", "SHARED_PREF", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DirConfig(Context context, Env env, String str, String str2, String str3, j0c j0c, boolean z, String str4) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(env, "env");
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(str2, "configRootDir");
        Intrinsics.checkParameterIsNotNull(str3, "conditions");
        Intrinsics.checkParameterIsNotNull(str4, "processName");
        this.context = context;
        this.logger = j0c;
        this.networkChangeUpdateSwitch = z;
        String str5 = NEARX + UtilsKt.md5(str3);
        this.conditionDirName = str5;
        this.networkChangeState = -1;
        str4 = !(str4.length() > 0) ? ProcessProperties.INSTANCE.getProcessName(context) : str4;
        LogUtils.d$default(LogUtils.INSTANCE, "DirConfig", lda.b("mProcessName :   ", str4), null, new Object[0], 4, null);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('_');
        sb.append(str4);
        sb.append(env.isDebug() ? "_test" : "");
        String sb2 = sb.toString();
        this.configDirName = sb2;
        this.databasePrefix = "Nearx_" + sb2 + '_' + str5 + '_';
        StringBuilder sb3 = new StringBuilder("CloudConfig@Nearx_");
        sb3.append(UtilsKt.md5(sb2));
        sb3.append('_');
        sb3.append(str5);
        this.sharePreferenceKey = sb3.toString();
        this.spConfig$delegate = LazyKt.lazy(new Function0<SharedPreferences>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$spConfig$2
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() {
                return this.this$0.context.getSharedPreferences(this.this$0.sharePreferenceKey, 0);
            }
        });
        this.sharedPreferenceDir$delegate = LazyKt.lazy(new Function0<File>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$sharedPreferenceDir$2
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                return new File(this.this$0.context.getDataDir(), "shared_prefs");
            }
        });
        this.configDir$delegate = LazyKt.lazy(new Function0<File>(this, str2) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$configDir$2
            final /* synthetic */ String $configRootDir;
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
                this.$configRootDir = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                if (!(this.$configRootDir.length() > 0)) {
                    return this.this$0.context.getDir(this.this$0.configDirName, 0);
                }
                File file = new File(this.$configRootDir + File.separator + this.this$0.configDirName);
                if (file.exists() || file.mkdirs()) {
                    return file;
                }
                DirConfig dirConfig = this.this$0;
                DirConfig.print$default(dirConfig, "create Dir[" + file + "] failed.., use Default Dir", null, 1, null);
                return this.this$0.context.getDir(this.this$0.configDirName, 0);
            }
        });
        this.conditionDir$delegate = LazyKt.lazy(new Function0<File>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$conditionDir$2
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                File file = new File(this.this$0.getConfigDir() + File.separator + this.this$0.conditionDirName);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.fileConfigDir$delegate = LazyKt.lazy(new Function0<File>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$fileConfigDir$2
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.this$0.getConditionDir());
                File file = new File(vdo.a(sb4, File.separator, "files"));
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.tempConfigDir$delegate = LazyKt.lazy(new Function0<File>(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$tempConfigDir$2
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.this$0.getConditionDir());
                File file = new File(vdo.a(sb4, File.separator, "temp"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                return file;
            }
        });
    }

    private final void clearSharePreferenceCache(String str) {
        SharedPreferences.Editor edit = this.context.getSharedPreferences(str, 0).edit();
        edit.clear();
        edit.commit();
    }

    private final Pair<String, Integer> configInfo(int i, File file) {
        String str;
        int i2;
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "config.name");
        if (i == 2 || i == 3) {
            str = "Nearx_";
        } else {
            str = this.databasePrefix;
        }
        int length = str.length();
        if (name != null) {
            String substring = name.substring(length);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            List list = StringsKt__StringsKt.split$default(substring, new String[]{"@"}, false, 0, 6, (Object) null);
            Object first = CollectionsKt.first((List<? extends Object>) list);
            Integer intOrNull = StringsKt.toIntOrNull((String) CollectionsKt.last((List<? extends Object>) list));
            if (intOrNull != null) {
                i2 = intOrNull.intValue();
            } else {
                i2 = 0;
            }
            return new Pair<>(first, Integer.valueOf(i2));
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public static /* synthetic */ int configVersion$com_heytap_nearx_cloudconfig$default(DirConfig dirConfig, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return dirConfig.configVersion$com_heytap_nearx_cloudconfig(str, i);
    }

    private final File createTempConfigDir() {
        StringBuilder sb = new StringBuilder();
        sb.append(getConditionDir());
        File file = new File(vdo.a(sb, File.separator, DIR_TEMP));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private final void deleteConfig(int i, File file) {
        if (i == 1) {
            this.context.deleteDatabase(file.getName());
        } else {
            file.delete();
        }
    }

    private final void deleteFile(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                Intrinsics.checkExpressionValueIsNotNull(file2, "it");
                deleteFile(file2);
            }
        }
        file.delete();
    }

    public final File getConditionDir() {
        return (File) this.conditionDir$delegate.getValue();
    }

    public final File getConfigDir() {
        return (File) this.configDir$delegate.getValue();
    }

    private final File getFileConfigDir() {
        return (File) this.fileConfigDir$delegate.getValue();
    }

    private final File getSharedPreferenceDir() {
        return (File) this.sharedPreferenceDir$delegate.getValue();
    }

    private final SharedPreferences getSpConfig() {
        return (SharedPreferences) this.spConfig$delegate.getValue();
    }

    private final File getTempConfigDir() {
        return (File) this.tempConfigDir$delegate.getValue();
    }

    private final void print(String str, String str2) {
        j0c j0c = this.logger;
        if (j0c != null) {
            j0c.b(j0c, str2, str, null, 12);
        }
    }

    public static /* synthetic */ void print$default(DirConfig dirConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "DirData";
        }
        dirConfig.print(str, str2);
    }

    private final void validateConfig(int i, List<ConfigData> list, File file) {
        Object obj;
        Pair<String, Integer> configInfo = configInfo(i, file);
        String component1 = configInfo.component1();
        int intValue = configInfo.component2().intValue();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((ConfigData) obj).getConfigId(), component1)) {
                break;
            }
        }
        ConfigData configData = (ConfigData) obj;
        if (configData == null) {
            list.add(new ConfigData(component1, i, intValue));
        } else if (configData.getConfigVersion() < intValue) {
            File file2 = new File(IFilePath.DefaultImpls.filePath$default(this, component1, configData.getConfigVersion(), i, null, 8, null));
            deleteConfig(i, file2);
            print$default(this, "delete old data source(" + i + "): " + file2, null, 1, null);
            list.add(0, new ConfigData(component1, i, intValue));
        } else {
            print$default(this, "delete old data source(" + i + "): " + configData, null, 1, null);
            deleteConfig(i, file);
        }
    }

    public final void clearConfig$com_heytap_nearx_cloudconfig(String str, int i, File file) {
        File[] listFiles;
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(file, "configFile");
        int i2 = 0;
        if (i != 1) {
            File parentFile = file.getParentFile();
            if (!(parentFile == null || (listFiles = parentFile.listFiles(new FilenameFilter(str) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$clearConfig$3
                final /* synthetic */ String $configId;

                {
                    this.$configId = r1;
                }

                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str2) {
                    Intrinsics.checkExpressionValueIsNotNull(str2, "name");
                    return new Regex(vdo.a(new StringBuilder("^Nearx_"), this.$configId, "@\\d+$")).matches(str2);
                }
            })) == null)) {
                int length = listFiles.length;
                while (i2 < length) {
                    File file2 = listFiles[i2];
                    file2.delete();
                    print$default(this, "delete old data source(" + i + "): " + file2, null, 1, null);
                    i2++;
                }
            }
        } else {
            String[] databaseList = this.context.databaseList();
            Intrinsics.checkExpressionValueIsNotNull(databaseList, "context.databaseList()");
            ArrayList<String> arrayList = new ArrayList();
            int length2 = databaseList.length;
            while (i2 < length2) {
                String str2 = databaseList[i2];
                Intrinsics.checkExpressionValueIsNotNull(str2, "name");
                if (new Regex(o58.a(new StringBuilder("^"), this.databasePrefix, str, "@\\d+$")).matches(str2)) {
                    arrayList.add(str2);
                }
                i2++;
            }
            for (String str3 : arrayList) {
                this.context.deleteDatabase(str3);
                print$default(this, "delete old data source(" + i + "): " + str3, null, 1, null);
            }
        }
        getSpConfig().edit().remove(str).apply();
    }

    public final void clearOtherConditionsConfig() {
        File[] listFiles;
        boolean z;
        File[] listFiles2 = getConfigDir().listFiles();
        Intrinsics.checkExpressionValueIsNotNull(listFiles2, "configDir.listFiles()");
        ArrayList arrayList = new ArrayList();
        int length = listFiles2.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            File file = listFiles2[i];
            Intrinsics.checkExpressionValueIsNotNull(file, "it");
            String name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
            if (!(StringsKt__StringsJVMKt.startsWith$default(name, NEARX, false, 2, null)) || !(!Intrinsics.areEqual(file.getName(), this.conditionDirName))) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(file);
            }
            i++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file2 = (File) it.next();
            print$default(this, zv7.a("delete other conditions file source: ", file2), null, 1, null);
            Intrinsics.checkExpressionValueIsNotNull(file2, "it");
            deleteFile(file2);
        }
        String[] databaseList = this.context.databaseList();
        Intrinsics.checkExpressionValueIsNotNull(databaseList, "context.databaseList()");
        ArrayList arrayList2 = new ArrayList();
        for (String str : databaseList) {
            Intrinsics.checkExpressionValueIsNotNull(str, "name");
            if (!new Regex(vdo.a(new StringBuilder("Nearx_"), this.configDirName, "_\\S+@\\d+$")).matches(str) || new Regex(vdo.a(new StringBuilder("^"), this.databasePrefix, "\\S+@\\d+$")).matches(str)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList2.add(str);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            print$default(this, lda.b("delete other conditions data source: ", str2), null, 1, null);
            this.context.deleteDatabase(str2);
        }
        File sharedPreferenceDir = getSharedPreferenceDir();
        if (!(sharedPreferenceDir == null || (listFiles = sharedPreferenceDir.listFiles(new FilenameFilter(this) { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$clearOtherConditionsConfig$5
            final /* synthetic */ DirConfig this$0;

            {
                this.this$0 = r1;
            }

            @Override // java.io.FilenameFilter
            public final boolean accept(File file3, String str3) {
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                if (StringsKt__StringsJVMKt.startsWith$default(str3, "CloudConfig@Nearx_" + UtilsKt.md5(this.this$0.configDirName) + '_', false, 2, null)) {
                    if (!Intrinsics.areEqual(str3, this.this$0.sharePreferenceKey + ".xml")) {
                        return true;
                    }
                }
                return false;
            }
        })) == null)) {
            for (File file3 : listFiles) {
                print$default(this, zv7.a("delete other conditions sharedPreference: ", file3), null, 1, null);
                Intrinsics.checkExpressionValueIsNotNull(file3, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                clearSharePreferenceCache(FilesKt.getNameWithoutExtension(file3));
                file3.delete();
            }
        }
    }

    public final int configVersion$com_heytap_nearx_cloudconfig(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        return getSpConfig().getInt(str, i);
    }

    public final int dimen$com_heytap_nearx_cloudconfig() {
        return getSpConfig().getInt(DIMEN_KEY, 0);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IFilePath
    public String filePath(String str, int i, int i2, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(str2, "endfix");
        String str3 = str + '@' + i;
        if (i2 == 1) {
            File databasePath = this.context.getDatabasePath(this.databasePrefix + str3);
            Intrinsics.checkExpressionValueIsNotNull(databasePath, "context.getDatabasePath(…tabasePrefix$filePrefix\")");
            String absolutePath = databasePath.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "context.getDatabasePath(…filePrefix\").absolutePath");
            return absolutePath;
        } else if (i2 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append(getFileConfigDir());
            return o58.a(sb, File.separator, "Nearx_", str3);
        } else if (i2 != 3) {
            return createTempConfigDir() + File.separator + "Nearx_" + str3 + '_' + UUID.randomUUID() + '_' + str2;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getFileConfigDir());
            String str4 = File.separator;
            return fu.a(sb2, str4, str4, "Nearx_", str3);
        }
    }

    public final boolean getNetWorkChangeSettingState() {
        return this.networkChangeUpdateSwitch;
    }

    public final int getNetWorkChangeState() {
        return this.networkChangeState;
    }

    public final boolean isAssetsHandled$com_heytap_nearx_cloudconfig(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        SharedPreferences spConfig = getSpConfig();
        return spConfig.getBoolean(str + '_' + i, false);
    }

    public final void markAssetsHandled$com_heytap_nearx_cloudconfig(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        SharedPreferences.Editor edit = getSpConfig().edit();
        edit.putBoolean(str + '_' + i, true).apply();
    }

    public final int productVersion$com_heytap_nearx_cloudconfig() {
        return getSpConfig().getInt(PRODUCT_KEY, 0);
    }

    public final void setNetWorkChangeState(int i) {
        this.networkChangeState = i;
    }

    public final void updateConfigVersion$com_heytap_nearx_cloudconfig(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        getSpConfig().edit().putInt(str, i).apply();
    }

    public final void updateDimen$com_heytap_nearx_cloudconfig(int i) {
        getSpConfig().edit().putInt(DIMEN_KEY, i).apply();
    }

    public final void updateProductVersion$com_heytap_nearx_cloudconfig(int i) {
        getSpConfig().edit().putInt(PRODUCT_KEY, i).apply();
        print("update product version. {ProductVersion -> " + i + '}', "DataSource");
    }

    public final List<ConfigData> validateLocalConfigs() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        File[] listFiles = getFileConfigDir().listFiles(DirConfig$validateLocalConfigs$1.INSTANCE);
        if (listFiles != null) {
            for (File file : listFiles) {
                print$default(this, zv7.a(">> local cached fileConfig is ", file), null, 1, null);
                Intrinsics.checkExpressionValueIsNotNull(file, "config");
                if (file.isFile()) {
                    validateConfig(2, copyOnWriteArrayList, file);
                } else {
                    validateConfig(3, copyOnWriteArrayList, file);
                }
            }
        }
        String[] databaseList = this.context.databaseList();
        Intrinsics.checkExpressionValueIsNotNull(databaseList, "context.databaseList()");
        ArrayList<String> arrayList = new ArrayList();
        for (String str : databaseList) {
            Intrinsics.checkExpressionValueIsNotNull(str, "name");
            if (new Regex(vdo.a(new StringBuilder("^"), this.databasePrefix, "\\S+@\\d+$")).matches(str)) {
                arrayList.add(str);
            }
        }
        for (String str2 : arrayList) {
            print$default(this, gc7.a(">> find local config database is [", str2, ']'), null, 1, null);
            validateConfig(1, copyOnWriteArrayList, new File(str2));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (hashSet.add(((ConfigData) obj).getConfigId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public /* synthetic */ DirConfig(Context context, Env env, String str, String str2, String str3, j0c j0c, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? Env.TEST : env, str, str2, str3, (i & 32) != 0 ? null : j0c, z, (i & 128) != 0 ? "" : str4);
    }
}
