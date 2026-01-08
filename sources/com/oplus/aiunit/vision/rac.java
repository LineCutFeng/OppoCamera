package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.search.SearchView;
import com.oplus.aiunit.vision.jle;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rac implements CanvasCompat.CanvasOperation, ViewUtils.OnApplyWindowInsetsListener, haa, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9348a;

    public /* synthetic */ rac(Object obj) {
        this.f9348a = obj;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.c6.invoke$lambda$0((jle) this.f9348a);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return FileUtils.lambda$sizeOf$13((File) this.f9348a);
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        return ((SearchView) this.f9348a).lambda$setUpToolbarInsetListener$4(view, windowInsetsCompat, relativePadding);
    }

    @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
    public final void run(Canvas canvas) {
        MaskableFrameLayout.a((MaskableFrameLayout) this.f9348a, canvas);
    }
}
