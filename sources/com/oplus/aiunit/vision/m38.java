package com.oplus.aiunit.vision;

/* compiled from: OperatingRecord.kt */
/* loaded from: classes10.dex */
public final class m38 implements gpa<Integer> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gpa
    public final Integer convert(Object obj) {
        Float f;
        if (obj instanceof Float) {
            f = (Float) obj;
        } else {
            f = null;
        }
        if (f != null) {
            return Integer.valueOf((int) f.floatValue());
        }
        return null;
    }
}
