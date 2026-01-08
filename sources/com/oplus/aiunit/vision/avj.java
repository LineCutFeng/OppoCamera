package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SelfAlbumHelper.kt */
@SourceDebugExtension({"SMAP\nSelfAlbumHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfAlbumHelper.kt\ncom/oplus/gallery/business_lib/helper/SelfAlbumHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,141:1\n13309#2,2:142\n13309#2,2:144\n13309#2,2:146\n13309#2,2:148\n11065#2:150\n11400#2,3:151\n11065#2:156\n11400#2,3:157\n13309#2,2:162\n13309#2,2:164\n37#3,2:154\n37#3,2:160\n*S KotlinDebug\n*F\n+ 1 SelfAlbumHelper.kt\ncom/oplus/gallery/business_lib/helper/SelfAlbumHelper\n*L\n40#1:142,2\n53#1:144,2\n67#1:146,2\n83#1:148,2\n104#1:150\n104#1:151,3\n109#1:156\n109#1:157,3\n123#1:162,2\n135#1:164,2\n104#1:154,2\n109#1:160,2\n*E\n"})
/* loaded from: classes8.dex */
public final class avj {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2115a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SelfAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.model_myalbums_folders);
        }
    }

    @JvmStatic
    public static final String[] a() {
        String[] c = c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
        ArrayList arrayList = new ArrayList(c.length);
        for (String str : c) {
            Intrinsics.checkNotNull(str);
            arrayList.add(new oj5(str).d());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @JvmStatic
    public static final String[] b() {
        String[] c = c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
        ArrayList arrayList = new ArrayList(c.length);
        for (String str : c) {
            Intrinsics.checkNotNull(str);
            arrayList.add(new oj5(str).e());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String[] c() {
        return (String[]) f2115a.getValue();
    }

    @JvmStatic
    public static final String[] d(boolean z) {
        if (z) {
            return b();
        }
        return a();
    }

    @JvmStatic
    public static final String e(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "root");
        Intrinsics.checkNotNullParameter(str3, "selfAlbumName");
        if (str != null) {
            String i = dg2.i(str);
            String[] c = c();
            Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
            for (String str4 : c) {
                Intrinsics.checkNotNull(str4);
                String b = new oj5(str4).b(str2);
                Intrinsics.checkNotNull(i);
                if (StringsKt.startsWith(i, b, true)) {
                    return new oj5(str4).h(str2, str3);
                }
            }
        }
        return oj5.k.h(str2, str3);
    }

    @JvmStatic
    public static final String f(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "bucketName");
        if (str == null) {
            return oj5.k.g(str2);
        }
        String[] c = c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
        for (String str3 : c) {
            Intrinsics.checkNotNull(str3);
            if (StringsKt.startsWith(str, new oj5(str3).c(), true)) {
                return new oj5(str3).g(str2);
            }
        }
        return oj5.k.g(str2);
    }

    @JvmStatic
    public static final String g(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(str2, "bucketDisplayName");
        String[] c = c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
        for (String str3 : c) {
            Intrinsics.checkNotNull(str3);
            if (StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null)) {
                return new oj5(str3).g(str2);
            }
        }
        return oj5.k.g(str2);
    }

    @JvmStatic
    public static final String h(String str, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (z) {
            str2 = OplusEnvironment.e();
        } else {
            str2 = OplusEnvironment.g();
        }
        if (str2 == null) {
            return "";
        }
        String[] c = c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-SELF_ALBUM_FOLDERS>(...)");
        int length = c.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str3 = "";
                break;
            }
            String str4 = c[i];
            Intrinsics.checkNotNull(str4);
            str3 = new oj5(str4).b(str2);
            if (StringsKt.startsWith(str, str3, true)) {
                break;
            }
            i++;
        }
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    @JvmStatic
    public static final boolean i(String str) {
        if (str != null) {
            oj5 oj5 = oj5.e;
            if (StringsKt.startsWith(str, oj5.k.c(), true) || StringsKt.startsWith(str, oj5.l.c(), true)) {
                return true;
            }
        }
        return false;
    }
}
