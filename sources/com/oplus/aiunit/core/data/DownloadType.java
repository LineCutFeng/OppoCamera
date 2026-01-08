package com.oplus.aiunit.core.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/core/data/DownloadType;", "", "(Ljava/lang/String;I)V", "DOWNLOAD_NONE", "DOWNLOAD_LOST", "DOWNLOAD_NEW", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DownloadType extends Enum<DownloadType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadType[] $VALUES;
    public static final DownloadType DOWNLOAD_NONE = new DownloadType("DOWNLOAD_NONE", 0);
    public static final DownloadType DOWNLOAD_LOST = new DownloadType("DOWNLOAD_LOST", 1);
    public static final DownloadType DOWNLOAD_NEW = new DownloadType("DOWNLOAD_NEW", 2);
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/core/data/DownloadType$Companion;", "", "()V", "find", "Lcom/oplus/aiunit/core/data/DownloadType;", "type", "", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DownloadType find(int i) {
            if (i != 0) {
                if (i == 1) {
                    return DownloadType.DOWNLOAD_LOST;
                }
                if (i == 2) {
                    return DownloadType.DOWNLOAD_NEW;
                }
            }
            return DownloadType.DOWNLOAD_NONE;
        }
    }

    private static final /* synthetic */ DownloadType[] $values() {
        return new DownloadType[]{DOWNLOAD_NONE, DOWNLOAD_LOST, DOWNLOAD_NEW};
    }

    static {
        DownloadType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DownloadType(String str, int i) {
    }

    @JvmStatic
    public static final DownloadType find(int i) {
        return Companion.find(i);
    }

    public static EnumEntries<DownloadType> getEntries() {
        return $ENTRIES;
    }

    public static DownloadType valueOf(String str) {
        return (DownloadType) Enum.valueOf(DownloadType.class, str);
    }

    public static DownloadType[] values() {
        return (DownloadType[]) $VALUES.clone();
    }
}
