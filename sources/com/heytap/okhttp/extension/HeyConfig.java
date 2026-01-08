package com.heytap.okhttp.extension;

import android.content.Context;
import android.net.SSLSessionCache;
import com.heytap.baselib.cloudctrl.database.AreaCode;
import com.heytap.common.LogLevel;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.oplus.aiunit.vision.aq5;
import com.oplus.aiunit.vision.c51;
import com.oplus.aiunit.vision.ig5;
import com.oplus.aiunit.vision.ija;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.k1a;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.sp0;
import com.oplus.aiunit.vision.xp0;
import com.oplus.aiunit.vision.yoa;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* loaded from: classes6.dex */
public class HeyConfig {
    public final Boolean allUseGlsbKey;
    public final ApiEnv apiEnv;
    public final String appId;
    public final c51 appTraceConfig;
    public final String builderNum;
    public final String channelId;
    public final String cloudProductId;
    public final String cloudRegion;
    public final Context context;
    public final String defUserAgent;
    public final ig5 detectListener;
    public final aq5 dnsTimeConfig;
    public final Boolean enableCollector;
    public final Boolean enableNetDetect;
    public final Boolean enableQuic;
    public final sp0 extDnsConf;
    public final String heyTapId;
    public final HttpDnsConfig httpDnsConfig;
    public final ija iPv6Config;
    public final j0c.a logHook;
    public final LogLevel logLevel;
    public final SSLSessionCache sslSessionCache;
    public final File sslSessionCachePath;
    public final int sslStrategy;
    public final k1a statConfig;
    public final ExecutorService threadPool;
    public final yoa unexpectedCallback;

    /* renamed from: com.heytap.okhttp.extension.HeyConfig$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode;

        static {
            int[] iArr = new int[AreaCode.values().length];
            $SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode = iArr;
            try {
                iArr[AreaCode.EU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode[AreaCode.SA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode[AreaCode.SEA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode[AreaCode.CN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class Builder {
        Boolean allUseGlsbKey;
        aq5 dnsTimeConfig;
        Boolean enableNetDetect;
        Boolean enableQuic;
        String appId = "";
        ApiEnv apiEnv = ApiEnv.RELEASE;
        LogLevel logLevel = LogLevel.LEVEL_WARNING;
        String cloudConfigProductId = "";
        String cloudConfigRegion = "";
        HttpDnsConfig httpDnsConfig = new HttpDnsConfig(false);
        sp0 allnetDnsConf = new sp0(false, "", "", "", (xp0) null);
        ija iPv6Config = new ija();
        c51 appTraceConfig = new c51();
        k1a statConfig = new k1a(true, 4);
        yoa unexpectedCallback = null;
        String defUserAgent = null;
        SSLSessionCache sslSessionCache = null;
        File sslSessionCachePath = null;
        j0c.a logHook = null;
        String heyTapId = null;
        ExecutorService threadPool = null;
        String channelId = "";
        String buildNumber = "";
        ig5 detectListener = null;
        Boolean enableCollector = Boolean.TRUE;
        int sslStrategy = 0;

        public Builder() {
            Boolean bool = Boolean.FALSE;
            this.enableNetDetect = bool;
            this.enableQuic = bool;
            this.allUseGlsbKey = bool;
        }

        private void checkConfig() {
            ija ija = this.iPv6Config;
            long j = ija.b;
            if (j != 0) {
                String l = Long.toString(j);
                ija.getClass();
                Intrinsics.checkNotNullParameter(l, "<set-?>");
                ija.e = l;
            }
            if (this.cloudConfigProductId.isEmpty() || this.iPv6Config.e.isEmpty()) {
                this.iPv6Config.f5519a = false;
            }
            c51 c51 = this.appTraceConfig;
            long j2 = c51.b;
            if (j2 != 0) {
                String l2 = Long.toString(j2);
                c51.getClass();
                Intrinsics.checkNotNullParameter(l2, "<set-?>");
                c51.c = l2;
            }
            if (this.cloudConfigProductId.isEmpty() || this.appTraceConfig.c.isEmpty()) {
                this.appTraceConfig.f2649a = false;
            }
            if (this.cloudConfigProductId.isEmpty() && this.enableNetDetect.booleanValue()) {
                this.enableNetDetect = Boolean.FALSE;
            }
            if ((this.httpDnsConfig.getEnableHttpDns() || this.allnetDnsConf.f10027a) && this.httpDnsConfig.getRegion().isEmpty()) {
                throw new IllegalArgumentException("you should set region code when enable httpDns");
            }
        }

        private com.heytap.nearx.cloudconfig.api.AreaCode toAreaCode(AreaCode areaCode) {
            int i = AnonymousClass1.$SwitchMap$com$heytap$baselib$cloudctrl$database$AreaCode[areaCode.ordinal()];
            if (i == 1) {
                return com.heytap.nearx.cloudconfig.api.AreaCode.EU;
            }
            if (i == 2) {
                return com.heytap.nearx.cloudconfig.api.AreaCode.SA;
            }
            if (i != 3) {
                return com.heytap.nearx.cloudconfig.api.AreaCode.CN;
            }
            return com.heytap.nearx.cloudconfig.api.AreaCode.SEA;
        }

        public Builder allUseGlsbKey(boolean z) {
            this.allUseGlsbKey = Boolean.valueOf(z);
            return this;
        }

        public HeyConfig build(Context context) {
            checkConfig();
            return new HeyConfig(this, context, null);
        }

        public Builder defaultUserAgent(String str) {
            this.defUserAgent = str;
            return this;
        }

        public Builder enableAppTrace(Boolean bool) {
            this.appTraceConfig.f2649a = bool.booleanValue();
            return this;
        }

        public Builder enableCollector(boolean z) {
            this.enableCollector = Boolean.valueOf(z);
            return this;
        }

        public Builder enableIPv6(Boolean bool) {
            this.iPv6Config.f5519a = bool.booleanValue();
            return this;
        }

        public Builder enableNetDetect(Boolean bool) {
            this.enableNetDetect = bool;
            return this;
        }

        public Builder enableQuic(boolean z) {
            this.enableQuic = Boolean.valueOf(z);
            return this;
        }

        public ApiEnv getEnv() {
            return this.apiEnv;
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setBuildNumber(String str) {
            this.buildNumber = str;
            return this;
        }

        public Builder setChannelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder setCloudConfig(String str) {
            this.cloudConfigProductId = str;
            return this;
        }

        public Builder setCloudConfigRegion(String str) {
            this.cloudConfigRegion = str;
            return this;
        }

        public Builder setEnv(ApiEnv apiEnv) {
            this.apiEnv = apiEnv;
            return this;
        }

        public Builder setHeyTapId(String str) {
            this.heyTapId = str;
            return this;
        }

        public Builder setLogHook(j0c.a aVar) {
            this.logHook = aVar;
            return this;
        }

        public Builder setLogLevel(LogLevel logLevel) {
            this.logLevel = logLevel;
            return this;
        }

        public Builder setNetworkDetectListener(ig5 ig5) {
            this.detectListener = ig5;
            return this;
        }

        public Builder setRegionAndVersion(String str, String str2) {
            this.httpDnsConfig = new HttpDnsConfig(true, str, str2, true);
            return this;
        }

        public Builder setSSLSessionCache(SSLSessionCache sSLSessionCache) {
            this.sslSessionCache = sSLSessionCache;
            return this;
        }

        public Builder setSSLSessionCachePath(File file) {
            this.sslSessionCachePath = file;
            return this;
        }

        public Builder setSslStrategy(int i) {
            this.sslStrategy = i;
            return this;
        }

        public Builder setThreadPool(ExecutorService executorService) {
            this.threadPool = executorService;
            return this;
        }

        public Builder setUnexpectedCallback(yoa yoa) {
            this.unexpectedCallback = yoa;
            return this;
        }

        public OkHttpClient.Builder toClientBuilder(Context context) {
            return new OkHttpClient.Builder().config(new HeyConfig(this, context.getApplicationContext(), null));
        }

        public Builder useAppTrace(c51 c51) {
            this.appTraceConfig = c51;
            return this;
        }

        public Builder useConscryptPlatform() {
            System.setProperty("taphttp.platform", "conscrypt");
            return this;
        }

        public Builder useExtDns(sp0 sp0) {
            this.allnetDnsConf = sp0;
            return this;
        }

        public Builder useHttpDns(HttpDnsConfig httpDnsConfig) {
            this.httpDnsConfig = httpDnsConfig;
            return this;
        }

        public Builder useHttpStat(k1a k1a) {
            this.statConfig = k1a;
            return this;
        }

        public Builder useIPv6Switch(ija ija) {
            this.iPv6Config = ija;
            return this;
        }

        @Deprecated
        public Builder setCloudConfig(Long l, com.heytap.nearx.cloudconfig.api.AreaCode areaCode) {
            return setCloudConfig(l.toString());
        }

        @Deprecated
        public Builder setCloudConfig(long j, AreaCode areaCode) {
            return setCloudConfig(Long.valueOf(j), toAreaCode(areaCode));
        }

        public Builder dnsTimeConfig(aq5 aq5) {
            return this;
        }
    }

    public /* synthetic */ HeyConfig(Builder builder, Context context, AnonymousClass1 r3) {
        this(builder, context);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HeyConfig)) {
            return super.equals(obj);
        }
        HeyConfig heyConfig = (HeyConfig) obj;
        if (!heyConfig.apiEnv.equals(this.apiEnv) || !heyConfig.logLevel.equals(this.logLevel) || !heyConfig.httpDnsConfig.equals(this.httpDnsConfig) || !heyConfig.appTraceConfig.equals(this.appTraceConfig) || !heyConfig.extDnsConf.equals(this.extDnsConf) || !heyConfig.iPv6Config.equals(this.iPv6Config) || !heyConfig.appId.equals(this.appId)) {
            return false;
        }
        return true;
    }

    public SSLSessionCache getSslSessionCache() {
        return this.sslSessionCache;
    }

    public File getSslSessionCachePath() {
        return this.sslSessionCachePath;
    }

    public int getSslStrategy() {
        return this.sslStrategy;
    }

    public int hashCode() {
        int i;
        int hashCode = this.apiEnv.hashCode();
        int hashCode2 = (this.logLevel.hashCode() + nl.b(this.appId, (hashCode + (super.hashCode() * 31)) * 31, 31)) * 31;
        j0c.a aVar = this.logHook;
        if (aVar != null) {
            i = aVar.hashCode();
        } else {
            i = 0;
        }
        int hashCode3 = this.httpDnsConfig.hashCode();
        int hashCode4 = Long.valueOf(this.cloudProductId).hashCode();
        int hashCode5 = Long.valueOf(this.cloudRegion).hashCode();
        int hashCode6 = this.extDnsConf.hashCode();
        int hashCode7 = this.iPv6Config.hashCode();
        return this.appTraceConfig.hashCode() + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + i) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "appId=" + this.appId + ",apiEnv:" + this.apiEnv + ",logLevel:" + this.logLevel + ",cloudProudctId:" + this.cloudProductId + ",cloudRegion:" + this.cloudRegion + ",httpDnsConfig:" + this.httpDnsConfig + ",extDns:" + this.extDnsConf + ",ipv6:" + this.iPv6Config + ",apptrace:" + this.appTraceConfig + ",enableQuic:" + this.enableQuic;
    }

    private HeyConfig() {
        this(new Builder());
    }

    private HeyConfig(Builder builder) {
        this(builder, null);
    }

    private HeyConfig(Builder builder, Context context) {
        this.context = context;
        this.appId = builder.appId;
        this.apiEnv = builder.apiEnv;
        this.logLevel = builder.logLevel;
        this.cloudProductId = builder.cloudConfigProductId;
        this.cloudRegion = builder.cloudConfigRegion;
        this.httpDnsConfig = builder.httpDnsConfig;
        this.extDnsConf = builder.allnetDnsConf;
        this.iPv6Config = builder.iPv6Config;
        this.appTraceConfig = builder.appTraceConfig;
        this.statConfig = builder.statConfig;
        this.unexpectedCallback = builder.unexpectedCallback;
        this.defUserAgent = builder.defUserAgent;
        this.sslSessionCache = builder.sslSessionCache;
        this.sslSessionCachePath = builder.sslSessionCachePath;
        this.logHook = builder.logHook;
        this.heyTapId = builder.heyTapId;
        this.threadPool = builder.threadPool;
        this.channelId = builder.channelId;
        this.builderNum = builder.buildNumber;
        this.detectListener = builder.detectListener;
        this.enableNetDetect = builder.enableNetDetect;
        this.enableQuic = builder.enableQuic;
        this.enableCollector = builder.enableCollector;
        this.sslStrategy = builder.sslStrategy;
        this.allUseGlsbKey = builder.allUseGlsbKey;
    }
}
