package com.oplus.gallery.photo_page.widget.seekbar;

import android.graphics.Bitmap;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public interface b {
    Bitmap a(float f, Size size);

    void release();

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14677a = new a();

        @Override // com.oplus.gallery.photo_page.widget.seekbar.b
        public final Bitmap a(float f, Size size) {
            Intrinsics.checkNotNullParameter(size, "referSize");
            return null;
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.b
        public final void release() {
        }
    }
}
