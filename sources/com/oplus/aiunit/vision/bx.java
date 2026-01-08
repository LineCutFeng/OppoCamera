package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionDataConvertUtil.kt */
@SourceDebugExtension({"SMAP\nAiCompositionDataConvertUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionDataConvertUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionDataConvertUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,202:1\n1549#2:203\n1620#2,3:204\n766#2:212\n857#2,2:213\n766#2:215\n857#2,2:216\n1855#2,2:218\n12271#3,2:207\n12271#3,2:209\n26#4:211\n*S KotlinDebug\n*F\n+ 1 AiCompositionDataConvertUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionDataConvertUtil\n*L\n133#1:203\n133#1:204,3\n184#1:212\n184#1:213,2\n190#1:215\n190#1:216,2\n193#1:218,2\n148#1:207,2\n166#1:209,2\n172#1:211\n*E\n"})
/* loaded from: classes10.dex */
public final class bx {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2561a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AiCompositionDataConvertUtil.kt */
    @SourceDebugExtension({"SMAP\nAiCompositionDataConvertUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionDataConvertUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionDataConvertUtil$highFrequencyRuleValues$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n766#2:203\n857#2,2:204\n*S KotlinDebug\n*F\n+ 1 AiCompositionDataConvertUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionDataConvertUtil$highFrequencyRuleValues$2\n*L\n54#1:203\n54#1:204,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends Integer>> {
        public static final a INSTANCE = new a();

        /* compiled from: AiCompositionDataConvertUtil.kt */
        /* renamed from: com.oplus.aiunit.vision.bx$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0123a extends Lambda implements Function0<String> {
            final /* synthetic */ List<Integer> $invalidRuleValues;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0123a(List<Integer> list) {
                super(0);
                this.$invalidRuleValues = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("Invalid high frequency rules exist. ");
                String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$invalidRuleValues));
                Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                sb.append(arrays);
                return sb.toString();
            }
        }

        /* compiled from: AiCompositionDataConvertUtil.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ List<Integer> $validHighRuleValues;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<Integer> list) {
                super(0);
                this.$validHighRuleValues = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("High frequency rules loaded. ");
                String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$validHighRuleValues));
                Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                sb.append(arrays);
                return sb.toString();
            }
        }

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.Integer>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends Integer> invoke() {
            List<Integer> list;
            int[] intArray;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Resources resources = context.getResources();
            if (resources == null || (intArray = resources.getIntArray(R$array.picture3d_editor_array_ai_composition_high_frequency_rules_index)) == null || (list = ArraysKt.toList(intArray)) == null) {
                list = CollectionsKt.emptyList();
            }
            List<Integer> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                int intValue = ((Number) obj).intValue();
                AiCompositionRule.Companion.getClass();
                if (true ^ (intValue >= 0 && intValue < AiCompositionRule.getEntries().size())) {
                    arrayList.add(obj);
                }
            }
            boolean z = !arrayList.isEmpty();
            pzb pzb = pzb.f8756a;
            if (z) {
                kg8.s("AiCompositionDataConvertUtil", pzb.hashCode(), null, new C0123a(arrayList), 4);
            }
            List<? extends Integer> minus = CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt.toSet(arrayList));
            kg8.c("AiCompositionDataConvertUtil", pzb.hashCode(), new b(minus));
            return minus;
        }
    }

    /* compiled from: AiCompositionDataConvertUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rebuildCropInfoList, Warning! CropInfo may dirty data";
        }
    }

    /* compiled from: AiCompositionDataConvertUtil.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rebuildCropInfoList, Warning! filter dirty data cause list length miss match!";
        }
    }

    /* compiled from: AiCompositionDataConvertUtil.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rebuildCropInfoList, Warning! filter dirty data of empty composition name.";
        }
    }

    /* compiled from: AiCompositionDataConvertUtil.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $i;
        final /* synthetic */ List<RectF> $recommendCompositionRectSet;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.graphics.RectF> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<? extends RectF> list, int i) {
            super(0);
            this.$recommendCompositionRectSet = list;
            this.$i = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rebuildCropInfoList, Warning! filter dirty date of RectF: " + this.$recommendCompositionRectSet.get(this.$i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ae, code lost:
        if (r14.isEmpty() == false) goto L_0x00b3;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.LinkedList<com.oplus.aiunit.vision.zw> a(java.util.List<java.lang.String> r21, java.util.List<? extends android.graphics.RectF> r22, java.util.List<java.lang.Integer> r23) {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bx.a(java.util.List, java.util.List, java.util.List):java.util.LinkedList");
    }
}
