package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import androidx.annotation.WorkerThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.settingpage.R$style;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MatrixUtil.kt */
@SourceDebugExtension({"SMAP\nMatrixUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MatrixUtil.kt\ncom/oplus/gallery/videoeditorpage/utlis/MatrixUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n1#2:246\n1726#3,3:247\n*S KotlinDebug\n*F\n+ 1 MatrixUtil.kt\ncom/oplus/gallery/videoeditorpage/utlis/MatrixUtilKt\n*L\n199#1:247,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ehc {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f3689a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    public static void a(AbstractPlugin abstractPlugin, String str, tt7 tt7) {
        if (TextUtils.isEmpty(str)) {
            kg8.n("BRFileHelper", "doCopyFileForBackup, targetPath is empty");
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(tt7.b);
            FileOutputStream fileOutputStream = new FileOutputStream(abstractPlugin.getFileDescriptor(str));
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            kg8.o("BRFileHelper", "doCopyFileForBackup, e = ", e);
        }
    }

    public static boolean b(AbstractPlugin abstractPlugin, String str, tt7 tt7) {
        if (!TextUtils.isEmpty(str)) {
            try {
                FileInputStream fileInputStream = new FileInputStream(abstractPlugin.getFileDescriptor(str));
                FileOutputStream fileOutputStream = new FileOutputStream(tt7.b);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr, 0, 1024);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                kg8.o("BRFileHelper", "copyForRestore, error=", e);
                return false;
            }
        } else {
            kg8.o("BRFileHelper", "copyForRestore, failed! input null", null);
            return false;
        }
    }

    @WorkerThread
    public static int c(CloudDataType cloudDataType, String str) {
        return CloudDataBase.k(cloudDataType).h().b(str);
    }

    public static String d(float[] fArr) {
        boolean z;
        chc chc = chc.INSTANCE;
        Intrinsics.checkNotNullParameter(fArr, "array");
        Intrinsics.checkNotNullParameter(chc, "elementFormat");
        Intrinsics.checkNotNullParameter("\n", "rowSeparator");
        Intrinsics.checkNotNullParameter(", ", "elementSeparator");
        if (16 == fArr.length) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return CollectionsKt___CollectionsKt.joinToString$default(RangesKt.until(0, 4), "\n", null, null, 0, null, new dhc(4, ", ", chc, fArr, 4), 30, null);
        }
        throw new IllegalArgumentException("Array size must be equal to rows * cols".toString());
    }

    @JvmStatic
    public static final boolean e(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        return StringsKt__StringsJVMKt.equals(GalleryOpenProvider.STRING_TRUE, Uri.parse(str).getQueryParameter(amj.X), true);
    }

    @JvmStatic
    public static final String f(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String queryParameter = Uri.parse(str).getQueryParameter(amj.b0);
        kg8.F("QueryParseUtils", "[getQueryGroupId] groupId = " + queryParameter + ", keyword = " + str);
        return queryParameter;
    }

    @JvmStatic
    public static final int g(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("QueryParseUtils", "getQueryLabelId keyword is null ", null);
            return -1;
        }
        String queryParameter = Uri.parse(str).getQueryParameter(amj.V);
        if (TextUtils.isEmpty(queryParameter)) {
            return -1;
        }
        kg8.e("QueryParseUtils", k03.b("getQueryLabelId labelId = ", queryParameter, ", keyword = ", str), null);
        try {
            Intrinsics.checkNotNull(queryParameter);
            return Integer.parseInt(queryParameter);
        } catch (NumberFormatException unused) {
            kg8.K("QueryParseUtils", "getQueryLabelId err w: " + queryParameter, null);
            return -1;
        }
    }

    @JvmStatic
    public static final String h(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String queryParameter = Uri.parse(str).getQueryParameter(amj.T);
        kg8.F("QueryParseUtils", "[getQueryWord] word = " + queryParameter + ", keyword = " + str);
        if (queryParameter == null) {
            return queryParameter;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = queryParameter.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final boolean i(long j, long j2) {
        if (j == -1 || (j & j2) != j2) {
            return false;
        }
        return true;
    }

    public static String j(FileDescriptor fileDescriptor) {
        try {
            FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
                    byteArrayOutputStream.close();
                    fileInputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Exception e) {
            kg8.I("BRFileHelper", "[readFromFileDescriptor] e = " + e);
            return null;
        }
    }

    public static void k(SpannableStringBuilder spannableStringBuilder, String str, Context context) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(str, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null);
        if (i >= 0) {
            spannableStringBuilder.setSpan(new TextAppearanceSpan(context, R$style.BoldTextView), i, str.length() + i, 33);
        }
    }

    @WorkerThread
    public static void l(String str, boolean z, CloudDataType cloudDataType) {
        String valueOf = String.valueOf(z);
        fk3 fk3 = new fk3();
        fk3.a(str);
        fk3.b = valueOf;
        CloudDataBase.k(cloudDataType).h().c(fk3);
    }

    @WorkerThread
    public static void m(CloudDataType cloudDataType, String str, String str2) {
        fk3 fk3 = new fk3();
        fk3.a(str);
        fk3.b = str2;
        CloudDataBase.k(cloudDataType).h().c(fk3);
    }

    public static ArrayList n(List list, double d, double d2) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() >= 4) {
            float f = ((PointF) list.get(0)).x;
            float f2 = ((PointF) list.get(0)).y;
            float f3 = (((((PointF) list.get(2)).x - f) + 1.0f) / 2.0f) + f;
            float f4 = (((((PointF) list.get(2)).y - f2) + 1.0f) / 2.0f) + f2;
            double d3 = (-3.141592653589793d * d) / 180.0d;
            for (int i = 0; i < list.size(); i++) {
                PointF pointF = (PointF) list.get(i);
                double d4 = (double) f3;
                double d5 = (double) f4;
                double d6 = ((((double) (pointF.x - f3)) * d2) + d4) - d4;
                double d7 = ((((double) (pointF.y - f4)) * d2) + d5) - d5;
                arrayList.add(new PointF((float) (((Math.cos(d3) * d6) - (Math.sin(d3) * d7)) + d4), (float) ((Math.cos(d3) * d7) + (Math.sin(d3) * d6) + d5)));
            }
        }
        return arrayList;
    }

    public static boolean o(FileDescriptor fileDescriptor, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            kg8.I("BRFileHelper", "[writeToFile] e = " + e);
            return false;
        }
    }
}
