package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackSelectionOverride;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.aiunit.vision.jle;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiPredicate;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class slc implements Bundleable.Creator, Function, haa, IOQuadFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9977a;

    public /* synthetic */ slc(int i) {
        this.f9977a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(((SupportSQLiteStatement) obj).executeUpdateDelete());
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.m5.invoke$lambda$1();
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f9977a) {
            case 0:
                return MediaItem.RequestMetadata.lambda$static$0(bundle);
            default:
                return TrackSelectionOverride.a(bundle);
        }
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.find((Path) obj, ((Integer) obj2).intValue(), (BiPredicate) obj3, (FileVisitOption[]) obj4);
    }
}
