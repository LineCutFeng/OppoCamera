package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.oplus.aiunit.vision.jle;
import com.oplus.tbl.exoplayer2.Bundleable;
import com.oplus.tbl.exoplayer2.PlaybackException;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import com.oplus.tbl.exoplayer2.util.Consumer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vk4 implements ShapeAppearanceModel.CornerSizeUnaryOperator, haa, bkl, Bundleable.Creator, Consumer, IOFunction {
    public static int a(List list, int i, int i2) {
        return (list.size() * i) + i2;
    }

    public static ArrayList b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, str2);
        return new ArrayList();
    }

    @Override // com.oplus.tbl.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysLoaded();
    }

    @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
    public CornerSize apply(CornerSize cornerSize) {
        return MaskableFrameLayout.b(cornerSize);
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.f6.invoke$lambda$0();
    }

    @Override // com.oplus.tbl.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return new PlaybackException(bundle);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        int i = n5o.d;
        return "onLooperPrepared, but looper is null";
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Files.getFileStore((Path) obj);
    }
}
