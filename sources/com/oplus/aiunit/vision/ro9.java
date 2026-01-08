package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.OplusUhdrInfoStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.io.FileDescriptor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class ro9 {

    /* renamed from: a  reason: collision with root package name */
    public static final ro9 f9558a = new ro9();
    public static final Bitmap.Config b = Bitmap.Config.ALPHA_8;
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: HdrExtendRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.a());
        }
    }

    /* compiled from: HdrExtendRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $contentUri;
        final /* synthetic */ int $sampleSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri, int i) {
            super(0);
            this.$contentUri = uri;
            this.$sampleSize = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestUhdrResource contentUri:" + this.$contentUri + ", sampleSize: " + this.$sampleSize;
        }
    }

    /* compiled from: HdrExtendRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<Bitmap, UltraHdrInfo> $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Pair<Bitmap, UltraHdrInfo> pair) {
            super(0);
            this.$this_apply = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestUhdrResource grayImage:" + a42.v(this.$this_apply.getFirst()) + " hdrInfo:" + this.$this_apply.getSecond().toDetailString();
        }
    }

    /* compiled from: HdrExtendRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $maxLength;
        final /* synthetic */ Bitmap $newBmp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, Bitmap bitmap, Bitmap bitmap2) {
            super(0);
            this.$maxLength = i;
            this.$bitmap = bitmap;
            this.$newBmp = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("scaleBitmap. maxLength=");
            sb.append(this.$maxLength);
            sb.append(", ");
            sb.append(a42.v(this.$bitmap));
            sb.append(" -> ");
            Bitmap bitmap = this.$newBmp;
            Intrinsics.checkNotNullExpressionValue(bitmap, "$newBmp");
            sb.append(a42.v(bitmap));
            return sb.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable, kotlin.Pair] */
    @JvmStatic
    public static final Pair a(Context context, Uri uri, String str) {
        Bitmap bitmap;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(uri, "contentUri");
            kg8.c("HdrExtendRequester", 3, new zo9(str, uri));
            qi8.d("requestOplusUhdrResource.".concat(str));
            th = 0;
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            try {
                fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ);
                byte[] extensionData = fileExtendedContainer.getExtensionData("local.uhdr.gainmap.info");
                if (extensionData == null) {
                    kg8.s("HdrExtendRequester", 3, th, ap9.INSTANCE, 4);
                    return th;
                }
                byte[] extensionData2 = fileExtendedContainer.getExtensionData("local.uhdr.gainmap.data");
                if (extensionData2 != null) {
                    bitmap = BitmapFactory.decodeByteArray(extensionData2, 0, extensionData2.length, new BitmapFactory.Options());
                } else {
                    bitmap = th;
                }
                if (bitmap == null) {
                    kg8.s("HdrExtendRequester", 3, th, bp9.INSTANCE, 4);
                    return th;
                }
                UltraHdrInfo e = new OplusUhdrInfoStruct(extensionData).a();
                if (e == null) {
                    kg8.s("HdrExtendRequester", 3, th, dp9.INSTANCE, 4);
                    return th;
                }
                if (((Boolean) c.getValue()).booleanValue()) {
                    kg8.c("HdrExtendRequester", 3, new cp9(bitmap, e));
                }
                return new Pair(bitmap, e);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Exception e2) {
            kg8.l("HdrExtendRequester", 3, "requestOplusUhdrResource: ", e2);
            return th;
        } finally {
            qi8.g();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: kotlin.Pair<android.graphics.Bitmap, com.oplus.gallery.addon.graphics.UltraHdrInfo> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @JvmStatic
    public static final Pair<Bitmap, UltraHdrInfo> b(Context context, Uri uri, int i) {
        Pair<Bitmap, UltraHdrInfo> pair;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "contentUri");
            kg8.c("HdrExtendRequester", 3, new b(uri, i));
            th = 0;
            qi8.d("requestUhdrResource." + uri);
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (openFileDescriptor != null) {
                try {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                    Pair<Bitmap, UltraHdrInfo> e = ihe.e(fileDescriptor, i);
                    if (e != null) {
                        kg8.c("HdrExtendRequester", 3, new c(e));
                    } else {
                        e = null;
                    }
                    pair = e;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return pair;
        } catch (Exception e2) {
            kg8.l("HdrExtendRequester", 3, "requestUhdrResource: ", e2);
            return null;
        } finally {
            qi8.g();
        }
    }

    public static Bitmap c(Bitmap bitmap, int i) {
        if (i <= 0) {
            return bitmap;
        }
        Bitmap w = w52.w(bitmap, i, false);
        kg8.c("HdrExtendRequester", 3, new d(i, bitmap, w));
        Intrinsics.checkNotNullExpressionValue(w, "also(...)");
        return w;
    }
}
