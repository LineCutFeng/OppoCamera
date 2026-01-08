package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisSpeedUIController.kt */
/* loaded from: classes10.dex */
public final class y49 extends pe6 {
    public r86 A;
    public GifSynthesisViewModel B;
    public COUISeekBar C;
    public TextView D;
    public ConstraintLayout E;
    public final Lazy F = LazyKt.lazy(new d(this));
    public final Lazy G = LazyKt.lazy(new c(this));
    public final Lazy H = LazyKt.lazy(new b(this));

    /* compiled from: GifSynthesisSpeedUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ y49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y49 y49) {
            super(0);
            this.this$0 = y49;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelOffset(R$dimen.picture3d_gif_speed_container_bar_height_landscape));
        }
    }

    /* compiled from: GifSynthesisSpeedUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ y49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y49 y49) {
            super(0);
            this.this$0 = y49;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelOffset(R$dimen.picture3d_gif_speed_container_bar_margin_bottom));
        }
    }

    /* compiled from: GifSynthesisSpeedUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ y49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y49 y49) {
            super(0);
            this.this$0 = y49;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelOffset(R$dimen.picture3d_gif_speed_container_bar_margin_bottom_landscape));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y49(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ConstraintLayout constraintLayout = this.E;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
            constraintLayout = null;
        }
        i0(constraintLayout, false);
        RelativeLayout relativeLayout = this.i;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "mPreviewArea");
        zln.p(relativeLayout, 0, 0, 0, 0, 7);
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_gif_synthesis_preview_speed;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        if (pd6.f8441a.b()) {
            ConstraintLayout constraintLayout3 = this.E;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
                constraintLayout3 = null;
            }
            i0(constraintLayout3, false);
            z0();
        }
        if (kw6.t(pd6.f8441a)) {
            ConstraintLayout constraintLayout4 = this.E;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
                constraintLayout2 = null;
            } else {
                constraintLayout2 = constraintLayout4;
            }
            zln.p(constraintLayout2, 0, 0, 0, ((Number) this.F.getValue()).intValue(), 7);
            RelativeLayout relativeLayout = this.i;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "mPreviewArea");
            zln.p(relativeLayout, 0, 0, 0, ((Number) this.H.getValue()).intValue(), 7);
            return;
        }
        ConstraintLayout constraintLayout5 = this.E;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
            constraintLayout = null;
        } else {
            constraintLayout = constraintLayout5;
        }
        zln.p(constraintLayout, 0, 0, 0, ((Number) this.G.getValue()).intValue(), 7);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        x49 x49;
        r86 r86;
        GifSynthesisDataManager gifSynthesisDataManager;
        zd6 zd6 = this.p;
        GifSynthesisViewModel gifSynthesisViewModel = null;
        if (zd6 instanceof x49) {
            x49 = (x49) zd6;
        } else {
            x49 = null;
        }
        if (x49 != null) {
            r86 = x49.b;
        } else {
            r86 = null;
        }
        this.A = r86;
        if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null)) {
            gifSynthesisViewModel = gifSynthesisDataManager.b();
        }
        this.B = gifSynthesisViewModel;
        PhotoEditorView photoEditorView = zd6.c;
        photoEditorView.Y = true;
        photoEditorView.t();
        z0();
    }

    public final void z0() {
        View inflate = this.e.inflate(R$layout.picture_gif_synthesis_speed_toolbar_layout, this.f, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.E = constraintLayout;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
            constraintLayout = null;
        }
        View findViewById = constraintLayout.findViewById(R$id.seekbar_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.C = (COUISeekBar) findViewById;
        ConstraintLayout constraintLayout3 = this.E;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
            constraintLayout3 = null;
        }
        View findViewById2 = constraintLayout3.findViewById(R$id.gif_speed_value);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView = (TextView) findViewById2;
        this.D = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBarText");
            textView = null;
        }
        textView.setTextSize(1, 20.0f);
        COUISeekBar cOUISeekBar = this.C;
        if (cOUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            cOUISeekBar = null;
        }
        cOUISeekBar.setMax(13);
        GifSynthesisViewModel gifSynthesisViewModel = this.B;
        if (gifSynthesisViewModel != null) {
            float floatValue = Float.valueOf(gifSynthesisViewModel.b).floatValue();
            cOUISeekBar.setProgress((int) ((1.5f - floatValue) * 10.0f));
            TextView textView2 = this.D;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarText");
                textView2 = null;
            }
            textView2.setText(this.q.getString(R$string.picture_gif_synthesis_play_speed, String.valueOf(floatValue)));
        }
        cOUISeekBar.setOnSeekBarChangeListener(new a(this));
        vrf.b bVar = vrf.l;
        ConstraintLayout constraintLayout4 = this.E;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
            constraintLayout4 = null;
        }
        bVar.getClass();
        vrf.b.a(constraintLayout4);
        ConstraintLayout constraintLayout5 = this.E;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarLayout");
        } else {
            constraintLayout2 = constraintLayout5;
        }
        x(constraintLayout2, false, true);
    }

    /* compiled from: GifSynthesisSpeedUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a implements COUISeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y49 f12399a;

        /* compiled from: GifSynthesisSpeedUIController.kt */
        /* renamed from: com.oplus.aiunit.vision.y49$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0581a extends Lambda implements Function0<String> {
            final /* synthetic */ float $resultSpeed;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0581a(float f) {
                super(0);
                this.$resultSpeed = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onProgressChanged] resultSpeed = " + this.$resultSpeed;
            }
        }

        public a(y49 y49) {
            this.f12399a = y49;
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            boolean z2;
            float f;
            GifSynthesisDataManager gifSynthesisDataManager;
            GifSynthesisDataManager.a aVar;
            y49 y49 = this.f12399a;
            y49.getClass();
            NumberFormat instance = NumberFormat.getInstance(Locale.ENGLISH);
            Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type java.text.DecimalFormat");
            DecimalFormat decimalFormat = (DecimalFormat) instance;
            decimalFormat.applyPattern("0.#");
            boolean z3 = true;
            if (i < 0 || i >= 14) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                r86 r86 = y49.A;
                if (r86 == null || (gifSynthesisDataManager = r86.H) == null || (aVar = gifSynthesisDataManager.f) == null || aVar.f15273a != 2) {
                    z3 = false;
                }
                if (z3) {
                    f = 0.2f;
                } else {
                    f = 0.5f;
                }
            } else {
                f = ((float) (15 - i)) / 10.0f;
            }
            String format = decimalFormat.format(Float.valueOf(f));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            float parseFloat = Float.parseFloat(format);
            kg8.i("GifSynthesisSpeedUIController", new C0581a(parseFloat), 2);
            TextView textView = y49.D;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarText");
                textView = null;
            }
            textView.setText(y49.q.getString(R$string.picture_gif_synthesis_play_speed, String.valueOf(parseFloat)));
            GifSynthesisViewModel gifSynthesisViewModel = y49.B;
            if (gifSynthesisViewModel != null) {
                gifSynthesisViewModel.a0(OperateMode.EDIT, parseFloat);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        }
    }
}
