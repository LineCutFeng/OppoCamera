package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuideFragment;
import java.io.File;
import java.time.chrono.ChronoZonedDateTime;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class m4l implements NestedScrollView.OnScrollChangeListener, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7036a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m4l(Object obj, Object obj2) {
        this.f7036a = obj;
        this.b = obj2;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return FileUtils.lambda$isFileNewer$0((File) this.f7036a, (ChronoZonedDateTime) this.b);
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        COUINestedScrollView cOUINestedScrollView = (COUINestedScrollView) this.f7036a;
        View view = (View) this.b;
        int i5 = SpringFestivalWatermarkGuideFragment.G;
        Intrinsics.checkNotNullParameter(cOUINestedScrollView, "$this_apply");
        Intrinsics.checkNotNullParameter(view, "$divider");
        if (cOUINestedScrollView.canScrollVertically(1)) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }
}
