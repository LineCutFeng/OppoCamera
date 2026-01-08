package com.oplus.gallery.photoeditor.editingvvm.aicomposition.track;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiCompositionTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/track/AiCompositionGalleryError;", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "ERROR_ALGORITHM_OFFLINE", "ERROR_FUNCTION_BANNED", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AiCompositionGalleryError extends Enum<AiCompositionGalleryError> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCompositionGalleryError[] $VALUES;
    public static final AiCompositionGalleryError ERROR_ALGORITHM_OFFLINE = new AiCompositionGalleryError("ERROR_ALGORITHM_OFFLINE", 0, 1, "current Algorithm has offline");
    public static final AiCompositionGalleryError ERROR_FUNCTION_BANNED = new AiCompositionGalleryError("ERROR_FUNCTION_BANNED", 1, 2, "current function has banned");
    private final int code;
    private final String msg;

    private static final /* synthetic */ AiCompositionGalleryError[] $values() {
        return new AiCompositionGalleryError[]{ERROR_ALGORITHM_OFFLINE, ERROR_FUNCTION_BANNED};
    }

    static {
        AiCompositionGalleryError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiCompositionGalleryError(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }

    public static EnumEntries<AiCompositionGalleryError> getEntries() {
        return $ENTRIES;
    }

    public static AiCompositionGalleryError valueOf(String str) {
        return (AiCompositionGalleryError) Enum.valueOf(AiCompositionGalleryError.class, str);
    }

    public static AiCompositionGalleryError[] values() {
        return (AiCompositionGalleryError[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }
}
