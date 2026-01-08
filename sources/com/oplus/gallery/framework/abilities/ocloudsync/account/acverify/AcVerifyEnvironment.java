package com.oplus.gallery.framework.abilities.ocloudsync.account.acverify;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AcVerifyEnvironment.kt */
/* loaded from: classes9.dex */
public final class AcVerifyEnvironment {

    /* renamed from: a  reason: collision with root package name */
    public static final EnvironmentParams f14179a;

    /* compiled from: AcVerifyEnvironment.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nj\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/account/acverify/AcVerifyEnvironment$EnvironmentParams;", "", "appId", "", "appKey", "appSecretKey", EventType.EventAssociationExtra.BUSINESS_ID, "engineBusinessId", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getAppKey", "getAppSecretKey", "getBusinessId", "getEngineBusinessId", "TEST", "RELEASE", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class EnvironmentParams extends Enum<EnvironmentParams> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnvironmentParams[] $VALUES;
        private final String appId;
        private final String appKey;
        private final String appSecretKey;
        private final String businessId;
        private final String engineBusinessId;
        public static final EnvironmentParams TEST = new EnvironmentParams("TEST", 0, "12017249", "e7da81322178423aa250a858f6d75104", "04be36d43c244d4d8e1845238afb2c5c", "b07644c513e2425084e0f88252b71191", "PBg9EZbm2icM1Dp1bShR");
        public static final EnvironmentParams RELEASE = new EnvironmentParams("RELEASE", 1, "30252509", "4f3cf53492e7439d94b2cb50e2b77e4e", "b55679b1401847af8370678be814bfbb", "e747e197b63546ccbc88f7841f52deeb", "CFiD6y9JgMC7bAmG8sWt");

        private static final /* synthetic */ EnvironmentParams[] $values() {
            return new EnvironmentParams[]{TEST, RELEASE};
        }

        static {
            EnvironmentParams[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EnvironmentParams(String str, int i, String str2, String str3, String str4, String str5, String str6) {
            this.appId = str2;
            this.appKey = str3;
            this.appSecretKey = str4;
            this.businessId = str5;
            this.engineBusinessId = str6;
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

        public final String getAppId() {
            return this.appId;
        }

        public final String getAppKey() {
            return this.appKey;
        }

        public final String getAppSecretKey() {
            return this.appSecretKey;
        }

        public final String getBusinessId() {
            return this.businessId;
        }

        public final String getEngineBusinessId() {
            return this.engineBusinessId;
        }
    }

    static {
        EnvironmentParams environmentParams;
        if (AccountManager.i) {
            environmentParams = EnvironmentParams.TEST;
        } else {
            environmentParams = EnvironmentParams.RELEASE;
        }
        f14179a = environmentParams;
    }
}
