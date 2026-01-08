package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SetAsWallpaperActivity.kt */
/* loaded from: classes10.dex */
public final class g1k implements wd8<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SetAsWallpaperActivity f4393a;

    public g1k(SetAsWallpaperActivity setAsWallpaperActivity) {
        this.f4393a = setAsWallpaperActivity;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future<Bitmap> future) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(future, "future");
        SetAsWallpaperActivity setAsWallpaperActivity = this.f4393a;
        setAsWallpaperActivity.d0 = null;
        try {
            Result.Companion companion = Result.Companion;
            bitmap = future.get();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!future.isCancelled()) {
            obj = Result.m99constructorimpl(Boolean.valueOf(setAsWallpaperActivity.x0().sendMessage(setAsWallpaperActivity.x0().obtainMessage(5, bitmap))));
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("SetAsWallpaperActivity", "decodeThumbNail", r2);
            }
        }
    }
}
