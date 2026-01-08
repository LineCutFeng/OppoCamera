package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Bundleable;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class eu implements Bundleable.Creator, IOTriFunction {
    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Files.walk((Path) obj, ((Integer) obj2).intValue(), (FileVisitOption[]) obj3);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return AdPlaybackState.a(bundle);
    }
}
