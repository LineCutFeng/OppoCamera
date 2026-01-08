package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.dmp.sdk.common.log.Logger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.AccessDeniedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImgLoadUtil.kt */
@SourceDebugExtension({"SMAP\nImgLoadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgLoadUtil.kt\ncom/oplus/support/dmp/aiask/utils/ImgLoadUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"})
/* loaded from: classes8.dex */
public final class xya {
    public static final Bitmap a(int i, int i2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "imageData");
        try {
            ImageDecoder.Source createSource = ImageDecoder.createSource(bArr, 0, bArr.length);
            Intrinsics.checkNotNullExpressionValue(createSource, "createSource(...)");
            return ImageDecoder.decodeBitmap(createSource, new ImageDecoder.OnHeaderDecodedListener(i, i2) { // from class: com.oplus.aiunit.vision.wya

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f11907a;
                public final /* synthetic */ int b;

                {
                    this.f11907a = r1;
                    this.b = r2;
                }

                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
                    Intrinsics.checkNotNullParameter(imageInfo, "info");
                    imageDecoder.setAllocator(1);
                    int max = (int) Math.max((double) (imageInfo.getSize().getWidth() / this.f11907a), (double) (imageInfo.getSize().getHeight() / this.b));
                    if (max > 1) {
                        imageDecoder.setTargetSampleSize(max);
                    }
                }
            });
        } catch (IOException e) {
            Logger.e("ImgLoadUtil", "Failed to decode image", e);
            return null;
        }
    }

    public static final Bitmap b(Context context, Uri uri, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            ImageDecoder.Source createSource = ImageDecoder.createSource(context.getContentResolver(), uri);
            Intrinsics.checkNotNullExpressionValue(createSource, "createSource(...)");
            return ImageDecoder.decodeBitmap(createSource, new ImageDecoder.OnHeaderDecodedListener(i, i2) { // from class: com.oplus.aiunit.vision.vya

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f11477a;
                public final /* synthetic */ int b;

                {
                    this.f11477a = r1;
                    this.b = r2;
                }

                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
                    Intrinsics.checkNotNullParameter(imageInfo, "info");
                    imageDecoder.setAllocator(1);
                    int max = (int) Math.max((double) (imageInfo.getSize().getWidth() / this.f11477a), (double) (imageInfo.getSize().getHeight() / this.b));
                    if (max > 1) {
                        imageDecoder.setTargetSampleSize(max);
                    }
                }
            });
        } catch (IOException e) {
            Logger.e("ImgLoadUtil", "Failed to decode image", e);
            return null;
        }
    }

    public static final Bitmap c(Context context, Uri uri, int i, int i2) {
        Bitmap bitmap;
        Bitmap a2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap2 = null;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return null;
            }
            ExifInterface exifInterface = new ExifInterface(openInputStream);
            byte[] thumbnail = exifInterface.getThumbnail();
            if (thumbnail == null || (a2 = a(i, i2, thumbnail)) == null) {
                Bitmap b = b(context, uri, i, i2);
                if (b != null) {
                    return f(b, exifInterface);
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i3 = 1;
                options.inJustDecodeBounds = true;
                if (thumbnail == null) {
                    InputStream openInputStream2 = context.getContentResolver().openInputStream(uri);
                    if (openInputStream2 == null) {
                        String pii = Logger.pii(uri);
                        Logger.d("ImgLoadUtil", "cannot open file:" + pii, new Object[0]);
                        return null;
                    }
                    BitmapFactory.decodeStream(openInputStream2, null, options);
                    openInputStream2.close();
                } else {
                    BitmapFactory.decodeByteArray(thumbnail, 0, thumbnail.length, options);
                }
                int i4 = options.outWidth;
                int i5 = options.outHeight;
                if (i5 > i2 || i4 > i) {
                    while (i5 / i3 >= i2 && i4 / i3 >= i) {
                        i3 *= 2;
                    }
                }
                options.inSampleSize = i3;
                options.inJustDecodeBounds = false;
                if (thumbnail == null) {
                    InputStream openInputStream3 = context.getContentResolver().openInputStream(uri);
                    if (openInputStream3 == null) {
                        String pii2 = Logger.pii(uri);
                        Logger.d("ImgLoadUtil", "cannot open file:" + pii2, new Object[0]);
                        return null;
                    }
                    bitmap = BitmapFactory.decodeStream(openInputStream3, null, options);
                    openInputStream3.close();
                } else {
                    bitmap = BitmapFactory.decodeByteArray(thumbnail, 0, thumbnail.length, options);
                }
                try {
                    if (bitmap != null) {
                        return f(bitmap, exifInterface);
                    }
                    String pii3 = Logger.pii(uri);
                    Logger.d("ImgLoadUtil", "cannot open file:" + pii3, new Object[0]);
                    return null;
                } catch (FileNotFoundException unused) {
                    bitmap2 = bitmap;
                    Logger.w("ImgLoadUtil", "not find file", new Object[0]);
                    return bitmap2;
                } catch (AccessDeniedException unused2) {
                    bitmap2 = bitmap;
                    Logger.w("ImgLoadUtil", "no access to uri", new Object[0]);
                    return bitmap2;
                }
            } else {
                openInputStream.close();
                return f(a2, exifInterface);
            }
        } catch (FileNotFoundException unused3) {
        } catch (AccessDeniedException unused4) {
        }
    }

    public static final int d(ExifInterface exifInterface) {
        Intrinsics.checkNotNullParameter(exifInterface, "exif");
        int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt == 6) {
            return 90;
        }
        if (attributeInt != 8) {
            return 0;
        }
        return 270;
    }

    public static final Bitmap e(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.preRotate((float) i);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    public static final Bitmap f(Bitmap bitmap, ExifInterface exifInterface) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(exifInterface, "exifInterface");
        return e(d(exifInterface), bitmap);
    }
}
