package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionRequestObserver.kt */
@SourceDebugExtension({"SMAP\nAiCompositionRequestObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionRequestObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionRequestObserver\n+ 2 AiCompositionDataConvertUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionDataConvertUtil\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n145#2,4:225\n150#2:231\n145#2,4:232\n150#2:238\n145#2,4:239\n150#2:245\n12271#3,2:229\n12271#3,2:236\n12271#3,2:243\n11065#3:246\n11400#3,3:247\n*S KotlinDebug\n*F\n+ 1 AiCompositionRequestObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionRequestObserver\n*L\n111#1:225,4\n111#1:231\n114#1:232,4\n114#1:238\n117#1:239,4\n117#1:245\n111#1:229,2\n114#1:236,2\n117#1:243,2\n118#1:246\n118#1:247,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ty {
    public static final List<zw> d;
    public static final Lazy<Integer> e = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Integer> f = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Integer> g = LazyKt.lazy(c.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final d f10571a = new d(this);
    public d4a b;
    public dz c;

    /* compiled from: AiCompositionRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("debug.gallery.rotationx", 0));
        }
    }

    /* compiled from: AiCompositionRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("debug.gallery.rotationy", 0));
        }
    }

    /* compiled from: AiCompositionRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("debug.gallery.rotationz", 0));
        }
    }

    /* compiled from: AiCompositionRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class d implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ty f10572a;

        public d(ty tyVar) {
            this.f10572a = tyVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r0v14. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r0v17. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r2v13. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r3v15. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r0v27. Raw type applied. Possible types: java.util.List<com.oplus.aiunit.vision.zw> */
        /* JADX WARN: Type inference failed for: r0v5, types: [T] */
        /* JADX WARN: Type inference failed for: r0v8, types: [T] */
        /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r0v59, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r0v78 */
        /* JADX WARN: Type inference failed for: r0v80 */
        /* JADX WARN: Type inference failed for: r0v83 */
        /* JADX WARN: Type inference failed for: r0v84 */
        /* JADX WARNING: Removed duplicated region for block: B:107:0x0219  */
        /* JADX WARNING: Removed duplicated region for block: B:111:0x0233  */
        /* JADX WARNING: Removed duplicated region for block: B:112:0x0246  */
        /* JADX WARNING: Removed duplicated region for block: B:116:0x0261  */
        /* JADX WARNING: Removed duplicated region for block: B:121:0x028b  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x02ca  */
        /* JADX WARNING: Removed duplicated region for block: B:130:0x02f0  */
        /* JADX WARNING: Removed duplicated region for block: B:131:0x02f5  */
        /* JADX WARNING: Removed duplicated region for block: B:135:0x037d  */
        /* JADX WARNING: Removed duplicated region for block: B:136:0x038b  */
        /* JADX WARNING: Removed duplicated region for block: B:139:0x0396  */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x03a4  */
        /* JADX WARNING: Removed duplicated region for block: B:143:0x03af  */
        /* JADX WARNING: Removed duplicated region for block: B:144:0x03bd  */
        /* JADX WARNING: Removed duplicated region for block: B:147:0x03c8  */
        /* JADX WARNING: Removed duplicated region for block: B:170:0x021c A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:172:0x0284 A[EDGE_INSN: B:172:0x0284->B:119:0x0284 ?: BREAK  , SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x0108  */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x0133  */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x0159  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x01ed  */
        /* JADX WARNING: Unknown variable types count: 2 */
        @Override // com.oplus.aiunit.vision.d4a.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(java.lang.Object r29, java.lang.String r30) {
            /*
            // Method dump skipped, instructions count: 1011
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ty.d.a(java.lang.Object, java.lang.String):void");
        }
    }

    static {
        zw zwVar = new zw("origin", new RectF(0.2f, 0.2f, 0.8f, 0.8f), AiCompositionRule.RULE_OF_THIRDS);
        RectF rectF = new RectF(0.1f, 0.2f, 0.5f, 0.4f);
        AiCompositionRule aiCompositionRule = AiCompositionRule.VERTICAL;
        d = CollectionsKt.listOf((Object[]) new zw[]{zwVar, new zw(VideoUtils.STRING_VIDEO_ASPECT_RATIO_1_1, rectF, aiCompositionRule), new zw(VideoUtils.STRING_VIDEO_ASPECT_RATIO_4_3, new RectF(0.3f, 0.4f, 0.8f, 0.6f), AiCompositionRule.HORIZONTAL), new zw(VideoUtils.STRING_VIDEO_ASPECT_RATIO_3_4, new RectF(0.0f, 0.0f, 1.0f, 1.0f), AiCompositionRule.DIAGONAL), new zw(VideoUtils.STRING_VIDEO_ASPECT_RATIO_9_16, new RectF(0.0f, 0.0f, 0.5f, 0.6f), AiCompositionRule.CENTER), new zw(VideoUtils.STRING_VIDEO_ASPECT_RATIO_16_9, new RectF(0.3f, 0.4f, 1.0f, 1.0f), AiCompositionRule.SYMMETRIC), new zw("wallpaper", new RectF(0.3f, 0.0f, 1.0f, 0.6f), AiCompositionRule.TRIANGLE), new zw("origin", new RectF(0.25f, 0.0f, 0.5f, 1.0f), aiCompositionRule), new zw("origin", new RectF(0.25f, 0.0f, 0.35f, 1.0f), aiCompositionRule)});
    }
}
