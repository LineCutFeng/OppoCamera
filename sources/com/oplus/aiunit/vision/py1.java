package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseWatermarkVM.kt */
/* loaded from: classes10.dex */
public abstract class py1 extends s96 {
    public jsn f;
    public jsn g;
    public d4a h;
    public jsn i;
    public final b j = new b(this);
    public final oy1 k = new oy1(this);

    /* compiled from: BaseWatermarkVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8739a;

        static {
            int[] iArr = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacyWatermarkStyle.REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8739a = iArr;
        }
    }

    /* compiled from: BaseWatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ py1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(py1 py1) {
            super(1);
            this.this$0 = py1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Intrinsics.checkNotNullParameter(d4a, "it");
            py1 py1 = this.this$0;
            py1.getClass();
            String b = d4a.c().b();
            AvEffect.k0.f14113a.getClass();
            if (Intrinsics.areEqual(b, AvEffect.k0.b)) {
                d4a d4a2 = py1.h;
                oy1 oy1 = py1.k;
                if (d4a2 != null) {
                    d4a2.h(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, oy1);
                    d4a2.h(Const.KEY_WATERMARK_TRANSPARENT, oy1);
                    d4a2.h(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, oy1);
                }
                d4a.e(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, oy1);
                d4a.e(Const.KEY_WATERMARK_TRANSPARENT, oy1);
                d4a.e(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, oy1);
                py1.h = d4a;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public py1(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public abstract void o(Function1<? super mp6, Unit> function1);

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            han.l(xpa, "OperatingVM/EffectUsage", this.j);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            d4a d4a = this.h;
            if (d4a != null) {
                oy1 oy1 = this.k;
                d4a.h(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, oy1);
                d4a.h(Const.KEY_WATERMARK_TRANSPARENT, oy1);
                d4a.h(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, oy1);
            }
            xpa.h("OperatingVM/EffectUsage", this.j);
        }
    }

    public final void q(mp6 mp6, WatermarkCode watermarkCode) {
        Intrinsics.checkNotNullParameter(mp6, "resultState");
        Intrinsics.checkNotNullParameter(watermarkCode, "code");
        if (mp6.c != 0) {
            int ordinal = watermarkCode.ordinal();
            jsn jsn = this.f;
            String str = mp6.d;
            Intrinsics.checkNotNullParameter(str, "errorMsg");
            c0o.a("2006025011", new p0o(ordinal, str, jsn));
        }
    }
}
