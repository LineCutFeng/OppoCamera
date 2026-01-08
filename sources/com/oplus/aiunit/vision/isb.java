package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photopager.renderer.SkImageView;
import java.lang.ref.WeakReference;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnsFrameExtractor.kt */
@SourceDebugExtension({"SMAP\nLnsFrameExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnsFrameExtractor.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnsFrameExtractor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,201:1\n50#2:202\n29#2:203\n81#3:204\n*S KotlinDebug\n*F\n+ 1 LnsFrameExtractor.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnsFrameExtractor\n*L\n153#1:202\n153#1:203\n153#1:204\n*E\n"})
/* loaded from: classes8.dex */
public final class isb {
    public static final int b;

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<View> f5620a;

    static {
        int i = 4096;
        if (bi8.G()) {
            i = fo7.j("debug.lns.max_video_len", 4096);
        }
        b = i;
    }

    public isb(PhotoViewModel photoViewModel, View view) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f5620a = new WeakReference<>(view);
    }

    public static void b(View view, boolean z) {
        p0m p0m;
        if (view instanceof SkImageView) {
            Drawable content = ((SkImageView) view).getContent();
            Paint paint = null;
            if (content instanceof p0m) {
                p0m = (p0m) content;
            } else {
                p0m = null;
            }
            if (p0m != null) {
                if (z) {
                    paint = new Paint(1);
                }
                p0m.b(paint);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    public final Bitmap a(int i, int i2, int i3) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        View view = this.f5620a.get();
        th = 0;
        if (view != null) {
            if (view instanceof OliveView) {
                cga image = ((OliveView) view).getImage();
                if (image != null) {
                    view = image.getView();
                } else {
                    view = th;
                }
            }
            if (view != null) {
                if (view instanceof SurfaceView) {
                    SurfaceView surfaceView = (SurfaceView) view;
                    Context context = surfaceView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(vaa.class);
                    } else {
                        autoCloseable = th;
                    }
                    try {
                        vaa vaa = (vaa) autoCloseable;
                        if (vaa != null) {
                            SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
                            Intrinsics.checkNotNullExpressionValue(surfaceControl, "getSurfaceControl(...)");
                            bitmap = vaa.U4(surfaceControl, new Rect(0, 0, i, i2), i3);
                        } else {
                            bitmap = th;
                        }
                        if (bitmap != null) {
                            return bitmap;
                        }
                        kg8.o("LnsFrameExtractor", "[extractSurfaceViewFrame] capture frame where form surfaceView is null", th);
                        return th;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(autoCloseable, th);
                        }
                    }
                } else if (view instanceof TextureView) {
                    TextureView textureView = (TextureView) view;
                    Intrinsics.checkNotNullParameter(textureView, "<this>");
                    int rotation = (int) textureView.getRotation();
                    if (h21.a(rotation)) {
                        i2 = i;
                        i = i2;
                    }
                    Bitmap C = w52.C(textureView.getBitmap(i, i2), rotation, true);
                    Intrinsics.checkNotNullExpressionValue(C, "rotateBitmap(...)");
                    return C;
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width = ((float) i) / ((float) view.getWidth());
                    canvas.scale(width, width);
                    b(view, true);
                    view.draw(canvas);
                    b(view, false);
                    return createBitmap;
                }
            }
        }
        kg8.e("LnsFrameExtractor", "[extractFrameFromView] view is destroy, so return", th);
        return th;
    }
}
