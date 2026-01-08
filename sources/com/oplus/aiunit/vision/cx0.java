package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.oplus.aiunit.vision.l9n;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AnimatedImageDecoder.java */
@RequiresApi(28)
/* loaded from: classes5.dex */
public final class cx0 {

    /* renamed from: a  reason: collision with root package name */
    public final List<ImageHeaderParser> f3025a;
    public final k61 b;

    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes5.dex */
    public static final class a implements zwi<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final AnimatedImageDrawable f3026a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f3026a = animatedImageDrawable;
        }

        @Override // com.oplus.aiunit.vision.zwi
        @NonNull
        public final Class<Drawable> a() {
            return Drawable.class;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.zwi
        @NonNull
        public final Drawable get() {
            return this.f3026a;
        }

        @Override // com.oplus.aiunit.vision.zwi
        public final int getSize() {
            AnimatedImageDrawable animatedImageDrawable = this.f3026a;
            int intrinsicHeight = animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            char[] cArr = l9n.f6675a;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            int i = l9n.a.f6676a[config.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i == 2 || i == 3) {
                    i2 = 2;
                } else {
                    i2 = 4;
                    if (i == 4) {
                        i2 = 8;
                    }
                }
            }
            return i2 * intrinsicHeight * 2;
        }

        @Override // com.oplus.aiunit.vision.zwi
        public final void recycle() {
            AnimatedImageDrawable animatedImageDrawable = this.f3026a;
            animatedImageDrawable.stop();
            animatedImageDrawable.clearAnimationCallbacks();
        }
    }

    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes5.dex */
    public static final class b implements hxi<ByteBuffer, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final cx0 f3027a;

        public b(cx0 cx0) {
            this.f3027a = cx0;
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
        @Override // com.oplus.aiunit.vision.hxi
        public final zwi<Drawable> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull uie uie) {
            ImageDecoder.Source createSource = ImageDecoder.createSource(byteBuffer);
            this.f3027a.getClass();
            return cx0.a(createSource, i, i2, uie);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
        @Override // com.oplus.aiunit.vision.hxi
        public final boolean b(@NonNull ByteBuffer byteBuffer, @NonNull uie uie) {
            ImageHeaderParser.ImageType c = com.bumptech.glide.load.a.c(this.f3027a.f3025a, byteBuffer);
            if (c == ImageHeaderParser.ImageType.ANIMATED_WEBP || c == ImageHeaderParser.ImageType.ANIMATED_AVIF) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes5.dex */
    public static final class c implements hxi<InputStream, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final cx0 f3028a;

        public c(cx0 cx0) {
            this.f3028a = cx0;
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
        @Override // com.oplus.aiunit.vision.hxi
        public final zwi<Drawable> a(@NonNull InputStream inputStream, int i, int i2, @NonNull uie uie) {
            ImageDecoder.Source createSource = ImageDecoder.createSource(zh2.b(inputStream));
            this.f3028a.getClass();
            return cx0.a(createSource, i, i2, uie);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
        @Override // com.oplus.aiunit.vision.hxi
        public final boolean b(@NonNull InputStream inputStream, @NonNull uie uie) {
            cx0 cx0 = this.f3028a;
            List<ImageHeaderParser> list = cx0.f3025a;
            ImageHeaderParser.ImageType b = com.bumptech.glide.load.a.b(cx0.b, inputStream, list);
            if (b == ImageHeaderParser.ImageType.ANIMATED_WEBP || b == ImageHeaderParser.ImageType.ANIMATED_AVIF) {
                return true;
            }
            return false;
        }
    }

    public cx0(ArrayList arrayList, k61 k61) {
        this.f3025a = arrayList;
        this.b = k61;
    }

    public static a a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull uie uie) {
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(source, new nb5(i, i2, uie));
        if (decodeDrawable instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) decodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }
}
