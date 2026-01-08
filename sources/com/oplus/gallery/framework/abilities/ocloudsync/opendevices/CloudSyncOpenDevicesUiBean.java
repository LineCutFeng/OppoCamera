package com.oplus.gallery.framework.abilities.ocloudsync.opendevices;

import com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudSyncOpenDevicesUiBean.kt */
/* loaded from: classes9.dex */
public class CloudSyncOpenDevicesUiBean {

    /* compiled from: CloudSyncOpenDevicesUiBean.kt */
    /* loaded from: classes9.dex */
    public static final class a extends CloudSyncOpenDevicesUiBean {

        /* renamed from: a  reason: collision with root package name */
        public final CloudSyncEmptyErrorUiBean f14196a;

        public a(CloudSyncEmptyErrorUiBean cloudSyncEmptyErrorUiBean) {
            Intrinsics.checkNotNullParameter(cloudSyncEmptyErrorUiBean, "emptyErrorUiBean");
            this.f14196a = cloudSyncEmptyErrorUiBean;
        }
    }

    /* compiled from: CloudSyncOpenDevicesUiBean.kt */
    /* loaded from: classes9.dex */
    public static final class b extends CloudSyncOpenDevicesUiBean {

        /* renamed from: a  reason: collision with root package name */
        public final List<SyncSwitchOpenDeviceInfo> f14197a;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends SyncSwitchOpenDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f14197a = list;
        }
    }

    /* compiled from: CloudSyncOpenDevicesUiBean.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/opendevices/CloudSyncOpenDevicesUiBean$CloudSyncEmptyErrorUiBean;", "", "titleId", "", "summaryId", "emptyPageIconAnimRes", "buttonTextId", "(Ljava/lang/String;IIIII)V", "getButtonTextId", "()I", "getEmptyPageIconAnimRes", "getSummaryId", "getTitleId", "NOT_NETWORK", "EMPTY", "ERROR", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class CloudSyncEmptyErrorUiBean extends Enum<CloudSyncEmptyErrorUiBean> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CloudSyncEmptyErrorUiBean[] $VALUES;
        public static final CloudSyncEmptyErrorUiBean EMPTY;
        public static final CloudSyncEmptyErrorUiBean ERROR;
        public static final CloudSyncEmptyErrorUiBean NOT_NETWORK;
        private final int buttonTextId;
        private final int emptyPageIconAnimRes;
        private final int summaryId;
        private final int titleId;

        private static final /* synthetic */ CloudSyncEmptyErrorUiBean[] $values() {
            return new CloudSyncEmptyErrorUiBean[]{NOT_NETWORK, EMPTY, ERROR};
        }

        static {
            int i = R$string.common_network_disconnected;
            int i2 = com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloud_sync_setting_retry;
            int i3 = R$raw.base_empty_view_network;
            int i4 = R$string.common_retry;
            NOT_NETWORK = new CloudSyncEmptyErrorUiBean("NOT_NETWORK", 0, i, i2, i3, i4);
            int i5 = com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloud_sync_setting_none_sync_device;
            int i6 = R$raw.base_empty_view_content;
            EMPTY = new CloudSyncEmptyErrorUiBean("EMPTY", 1, i5, -1, i6, -1);
            ERROR = new CloudSyncEmptyErrorUiBean("ERROR", 2, -1, com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloud_sync_setting_net_tips, i6, i4);
            CloudSyncEmptyErrorUiBean[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CloudSyncEmptyErrorUiBean(String str, int i, int i2, int i3, int i4, int i5) {
            this.titleId = i2;
            this.summaryId = i3;
            this.emptyPageIconAnimRes = i4;
            this.buttonTextId = i5;
        }

        public static EnumEntries<CloudSyncEmptyErrorUiBean> getEntries() {
            return $ENTRIES;
        }

        public static CloudSyncEmptyErrorUiBean valueOf(String str) {
            return (CloudSyncEmptyErrorUiBean) Enum.valueOf(CloudSyncEmptyErrorUiBean.class, str);
        }

        public static CloudSyncEmptyErrorUiBean[] values() {
            return (CloudSyncEmptyErrorUiBean[]) $VALUES.clone();
        }

        public final int getButtonTextId() {
            return this.buttonTextId;
        }

        public final int getEmptyPageIconAnimRes() {
            return this.emptyPageIconAnimRes;
        }

        public final int getSummaryId() {
            return this.summaryId;
        }

        public final int getTitleId() {
            return this.titleId;
        }

        public /* synthetic */ CloudSyncEmptyErrorUiBean(String str, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, (i6 & 8) != 0 ? -1 : i5);
        }
    }
}
