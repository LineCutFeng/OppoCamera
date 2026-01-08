package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewWatermarkSection.kt */
/* loaded from: classes10.dex */
public final class tvh extends Lambda implements Function1<pqn, Unit> {
    final /* synthetic */ isn $imagePack;
    final /* synthetic */ PreviewWatermarkSection this$0;

    /* compiled from: PreviewWatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function3<Boolean, Bitmap, yyl, Unit> {
        final /* synthetic */ isn $imagePack;
        final /* synthetic */ pqn $result;
        final /* synthetic */ PreviewWatermarkSection this$0;

        /* compiled from: PreviewWatermarkSection.kt */
        /* renamed from: com.oplus.aiunit.vision.tvh$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0476a extends Lambda implements Function0<Unit> {
            final /* synthetic */ PreviewWatermarkSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0476a(PreviewWatermarkSection previewWatermarkSection) {
                super(0);
                this.this$0 = previewWatermarkSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.q();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(isn isn, PreviewWatermarkSection previewWatermarkSection, pqn pqn) {
            super(3);
            this.$imagePack = isn;
            this.this$0 = previewWatermarkSection;
            this.$result = pqn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap, yyl yyl) {
            invoke(bool.booleanValue(), bitmap, yyl);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap, yyl yyl) {
            this.$imagePack.e();
            PreviewWatermarkSection previewWatermarkSection = this.this$0;
            previewWatermarkSection.b.f11337a.b(OperationType.WATERMARK_OPERATION_REMOVE, previewWatermarkSection.l(), null);
            PreviewWatermarkSection previewWatermarkSection2 = this.this$0;
            previewWatermarkSection2.r(new C0476a(previewWatermarkSection2));
            Bitmap bitmap2 = this.$result.e;
            if (bitmap2 != null) {
                PreviewWatermarkSection previewWatermarkSection3 = this.this$0;
                yyl yyl2 = previewWatermarkSection3.b.b.e;
                Intrinsics.checkNotNullExpressionValue(yyl2, "getPreEffectTexture(...)");
                vn6 vn6 = previewWatermarkSection3.b;
                if (!vn6.g.e(bitmap2, vn6.b.d) || yyl == null) {
                    kg8.e("PreviewWatermarkSection", "[removeWatermarkProcessUploadTexture] failed. ", null);
                    return;
                }
                yyl2.i();
                vn6.b.e = yyl;
                previewWatermarkSection3.c.d0(yyl);
                previewWatermarkSection3.r(new uvh(previewWatermarkSection3));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tvh(PreviewWatermarkSection previewWatermarkSection, isn isn) {
        super(1);
        this.this$0 = previewWatermarkSection;
        this.$imagePack = isn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
        invoke(pqn);
        return Unit.INSTANCE;
    }

    public final void invoke(pqn pqn) {
        nwn o;
        Intrinsics.checkNotNullParameter(pqn, "result");
        if (pqn.f8620a) {
            PreviewWatermarkSection previewWatermarkSection = this.this$0;
            PreviewWatermarkSection.k(pqn.e, previewWatermarkSection, new a(this.$imagePack, previewWatermarkSection, pqn));
            return;
        }
        PreviewWatermarkSection previewWatermarkSection2 = this.this$0;
        WatermarkCode watermarkCode = pqn.b;
        Integer valueOf = watermarkCode != null ? Integer.valueOf(watermarkCode.ordinal()) : null;
        String str = pqn.c;
        previewWatermarkSection2.getClass();
        if (valueOf != null) {
            valueOf.intValue();
            if (!(str == null || (o = previewWatermarkSection2.o()) == null)) {
                i0o.d(valueOf.intValue(), str, o.f7819a);
            }
        }
        kg8.o("PreviewWatermarkSection", "[removeWatermark] code: " + pqn.b + " ,msg: " + pqn.c, null);
    }
}
