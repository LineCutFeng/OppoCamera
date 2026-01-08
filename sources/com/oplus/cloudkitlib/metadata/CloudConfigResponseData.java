package com.oplus.cloudkitlib.metadata;

import android.net.Uri;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.u8b;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CloudConfigResponseData.kt */
/* loaded from: classes7.dex */
public final class CloudConfigResponseData {
    @SerializedName("resourceInfos")

    /* renamed from: a  reason: collision with root package name */
    private final List<ConfigData> f13277a;

    /* compiled from: CloudConfigResponseData.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/cloudkitlib/metadata/CloudConfigResponseData$ButtonAction;", "", "(Ljava/lang/String;I)V", "IGNORE", "PAGE_SETTING", "PAGE_CLOUD_SETTING", "PAGE_ALBUM", "OPEN_CLOUD_SYNC", "OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE", "OPEN_OPTIMIZE_STORAGE", "OPEN_MOBILE_SWITCH", "OPEN_ALL_ALBUM_SWITCH", "UPGRADE", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class ButtonAction extends Enum<ButtonAction> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonAction[] $VALUES;
        public static final ButtonAction IGNORE = new ButtonAction("IGNORE", 0);
        public static final ButtonAction PAGE_SETTING = new ButtonAction("PAGE_SETTING", 1);
        public static final ButtonAction PAGE_CLOUD_SETTING = new ButtonAction("PAGE_CLOUD_SETTING", 2);
        public static final ButtonAction PAGE_ALBUM = new ButtonAction("PAGE_ALBUM", 3);
        public static final ButtonAction OPEN_CLOUD_SYNC = new ButtonAction("OPEN_CLOUD_SYNC", 4);
        public static final ButtonAction OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE = new ButtonAction("OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE", 5);
        public static final ButtonAction OPEN_OPTIMIZE_STORAGE = new ButtonAction("OPEN_OPTIMIZE_STORAGE", 6);
        public static final ButtonAction OPEN_MOBILE_SWITCH = new ButtonAction("OPEN_MOBILE_SWITCH", 7);
        public static final ButtonAction OPEN_ALL_ALBUM_SWITCH = new ButtonAction("OPEN_ALL_ALBUM_SWITCH", 8);
        public static final ButtonAction UPGRADE = new ButtonAction("UPGRADE", 9);

        private static final /* synthetic */ ButtonAction[] $values() {
            return new ButtonAction[]{IGNORE, PAGE_SETTING, PAGE_CLOUD_SETTING, PAGE_ALBUM, OPEN_CLOUD_SYNC, OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE, OPEN_OPTIMIZE_STORAGE, OPEN_MOBILE_SWITCH, OPEN_ALL_ALBUM_SWITCH, UPGRADE};
        }

        static {
            ButtonAction[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ButtonAction(String str, int i) {
        }

        public static EnumEntries<ButtonAction> getEntries() {
            return $ENTRIES;
        }

        public static ButtonAction valueOf(String str) {
            return (ButtonAction) Enum.valueOf(ButtonAction.class, str);
        }

        public static ButtonAction[] values() {
            return (ButtonAction[]) $VALUES.clone();
        }
    }

    /* compiled from: CloudConfigResponseData.kt */
    /* loaded from: classes7.dex */
    public static final class ConfigData {
        @SerializedName("remindConfigId")

        /* renamed from: a  reason: collision with root package name */
        private final int f13278a;
        @SerializedName("content")
        private final String b;
        @SerializedName("remindCategory")
        private final RemindCategory c;
        @SerializedName("startTime")
        private final long d;
        @SerializedName("endTime")
        private final long e;
        @SerializedName("buttons")
        private List<a> f;
        @SerializedName("trackId")
        private final String g;

        /* compiled from: CloudConfigResponseData.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/cloudkitlib/metadata/CloudConfigResponseData$ConfigData$LinkType;", "", "(Ljava/lang/String;I)V", "WEB_VIEW", "BROWSER", "NATIVE", "FAST_APP", LanUtils.US.DOWNLOAD, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class LinkType extends Enum<LinkType> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ LinkType[] $VALUES;
            public static final LinkType WEB_VIEW = new LinkType("WEB_VIEW", 0);
            public static final LinkType BROWSER = new LinkType("BROWSER", 1);
            public static final LinkType NATIVE = new LinkType("NATIVE", 2);
            public static final LinkType FAST_APP = new LinkType("FAST_APP", 3);
            public static final LinkType DOWNLOAD = new LinkType(LanUtils.US.DOWNLOAD, 4);

            private static final /* synthetic */ LinkType[] $values() {
                return new LinkType[]{WEB_VIEW, BROWSER, NATIVE, FAST_APP, DOWNLOAD};
            }

            static {
                LinkType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private LinkType(String str, int i) {
            }

            public static EnumEntries<LinkType> getEntries() {
                return $ENTRIES;
            }

            public static LinkType valueOf(String str) {
                return (LinkType) Enum.valueOf(LinkType.class, str);
            }

            public static LinkType[] values() {
                return (LinkType[]) $VALUES.clone();
            }
        }

        /* compiled from: CloudConfigResponseData.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/cloudkitlib/metadata/CloudConfigResponseData$ConfigData$RemindCategory;", "", "(Ljava/lang/String;I)V", "SWITCH", "PAY", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class RemindCategory extends Enum<RemindCategory> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ RemindCategory[] $VALUES;
            public static final RemindCategory SWITCH = new RemindCategory("SWITCH", 0);
            public static final RemindCategory PAY = new RemindCategory("PAY", 1);

            private static final /* synthetic */ RemindCategory[] $values() {
                return new RemindCategory[]{SWITCH, PAY};
            }

            static {
                RemindCategory[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private RemindCategory(String str, int i) {
            }

            public static EnumEntries<RemindCategory> getEntries() {
                return $ENTRIES;
            }

            public static RemindCategory valueOf(String str) {
                return (RemindCategory) Enum.valueOf(RemindCategory.class, str);
            }

            public static RemindCategory[] values() {
                return (RemindCategory[]) $VALUES.clone();
            }
        }

        /* compiled from: CloudConfigResponseData.kt */
        /* loaded from: classes7.dex */
        public static final class a {
            @SerializedName("index")

            /* renamed from: a  reason: collision with root package name */
            private final int f13279a;
            @SerializedName("content")
            private final String b;
            @SerializedName("linkInfo")
            private final b c;

            public final ButtonAction a() {
                String queryParameter;
                ButtonAction buttonAction;
                Uri parse = Uri.parse(this.c.a());
                String uri = parse.toString();
                Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                if (!(StringsKt__StringsJVMKt.startsWith$default(uri, "oplus://gallery/router", false, 2, null))) {
                    parse = null;
                }
                if (parse == null || (queryParameter = parse.getQueryParameter("token")) == null) {
                    return null;
                }
                switch (queryParameter.hashCode()) {
                    case -1814357856:
                        if (queryParameter.equals("page_setting")) {
                            buttonAction = ButtonAction.PAGE_SETTING;
                            break;
                        } else {
                            return null;
                        }
                    case -1251834096:
                        if (queryParameter.equals("sw_auto_sync")) {
                            buttonAction = ButtonAction.OPEN_CLOUD_SYNC;
                            break;
                        } else {
                            return null;
                        }
                    case -1190396462:
                        if (queryParameter.equals("ignore")) {
                            buttonAction = ButtonAction.IGNORE;
                            break;
                        } else {
                            return null;
                        }
                    case -501210164:
                        if (queryParameter.equals("sw_mobile_data")) {
                            buttonAction = ButtonAction.OPEN_MOBILE_SWITCH;
                            break;
                        } else {
                            return null;
                        }
                    case -81813936:
                        if (queryParameter.equals("sw_auto_sync_and_optimize_storage")) {
                            buttonAction = ButtonAction.OPEN_AUTO_SYNC_AND_OPTIMIZE_STORAGE;
                            break;
                        } else {
                            return null;
                        }
                    case 101867791:
                        if (queryParameter.equals("page_half_screen_payment")) {
                            buttonAction = ButtonAction.UPGRADE;
                            break;
                        } else {
                            return null;
                        }
                    case 885038230:
                        if (queryParameter.equals("page_cloud_setting")) {
                            buttonAction = ButtonAction.PAGE_CLOUD_SETTING;
                            break;
                        } else {
                            return null;
                        }
                    case 1276197430:
                        if (queryParameter.equals("sw_all_album")) {
                            buttonAction = ButtonAction.OPEN_ALL_ALBUM_SWITCH;
                            break;
                        } else {
                            return null;
                        }
                    case 1536063380:
                        if (queryParameter.equals("sw_optimize_storage")) {
                            buttonAction = ButtonAction.OPEN_OPTIMIZE_STORAGE;
                            break;
                        } else {
                            return null;
                        }
                    case 1612963007:
                        if (queryParameter.equals("page_album")) {
                            buttonAction = ButtonAction.PAGE_ALBUM;
                            break;
                        } else {
                            return null;
                        }
                    default:
                        return null;
                }
                return buttonAction;
            }

            public final String b() {
                return this.b;
            }

            public final int c() {
                return this.f13279a;
            }

            public final b d() {
                return this.c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (this.f13279a == aVar.f13279a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.c.hashCode() + nl.b(this.b, Integer.hashCode(this.f13279a) * 31, 31);
            }

            public final String toString() {
                return "ButtonInfo(index=" + this.f13279a + ", content=" + this.b + ", linkInfo=" + this.c + ')';
            }
        }

        /* compiled from: CloudConfigResponseData.kt */
        /* loaded from: classes7.dex */
        public static final class b {
            @SerializedName("linkType")

            /* renamed from: a  reason: collision with root package name */
            private final LinkType f13280a;
            @SerializedName("jumpLink")
            private final String b;

            public final String a() {
                return this.b;
            }

            public final LinkType b() {
                return this.f13280a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                if (this.f13280a == bVar.f13280a && Intrinsics.areEqual(this.b, bVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f13280a.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("LinkInfo(linkType=");
                sb.append(this.f13280a);
                sb.append(", jumpLink=");
                return q15.a(sb, this.b, ')');
            }
        }

        public final List<a> a() {
            return this.f;
        }

        public final String b() {
            return this.b;
        }

        public final long c() {
            return this.e;
        }

        public final RemindCategory d() {
            return this.c;
        }

        public final int e() {
            return this.f13278a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigData)) {
                return false;
            }
            ConfigData configData = (ConfigData) obj;
            if (this.f13278a == configData.f13278a && Intrinsics.areEqual(this.b, configData.b) && this.c == configData.c && this.d == configData.d && this.e == configData.e && Intrinsics.areEqual(this.f, configData.f) && Intrinsics.areEqual(this.g, configData.g)) {
                return true;
            }
            return false;
        }

        public final long f() {
            return this.d;
        }

        public final String g() {
            return this.g;
        }

        public final void h(List<a> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f = list;
        }

        public final int hashCode() {
            int b2 = nl.b(this.b, Integer.hashCode(this.f13278a) * 31, 31);
            return this.g.hashCode() + ra3.a(this.f, u8b.a(this.e, u8b.a(this.d, (this.c.hashCode() + b2) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ConfigData(remindConfigId=");
            sb.append(this.f13278a);
            sb.append(", content=");
            sb.append(this.b);
            sb.append(", remindCategory=");
            sb.append(this.c);
            sb.append(", startTime=");
            sb.append(this.d);
            sb.append(", endTime=");
            sb.append(this.e);
            sb.append(", buttons=");
            sb.append(this.f);
            sb.append(", trackId=");
            return q15.a(sb, this.g, ')');
        }
    }

    public final List<ConfigData> a() {
        return this.f13277a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CloudConfigResponseData) && Intrinsics.areEqual(this.f13277a, ((CloudConfigResponseData) obj).f13277a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13277a.hashCode();
    }

    public final String toString() {
        return irl.a(new StringBuilder("CloudConfigResponseData(configDataList="), this.f13277a, ')');
    }
}
