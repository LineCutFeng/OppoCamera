package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.Constants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SaveInformationUtils.kt */
@SourceDebugExtension({"SMAP\nSaveInformationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveInformationUtils.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/SaveInformationUtils\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,475:1\n29#2:476\n29#2:477\n29#2:478\n37#3,2:479\n*S KotlinDebug\n*F\n+ 1 SaveInformationUtils.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/SaveInformationUtils\n*L\n113#1:476\n217#1:477\n238#1:478\n294#1:479,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ubj {

    /* renamed from: a  reason: collision with root package name */
    public static String f10744a;

    @JvmStatic
    public static final String a(String str, String str2, String str3) {
        int i = StringsKt__StringsKt.lastIndexOf$default(str, str2, 0, false, 6, (Object) null);
        if (i < 0 || i >= str.length()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (Intrinsics.areEqual(str3, TtmlNode.RUBY_BEFORE)) {
            while (true) {
                i--;
                if (i < 0 || (!Character.isDigit(str.charAt(i)) && str.charAt(i) != '.')) {
                    break;
                }
                sb.insert(0, str.charAt(i));
            }
        } else {
            int length = str2.length() + i;
            while (length < str.length() && (Character.isDigit(str.charAt(length)) || str.charAt(length) == '.')) {
                sb.append(str.charAt(length));
                length++;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String b(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default(str, "front", false, 2, (Object) null)) {
            return "front camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "micro", false, 2, (Object) null)) {
            return "micro camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "macro", false, 2, (Object) null)) {
            return "macro camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "ultra wide", false, 2, (Object) null)) {
            return "ultra wide camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "wide", false, 2, (Object) null)) {
            return "wide camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "tele", false, 2, (Object) null)) {
            return "tele camera";
        }
        if (StringsKt__StringsKt.contains$default(str, "back", false, 2, (Object) null)) {
            return "back camera";
        }
        return "";
    }

    @JvmStatic
    public static final String c(String str) {
        boolean z;
        qlc g;
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default(str, "cover_cache/", false, 2, (Object) null)) {
            return null;
        }
        int i = StringsKt__StringsKt.lastIndexOf$default(str, "content:", 0, false, 6, (Object) null);
        int i2 = StringsKt__StringsKt.lastIndexOf$default(str, Constants.STRING_VALUE_UNSET, 0, false, 6, (Object) null);
        if (!(i == -1 || i2 == -1)) {
            str = str.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        if (str.length() <= 0) {
            z2 = false;
        }
        if (((!z2 || !(StringsKt__StringsKt.contains$default(str, "video/", false, 2, (Object) null))) && !(StringsKt__StringsKt.contains$default(str, "images/", false, 2, (Object) null))) || (g = fwb.g(Uri.parse(str))) == null) {
            return "";
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.######");
        return mu4.b(decimalFormat.format(g.C()), '+', decimalFormat.format(g.E()));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, java.lang.String] */
    @JvmStatic
    public static final String d(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        try {
            Cursor cursor = query;
            th = 0;
            if (cursor != null && cursor.moveToFirst()) {
                return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            }
            Unit unit = Unit.INSTANCE;
            return th;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f9, code lost:
        if (kotlin.text.StringsKt__StringsKt.contains$default(r2, com.oplus.gallery.foundation.util.brandconfig.ProductBrand.REALME_BRAND.getBrand(), false, 2, (java.lang.Object) null) == false) goto L_0x00fc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x016f  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String e(java.lang.String r8) {
        /*
        // Method dump skipped, instructions count: 553
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ubj.e(java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final String f(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.oplus.product.model");
        arrayList.add("com.oplus.lens.model");
        arrayList.add("com.oplus.lens.focal_length");
        arrayList.add("com.oplus.lens.max_aperture_value");
        arrayList.add("com.apple.quicktime.model");
        arrayList.add("com.apple.quicktime.camera.lens_model");
        arrayList.add("com.xiaomi.product.marketname");
        arrayList.add("com.android.marketing_name");
        for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{"$"}, false, 0, 6, (Object) null)) {
            String[] strArr = (String[]) StringsKt__StringsKt.split$default(str2, new String[]{"^"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length >= 2 && arrayList.contains(strArr[0])) {
                if (Intrinsics.areEqual(strArr[0], "com.oplus.lens.model")) {
                    strArr[1] = b(strArr[1]);
                }
                sb.append(strArr[0]);
                sb.append("=");
                sb.append(strArr[1]);
                sb.append(Constants.DataMigration.SPLIT_TAG);
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
