package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ImageQualityEnhanceStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceStatus;", "", "(Ljava/lang/String;I)V", "IDLE", "ENHANCE_START", "ENHANCE_SUCCESS", "ENHANCE_RECORD_OPT_SUCCESS", "ENHANCE_FAIL", "ENHANCE_CANCEL_START", "ENHANCE_CANCEL_END", "ENHANCE_RESTORE", "REACH_DAY_LIMIT", "TIMEOUT", "NETWORK_DISCONNECTION", "NETWORK_ERROR", "SERVER_BUSY_ERROR", "CONTENT_DOUBTFUL", "CONTENT_REFUSE", "CONTENT_REFUSE_PUNISH", "UNKNOWN_ERROR", "ENHANCE_OFFLINE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ImageQualityEnhanceStatus extends Enum<ImageQualityEnhanceStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageQualityEnhanceStatus[] $VALUES;
    public static final ImageQualityEnhanceStatus IDLE = new ImageQualityEnhanceStatus("IDLE", 0);
    public static final ImageQualityEnhanceStatus ENHANCE_START = new ImageQualityEnhanceStatus("ENHANCE_START", 1);
    public static final ImageQualityEnhanceStatus ENHANCE_SUCCESS = new ImageQualityEnhanceStatus("ENHANCE_SUCCESS", 2);
    public static final ImageQualityEnhanceStatus ENHANCE_RECORD_OPT_SUCCESS = new ImageQualityEnhanceStatus("ENHANCE_RECORD_OPT_SUCCESS", 3);
    public static final ImageQualityEnhanceStatus ENHANCE_FAIL = new ImageQualityEnhanceStatus("ENHANCE_FAIL", 4);
    public static final ImageQualityEnhanceStatus ENHANCE_CANCEL_START = new ImageQualityEnhanceStatus("ENHANCE_CANCEL_START", 5);
    public static final ImageQualityEnhanceStatus ENHANCE_CANCEL_END = new ImageQualityEnhanceStatus("ENHANCE_CANCEL_END", 6);
    public static final ImageQualityEnhanceStatus ENHANCE_RESTORE = new ImageQualityEnhanceStatus("ENHANCE_RESTORE", 7);
    public static final ImageQualityEnhanceStatus REACH_DAY_LIMIT = new ImageQualityEnhanceStatus("REACH_DAY_LIMIT", 8);
    public static final ImageQualityEnhanceStatus TIMEOUT = new ImageQualityEnhanceStatus("TIMEOUT", 9);
    public static final ImageQualityEnhanceStatus NETWORK_DISCONNECTION = new ImageQualityEnhanceStatus("NETWORK_DISCONNECTION", 10);
    public static final ImageQualityEnhanceStatus NETWORK_ERROR = new ImageQualityEnhanceStatus("NETWORK_ERROR", 11);
    public static final ImageQualityEnhanceStatus SERVER_BUSY_ERROR = new ImageQualityEnhanceStatus("SERVER_BUSY_ERROR", 12);
    public static final ImageQualityEnhanceStatus CONTENT_DOUBTFUL = new ImageQualityEnhanceStatus("CONTENT_DOUBTFUL", 13);
    public static final ImageQualityEnhanceStatus CONTENT_REFUSE = new ImageQualityEnhanceStatus("CONTENT_REFUSE", 14);
    public static final ImageQualityEnhanceStatus CONTENT_REFUSE_PUNISH = new ImageQualityEnhanceStatus("CONTENT_REFUSE_PUNISH", 15);
    public static final ImageQualityEnhanceStatus UNKNOWN_ERROR = new ImageQualityEnhanceStatus("UNKNOWN_ERROR", 16);
    public static final ImageQualityEnhanceStatus ENHANCE_OFFLINE = new ImageQualityEnhanceStatus("ENHANCE_OFFLINE", 17);

    private static final /* synthetic */ ImageQualityEnhanceStatus[] $values() {
        return new ImageQualityEnhanceStatus[]{IDLE, ENHANCE_START, ENHANCE_SUCCESS, ENHANCE_RECORD_OPT_SUCCESS, ENHANCE_FAIL, ENHANCE_CANCEL_START, ENHANCE_CANCEL_END, ENHANCE_RESTORE, REACH_DAY_LIMIT, TIMEOUT, NETWORK_DISCONNECTION, NETWORK_ERROR, SERVER_BUSY_ERROR, CONTENT_DOUBTFUL, CONTENT_REFUSE, CONTENT_REFUSE_PUNISH, UNKNOWN_ERROR, ENHANCE_OFFLINE};
    }

    static {
        ImageQualityEnhanceStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ImageQualityEnhanceStatus(String str, int i) {
    }

    public static EnumEntries<ImageQualityEnhanceStatus> getEntries() {
        return $ENTRIES;
    }

    public static ImageQualityEnhanceStatus valueOf(String str) {
        return (ImageQualityEnhanceStatus) Enum.valueOf(ImageQualityEnhanceStatus.class, str);
    }

    public static ImageQualityEnhanceStatus[] values() {
        return (ImageQualityEnhanceStatus[]) $VALUES.clone();
    }
}
