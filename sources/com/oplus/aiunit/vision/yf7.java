package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class yf7 implements IMapAbility.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExplorerTabFragment f12537a;
    public final /* synthetic */ ImageView b;

    public yf7(ExplorerTabFragment explorerTabFragment, ImageView imageView) {
        this.f12537a = explorerTabFragment;
        this.b = imageView;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.a
    public final void a(LatLng latLng, Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(latLng, "location");
        if (bitmap != null) {
            kg8.b("ExplorerTabFragment", 3, "onCaptureMapRegion: ");
            ExplorerTabFragment explorerTabFragment = this.f12537a;
            ConstraintLayout constraintLayout = explorerTabFragment.p0;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            explorerTabFragment.o0 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            bitmap.recycle();
            if (explorerTabFragment.k0) {
                this.b.setImageBitmap(explorerTabFragment.o0);
            }
        }
    }
}
