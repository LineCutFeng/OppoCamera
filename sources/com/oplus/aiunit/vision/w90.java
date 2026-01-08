package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteQueryBuilder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: AigcMarkInfoUtils.kt */
@SourceDebugExtension({"SMAP\nAigcMarkInfoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AigcMarkInfoUtils.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AigcMarkInfoUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: classes10.dex */
public final class w90 {

    /* renamed from: a  reason: collision with root package name */
    public static String f11606a = "";

    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String a(String str) {
        boolean z;
        String str2;
        Intrinsics.checkParameterIsNotNull(str, "$this$base64Decode");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            return str3;
        }
        try {
            Result.Companion companion = Result.Companion;
            byte[] decode = Base64.decode(str, 0);
            Intrinsics.checkExpressionValueIsNotNull(decode, "Base64.decode(this, Base64.DEFAULT)");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.UTF_8");
            str2 = Result.m99constructorimpl(new String(decode, charset));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            str2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(str2);
        if (r0 != null) {
            i0c.d(tmm.f10424a, "TrackExt", tmm.b(r0), null, 12);
        }
        if (!Result.m105isFailureimpl(str2)) {
            str3 = str2;
        }
        return str3;
    }

    public static float b(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public static final byte[] c(String str) {
        boolean z;
        Object obj;
        Object obj2;
        Intrinsics.checkParameterIsNotNull(str, "$this$compress");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            byte[] bytes = "".getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            Result.Companion companion = Result.Companion;
            byte[] bytes2 = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes2);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = byteArrayInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    gZIPOutputStream.write(bArr, 0, read);
                    gZIPOutputStream.flush();
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayInputStream, null);
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            Unit unit2 = (Unit) obj2;
            CloseableKt.closeFinally(gZIPOutputStream, null);
            obj = Result.m99constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m105isFailureimpl(obj);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkExpressionValueIsNotNull(byteArray, "outputStream.toByteArray()");
        return byteArray;
    }

    public static final String d(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, "data");
        StringBuilder sb = new StringBuilder("");
        for (byte b : bArr) {
            int i = b;
            if (b < 0) {
                i = b + 256;
            }
            if (i < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i == 1 ? 1 : 0));
        }
        String sb2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(sb2, "buf.toString()");
        return sb2;
    }

    @JvmStatic
    public static final String e(phc phc) {
        String b;
        if (phc == null || (b = gg8.b(new Object[]{ydb.h(phc)}, 1, "{\"AIGC\":%s}", "format(...)")) == null) {
            return "";
        }
        return b;
    }

    @JvmStatic
    public static final phc f(String str) {
        JSONObject jSONObject;
        String jSONObject2;
        Intrinsics.checkNotNullParameter(str, "userComment");
        Gson gson = ydb.f12510a;
        try {
            jSONObject = new JSONObject(str).optJSONObject("AIGC");
        } catch (Exception e) {
            kg8.o("JsonUtil", "optJSONObject", e);
            jSONObject = null;
        }
        if (jSONObject == null || (jSONObject2 = jSONObject.toString()) == null) {
            return null;
        }
        return (phc) ydb.c(jSONObject2, phc.class);
    }

    @JvmStatic
    public static final Pair g() {
        String i = bq4.i("product_brand", null);
        if (Intrinsics.areEqual(i, ProductBrand.ONEPLUS_BRAND.getBrand()) && !bq4.e("is_region_cn", false, 6)) {
            return new Pair("ONEPLUS", "001191440300080768342L10035");
        }
        if (Intrinsics.areEqual(i, ProductBrand.REALME_BRAND.getBrand())) {
            return new Pair("REALME", "001191500112MA6016FM5C10035");
        }
        return new Pair("OPPO", "001191441900748032117510035");
    }

    public static int h(int i, int i2, long j) {
        if (System.currentTimeMillis() - j > TextUtil.ONE_DAY) {
            return Math.max(i2, 0);
        }
        return i + i2;
    }

    public static boolean i(long j, long j2, int i) {
        int i2;
        long j3;
        long j4 = 0;
        if (i >= 5) {
            if (i == 10000) {
                j4 = 2592000000L;
            } else if (i == 5000) {
                j4 = TextUtil.ONE_DAY;
            } else {
                int i3 = i / 5;
                if (j2 <= CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
                    i2 = 5;
                } else {
                    int i4 = (int) (j2 / 26214400);
                    if (j2 % 26214400 != 0) {
                        i4++;
                    }
                    i2 = Math.min(i4 * 5, 25);
                }
                if (i3 >= i2) {
                    j3 = 28800000;
                } else if (i3 <= 1) {
                    j3 = 60000;
                } else if (i3 <= 5) {
                    j3 = 300000;
                } else if (i3 <= 10) {
                    j3 = 600000;
                } else {
                    j3 = 1200000;
                }
                j4 = j3;
            }
        }
        if (j + j4 > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public static float[] j(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f3 - f;
        float f8 = f4 - f2;
        int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
        if (i == 0 && f8 == 0.0f) {
            return null;
        }
        if (f8 == 0.0f) {
            return new float[]{f5, f2};
        }
        if (i == 0) {
            return new float[]{f, f6};
        }
        float f9 = f8 / f7;
        float f10 = f2 - (f * f9);
        float f11 = (((f6 * f9) + f5) - (f9 * f10)) / ((f9 * f9) + 1.0f);
        return new float[]{f11, (f9 * f11) + f10};
    }

    public static PointF k(Matrix matrix, float f, float f2) {
        if (matrix == null) {
            kg8.I("MathUtils", "projectionPoint, appliedMatrix is null!!");
            return new PointF(f, f2);
        }
        float[] fArr = {f, f2};
        matrix.mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    public static void l(Uri uri, SQLiteQueryBuilder sQLiteQueryBuilder) {
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("distinct");
            if (!TextUtils.isEmpty(queryParameter) && Boolean.parseBoolean(queryParameter)) {
                sQLiteQueryBuilder.setDistinct(true);
            }
        }
    }

    public static final int m(int i, String str) {
        Integer num;
        int i2;
        Integer intOrNull;
        try {
            Result.Companion companion = Result.Companion;
            if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                i2 = i;
            } else {
                i2 = intOrNull.intValue();
            }
            num = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Integer valueOf = Integer.valueOf(i);
        if (Result.m105isFailureimpl(num)) {
            num = valueOf;
        }
        return ((Number) num).intValue();
    }

    public static final long n(long j, String str) {
        Long l;
        long j2;
        Long longOrNull;
        try {
            Result.Companion companion = Result.Companion;
            if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
                j2 = j;
            } else {
                j2 = longOrNull.longValue();
            }
            l = Result.m99constructorimpl(Long.valueOf(j2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Long valueOf = Long.valueOf(j);
        if (Result.m105isFailureimpl(l)) {
            l = valueOf;
        }
        return ((Number) l).longValue();
    }

    public static PointF o(Matrix matrix, float f, float f2) {
        if (matrix == null) {
            kg8.I("MathUtils", "unprojectionPoint, appliedMatrix is null!!");
            return new PointF(f, f2);
        }
        Matrix matrix2 = new Matrix();
        matrix2.reset();
        if (!matrix.invert(matrix2)) {
            return new PointF(f, f2);
        }
        float[] fArr = {f, f2};
        matrix2.mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    public static float p(float f, Matrix matrix) {
        if (matrix == null) {
            kg8.I("MathUtils", "unprojectionRadius, appliedMatrix is null!!");
            return f;
        }
        Matrix matrix2 = new Matrix();
        matrix2.reset();
        if (matrix.invert(matrix2)) {
            return matrix2.mapRadius(f);
        }
        return f;
    }
}
