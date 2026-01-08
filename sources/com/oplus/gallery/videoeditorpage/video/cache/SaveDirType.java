package com.oplus.gallery.videoeditorpage.video.cache;

import android.content.Context;
import com.oplus.aiunit.vision.k52;
import com.oplus.aiunit.vision.zt4;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/cache/SaveDirType;", "", "parentDir", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getParentDir", "()Ljava/lang/String;", "INNER_FILES_DIR", "INNER_CACHE_DIR", "EDITOR_CACHE_DIR", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SaveDirType extends Enum<SaveDirType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SaveDirType[] $VALUES;
    public static final SaveDirType EDITOR_CACHE_DIR;
    public static final SaveDirType INNER_CACHE_DIR;
    public static final SaveDirType INNER_FILES_DIR;
    private final String parentDir;

    private static final /* synthetic */ SaveDirType[] $values() {
        return new SaveDirType[]{INNER_FILES_DIR, INNER_CACHE_DIR, EDITOR_CACHE_DIR};
    }

    static {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        INNER_FILES_DIR = new SaveDirType("INNER_FILES_DIR", 0, absolutePath);
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        String absolutePath2 = context3.getCacheDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        INNER_CACHE_DIR = new SaveDirType("INNER_CACHE_DIR", 1, absolutePath2);
        Context context4 = zt4.f13129a;
        if (context4 != null) {
            context2 = context4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String f = k52.b(context2).f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        EDITOR_CACHE_DIR = new SaveDirType("EDITOR_CACHE_DIR", 2, f);
        SaveDirType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SaveDirType(String str, int i, String str2) {
        this.parentDir = str2;
    }

    public static EnumEntries<SaveDirType> getEntries() {
        return $ENTRIES;
    }

    public static SaveDirType valueOf(String str) {
        return (SaveDirType) Enum.valueOf(SaveDirType.class, str);
    }

    public static SaveDirType[] values() {
        return (SaveDirType[]) $VALUES.clone();
    }

    public final String getParentDir() {
        return this.parentDir;
    }
}
