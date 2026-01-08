package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionHelper.kt */
@SourceDebugExtension({"SMAP\nAiCompositionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n766#2:134\n857#2,2:135\n*S KotlinDebug\n*F\n+ 1 AiCompositionHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionHelper\n*L\n88#1:134\n88#1:135,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ix {

    /* compiled from: AiCompositionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateCropRect. invalid rect.";
        }
    }

    /* compiled from: AiCompositionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $cropRatio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RectF rectF) {
            super(0);
            this.$cropRatio = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateCropRect. invalid cropRatio" + this.$cropRatio;
        }
    }

    public static RectF a(RectF rectF, RectF rectF2) {
        boolean z;
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "cropRatio");
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            kg8.s("AiCompositionHelper", 3, null, a.INSTANCE, 4);
            return new RectF();
        }
        if (rectF2.left < 0.0f || rectF2.top < 0.0f || rectF2.right > 1.0f || rectF2.bottom > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (rectF2.isEmpty() || z) {
            kg8.s("AiCompositionHelper", 3, null, new b(rectF2), 4);
            return new RectF();
        }
        float max = Math.max(rectF.width(), rectF.height());
        float f = rectF.left;
        float f2 = rectF.top;
        return new RectF((rectF2.left * max) + f, (rectF2.top * max) + f2, (rectF2.right * max) + f, (max * rectF2.bottom) + f2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0073 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x001d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List b(com.oplus.aiunit.vision.xpa r5) {
        /*
            if (r5 == 0) goto L_0x0077
            java.lang.String r0 = ""
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "OperatingVM/FindRecordsAfterNonparametric"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.d(r5, r1, r0)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L_0x0077
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x001d:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x007b
            java.lang.Object r1 = r5.next()
            r2 = r1
            com.oplus.aiunit.vision.yde r2 = (com.oplus.aiunit.vision.yde) r2
            java.lang.String r3 = r2.e()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$z r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.z.f14127a
            r4.getClass()
            java.lang.String r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.z.b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L_0x0070
            java.lang.String r3 = r2.e()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$a0 r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.a0.f14093a
            r4.getClass()
            java.lang.String r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.a0.b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L_0x0070
            java.lang.String r3 = r2.e()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$k0 r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.k0.f14113a
            r4.getClass()
            java.lang.String r4 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.k0.b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L_0x0070
            java.lang.String r2 = r2.e()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$c0 r3 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.c0.f14097a
            r3.getClass()
            java.lang.String r3 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.c0.b
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L_0x0070
            r2 = 1
            goto L_0x0071
        L_0x0070:
            r2 = 0
        L_0x0071:
            if (r2 == 0) goto L_0x001d
            r0.add(r1)
            goto L_0x001d
        L_0x0077:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L_0x007b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ix.b(com.oplus.aiunit.vision.xpa):java.util.List");
    }

    public static LinkedHashMap c(ala ala) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] stringArray = ala.Y().getResources().getStringArray(R$array.picture3d_editor_array_ai_composition_thumbnail_type_str);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_ai_composition_thumbnail_type, ala.Y().getContext());
        if (stringArray.length == b2.length) {
            int length = stringArray.length;
            for (int i = 0; i < length; i++) {
                String str = stringArray[i];
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                linkedHashMap.put(str, Integer.valueOf(b2[i]));
            }
        } else {
            kg8.s("AiCompositionHelper", 3, null, jx.INSTANCE, 4);
        }
        return linkedHashMap;
    }
}
