package com.oplus.gallery.framework.abilities.sharealbum;

import com.oplus.aiunit.vision.e01;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumEnvironment.kt */
/* loaded from: classes9.dex */
public final class SharedAlbumEnvironment {

    /* renamed from: a  reason: collision with root package name */
    public static final EnvironmentParams f14239a = EnvironmentParams.RELEASE;

    /* compiled from: SharedAlbumEnvironment.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/sharealbum/SharedAlbumEnvironment$EnvironmentParams;", "", "dnsHost", "", "shareDefaultHost", "faqHost", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDnsHost", "()Ljava/lang/String;", "getFaqHost", "getShareDefaultHost", "RELEASE", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class EnvironmentParams extends Enum<EnvironmentParams> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnvironmentParams[] $VALUES;
        public static final EnvironmentParams RELEASE;
        private final String dnsHost;
        private final String faqHost;
        private final String shareDefaultHost;

        private static final /* synthetic */ EnvironmentParams[] $values() {
            return new EnvironmentParams[]{RELEASE};
        }

        static {
            String str;
            String str2;
            String str3;
            EnvironmentParams environmentParams = SharedAlbumEnvironment.f14239a;
            if (e01.b().a() != null) {
                Intrinsics.checkNotNull("https://httpdns.ocloud.heytapmobi.com");
                str = "https://httpdns.ocloud.heytapmobi.com";
            } else {
                str = "";
            }
            if (e01.b().a() != null) {
                Intrinsics.checkNotNull("https://share-cn01a.ocloud.heytapmobi.com");
                str2 = "https://share-cn01a.ocloud.heytapmobi.com";
            } else {
                str2 = "";
            }
            if (e01.b().a() != null) {
                Intrinsics.checkNotNull("https://i-cn01a.ocloud.heytapmobi.com");
                str3 = "https://i-cn01a.ocloud.heytapmobi.com";
            } else {
                str3 = "";
            }
            RELEASE = new EnvironmentParams("RELEASE", 0, str, str2, str3);
            EnvironmentParams[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EnvironmentParams(String str, int i, String str2, String str3, String str4) {
            this.dnsHost = str2;
            this.shareDefaultHost = str3;
            this.faqHost = str4;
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

        public final String getDnsHost() {
            return this.dnsHost;
        }

        public final String getFaqHost() {
            return this.faqHost;
        }

        public final String getShareDefaultHost() {
            return this.shareDefaultHost;
        }
    }
}
