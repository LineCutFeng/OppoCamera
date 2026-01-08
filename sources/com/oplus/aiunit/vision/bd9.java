package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GroupPhotoSaver.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSaver.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoSaver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,765:1\n1#2:766\n*E\n"})
/* loaded from: classes9.dex */
public final class bd9 {
    public static final Lazy<String> b = LazyKt.lazy(a.INSTANCE);
    public static final Bitmap.CompressFormat c = Bitmap.CompressFormat.JPEG;

    /* renamed from: a  reason: collision with root package name */
    public long f2318a;

    /* compiled from: GroupPhotoSaver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + y11.g.f;
        }
    }

    /* compiled from: GroupPhotoSaver.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f2319a;
        public final byte[] b;
        public final byte[] c;
        public final mn7 d;
        public final tt7 e;
        public final Uri f;
        public final fue g;
        public final nc9 h;
        public final int i;
        public final long j;
        public final ColorSpace k;
        public final boolean l;

        public b(Bitmap bitmap, byte[] bArr, byte[] bArr2, mn7 mn7, tt7 tt7, Uri uri, fue fue, nc9 nc9, int i, long j, ColorSpace colorSpace, boolean z) {
            Intrinsics.checkNotNullParameter(bitmap, "srcMainImage");
            Intrinsics.checkNotNullParameter(mn7, "faceDataPack");
            Intrinsics.checkNotNullParameter(tt7, "srcFile");
            Intrinsics.checkNotNullParameter(uri, "srcUri");
            Intrinsics.checkNotNullParameter(fue, "srcPath");
            Intrinsics.checkNotNullParameter(nc9, "srcOptimizedState");
            Intrinsics.checkNotNullParameter(colorSpace, "srcColorSpace");
            this.f2319a = bitmap;
            this.b = bArr;
            this.c = bArr2;
            this.d = mn7;
            this.e = tt7;
            this.f = uri;
            this.g = fue;
            this.h = nc9;
            this.i = i;
            this.j = j;
            this.k = colorSpace;
            this.l = z;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(b.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoSaver.SaveParams");
            b bVar = (b) obj;
            if (!Intrinsics.areEqual(this.f2319a, bVar.f2319a)) {
                return false;
            }
            byte[] bArr = this.b;
            if (bArr != null) {
                byte[] bArr2 = bVar.b;
                if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                    return false;
                }
            } else if (bVar.b != null) {
                return false;
            }
            byte[] bArr3 = this.c;
            if (bArr3 != null) {
                byte[] bArr4 = bVar.c;
                if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                    return false;
                }
            } else if (bVar.c != null) {
                return false;
            }
            if (Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && this.i == bVar.i && this.j == bVar.j && Intrinsics.areEqual(this.k, bVar.k) && this.l == bVar.l) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f2319a.hashCode() * 31;
            int i2 = 0;
            byte[] bArr = this.b;
            if (bArr != null) {
                i = Arrays.hashCode(bArr);
            } else {
                i = 0;
            }
            int i3 = (hashCode + i) * 31;
            byte[] bArr2 = this.c;
            if (bArr2 != null) {
                i2 = Arrays.hashCode(bArr2);
            }
            int hashCode2 = this.d.hashCode();
            int hashCode3 = this.e.hashCode();
            int hashCode4 = this.f.hashCode();
            int hashCode5 = this.g.hashCode();
            return Boolean.hashCode(this.l) + ((this.k.hashCode() + u8b.a(this.j, (((this.h.hashCode() + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((i3 + i2) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + this.i) * 31, 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SaveParams(srcMainImage=");
            sb.append(this.f2319a);
            sb.append(", srcLegacySubImage=");
            tb.b(this.b, sb, ", srcCompatSubImage=");
            tb.b(this.c, sb, ", faceDataPack=");
            sb.append(this.d);
            sb.append(", srcFile=");
            sb.append(this.e);
            sb.append(", srcUri=");
            sb.append(this.f);
            sb.append(", srcPath=");
            sb.append(this.g);
            sb.append(", srcOptimizedState=");
            sb.append(this.h);
            sb.append(", rotation=");
            sb.append(this.i);
            sb.append(", dateTaken=");
            sb.append(this.j);
            sb.append(", srcColorSpace=");
            sb.append(this.k);
            sb.append(", isNeedChangeSuffix=");
            return lg2.c(sb, this.l, ')');
        }
    }

    public static String b(String str) {
        StringBuffer stringBuffer = new StringBuffer(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath());
        stringBuffer.append("/Camera/");
        stringBuffer.append(str);
        stringBuffer.append(".jpg");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }

    public static ParcelFileDescriptor c(Context context, Uri uri, String str) {
        Object obj;
        qi8.d("getFileDescriptorSafely");
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, str);
            qi8.g();
            obj = Result.m99constructorimpl(openFileDescriptor);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.G(3, "GroupPhotoSaver", "[getFileDescriptorSafely], open fd fail:" + r2.getMessage());
            qi8.g();
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (ParcelFileDescriptor) obj;
    }

    public static String d(String str) {
        boolean z;
        int i;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (i = StringsKt__StringsKt.lastIndexOf$default(str, ".", 0, false, 6, (Object) null)) <= 0 || i >= str.length()) {
            return str;
        }
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x010c  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.content.Context r19, com.oplus.aiunit.vision.bd9.b r20, com.oplus.aiunit.vision.q99.v r21, kotlin.coroutines.Continuation r22) {
        /*
        // Method dump skipped, instructions count: 287
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bd9.a(android.content.Context, com.oplus.aiunit.vision.bd9$b, com.oplus.aiunit.vision.q99$v, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x02d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(android.content.Context r23, com.oplus.aiunit.vision.bd9.b r24, com.oplus.aiunit.vision.q99.v r25, kotlin.jvm.functions.Function1 r26, kotlin.coroutines.Continuation r27) {
        /*
        // Method dump skipped, instructions count: 859
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bd9.e(android.content.Context, com.oplus.aiunit.vision.bd9$b, com.oplus.aiunit.vision.q99$v, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
