package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbnailJob.kt */
/* loaded from: classes8.dex */
public final class l5m implements dcb<c> {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<ImageView> f6629a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final Context f;
    public final Integer g;
    public final k5m h;

    /* compiled from: ThumbnailJob.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<l5m> f6630a;

        public a(l5m l5m) {
            Intrinsics.checkNotNullParameter(l5m, "thumbnailJob");
            this.f6630a = new WeakReference<>(l5m);
        }
    }

    /* compiled from: ThumbnailJob.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f6631a;
        public final int b;

        public b(int i, int i2) {
            this.f6631a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f6631a == (bVar = (b) obj).f6631a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6631a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ScaleSize(width=");
            sb.append(this.f6631a);
            sb.append(", height=");
            return cic.a(sb, this.b, ")");
        }
    }

    /* compiled from: ThumbnailJob.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f6632a;
        public final String b;

        public c(Bitmap bitmap, String str) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(str, "cacheKey");
            this.f6632a = bitmap;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f6632a, cVar.f6632a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f6632a.hashCode() * 31);
        }

        public final String toString() {
            return "ThumbnailProductWrapper(bitmap=" + this.f6632a + ", cacheKey=" + this.b + ")";
        }
    }

    /* compiled from: ThumbnailJob.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f6633a;
        public final Drawable b;
        public final int c = 0;

        public d(ImageView imageView, Drawable drawable) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(drawable, "bitmapDrawable");
            this.f6633a = imageView;
            this.b = drawable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f6633a, dVar.f6633a) && Intrinsics.areEqual(this.b, dVar.b) && this.c == dVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Integer.hashCode(this.c) + ((hashCode + (this.f6633a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("UpdateImgMsgEntry(imageView=");
            sb.append(this.f6633a);
            sb.append(", bitmapDrawable=");
            sb.append(this.b);
            sb.append(", type=");
            return cic.a(sb, this.c, ")");
        }
    }

    public l5m(Context context, String str, Integer num, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "uriStr");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.h = new k5m(this, Looper.getMainLooper());
        this.f = context;
        this.f6629a = new WeakReference<>(imageView);
        this.b = str;
        this.g = num;
        imageView.setTag(new a(this));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r2v1 android.net.Uri), (r5v0 int), (r4v0 int), (r3v0 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ff  */
    @Override // com.oplus.aiunit.vision.dcb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.q5o r15) {
        /*
        // Method dump skipped, instructions count: 298
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l5m.a(com.oplus.aiunit.vision.q5o):void");
    }

    @Override // com.oplus.aiunit.vision.dcb
    public final boolean cancel() {
        return false;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public l5m(Context context, int i, String str, Integer num, ImageView imageView, int i2) {
        this(context, str, num, imageView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "uriStr");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.c = i2;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public l5m(Context context, int i, String str, Integer num, ImageView imageView, b bVar) {
        this(context, str, num, imageView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "uriStr");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(bVar, "scaleSize");
        this.d = bVar.f6631a;
        this.e = bVar.b;
    }
}
