package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.oplus.aiunit.vision.iji;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.n9c;
import com.oplus.aiunit.vision.zh2;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: ImageReader.java */
/* loaded from: classes5.dex */
public interface b {

    /* compiled from: ImageReader.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0060b implements b {

        /* renamed from: a  reason: collision with root package name */
        public final com.bumptech.glide.load.data.c f1266a;
        public final k61 b;
        public final List<ImageHeaderParser> c;

        public C0060b(k61 k61, n9c n9c, List list) {
            im5.b(k61);
            this.b = k61;
            im5.b(list);
            this.c = list;
            this.f1266a = new com.bumptech.glide.load.data.c(n9c, k61);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final int d() {
            iji iji = this.f1266a.f1256a;
            iji.reset();
            return com.bumptech.glide.load.a.a(this.b, iji, this.c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final void e() {
            iji iji = this.f1266a.f1256a;
            synchronized (iji) {
                iji.c = iji.f5523a.length;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        @Nullable
        public final Bitmap f(BitmapFactory.Options options) {
            iji iji = this.f1266a.f1256a;
            iji.reset();
            return BitmapFactory.decodeStream(iji, null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final ImageHeaderParser.ImageType g() {
            iji iji = this.f1266a.f1256a;
            iji.reset();
            return com.bumptech.glide.load.a.b(this.b, iji, this.c);
        }
    }

    int d();

    void e();

    @Nullable
    Bitmap f(BitmapFactory.Options options);

    ImageHeaderParser.ImageType g();

    /* compiled from: ImageReader.java */
    /* loaded from: classes5.dex */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f1265a;
        public final List<ImageHeaderParser> b;
        public final k61 c;

        public a(k61 k61, ByteBuffer byteBuffer, List list) {
            this.f1265a = byteBuffer;
            this.b = list;
            this.c = k61;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final int d() {
            ByteBuffer c = zh2.c(this.f1265a);
            k61 k61 = this.c;
            if (c == null) {
                return -1;
            }
            List<ImageHeaderParser> list = this.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                try {
                    int c2 = list.get(i).c(c, k61);
                    if (c2 != -1) {
                        return c2;
                    }
                } finally {
                    zh2.c(c);
                }
            }
            return -1;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        @Nullable
        public final Bitmap f(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(new zh2.a(zh2.c(this.f1265a)), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final ImageHeaderParser.ImageType g() {
            return com.bumptech.glide.load.a.c(this.b, zh2.c(this.f1265a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final void e() {
        }
    }

    /* compiled from: ImageReader.java */
    @RequiresApi(21)
    /* loaded from: classes5.dex */
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        public final k61 f1267a;
        public final List<ImageHeaderParser> b;
        public final ParcelFileDescriptorRewinder c;

        public c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, k61 k61) {
            im5.b(k61);
            this.f1267a = k61;
            im5.b(list);
            this.b = list;
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final int d() {
            Throwable th;
            iji iji;
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.c;
            k61 k61 = this.f1267a;
            List<ImageHeaderParser> list = this.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ImageHeaderParser imageHeaderParser = list.get(i);
                try {
                    iji = new iji(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), k61);
                    try {
                        int b = imageHeaderParser.b(iji, k61);
                        iji.release();
                        parcelFileDescriptorRewinder.c();
                        if (b != -1) {
                            return b;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (iji != null) {
                            iji.release();
                        }
                        parcelFileDescriptorRewinder.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iji = null;
                }
            }
            return -1;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        @Nullable
        public final Bitmap f(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.c().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final ImageHeaderParser.ImageType g() {
            Throwable th;
            iji iji;
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.c;
            k61 k61 = this.f1267a;
            List<ImageHeaderParser> list = this.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ImageHeaderParser imageHeaderParser = list.get(i);
                try {
                    iji = new iji(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), k61);
                    try {
                        ImageHeaderParser.ImageType a2 = imageHeaderParser.a(iji);
                        iji.release();
                        parcelFileDescriptorRewinder.c();
                        if (a2 != ImageHeaderParser.ImageType.UNKNOWN) {
                            return a2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (iji != null) {
                            iji.release();
                        }
                        parcelFileDescriptorRewinder.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iji = null;
                }
            }
            return ImageHeaderParser.ImageType.UNKNOWN;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b
        public final void e() {
        }
    }
}
