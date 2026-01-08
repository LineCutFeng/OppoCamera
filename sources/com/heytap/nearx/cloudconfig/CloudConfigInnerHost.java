package com.heytap.nearx.cloudconfig;

import android.net.Uri;
import androidx.webkit.ProxyConfig;
import com.heytap.env.TestEnv;
import com.heytap.nearx.cloudconfig.api.AreaCode;
import com.heytap.nearx.cloudconfig.api.AreaHost;
import com.heytap.nearx.cloudconfig.api.IHardcodeSources;
import com.heytap.nearx.cloudconfig.env.AreaEnv;
import com.heytap.nearx.cloudconfig.impl.CountryCodeHandler;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.ydo;
import java.io.InputStream;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.Typography;

/* compiled from: CloudConfigInnerHost.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0002J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0002H\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigInnerHost;", "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", "", "httpsUri", AreaHostServiceKt.COUNTRY_CODE, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "getCDNHost", "host", "", "isHostAvailable", "isTest", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Ljava/io/InputStream;", "getHardcodeResource", "", "onAttach", "getConfigUpdateUrl", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configId", "Ljava/lang/String;", "currentCountryCode", "currentHost", "isHostAvailableFlag", "Z", "<init>", "()V", "Companion", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CloudConfigInnerHost implements AreaHost {
    private static final String CONFIG_GN_HOST;
    private static final String CONFIG_HOST;
    public static final Companion Companion = new Companion(null);
    private static final AreaHostEntity DEFAULT_ENTITY_CN;
    private static final AreaHostEntity DEFAULT_ENTITY_SEA;
    private static final String HARDCODE_ = "hardcode_";
    private CloudConfigCtrl cloudConfigCtrl;
    private final String configId = CONFIG_HOST;
    private volatile String currentCountryCode = "";
    private volatile String currentHost = "";
    private volatile boolean isHostAvailableFlag;

    /* compiled from: CloudConfigInnerHost.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigInnerHost$Companion;", "", "()V", "CONFIG_GN_HOST", "", "CONFIG_HOST", "DEFAULT_ENTITY_CN", "Lcom/heytap/nearx/cloudconfig/AreaHostEntity;", "DEFAULT_ENTITY_SEA", "HARDCODE_", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String host = AreaCode.CN.host();
        Intrinsics.checkExpressionValueIsNotNull(host, "AreaCode.CN.host()");
        AreaHostEntity areaHostEntity = new AreaHostEntity("CN", host, null, 0, 12, null);
        DEFAULT_ENTITY_CN = areaHostEntity;
        String host2 = AreaCode.SEA.host();
        Intrinsics.checkExpressionValueIsNotNull(host2, "AreaCode.SEA.host()");
        DEFAULT_ENTITY_SEA = new AreaHostEntity("SEA", host2, null, 0, 12, null);
        String str = "";
        Uri parse = Uri.parse(AreaEnv.configUrl(str));
        Intrinsics.checkExpressionValueIsNotNull(parse, "Uri.parse(AreaEnv.configUrl(\"\"))");
        String host3 = parse.getHost();
        if (host3 != null) {
            str = host3;
        }
        Intrinsics.checkExpressionValueIsNotNull(str, "Uri.parse(AreaEnv.configUrl(\"\")).host ?: \"\"");
        CONFIG_HOST = str;
        Uri parse2 = Uri.parse(AreaEnv.cnUrl());
        Intrinsics.checkExpressionValueIsNotNull(parse2, "Uri.parse(AreaEnv.cnUrl())");
        String host4 = parse2.getHost();
        if (host4 == null) {
            host4 = areaHostEntity.getHost();
        }
        Intrinsics.checkExpressionValueIsNotNull(host4, "Uri.parse(AreaEnv.cnUrl(… ?:DEFAULT_ENTITY_CN.host");
        CONFIG_GN_HOST = host4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getCDNHost(java.lang.String r14, com.heytap.nearx.cloudconfig.CloudConfigCtrl r15) {
        /*
        // Method dump skipped, instructions count: 325
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.CloudConfigInnerHost.getCDNHost(java.lang.String, com.heytap.nearx.cloudconfig.CloudConfigCtrl):java.lang.String");
    }

    private final InputStream getHardcodeResource(boolean z, j0c j0c) {
        String str = HARDCODE_ + this.configId;
        if (!z) {
            ClassLoader classLoader = DynamicAreaHost.class.getClassLoader();
            if (classLoader != null) {
                return classLoader.getResourceAsStream(str);
            }
        } else {
            try {
                return TestEnv.cloudConfigResource(str);
            } catch (Exception e) {
                j0c.i(DynamicAreaHost.TAG, "无可用hardcode 配置:" + str + ", " + e, null, new Object[0]);
            }
        }
        return null;
    }

    private final String httpsUri(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, ProxyConfig.MATCH_HTTP, false, 2, null)) {
            return str;
        }
        return lda.b("https://", str);
    }

    private final boolean isHostAvailable(String str) {
        InetAddress[] inetAddressArr;
        boolean z = false;
        LogUtils.i$default(LogUtils.INSTANCE, DynamicAreaHost.TAG, gc7.a(" 当前正在检查的host is  ", str, ' '), null, new Object[0], 4, null);
        try {
            inetAddressArr = InetAddress.getAllByName(str);
        } catch (Exception unused) {
            inetAddressArr = new InetAddress[0];
        }
        Intrinsics.checkExpressionValueIsNotNull(inetAddressArr, "addresses");
        if (inetAddressArr.length == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.heytap.nearx.cloudconfig.api.AreaHost
    public String getConfigUpdateUrl() {
        boolean z;
        j0c logger;
        CloudConfigCtrl cloudConfigCtrl = this.cloudConfigCtrl;
        if (cloudConfigCtrl != null) {
            String regionCode = cloudConfigCtrl.regionCode();
            if (regionCode == null || regionCode.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                regionCode = CountryCodeHandler.Companion.getCountryCode(cloudConfigCtrl.getContext(), cloudConfigCtrl.getLogger());
            }
            boolean isConnectNet = UtilsKt.isConnectNet(cloudConfigCtrl.getContext());
            if (cloudConfigCtrl.isNetworkAvailable() && isConnectNet && ((true ^ Intrinsics.areEqual(regionCode, this.currentCountryCode)) || !Const.INSTANCE.getURL_REGEX().matches(this.currentHost) || this.isHostAvailableFlag)) {
                this.currentCountryCode = regionCode;
                this.currentHost = getCDNHost(regionCode, cloudConfigCtrl);
            }
            CloudConfigCtrl cloudConfigCtrl2 = this.cloudConfigCtrl;
            if (!(cloudConfigCtrl2 == null || (logger = cloudConfigCtrl2.getLogger()) == null)) {
                StringBuilder sb = new StringBuilder(" 获取当前CDN域名为");
                ydo.a(sb, this.currentHost, "  当前国家为", regionCode, "    联网开关为");
                sb.append(cloudConfigCtrl.isNetworkAvailable());
                sb.append("  网络状况为 ");
                sb.append(isConnectNet);
                logger.f(DynamicAreaHost.TAG, sb.toString(), null, new Object[0]);
            }
        }
        return this.currentHost;
    }

    @Override // com.heytap.nearx.cloudconfig.api.AreaHost
    public void onAttach(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
        j0c logger = cloudConfigCtrl.getLogger();
        this.cloudConfigCtrl = cloudConfigCtrl;
        String regionCode = cloudConfigCtrl.regionCode();
        InputStream hardcodeResource = getHardcodeResource(cloudConfigCtrl.debuggable(), logger);
        if (hardcodeResource != null) {
            cloudConfigCtrl.appendHardcodeSource(new IHardcodeSources(ByteStreamsKt.readBytes(hardcodeResource), this, cloudConfigCtrl, logger) { // from class: com.heytap.nearx.cloudconfig.CloudConfigInnerHost$onAttach$$inlined$also$lambda$1
                final /* synthetic */ byte[] $byteArray;
                final /* synthetic */ CloudConfigCtrl $cloudConfig$inlined;
                final /* synthetic */ j0c $logger$inlined;
                final /* synthetic */ CloudConfigInnerHost this$0;

                {
                    this.$byteArray = r1;
                    this.this$0 = r2;
                    this.$cloudConfig$inlined = r3;
                    this.$logger$inlined = r4;
                }

                @Override // com.heytap.nearx.cloudconfig.api.IHardcodeSources
                public byte[] sourceBytes() {
                    byte[] bArr = this.$byteArray;
                    j0c j0c = this.$logger$inlined;
                    j0c.b(j0c, DynamicAreaHost.TAG, ">>>>> 复制内置域名服务[" + this.this$0.configId + "] <<<<<<", null, 12);
                    return bArr;
                }
            });
            hardcodeResource.close();
        }
        j0c.b(logger, DynamicAreaHost.TAG, gc7.a(">>>>> 初始化域名服务，默认国家码为： ", regionCode, Typography.less), null, 12);
    }
}
