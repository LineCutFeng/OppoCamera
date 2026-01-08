package com.oplus.interconnect.share.sdk.data;

import androidx.webkit.internal.AssetHelper;
import com.oplus.tblplayer.misc.MediaInfo;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MimeType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/MimeType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "APP_LINK", MediaInfo.RENDERER_TYPE_TEXT, "FILE", "IMAGE", "VIDEO", "EXCHANGE_INFO", "PARAMETERS", "AUDIO", "UNKNOWN", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MimeType extends Enum<MimeType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MimeType[] $VALUES;
    private final String value;
    public static final MimeType APP_LINK = new MimeType("APP_LINK", 0, "link/*");
    public static final MimeType TEXT = new MimeType(MediaInfo.RENDERER_TYPE_TEXT, 1, AssetHelper.DEFAULT_MIME_TYPE);
    public static final MimeType FILE = new MimeType("FILE", 2, "file/*");
    public static final MimeType IMAGE = new MimeType("IMAGE", 3, VideoUtils.IMAGE_UNSPECIFIED);
    public static final MimeType VIDEO = new MimeType("VIDEO", 4, VideoUtils.VIDEO_UNSPECIFIED);
    public static final MimeType EXCHANGE_INFO = new MimeType("EXCHANGE_INFO", 5, "exchange_info/*");
    public static final MimeType PARAMETERS = new MimeType("PARAMETERS", 6, "parameters/*");
    public static final MimeType AUDIO = new MimeType("AUDIO", 7, VideoUtils.AUDIO_UNSPECIFIED);
    public static final MimeType UNKNOWN = new MimeType("UNKNOWN", 8, "");

    private static final /* synthetic */ MimeType[] $values() {
        return new MimeType[]{APP_LINK, TEXT, FILE, IMAGE, VIDEO, EXCHANGE_INFO, PARAMETERS, AUDIO, UNKNOWN};
    }

    static {
        MimeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MimeType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<MimeType> getEntries() {
        return $ENTRIES;
    }

    public static MimeType valueOf(String str) {
        return (MimeType) Enum.valueOf(MimeType.class, str);
    }

    public static MimeType[] values() {
        return (MimeType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
