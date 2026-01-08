package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.k0l;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SolutionsSpec2.kt */
/* loaded from: classes8.dex */
public final class c0l extends k0l {
    public final c c = new c();
    public final a d = new a();
    public final d e = new d();
    public final b f = new b();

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
            String lowerCase = "name".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.b = lowerCase;
            String lowerCase2 = "capacity".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.c = lowerCase2;
            String lowerCase3 = "width".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            this.d = lowerCase3;
            String lowerCase4 = "height".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            this.e = lowerCase4;
            String lowerCase5 = "id".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            this.f = lowerCase5;
            String lowerCase6 = "type".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            this.g = lowerCase6;
            Intrinsics.checkNotNullExpressionValue("borders".toLowerCase(locale), "toLowerCase(...)");
        }
    }

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class b {
    }

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class c extends k0l.b {
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final String g;
        public final String h;

        public c() {
            Locale locale = Locale.ROOT;
            String lowerCase = "solution".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.b = lowerCase;
            String lowerCase2 = "scene".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.c = lowerCase2;
            String lowerCase3 = Downloads.Impl.COLUMN_APP_DATA.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            this.d = lowerCase3;
            String lowerCase4 = "component".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            this.e = lowerCase4;
            String lowerCase5 = "value".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            this.f = lowerCase5;
            String lowerCase6 = "valueArray".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            this.g = lowerCase6;
            String lowerCase7 = MapController.ITEM_LAYER_TAG.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
            this.h = lowerCase7;
        }
    }

    /* compiled from: SolutionsSpec2.kt */
    /* loaded from: classes8.dex */
    public static class d extends k0l.c {
    }
}
