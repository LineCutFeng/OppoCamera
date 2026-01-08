package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.au1;
import com.oplus.aiunit.vision.d5d;
import com.oplus.aiunit.vision.ijm;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitStrokeSeeker.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002J)\u0010\f\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\u0002R\u001b\u0010\u0011\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitStrokeSeeker;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Stroke;", "Lkotlin/ParameterName;", "name", "stroke", "", "block", "setOnStrokeChangeListener", "", "alpha", "setOnAlphaChangeListener", "h", "Lkotlin/Lazy;", "getPopOffsetX", "()I", "popOffsetX", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeToolkitStrokeSeeker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitStrokeSeeker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitStrokeSeeker\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n215#2,2:252\n215#2,2:254\n215#2,2:258\n1855#3,2:256\n*S KotlinDebug\n*F\n+ 1 DeToolkitStrokeSeeker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitStrokeSeeker\n*L\n75#1:252,2\n185#1:254,2\n203#1:258,2\n195#1:256,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitStrokeSeeker extends ConstraintLayout {
    public static final /* synthetic */ int q = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Map<Paint.Stroke, DeToolkitCheckedImageView> f16287a;
    public DeToolkitCheckedImageView b;
    public Integer c;
    public final SeekBar d;
    public final View e;
    public final TextView f;
    public final Drawable g;
    public final Lazy h;
    public final int i;
    public final long j;
    public final Interpolator k;
    public final ValueAnimator l;
    public final ValueAnimator m;
    public float n;
    public Function1<? super Paint.Stroke, Unit> o;
    public Function1<? super Integer, Unit> p;

    /* compiled from: DeToolkitStrokeSeeker.kt */
    /* loaded from: classes4.dex */
    public static final class a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DeToolkitStrokeSeeker f16288a;

        public a(DeToolkitStrokeSeeker deToolkitStrokeSeeker) {
            this.f16288a = deToolkitStrokeSeeker;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            DeToolkitStrokeSeeker.a(this.f16288a, seekBar, i);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            int progress = seekBar.getProgress();
            DeToolkitStrokeSeeker deToolkitStrokeSeeker = this.f16288a;
            DeToolkitStrokeSeeker.a(deToolkitStrokeSeeker, seekBar, progress);
            if (deToolkitStrokeSeeker.n < 0.0f) {
                deToolkitStrokeSeeker.n = deToolkitStrokeSeeker.f.getTranslationY();
            }
            deToolkitStrokeSeeker.m.cancel();
            ValueAnimator valueAnimator = deToolkitStrokeSeeker.l;
            valueAnimator.cancel();
            valueAnimator.start();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            DeToolkitStrokeSeeker deToolkitStrokeSeeker = this.f16288a;
            ValueAnimator valueAnimator = deToolkitStrokeSeeker.m;
            valueAnimator.cancel();
            deToolkitStrokeSeeker.l.cancel();
            valueAnimator.start();
        }
    }

    /* compiled from: DeToolkitStrokeSeeker.kt */
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_popup_size) / 2) - this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_padding)) - (this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_thumb_size) / 2));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitStrokeSeeker(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x004e: ARITH  (r3v0 int A[REMOVE]) = (r6v1 int) / (10 int)), ('%' char)] */
    public static final void a(DeToolkitStrokeSeeker deToolkitStrokeSeeker, SeekBar seekBar, int i) {
        int i2;
        float f;
        int i3;
        deToolkitStrokeSeeker.getClass();
        if (i < 10) {
            i = 10;
        }
        if (deToolkitStrokeSeeker.getLayoutDirection() == 1) {
            f = (float) deToolkitStrokeSeeker.getPopOffsetX();
            i2 = (((seekBar.getMeasuredWidth() - seekBar.getPaddingStart()) - seekBar.getPaddingEnd()) * i) / seekBar.getMax();
        } else {
            f = (float) ((((seekBar.getMeasuredWidth() - seekBar.getPaddingStart()) - seekBar.getPaddingEnd()) * i) / seekBar.getMax());
            i2 = deToolkitStrokeSeeker.getPopOffsetX();
        }
        float f2 = f - ((float) i2);
        TextView textView = deToolkitStrokeSeeker.f;
        textView.setTranslationX(f2);
        StringBuilder sb = new StringBuilder();
        sb.append(i / 10);
        sb.append('%');
        textView.setText(sb.toString());
        Integer num = deToolkitStrokeSeeker.c;
        if (num != null) {
            int intValue = num.intValue();
            int max = (i * 255) / seekBar.getMax();
            Drawable drawable = deToolkitStrokeSeeker.g;
            if (drawable != null) {
                drawable.setTint(ijm.a(intValue, max));
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
            if (seekBar.getProgress() < 10) {
                i3 = 10;
            } else {
                i3 = seekBar.getProgress();
            }
            Function1<? super Integer, Unit> function1 = deToolkitStrokeSeeker.p;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i3 / 10));
            }
        }
    }

    private final int getPopOffsetX() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final void b(View view) {
        int i;
        int i2;
        DeToolkitCheckedImageView deToolkitCheckedImageView = this.b;
        if (deToolkitCheckedImageView != null) {
            i = deToolkitCheckedImageView.hashCode();
        } else {
            i = 0;
        }
        if (view != null) {
            i2 = view.hashCode();
        } else {
            i2 = 0;
        }
        if (i != i2) {
            DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.b;
            if (deToolkitCheckedImageView2 != null) {
                deToolkitCheckedImageView2.setChecked(false);
            }
            DeToolkitCheckedImageView deToolkitCheckedImageView3 = (DeToolkitCheckedImageView) view;
            this.b = deToolkitCheckedImageView3;
            if (deToolkitCheckedImageView3 != null) {
                deToolkitCheckedImageView3.setChecked(true);
            }
        }
    }

    public final void setOnAlphaChangeListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.p = function1;
    }

    public final void setOnStrokeChangeListener(Function1<? super Paint.Stroke, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.o = function1;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitStrokeSeeker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DeToolkitStrokeSeeker(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitStrokeSeeker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt.lazy(new b(context));
        this.i = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_padding);
        context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_padding_half);
        this.j = 200;
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_color_item_opacity_inout);
        Intrinsics.checkNotNullExpressionValue(loadInterpolator, "loadInterpolator(context…color_item_opacity_inout)");
        this.k = loadInterpolator;
        this.l = ValueAnimator.ofInt(0, 255);
        this.m = ValueAnimator.ofInt(255, 0);
        this.n = -99999.0f;
        LayoutInflater.from(context).inflate(R$layout.de_toolkit_stroke_seeker, (ViewGroup) this, true);
        Log.d("PAINT:DeToolkitStrokeSeeker", "seeker init");
        Map<Paint.Stroke, DeToolkitCheckedImageView> mapOf = MapsKt.mapOf(TuplesKt.to(Paint.Stroke.TYPE1, findViewById(R$id.de_toolkit_stroke_1)), TuplesKt.to(Paint.Stroke.TYPE2, findViewById(R$id.de_toolkit_stroke_2)), TuplesKt.to(Paint.Stroke.TYPE3, findViewById(R$id.de_toolkit_stroke_3)), TuplesKt.to(Paint.Stroke.TYPE4, findViewById(R$id.de_toolkit_stroke_4)), TuplesKt.to(Paint.Stroke.TYPE5, findViewById(R$id.de_toolkit_stroke_5)));
        this.f16287a = mapOf;
        for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry : mapOf.entrySet()) {
            DeToolkitCheckedImageView value = entry.getValue();
            value.setChecked(false);
            value.setOnClickListener(new au1(2, this, entry.getKey()));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView = this.f16287a.get(Paint.Stroke.TYPE1);
        if (deToolkitCheckedImageView != null) {
            deToolkitCheckedImageView.setContentDescription(getContext().getString(R$string.de_toolkit_stroke_weight, 1));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.f16287a.get(Paint.Stroke.TYPE2);
        if (deToolkitCheckedImageView2 != null) {
            deToolkitCheckedImageView2.setContentDescription(getContext().getString(R$string.de_toolkit_stroke_weight, 2));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView3 = this.f16287a.get(Paint.Stroke.TYPE3);
        if (deToolkitCheckedImageView3 != null) {
            deToolkitCheckedImageView3.setContentDescription(getContext().getString(R$string.de_toolkit_stroke_weight, 3));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView4 = this.f16287a.get(Paint.Stroke.TYPE4);
        if (deToolkitCheckedImageView4 != null) {
            deToolkitCheckedImageView4.setContentDescription(getContext().getString(R$string.de_toolkit_stroke_weight, 4));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView5 = this.f16287a.get(Paint.Stroke.TYPE5);
        if (deToolkitCheckedImageView5 != null) {
            deToolkitCheckedImageView5.setContentDescription(getContext().getString(R$string.de_toolkit_stroke_weight, 5));
        }
        View findViewById = findViewById(R$id.de_toolkit_seekbar_popup_text);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.de_toolkit_seekbar_popup_text)");
        TextView textView = (TextView) findViewById;
        this.f = textView;
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.de_toolkit_seekbar_popup_indicator);
        this.g = drawable;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        View findViewById2 = findViewById(R$id.de_toolkit_divider);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.de_toolkit_divider)");
        this.e = findViewById2;
        View findViewById3 = findViewById(R$id.de_toolkit_seekbar);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.de_toolkit_seekbar)");
        SeekBar seekBar = (SeekBar) findViewById3;
        this.d = seekBar;
        seekBar.setMax(1000);
        seekBar.setOnSeekBarChangeListener(new a(this));
        d5d d5d = new d5d(this, 1);
        this.l.setDuration(this.j);
        this.l.setInterpolator(this.k);
        this.l.addUpdateListener(d5d);
        this.m.setDuration(this.j);
        this.m.setInterpolator(this.k);
        this.m.addUpdateListener(d5d);
    }
}
