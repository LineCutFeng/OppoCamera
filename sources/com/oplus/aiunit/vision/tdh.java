package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Player;
import androidx.media3.common.text.Cue;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class tdh implements Bundleable.Creator, IOQuadFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10300a;

    public /* synthetic */ tdh(int i) {
        this.f10300a = i;
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.walkFileTree((Path) obj, (Set) obj2, ((Integer) obj3).intValue(), (FileVisitor) obj4);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f10300a) {
            case 0:
                return Player.Commands.fromBundle(bundle);
            default:
                return Cue.a(bundle);
        }
    }
}
