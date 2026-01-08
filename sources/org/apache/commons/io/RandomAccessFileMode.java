package org.apache.commons.io;

import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.util.Objects;

/* loaded from: classes3.dex */
public enum RandomAccessFileMode {
    READ_ONLY("r"),
    READ_WRITE("rw"),
    READ_WRITE_SYNC_ALL("rws"),
    READ_WRITE_SYNC_CONTENT("rwd");
    
    private final String mode;

    RandomAccessFileMode(String str) {
        this.mode = str;
    }

    public RandomAccessFile create(File file) {
        return new RandomAccessFile(file, this.mode);
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return this.mode;
    }

    public RandomAccessFile create(Path path) {
        File file = path.toFile();
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return create(file);
    }

    public RandomAccessFile create(String str) {
        return new RandomAccessFile(str, this.mode);
    }
}
