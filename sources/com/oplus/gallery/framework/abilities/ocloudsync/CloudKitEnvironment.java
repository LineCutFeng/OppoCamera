package com.oplus.gallery.framework.abilities.ocloudsync;

import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.oplus.aiunit.vision.e01;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudKitEnvironment.kt */
/* loaded from: classes9.dex */
public final class CloudKitEnvironment {

    /* renamed from: a  reason: collision with root package name */
    public static final EnvironmentParams f14167a = EnvironmentParams.RELEASE;

    /* compiled from: CloudKitEnvironment.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fj\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/CloudKitEnvironment$EnvironmentParams;", "", "appKey", "", "appSecretKey", "host", "cloudEnv", "Lcom/heytap/cloudkit/libcommon/config/CloudEnv;", "cloudLogLevel", "Lcom/heytap/cloudkit/libcommon/config/CloudLogLevel;", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/cloudkit/libcommon/config/CloudEnv;Lcom/heytap/cloudkit/libcommon/config/CloudLogLevel;)V", "getAppKey", "()Ljava/lang/String;", "getAppSecretKey", "getCloudEnv", "()Lcom/heytap/cloudkit/libcommon/config/CloudEnv;", "getCloudLogLevel", "()Lcom/heytap/cloudkit/libcommon/config/CloudLogLevel;", "getHost", "RELEASE", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class EnvironmentParams extends Enum<EnvironmentParams> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnvironmentParams[] $VALUES;
        public static final EnvironmentParams RELEASE;
        private final String appKey;
        private final String appSecretKey;
        private final CloudEnv cloudEnv;
        private final CloudLogLevel cloudLogLevel;
        private final String host;

        private static final /* synthetic */ EnvironmentParams[] $values() {
            return new EnvironmentParams[]{RELEASE};
        }

        static {
            String str;
            if (e01.b().a() != null) {
                str = "ocloud.heytapmobi.com";
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            RELEASE = new EnvironmentParams("RELEASE", 0, "64d5a49504ce4c8e90e92856aefceec2", "8ff5bdbebc28ddd8f4a04cdef7503a97a3b1167f301a55736f10762ed22d188d", str, CloudEnv.RELEASE, CloudLogLevel.LEVEL_NONE);
            EnvironmentParams[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EnvironmentParams(String str, int i, String str2, String str3, String str4, CloudEnv cloudEnv, CloudLogLevel cloudLogLevel) {
            this.appKey = str2;
            this.appSecretKey = str3;
            this.host = str4;
            this.cloudEnv = cloudEnv;
            this.cloudLogLevel = cloudLogLevel;
        }

        public static EnumEntries<EnvironmentParams> getEntries() {
            return $ENTRIES;
        }

        public static EnvironmentParams valueOf(String str) {
            return (EnvironmentParams) Enum.valueOf(EnvironmentParams.class, str);
        }

        public static EnvironmentParams[] values() {
            return (EnvironmentParams[]) $VALUES.clone();
        }

        public final String getAppKey() {
            return this.appKey;
        }

        public final String getAppSecretKey() {
            return this.appSecretKey;
        }

        public final CloudEnv getCloudEnv() {
            return this.cloudEnv;
        }

        public final CloudLogLevel getCloudLogLevel() {
            return this.cloudLogLevel;
        }

        public final String getHost() {
            return this.host;
        }
    }
}
