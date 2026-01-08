package com.oplus.gallery.videoeditorpage.video.cache;

import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.tt7;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/cache/CacheType;", "", "saveDirType", "Lcom/oplus/gallery/videoeditorpage/video/cache/SaveDirType;", "relativePath", "", "cleanModel", "Lcom/oplus/gallery/videoeditorpage/video/cache/CleanModel;", "(Ljava/lang/String;ILcom/oplus/gallery/videoeditorpage/video/cache/SaveDirType;Ljava/lang/String;Lcom/oplus/gallery/videoeditorpage/video/cache/CleanModel;)V", "getCleanModel", "()Lcom/oplus/gallery/videoeditorpage/video/cache/CleanModel;", "getCacheTypeDir", "AUDIO", "VIDEO", "PICTURE", "COVER", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/videoeditorpage/video/cache/CacheType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
/* loaded from: classes11.dex */
public final class CacheType extends Enum<CacheType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CacheType[] $VALUES;
    public static final CacheType AUDIO;
    public static final CacheType COVER;
    public static final CacheType PICTURE;
    public static final CacheType VIDEO;
    private final CleanModel cleanModel;
    private final String relativePath;
    private final SaveDirType saveDirType;

    private static final /* synthetic */ CacheType[] $values() {
        return new CacheType[]{AUDIO, VIDEO, PICTURE, COVER};
    }

    static {
        SaveDirType saveDirType = SaveDirType.INNER_FILES_DIR;
        StringBuilder sb = new StringBuilder();
        String str = tt7.c;
        AUDIO = new CacheType("AUDIO", 0, saveDirType, o58.a(sb, str, "audio_cache", str), CleanModel.AUTO_TMP);
        SaveDirType saveDirType2 = SaveDirType.EDITOR_CACHE_DIR;
        String a2 = fq.a(str, "video_cache", str);
        CleanModel cleanModel = CleanModel.AUTO_ALL;
        VIDEO = new CacheType("VIDEO", 1, saveDirType2, a2, cleanModel);
        PICTURE = new CacheType("PICTURE", 2, saveDirType2, fq.a(str, "picture_cache", str), cleanModel);
        COVER = new CacheType("COVER", 3, saveDirType2, fq.a(str, "cover_cache", str), cleanModel);
        CacheType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CacheType(String str, int i, SaveDirType saveDirType, String str2, CleanModel cleanModel) {
        this.saveDirType = saveDirType;
        this.relativePath = str2;
        this.cleanModel = cleanModel;
    }

    public static EnumEntries<CacheType> getEntries() {
        return $ENTRIES;
    }

    public static CacheType valueOf(String str) {
        return (CacheType) Enum.valueOf(CacheType.class, str);
    }

    public static CacheType[] values() {
        return (CacheType[]) $VALUES.clone();
    }

    public final String getCacheTypeDir() {
        String str = this.saveDirType.getParentDir() + this.relativePath;
        tt7 tt7 = new tt7(str);
        if (tt7.e()) {
            tt7 = null;
        }
        if (tt7 != null) {
            tt7.x();
        }
        return str;
    }

    public final CleanModel getCleanModel() {
        return this.cleanModel;
    }
}
