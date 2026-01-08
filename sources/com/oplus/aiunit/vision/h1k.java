package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.ImageView;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetAsWallpaperActivity.kt */
/* loaded from: classes10.dex */
public final class h1k extends Lambda implements Function0<Unit> {
    final /* synthetic */ SetAsWallpaperActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1k(SetAsWallpaperActivity setAsWallpaperActivity) {
        super(0);
        this.this$0 = setAsWallpaperActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
        int i = SetAsWallpaperActivity.f0;
        int i2 = setAsWallpaperActivity.w0().getVisibility() == 0 ? 8 : 0;
        this.this$0.w0().setVisibility(i2);
        Object value = this.this$0.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(i2);
        Object value2 = this.this$0.P.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(i2);
        Object value3 = this.this$0.Q.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(i2);
    }
}
