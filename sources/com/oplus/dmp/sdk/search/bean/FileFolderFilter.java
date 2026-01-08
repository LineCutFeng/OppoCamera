package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class FileFolderFilter extends Filter {

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Keep
    /* loaded from: classes5.dex */
    public static final class FileType extends Enum<FileType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FileType[] $VALUES;
        public static final FileType FOLDER = new FileType("FOLDER", 0);
        public static final FileType FILE = new FileType("FILE", 1);

        private static final /* synthetic */ FileType[] $values() {
            return new FileType[]{FOLDER, FILE};
        }

        static {
            FileType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FileType(String str, int i) {
        }

        public static EnumEntries<FileType> getEntries() {
            return $ENTRIES;
        }

        public static FileType valueOf(String str) {
            return (FileType) Enum.valueOf(FileType.class, str);
        }

        public static FileType[] values() {
            return (FileType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileFolderFilter(FileType fileType) {
        super(null);
        Object obj;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        if (fileType == FileType.FOLDER) {
            obj = new Equal("folder");
        } else {
            obj = new NotEqual("folder");
        }
        String json = GsonHelper.toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        setParams(json);
    }
}
