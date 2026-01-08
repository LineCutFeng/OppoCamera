package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.open.aiface.plugin.AIFaceConstant;
import com.oplus.aiunit.open.aipets.plugin.AIPetsConstant;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OS16AIUnitPluginState.kt */
/* loaded from: classes8.dex */
public final class bsd implements x1a {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2502a = LazyKt.lazy(new c(this));
    public final a b = a.INSTANCE;
    public final d c = d.INSTANCE;
    public final b d = b.INSTANCE;
    public final String e = "";
    public final String f = "";

    /* compiled from: OS16AIUnitPluginState.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: OS16AIUnitPluginState.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: OS16AIUnitPluginState.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<jg5> {
        final /* synthetic */ bsd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(bsd bsd) {
            super(0);
            this.this$0 = bsd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jg5 invoke() {
            this.this$0.getClass();
            ArrayList arrayList = new ArrayList();
            if (bq4.e("feature_is_device_support_ai_eliminate", false, 6)) {
                arrayList.add("aigc_sdinpainting");
                arrayList.add("aigc_segmentation");
                arrayList.add(DetectName.VISION_IMAGE_PROCESS);
                arrayList.add(DetectName.VISION_IMAGE_INTELLIGENT_REPEAT_MATTING);
                arrayList.add(DetectName.VISION_IMAGE_MASK_CONTOUR);
                arrayList.add(DetectName.VISION_IMAGE_PASSERBY_RECOGNITION);
                arrayList.add(DetectName.VISION_IMAGE_INTERACTIVE_SEG);
            }
            if (bq4.e("feature_is_support_expression_opt", false, 6)) {
                arrayList.add(GroupPhotoDetectorConstant.DETECT_NAME);
            }
            if (bq4.e("feature_is_support_ai_deblur", false, 6)) {
                arrayList.add(DetectName.VISION_IMAGE_DEBLUR);
            }
            if (bq4.e("feature_is_support_ai_dereflection", false, 6)) {
                arrayList.add(DetectName.VISION_IMAGE_DEREFLECTION);
            }
            if (bq4.e("feature_is_support_image_quality_enhance", false, 6)) {
                arrayList.add(DetectName.VISION_IMAGE_QUALITY_ENHANCEMENT);
            }
            if (bq4.e("feature_is_support_flaw_recommend", false, 6)) {
                arrayList.add("image_defect");
            }
            if (bq4.e("feature_is_support_ai_composition", false, 6)) {
                arrayList.add(DetectName.VISION_IMAGE_AI_COMPOSITION);
            }
            if (bq4.e("feature_is_support_ai_best_take", false, 6)) {
                arrayList.add(AIFaceConstant.DETECT_NAME);
            }
            if (bq4.e("feature_is_support_pet_classify", false, 6)) {
                arrayList.add(AIPetsConstant.DETECT_NAME);
            }
            if (bq4.e("feature_is_support_ai_lighting", false, 6)) {
                arrayList.add(CloudFillLightClient.DETECTOR_NAME_KEY);
            }
            return new jg5(arrayList);
        }
    }

    /* compiled from: OS16AIUnitPluginState.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> e() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final ai g() {
        return (ai) this.f2502a.getValue();
    }
}
