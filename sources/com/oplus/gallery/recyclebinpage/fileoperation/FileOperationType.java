package com.oplus.gallery.recyclebinpage.fileoperation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IFileOperation.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/recyclebinpage/fileoperation/FileOperationType;", "", "(Ljava/lang/String;I)V", "FUSE", "MEDIASTORE", "CAMERA", "NONE", "recyclebinpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FileOperationType extends Enum<FileOperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FileOperationType[] $VALUES;
    public static final FileOperationType FUSE = new FileOperationType("FUSE", 0);
    public static final FileOperationType MEDIASTORE = new FileOperationType("MEDIASTORE", 1);
    public static final FileOperationType CAMERA = new FileOperationType("CAMERA", 2);
    public static final FileOperationType NONE = new FileOperationType("NONE", 3);

    private static final /* synthetic */ FileOperationType[] $values() {
        return new FileOperationType[]{FUSE, MEDIASTORE, CAMERA, NONE};
    }

    static {
        FileOperationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FileOperationType(String str, int i) {
    }

    public static EnumEntries<FileOperationType> getEntries() {
        return $ENTRIES;
    }

    public static FileOperationType valueOf(String str) {
        return (FileOperationType) Enum.valueOf(FileOperationType.class, str);
    }

    public static FileOperationType[] values() {
        return (FileOperationType[]) $VALUES.clone();
    }
}
