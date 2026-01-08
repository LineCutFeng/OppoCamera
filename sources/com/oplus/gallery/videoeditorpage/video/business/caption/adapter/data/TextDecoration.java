package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TextDecorationItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecoration;", "", "(Ljava/lang/String;I)V", "BOLD", "ITALIC", "UNDERLINE", "LINE_THROUGH", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextDecoration extends Enum<TextDecoration> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextDecoration[] $VALUES;
    public static final TextDecoration BOLD = new TextDecoration("BOLD", 0);
    public static final TextDecoration ITALIC = new TextDecoration("ITALIC", 1);
    public static final TextDecoration UNDERLINE = new TextDecoration("UNDERLINE", 2);
    public static final TextDecoration LINE_THROUGH = new TextDecoration("LINE_THROUGH", 3);

    private static final /* synthetic */ TextDecoration[] $values() {
        return new TextDecoration[]{BOLD, ITALIC, UNDERLINE, LINE_THROUGH};
    }

    static {
        TextDecoration[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TextDecoration(String str, int i) {
    }

    public static EnumEntries<TextDecoration> getEntries() {
        return $ENTRIES;
    }

    public static TextDecoration valueOf(String str) {
        return (TextDecoration) Enum.valueOf(TextDecoration.class, str);
    }

    public static TextDecoration[] values() {
        return (TextDecoration[]) $VALUES.clone();
    }
}
