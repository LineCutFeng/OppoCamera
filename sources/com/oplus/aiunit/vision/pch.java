package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Bundleable;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Tracks;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.aiunit.vision.jle;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class pch implements Bundleable.Creator, Function, haa, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8435a;

    public /* synthetic */ pch(int i) {
        this.f8435a = i;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        switch (this.f8435a) {
            case 2:
                return Long.valueOf(((SupportSQLiteStatement) obj).executeInsert());
            default:
                return Files.probeContentType((Path) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.v5.invoke$lambda$0();
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f8435a) {
            case 0:
                return new PlaybackException(bundle);
            default:
                return Tracks.Group.lambda$static$0(bundle);
        }
    }
}
