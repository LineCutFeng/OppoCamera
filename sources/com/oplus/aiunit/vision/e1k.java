package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class e1k implements vd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SetAsWallpaperActivity f3512a;

    public /* synthetic */ e1k(SetAsWallpaperActivity setAsWallpaperActivity) {
        this.f3512a = setAsWallpaperActivity;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8 qd8) {
        int i = SetAsWallpaperActivity.f0;
        SetAsWallpaperActivity setAsWallpaperActivity = this.f3512a;
        Intrinsics.checkNotNullParameter(setAsWallpaperActivity, "this$0");
        setAsWallpaperActivity.Z = (Bitmap) qd8.get();
        setAsWallpaperActivity.x0().sendEmptyMessage(1);
    }
}
