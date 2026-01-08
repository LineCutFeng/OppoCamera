package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.common.net.HttpHeaders;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DrawableExt.kt */
@SourceDebugExtension({"SMAP\nDrawableExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawableExt.kt\ncom/oplus/gallery/business/drawable/DrawableExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
/* loaded from: classes8.dex */
public final class xv5 {
    public static final Bitmap a(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof f5m) {
            return ((f5m) drawable).c;
        }
        if (drawable instanceof zob) {
            return ((zob) drawable).f13077a;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    @SuppressLint({HttpHeaders.RANGE})
    public static final int b(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof e9m) {
            return ((e9m) drawable).z;
        }
        if (drawable instanceof v9o) {
            return (int) ((v9o) drawable).c;
        }
        if (drawable instanceof mcn) {
            return ((mcn) drawable).b();
        }
        if (drawable instanceof f5m) {
            return ((f5m) drawable).f4002a;
        }
        if (drawable instanceof o6m) {
            return ((o6m) drawable).c;
        }
        if (drawable instanceof zob) {
            return ((zob) drawable).c;
        }
        kg8.A("DrawableExt", "getDrawableRotation failed with instance " + drawable);
        return 0;
    }

    public static final boolean c(Drawable drawable) {
        t0h t0h;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof v9o) {
            t9o t9o = ((v9o) drawable).f11160a;
            if (t9o != null) {
                return t9o.g();
            }
            return true;
        }
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null || bitmapDrawable.getBitmap().isRecycled()) {
                return true;
            }
        } else if (drawable instanceof f5m) {
            return ((f5m) drawable).d;
        } else {
            if (drawable instanceof e9m) {
                c7m c7m = ((e9m) drawable).w;
                if (c7m instanceof t0h) {
                    t0h = (t0h) c7m;
                } else {
                    t0h = null;
                }
                if (t0h != null && t0h.m) {
                    return true;
                }
            } else if (drawable instanceof oj) {
                if (((oj) drawable).b.g == AVController.PlaybackState.END) {
                    return true;
                }
            } else if (drawable instanceof zob) {
                return ((zob) drawable).f13077a.isRecycled();
            } else {
                if (drawable instanceof yod) {
                    return ((yod) drawable).v();
                }
            }
        }
        return false;
    }

    public static final boolean d(Drawable drawable) {
        t0h t0h;
        boolean z;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof e9m) {
            c7m c7m = ((e9m) drawable).w;
            Bitmap bitmap = null;
            if (c7m instanceof t0h) {
                t0h = (t0h) c7m;
            } else {
                t0h = null;
            }
            if (t0h != null) {
                bitmap = t0h.d;
            }
            if (bitmap != null) {
                z = true;
            } else {
                z = false;
            }
            if (!c(drawable) && z) {
                return true;
            }
        } else if (!c(drawable)) {
            return true;
        }
        return false;
    }

    public static final void e(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (!c(drawable)) {
            if (drawable instanceof oj) {
                AVPlayer aVPlayer = ((oj) drawable).b;
                aVPlayer.u();
                aVPlayer.t();
            } else if (drawable instanceof GifDrawable) {
                GifDrawable gifDrawable = (GifDrawable) drawable;
                gifDrawable.d = true;
                a aVar = gifDrawable.f15524a.f15525a;
                aVar.c.clear();
                Bitmap bitmap = aVar.i;
                if (bitmap != null) {
                    aVar.d.a(bitmap);
                    aVar.i = null;
                }
                aVar.e = false;
                aVar.l.removeCallbacksAndMessages(null);
                aVar.k.quitSafely();
                aVar.f15527a.clear();
                aVar.h = true;
            } else if (drawable instanceof e9m) {
                ((e9m) drawable).k();
            } else if (drawable instanceof v9o) {
                t9o t9o = ((v9o) drawable).f11160a;
                if (t9o != null) {
                    t9o.h();
                }
            } else if (drawable instanceof f5m) {
                ((f5m) drawable).b();
            } else if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                w42.g(bitmapDrawable.getBitmap());
                bitmapDrawable.setBitmap(null);
            } else if (drawable instanceof yod) {
                ((yod) drawable).w();
            } else if (drawable instanceof rba) {
                ((rba) drawable).f().recycle();
            }
        }
    }
}
