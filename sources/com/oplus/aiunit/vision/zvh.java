package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.opengl.transform.Line;
import com.oplus.gallery.foundation.opengl.transform.Polygon;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrintMatUtil.kt */
@SourceDebugExtension({"SMAP\nPrintMatUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrintMatUtil.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/PrintMatUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1864#2,3:113\n*S KotlinDebug\n*F\n+ 1 PrintMatUtil.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/PrintMatUtil\n*L\n101#1:113,3\n*E\n"})
/* loaded from: classes9.dex */
public final class zvh {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f13156a = false;
    public static String b = "PrintMatUtil";
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);
    public static final Lazy e = LazyKt.lazy(j.INSTANCE);
    public static final Lazy f = LazyKt.lazy(c.INSTANCE);

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<HashSet<Line>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<Line> invoke() {
            return new HashSet<>();
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<HashSet<PointF>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<PointF> invoke() {
            return new HashSet<>();
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<HashSet<Polygon>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<Polygon> invoke() {
            return new HashSet<>();
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<PointF, CharSequence> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: float : 0x000a: IGET  (r0v0 float A[REMOVE]) = (r2v0 android.graphics.PointF) android.graphics.PointF.x float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0014: IGET  (r2v1 float A[REMOVE]) = (r2v0 android.graphics.PointF) android.graphics.PointF.y float)] */
        public final CharSequence invoke(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "it");
            StringBuilder sb = new StringBuilder();
            sb.append(pointF.x);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(pointF.y);
            return sb.toString();
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "printRectFMatString start: ===========";
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $polygonStr;
        final /* synthetic */ String $rectFString;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, StringBuilder sb) {
            super(0);
            this.$rectFString = str;
            this.$polygonStr = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$rectFString + '\n' + ((Object) this.$polygonStr);
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "printRectFMatString end: ===========";
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "printRectFMatString open debugLog ";
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function1<RectF, CharSequence> {
        public static final i INSTANCE = new i();

        public i() {
            super(1);
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: float : 0x000a: IGET  (r0v0 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.left float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0014: IGET  (r1v0 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.bottom float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x001c: IGET  (r1v1 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.right float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0024: IGET  (r1v2 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.bottom float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x002c: IGET  (r1v3 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.right float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0034: IGET  (r1v4 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.top float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x003c: IGET  (r1v5 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.left float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0044: IGET  (r3v1 float A[REMOVE]) = (r3v0 android.graphics.RectF) android.graphics.RectF.top float)] */
        public final CharSequence invoke(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "it");
            StringBuilder sb = new StringBuilder();
            sb.append(rectF.left);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.bottom);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.right);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.bottom);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.right);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.top);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.left);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rectF.top);
            return sb.toString();
        }
    }

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<HashSet<RectF>> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<RectF> invoke() {
            return new HashSet<>();
        }
    }

    @JvmStatic
    public static final void a() {
        if (!bi8.u() || !f13156a) {
            kg8.c(b, 3, h.INSTANCE);
            return;
        }
        String str = CollectionsKt___CollectionsKt.joinToString$default((HashSet) e.getValue(), "\n", null, null, 0, null, i.INSTANCE, 30, null);
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : (HashSet) f.getValue()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append("\n");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(((Polygon) obj).getVertices(), null, null, null, 0, null, d.INSTANCE, 31, null));
            i2 = i3;
        }
        kg8.c(b, 3, e.INSTANCE);
        kg8.c(b, 3, new f(str, sb));
        kg8.c(b, 3, g.INSTANCE);
    }

    @JvmStatic
    public static final void b(boolean z) {
        b = "TransformSection_Tilt";
        f13156a = z;
        if (!z) {
            ((HashSet) c.getValue()).clear();
            ((HashSet) d.getValue()).clear();
            ((HashSet) e.getValue()).clear();
            ((HashSet) f.getValue()).clear();
        }
        kg8.c(b, 3, ewh.INSTANCE);
    }
}
