package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SetAsWallpaperActivity.kt */
/* loaded from: classes10.dex */
public final class i1k implements wd8<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SetAsWallpaperActivity f5321a;

    public i1k(SetAsWallpaperActivity setAsWallpaperActivity) {
        this.f5321a = setAsWallpaperActivity;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future<Bitmap> future) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(future, "future");
        SetAsWallpaperActivity setAsWallpaperActivity = this.f5321a;
        setAsWallpaperActivity.e0 = null;
        try {
            Result.Companion companion = Result.Companion;
            bitmap = future.get();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!future.isCancelled()) {
            obj = Result.m99constructorimpl(Boolean.valueOf(setAsWallpaperActivity.x0().sendMessage(setAsWallpaperActivity.x0().obtainMessage(6, bitmap))));
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("SetAsWallpaperActivity", "loadOriginalBitmap", r2);
            }
        }
    }
}
