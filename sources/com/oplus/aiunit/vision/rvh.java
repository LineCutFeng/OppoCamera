package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewWatermarkSection.kt */
@SourceDebugExtension({"SMAP\nPreviewWatermarkSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewWatermarkSection.kt\ncom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewWatermarkSection$addWatermark$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,557:1\n1#2:558\n*E\n"})
/* loaded from: classes10.dex */
public final class rvh extends Lambda implements Function1<pqn, Unit> {
    final /* synthetic */ Bitmap $originBitmap;
    final /* synthetic */ yyl $preEffectTexture;
    final /* synthetic */ PreviewWatermarkSection this$0;

    /* compiled from: PreviewWatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function3<Boolean, Bitmap, yyl, Unit> {
        final /* synthetic */ yyl $preEffectTexture;
        final /* synthetic */ pqn $watermarkEditResult;
        final /* synthetic */ PreviewWatermarkSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PreviewWatermarkSection previewWatermarkSection, pqn pqn, yyl yyl) {
            super(3);
            this.this$0 = previewWatermarkSection;
            this.$watermarkEditResult = pqn;
            this.$preEffectTexture = yyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap, yyl yyl) {
            invoke(bool.booleanValue(), bitmap, yyl);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap, yyl yyl) {
            PreviewWatermarkSection previewWatermarkSection = this.this$0;
            Bitmap bitmap2 = this.$watermarkEditResult.e;
            yyl yyl2 = this.$preEffectTexture;
            Intrinsics.checkNotNullExpressionValue(yyl2, "$preEffectTexture");
            if (!previewWatermarkSection.p("drawContentProcessUploadTexture", yyl2, bitmap2)) {
                kg8.K("PreviewWatermarkSection", "[drawContentProcessUploadTexture] watermark condition is inValid", null);
            } else if (yyl == null) {
                kg8.o("PreviewWatermarkSection", "[drawContentProcessUploadTexture] uploadBitmapTexture is null.", null);
            } else {
                vn6 vn6 = previewWatermarkSection.b;
                if (vn6.g.e(bitmap2, vn6.b.d)) {
                    yyl2.i();
                    vn6.b.e = yyl;
                    previewWatermarkSection.c.d0(yyl);
                    previewWatermarkSection.r(new svh(previewWatermarkSection));
                    return;
                }
                kg8.K("PreviewWatermarkSection", "[drawContentProcessUploadTexture] pushPreEffect fail.", null);
            }
        }
    }

    /* compiled from: PreviewWatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ PreviewWatermarkSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PreviewWatermarkSection previewWatermarkSection) {
            super(0);
            this.this$0 = previewWatermarkSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.q();
        }
    }

    /* compiled from: PreviewWatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kim.g(R$string.picture3d_ai_filter_toast_add_failed);
        }
    }

    /* compiled from: PreviewWatermarkSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ pqn $watermarkEditResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(pqn pqn) {
            super(0);
            this.$watermarkEditResult = pqn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDrawWatermarkContent] code: " + this.$watermarkEditResult.b + " msg: " + this.$watermarkEditResult.c;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rvh(PreviewWatermarkSection previewWatermarkSection, Bitmap bitmap, yyl yyl) {
        super(1);
        this.this$0 = previewWatermarkSection;
        this.$originBitmap = bitmap;
        this.$preEffectTexture = yyl;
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
        isn n;
        Intrinsics.checkNotNullParameter(pqn, "watermarkEditResult");
        if (pqn.f8620a) {
            PreviewWatermarkSection previewWatermarkSection = this.this$0;
            PreviewWatermarkSection.k(pqn.e, previewWatermarkSection, new a(previewWatermarkSection, pqn, this.$preEffectTexture));
            isn n2 = this.this$0.n();
            if (n2 != null) {
                n2.b(WatermarkPattern.PATTERN_FRAME, null);
            }
            RectF rectF = pqn.d;
            if (!(rectF == null || (n = this.this$0.n()) == null)) {
                n.l(rectF);
            }
            PreviewWatermarkSection previewWatermarkSection2 = this.this$0;
            previewWatermarkSection2.b.f11337a.b(OperationType.WATERMARK_OPERATION_ADD, previewWatermarkSection2.l(), this.$originBitmap);
            PreviewWatermarkSection previewWatermarkSection3 = this.this$0;
            previewWatermarkSection3.r(new b(previewWatermarkSection3));
            return;
        }
        WatermarkCode watermarkCode = pqn.b;
        if (watermarkCode != null && watermarkCode == WatermarkCode.DRAW_BACKGROUND_EXCEED_LIMIT) {
            kg8.e("PreviewWatermarkSection", "[onDrawWatermarkBg] bitmapHeightExceedLimit.", null);
            this.this$0.r(c.INSTANCE);
        }
        PreviewWatermarkSection previewWatermarkSection4 = this.this$0;
        WatermarkCode watermarkCode2 = pqn.b;
        Integer valueOf = watermarkCode2 != null ? Integer.valueOf(watermarkCode2.ordinal()) : null;
        String str = pqn.c;
        previewWatermarkSection4.getClass();
        if (valueOf != null) {
            valueOf.intValue();
            if (!(str == null || (o = previewWatermarkSection4.o()) == null)) {
                i0o.d(valueOf.intValue(), str, o.f7819a);
            }
        }
        kg8.u("PreviewWatermarkSection", null, new d(pqn), 2);
    }
}
