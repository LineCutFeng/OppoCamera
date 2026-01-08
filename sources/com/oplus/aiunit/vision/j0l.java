package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.k0l;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SolutionsSpec2.kt */
/* loaded from: classes8.dex */
public final class j0l extends k0l {
    public final b c = new b();
    public final a d = new a();
    public final c e = new c();

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class a extends k0l.a {
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final String g;

        public a() {
            Locale locale = Locale.ROOT;
            String lowerCase = "id".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.b = lowerCase;
            String lowerCase2 = "capacity".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.c = lowerCase2;
            String lowerCase3 = "aspectRatio".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            this.d = lowerCase3;
            String lowerCase4 = MapBundleKey.MapObjKey.OBJ_SRC.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            this.e = lowerCase4;
            String lowerCase5 = "thumbnail".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            this.f = lowerCase5;
            String lowerCase6 = "orientation".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            this.g = lowerCase6;
        }
    }

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class b extends k0l.b {
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        public b() {
            Locale locale = Locale.ROOT;
            String lowerCase = "solutions".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.b = lowerCase;
            String lowerCase2 = "template".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.c = lowerCase2;
            String lowerCase3 = "poster".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            this.d = lowerCase3;
            String lowerCase4 = "join".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            this.e = lowerCase4;
            String lowerCase5 = "solution".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            this.f = lowerCase5;
        }
    }

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class c extends k0l.c {

        /* renamed from: a  reason: collision with root package name */
        public final String f5711a;
        public final String b;

        public c() {
            Locale locale = Locale.ROOT;
            String lowerCase = "vertical".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.f5711a = lowerCase;
            String lowerCase2 = "horizontal".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.b = lowerCase2;
        }
    }
}
