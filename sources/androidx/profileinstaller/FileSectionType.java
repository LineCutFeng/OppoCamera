package androidx.profileinstaller;

import com.oplus.aiunit.vision.aw;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);
    
    private final long mValue;

    FileSectionType(long j) {
        this.mValue = j;
    }

    public static FileSectionType fromValue(long j) {
        FileSectionType[] values = values();
        for (int i = 0; i < values.length; i++) {
            if (values[i].getValue() == j) {
                return values[i];
            }
        }
        throw new IllegalArgumentException(aw.a("Unsupported FileSection Type ", j));
    }

    public long getValue() {
        return this.mValue;
    }
}
