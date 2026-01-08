package com.oplus.gallery.foundation.tracing.constant;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIEditTrackerConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/constant/AIEditGalleryError;", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "ERROR_DOWNLOAD_PREVIEW_BITMAP", "ERROR_ALGORITHM_OFFLINE", "ERROR_FUNCTION_BANNED", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class AIEditGalleryError extends Enum<AIEditGalleryError> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIEditGalleryError[] $VALUES;
    private final int code;
    private final String msg;
    public static final AIEditGalleryError ERROR_DOWNLOAD_PREVIEW_BITMAP = new AIEditGalleryError("ERROR_DOWNLOAD_PREVIEW_BITMAP", 0, 1, "download preview bitmap failed");
    public static final AIEditGalleryError ERROR_ALGORITHM_OFFLINE = new AIEditGalleryError("ERROR_ALGORITHM_OFFLINE", 1, 2, "current Algorithm has offline");
    public static final AIEditGalleryError ERROR_FUNCTION_BANNED = new AIEditGalleryError("ERROR_FUNCTION_BANNED", 2, 3, "current function has banned");

    private static final /* synthetic */ AIEditGalleryError[] $values() {
        return new AIEditGalleryError[]{ERROR_DOWNLOAD_PREVIEW_BITMAP, ERROR_ALGORITHM_OFFLINE, ERROR_FUNCTION_BANNED};
    }

    static {
        AIEditGalleryError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIEditGalleryError(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }

    public static EnumEntries<AIEditGalleryError> getEntries() {
        return $ENTRIES;
    }

    public static AIEditGalleryError valueOf(String str) {
        return (AIEditGalleryError) Enum.valueOf(AIEditGalleryError.class, str);
    }

    public static AIEditGalleryError[] values() {
        return (AIEditGalleryError[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }
}
