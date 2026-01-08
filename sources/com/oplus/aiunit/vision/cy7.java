package com.oplus.aiunit.vision;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import org.apache.commons.io.function.IOBiFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy7 implements IOBiFunction {
    @Override // org.apache.commons.io.function.IOBiFunction
    public final Object apply(Object obj, Object obj2) {
        return Files.setPosixFilePermissions((Path) obj, (Set) obj2);
    }
}
