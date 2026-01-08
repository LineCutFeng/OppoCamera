package com.oplus.gallery.framework.abilities.ocloudsync;

import android.content.Context;
import com.google.common.annotations.VisibleForTesting;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatusType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B/\b\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u0007\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000ej\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/StatusType;", "", "", "generateKeyWithUserId", "getSPKey", "", "needIgnoreStatusFromCK", "toString", "key", "Ljava/lang/String;", "", IndexProtocol.CONFIG_DFT_VAL, "I", "cacheable", "Z", "keepOnLogout", "<init>", "(Ljava/lang/String;ILjava/lang/String;IZZ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ALBUM_SYNC", "MOBILE_DATA_SYNC", "SLIMMING", "PRIVATE_SAFE_CLOUD_SUPPORT", "SHARED_ALBUM", "SHARED_ALBUM_OFFLINE", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class StatusType extends Enum<StatusType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatusType[] $VALUES;
    @JvmField
    public final boolean cacheable;
    @JvmField
    public final int defaultValue;
    @JvmField
    public final boolean keepOnLogout;
    @JvmField
    public final String key;
    public static final StatusType ALBUM_SYNC = new StatusType("ALBUM_SYNC", 0, "key_sync_switch_state", 0, false, false, 12, null);
    public static final StatusType MOBILE_DATA_SYNC = new StatusType("MOBILE_DATA_SYNC", 1, "key_mobile_data_sync", 0, false, true, 4, null);
    public static final StatusType SLIMMING = new StatusType("SLIMMING", 2, "key_gallery_slimming", 0, false, true, 4, null);
    public static final StatusType PRIVATE_SAFE_CLOUD_SUPPORT = new StatusType("PRIVATE_SAFE_CLOUD_SUPPORT", 3, "private_safe_cloud", 0, false, false, 12, null);
    public static final StatusType SHARED_ALBUM = new StatusType("SHARED_ALBUM", 4, "atlas_key_gallery_share_atlas", 0, false, false, 12, null);
    public static final StatusType SHARED_ALBUM_OFFLINE = new StatusType("SHARED_ALBUM_OFFLINE", 5, "key_shared_album_off_shelf", 0, false, false, 12, null);
    public static final a Companion = new a();

    /* compiled from: StatusType.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: StatusType.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14170a;

        static {
            int[] iArr = new int[StatusType.values().length];
            try {
                iArr[StatusType.SLIMMING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StatusType.MOBILE_DATA_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14170a = iArr;
        }
    }

    private static final /* synthetic */ StatusType[] $values() {
        return new StatusType[]{ALBUM_SYNC, MOBILE_DATA_SYNC, SLIMMING, PRIVATE_SAFE_CLOUD_SUPPORT, SHARED_ALBUM, SHARED_ALBUM_OFFLINE};
    }

    static {
        StatusType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StatusType(@VisibleForTesting String str, int i, String str2, int i2, boolean z, boolean z2) {
        this.key = str2;
        this.defaultValue = i2;
        this.cacheable = z;
        this.keepOnLogout = z2;
    }

    private final String generateKeyWithUserId() {
        return this.key + AccountManager.f14172a.c().b();
    }

    public static EnumEntries<StatusType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final StatusType getWithKey(String str) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(str, "key");
        StatusType[] values = values();
        for (StatusType statusType : values) {
            if (Intrinsics.areEqual(statusType.key, str)) {
                return statusType;
            }
        }
        return null;
    }

    public static StatusType valueOf(String str) {
        return (StatusType) Enum.valueOf(StatusType.class, str);
    }

    public static StatusType[] values() {
        return (StatusType[]) $VALUES.clone();
    }

    public final String getSPKey() {
        if (!this.keepOnLogout || !AccountManager.f14172a.e()) {
            return this.key;
        }
        return generateKeyWithUserId();
    }

    public final boolean needIgnoreStatusFromCK() {
        int i = b.f14170a[ordinal()];
        Context context = null;
        if (i == 1) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            return r8j.a(context, "cloudSyncStatus", SLIMMING.getSPKey());
        } else if (i != 2) {
            return false;
        } else {
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            return r8j.a(context, "cloudSyncStatus", MOBILE_DATA_SYNC.getSPKey());
        }
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("StatusType{ key=");
        sb.append(getSPKey());
        sb.append(", cacheable=");
        return c21.b(sb, this.cacheable, " }");
    }

    public /* synthetic */ StatusType(String str, int i, String str2, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, (i3 & 4) != 0 ? true : z, (i3 & 8) != 0 ? false : z2);
    }
}
