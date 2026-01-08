package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.PercentageRating;
import androidx.media3.common.Tracks;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lve implements Bundleable.Creator, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6936a;

    public /* synthetic */ lve(int i) {
        this.f6936a = i;
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Files.write((Path) obj, (Iterable) obj2, (OpenOption[]) obj3);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f6936a) {
            case 0:
                return PercentageRating.fromBundle(bundle);
            default:
                return Tracks.lambda$static$0(bundle);
        }
    }
}
