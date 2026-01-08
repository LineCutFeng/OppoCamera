package com.oplus.gallery.cobox.codec.metadata;

import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Metadata.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/cobox/codec/metadata/HDRScheme;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "LOCAL_HDR", "ULTRA_HDR", "OPLUS_UHDR", "HDR_HLG", "HDR_PQ", "HDR_DOLBY", "HDR_NONE", "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HDRScheme extends Enum<HDRScheme> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HDRScheme[] $VALUES;
    private final String value;
    public static final HDRScheme LOCAL_HDR = new HDRScheme("LOCAL_HDR", 0, IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR);
    public static final HDRScheme ULTRA_HDR = new HDRScheme("ULTRA_HDR", 1, IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR);
    public static final HDRScheme OPLUS_UHDR = new HDRScheme("OPLUS_UHDR", 2, "oplus_uhdr");
    public static final HDRScheme HDR_HLG = new HDRScheme("HDR_HLG", 3, IPluginMetaDelegate.HdrScheme.SCHEME_HDR_HLG);
    public static final HDRScheme HDR_PQ = new HDRScheme("HDR_PQ", 4, IPluginMetaDelegate.HdrScheme.SCHEME_HDR_PQ);
    public static final HDRScheme HDR_DOLBY = new HDRScheme("HDR_DOLBY", 5, IPluginMetaDelegate.HdrScheme.SCHEME_HDR_DOLBY);
    public static final HDRScheme HDR_NONE = new HDRScheme("HDR_NONE", 6, IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE);
    public static final a Companion = new a();

    /* compiled from: Metadata.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ HDRScheme[] $values() {
        return new HDRScheme[]{LOCAL_HDR, ULTRA_HDR, OPLUS_UHDR, HDR_HLG, HDR_PQ, HDR_DOLBY, HDR_NONE};
    }

    static {
        HDRScheme[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HDRScheme(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<HDRScheme> getEntries() {
        return $ENTRIES;
    }

    public static HDRScheme valueOf(String str) {
        return (HDRScheme) Enum.valueOf(HDRScheme.class, str);
    }

    public static HDRScheme[] values() {
        return (HDRScheme[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
