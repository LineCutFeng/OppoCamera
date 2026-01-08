package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.aiunit.vision.cu;
import com.oplus.aiunit.vision.ijm;
import com.oplus.aiunit.vision.ml4;
import com.oplus.aiunit.vision.n75;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.p75;
import com.oplus.aiunit.vision.q75;
import com.oplus.aiunit.vision.r75;
import com.oplus.aiunit.vision.s75;
import com.oplus.aiunit.vision.t75;
import com.oplus.aiunit.vision.tbb;
import com.oplus.aiunit.vision.u75;
import com.oplus.aiunit.vision.yg4;
import com.oplus.aiunit.vision.zg4;
import com.oplus.aiunit.vision.zr2;
import com.oplus.channel.client.utils.Constants;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitColorPicker.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u0004H\u0002R\u001b\u0010\u000f\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorPicker;", "Landroid/widget/LinearLayout;", "Lkotlin/Function1;", "", "", Constants.METHOD_CALLBACK, "setOnColorSelectedListener", "", "isDark", "setDarkTheme", "getWindowSize", "r", "Lkotlin/Lazy;", "getPopOffsetX", "()I", "popOffsetX", "", "u", "getStableColors", "()Ljava/util/List;", "stableColors", "paint_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nDeToolkitColorPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitColorPicker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorPicker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,928:1\n1549#2:929\n1620#2,3:930\n1#3:933\n*S KotlinDebug\n*F\n+ 1 DeToolkitColorPicker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorPicker\n*L\n118#1:929\n118#1:930,3\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitColorPicker extends LinearLayout {
    public static boolean E;
    public final ValueAnimator A;
    public final ValueAnimator B;
    public tbb C;

    /* renamed from: a  reason: collision with root package name */
    public final PaintView f16276a;
    public int b;
    public Function1<? super Integer, Unit> c;
    public Integer d;
    public DeToolkitHsvPicker e;
    public COUIChip f;
    public boolean g;
    public DeToolkitRGBPicker h;
    public COUIChip i;
    public boolean j;
    public ValueAnimator k;
    public ValueAnimator l;
    public ValueAnimator m;
    public ValueAnimator n;
    public TextView o;
    public Drawable p;
    public SeekBar q;
    public final Lazy r;
    public ImageView s;
    public View t;
    public StableColorPageAdapter v;
    public COUIPageIndicator w;
    public int x;
    public int y;
    public final Interpolator z;
    public final Lazy u = LazyKt.lazy(new u75(this));
    public float D = -99999.0f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DeToolkitColorPicker(Context context, PaintView paintView) {
        super(context, null);
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f16276a = paintView;
        int i2 = 10;
        this.b = 10;
        float dimension = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_small_limit);
        this.r = LazyKt.lazy(new s75(context));
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_color_item_opacity_inout);
        Intrinsics.checkNotNullExpressionValue(loadInterpolator, "loadInterpolator(context…color_item_opacity_inout)");
        this.z = loadInterpolator;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        this.A = ofInt;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(255, 0);
        this.B = ofInt2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        Activity a2 = cu.a(context2);
        if (a2 != null) {
            i = cu.c(a2);
        } else {
            i = ((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().width();
        }
        if (((float) i) <= dimension) {
            LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_color_picker_small, this);
            i2 = 6;
        } else {
            LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_color_picker_portrait, this);
        }
        this.b = i2;
        DeToolkitRGBPicker deToolkitRGBPicker = (DeToolkitRGBPicker) findViewById(R$id.rgb_picker);
        this.h = deToolkitRGBPicker;
        if (deToolkitRGBPicker != null) {
            deToolkitRGBPicker.setOnColorSelectedListener(new o75(this));
        }
        DeToolkitHsvPicker deToolkitHsvPicker = (DeToolkitHsvPicker) findViewById(R$id.hsv_picker);
        this.e = deToolkitHsvPicker;
        if (deToolkitHsvPicker != null) {
            deToolkitHsvPicker.setOnColorSelectedListener(new n75(this));
        }
        DeToolkitHsvPicker deToolkitHsvPicker2 = this.e;
        if (deToolkitHsvPicker2 != null) {
            deToolkitHsvPicker2.setAlpha(0.0f);
        }
        COUIChip cOUIChip = (COUIChip) findViewById(R$id.color_ring);
        this.f = cOUIChip;
        if (cOUIChip != null) {
            cOUIChip.setContentDescription(getContext().getString(R$string.de_toolkit_color_picker_ring));
        }
        COUIChip cOUIChip2 = this.f;
        if (cOUIChip2 != null) {
            cOUIChip2.setChecked(false);
        }
        this.g = false;
        COUIChip cOUIChip3 = this.f;
        if (cOUIChip3 != null) {
            cOUIChip3.setOnClickListener(new yg4(this, 2));
        }
        COUIChip cOUIChip4 = (COUIChip) findViewById(R$id.color_grid);
        this.i = cOUIChip4;
        if (cOUIChip4 != null) {
            cOUIChip4.setContentDescription(getContext().getString(R$string.de_toolkit_color_picker_grid));
        }
        COUIChip cOUIChip5 = this.i;
        if (cOUIChip5 != null) {
            cOUIChip5.setChecked(true);
        }
        this.j = true;
        COUIChip cOUIChip6 = this.i;
        if (cOUIChip6 != null) {
            cOUIChip6.setOnClickListener(new zg4(this, 2));
        }
        this.t = findViewById(R$id.selected_color_pane);
        this.o = (TextView) findViewById(R$id.alpha_seekbar_popup_text);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R$drawable.de_toolkit_seekbar_popup_indicator);
        this.p = drawable;
        TextView textView = this.o;
        if (textView != null) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        }
        SeekBar seekBar = (SeekBar) findViewById(R$id.alpha_picker);
        this.q = seekBar;
        if (seekBar != null) {
            seekBar.setMax(1000);
        }
        SeekBar seekBar2 = this.q;
        if (seekBar2 != null) {
            seekBar2.setOnSeekBarChangeListener(new p75(this));
        }
        this.C = new tbb(this, 3);
        ofInt.setDuration(200L);
        ofInt.setInterpolator(loadInterpolator);
        ofInt.addUpdateListener(this.C);
        ofInt2.setDuration(200L);
        ofInt2.setInterpolator(loadInterpolator);
        ofInt2.addUpdateListener(this.C);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(R$id.stable_color_pager);
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(4);
            StableColorPageAdapter stableColorPageAdapter = new StableColorPageAdapter(viewPager2, getStableColors());
            this.v = stableColorPageAdapter;
            stableColorPageAdapter.d = this.b;
            viewPager2.setAdapter(stableColorPageAdapter);
            StableColorPageAdapter stableColorPageAdapter2 = this.v;
            if (stableColorPageAdapter2 != null) {
                q75 q75 = new q75(this);
                Intrinsics.checkNotNullParameter(q75, "listener");
                stableColorPageAdapter2.f = q75;
            }
            StableColorPageAdapter stableColorPageAdapter3 = this.v;
            if (stableColorPageAdapter3 != null) {
                r75 r75 = new r75(this);
                Intrinsics.checkNotNullParameter(r75, "listener");
                stableColorPageAdapter3.g = r75;
            }
            this.w = (COUIPageIndicator) findViewById(R$id.indicator);
            i();
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker$inflateStableColorsPage$3
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i3) {
                    super.onPageScrollStateChanged(i3);
                    COUIPageIndicator cOUIPageIndicator = DeToolkitColorPicker.this.w;
                    if (cOUIPageIndicator != null) {
                        cOUIPageIndicator.onPageScrollStateChanged(i3);
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrolled(int i3, float f, int i4) {
                    super.onPageScrolled(i3, f, i4);
                    COUIPageIndicator cOUIPageIndicator = DeToolkitColorPicker.this.w;
                    if (cOUIPageIndicator != null) {
                        cOUIPageIndicator.onPageScrolled(i3, f, i4);
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i3) {
                    super.onPageSelected(i3);
                    COUIPageIndicator cOUIPageIndicator = DeToolkitColorPicker.this.w;
                    if (cOUIPageIndicator != null) {
                        cOUIPageIndicator.onPageSelected(i3);
                    }
                }
            });
        }
        getWindowSize();
        if (this.s == null) {
            ImageView imageView = (ImageView) findViewById(R$id.get_color);
            this.s = imageView;
            if (imageView != null) {
                imageView.setContentDescription(getContext().getString(R$string.de_toolkit_color_picker));
            }
            ImageView imageView2 = this.s;
            Intrinsics.checkNotNull(imageView2, "null cannot be cast to non-null type android.widget.ImageView");
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m75
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z = DeToolkitColorPicker.E;
                    DeToolkitColorPicker deToolkitColorPicker = DeToolkitColorPicker.this;
                    Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                    deToolkitColorPicker.f16276a.enterColorExtractorMode();
                }
            });
            if (!E) {
                ImageView imageView3 = this.s;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setVisibility(8);
                return;
            }
            ImageView imageView4 = this.s;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setVisibility(0);
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0078: ARITH  (r8v4 int A[REMOVE]) = (r8v1 int) / (10 int)), ('%' char)] */
    public static final void b(DeToolkitColorPicker deToolkitColorPicker, SeekBar seekBar, int i) {
        Integer num;
        float f;
        deToolkitColorPicker.getClass();
        if (i < 10) {
            i = 10;
        }
        Integer num2 = deToolkitColorPicker.d;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            num = Integer.valueOf(ijm.a(num2.intValue(), (i * 255) / seekBar.getMax()));
        } else {
            num = null;
        }
        deToolkitColorPicker.d = num;
        TextView textView = deToolkitColorPicker.o;
        if (textView != null) {
            if (deToolkitColorPicker.getLayoutDirection() == 1) {
                f = ((float) deToolkitColorPicker.getPopOffsetX()) - ((float) ((((seekBar.getMeasuredWidth() - seekBar.getPaddingStart()) - seekBar.getPaddingEnd()) * i) / seekBar.getMax()));
            } else {
                f = ((float) ((((seekBar.getMeasuredWidth() - seekBar.getPaddingStart()) - seekBar.getPaddingEnd()) * i) / seekBar.getMax())) - ((float) deToolkitColorPicker.getPopOffsetX());
            }
            textView.setTranslationX(f);
        }
        TextView textView2 = deToolkitColorPicker.o;
        if (textView2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i / 10);
            sb.append('%');
            textView2.setText(sb.toString());
        }
        Integer num3 = deToolkitColorPicker.d;
        if (num3 != null) {
            int intValue = num3.intValue();
            Drawable drawable = deToolkitColorPicker.p;
            if (drawable != null) {
                drawable.setTint(intValue);
            }
            TextView textView3 = deToolkitColorPicker.o;
            if (textView3 != null) {
                textView3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, deToolkitColorPicker.p, (Drawable) null, (Drawable) null);
            }
            deToolkitColorPicker.h();
            deToolkitColorPicker.j();
            deToolkitColorPicker.f();
        }
    }

    public static final void c(DeToolkitColorPicker deToolkitColorPicker) {
        deToolkitColorPicker.getContext().getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0).edit().putString("stable_colors", CollectionsKt___CollectionsKt.joinToString$default(deToolkitColorPicker.getStableColors(), ",", null, null, 0, null, t75.INSTANCE, 30, null)).apply();
    }

    private final int getPopOffsetX() {
        return ((Number) this.r.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final List<Integer> getStableColors() {
        return (List) this.u.getValue();
    }

    private final void getWindowSize() {
        WindowMetrics currentWindowMetrics = ((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "windowManager.currentWindowMetrics");
        this.x = currentWindowMetrics.getBounds().width();
        this.y = currentWindowMetrics.getBounds().height();
    }

    public final void d(Integer num) {
        if (num != null) {
            this.d = num;
            int intValue = num.intValue();
            DeToolkitHsvPicker deToolkitHsvPicker = this.e;
            if (deToolkitHsvPicker != null) {
                deToolkitHsvPicker.setSelectedColor(intValue);
            }
            DeToolkitRGBPicker deToolkitRGBPicker = this.h;
            if (deToolkitRGBPicker != null) {
                deToolkitRGBPicker.setSelectedColor(intValue);
            }
            g();
            h();
            j();
        }
    }

    public final boolean e() {
        int i = this.x;
        int i2 = this.y;
        getWindowSize();
        if (i == this.x && i2 == this.y) {
            return false;
        }
        return true;
    }

    public final void f() {
        Integer num = this.d;
        if (num != null) {
            int intValue = num.intValue();
            zr2.c("color selected from color picker: ", intValue, Toolkit.TAG);
            Function1<? super Integer, Unit> function1 = this.c;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(intValue));
            }
        }
    }

    public final void g() {
        Drawable background;
        int[] iArr;
        Integer num = this.d;
        if (num != null) {
            int intValue = num.intValue();
            SeekBar seekBar = this.q;
            if (!(seekBar == null || (background = seekBar.getBackground()) == null || !(background instanceof LayerDrawable))) {
                LayerDrawable layerDrawable = (LayerDrawable) background;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R$id.de_toolkit_seekbar_bg_secondary_layer);
                if (findDrawableByLayerId instanceof GradientDrawable) {
                    int c = ijm.c(intValue);
                    int a2 = ijm.a(intValue, 0);
                    GradientDrawable gradientDrawable = (GradientDrawable) findDrawableByLayerId;
                    if (layerDrawable.getLayoutDirection() == 1) {
                        iArr = new int[]{c, a2};
                    } else {
                        iArr = new int[]{a2, c};
                    }
                    gradientDrawable.setColors(iArr);
                }
            }
            SeekBar seekBar2 = this.q;
            if (seekBar2 != null) {
                Intrinsics.checkNotNull(seekBar2);
                SeekBar seekBar3 = this.q;
                Intrinsics.checkNotNull(seekBar3);
                seekBar2.setProgress((int) ((((float) Color.alpha(intValue)) / 255.0f) * ((float) seekBar3.getMax())));
            }
        }
    }

    public final void h() {
        Drawable drawable;
        Integer num = this.d;
        if (num != null) {
            int intValue = num.intValue();
            View view = this.t;
            if (view != null) {
                drawable = view.getBackground();
            } else {
                drawable = null;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable findDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(R$id.layer_fg);
                if (findDrawableByLayerId instanceof VectorDrawable) {
                    findDrawableByLayerId.setTint(intValue);
                }
            }
        }
    }

    public final void i() {
        int i;
        COUIPageIndicator cOUIPageIndicator = this.w;
        if (cOUIPageIndicator != null) {
            StableColorPageAdapter stableColorPageAdapter = this.v;
            if (stableColorPageAdapter != null) {
                i = stableColorPageAdapter.getItemCount();
            } else {
                i = 0;
            }
            cOUIPageIndicator.setDotsCount(i);
        }
        StableColorPageAdapter stableColorPageAdapter2 = this.v;
        Intrinsics.checkNotNull(stableColorPageAdapter2);
        if (stableColorPageAdapter2.getItemCount() > 1) {
            COUIPageIndicator cOUIPageIndicator2 = this.w;
            if (cOUIPageIndicator2 != null) {
                cOUIPageIndicator2.setVisibility(0);
                return;
            }
            return;
        }
        COUIPageIndicator cOUIPageIndicator3 = this.w;
        if (cOUIPageIndicator3 != null) {
            cOUIPageIndicator3.setVisibility(4);
        }
    }

    public final void j() {
        int indexOf = CollectionsKt.indexOf((List<? extends Integer>) getStableColors(), this.d);
        if (indexOf == getStableColors().size() - 1) {
            indexOf = -1;
        }
        StableColorPageAdapter stableColorPageAdapter = this.v;
        if (stableColorPageAdapter != null) {
            stableColorPageAdapter.c = indexOf;
        }
        if (stableColorPageAdapter != null) {
            stableColorPageAdapter.notifyDataSetChanged();
        }
    }

    public final void setDarkTheme(boolean z) {
        Log.d("ColorPicker", "setDarkTheme " + z);
        DeToolkitRGBPicker deToolkitRGBPicker = this.h;
        if (!(deToolkitRGBPicker == null || z == deToolkitRGBPicker.j)) {
            List<List<Integer>> list = deToolkitRGBPicker.i;
            Iterator<T> it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                char c = 1;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int i4 = i;
                for (Object obj : (List) next) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int intValue = ((Number) obj).intValue();
                    float[] fArr = new float[3];
                    fArr[i] = ((float) ((intValue >> 16) & 255)) / 255.0f;
                    fArr[c] = ((float) ((intValue >> 8) & 255)) / 255.0f;
                    fArr[2] = ((float) (intValue & 255)) / 255.0f;
                    ml4.b(fArr);
                    fArr[2] = 1.0f - fArr[2];
                    ml4.a(fArr);
                    float f = fArr[i];
                    float f2 = (float) 255;
                    list.get(i2).set(i4, Integer.valueOf(Color.argb(255, (int) ((float) Math.rint((double) (f * f2))), (int) ((float) Math.rint((double) (fArr[c] * f2))), (int) ((float) Math.rint((double) (fArr[2] * f2))))));
                    i4 = i5;
                    i3 = i3;
                    i = 0;
                    c = 1;
                }
                i2 = i3;
            }
            int size = list.size();
            int size2 = list.get(0).size();
            for (int i6 = 0; i6 < size2; i6++) {
                int i7 = (size / 2) + 1;
                for (int i8 = 1; i8 < i7; i8++) {
                    int intValue2 = list.get(i8).get(i6).intValue();
                    int i9 = size - i8;
                    list.get(i8).set(i6, list.get(i9).get(i6));
                    list.get(i9).set(i6, Integer.valueOf(intValue2));
                }
            }
            int i10 = size2 / 2;
            for (int i11 = 0; i11 < i10; i11++) {
                int intValue3 = list.get(0).get(i11).intValue();
                int i12 = (size2 - 1) - i11;
                list.get(0).set(i11, list.get(0).get(i12));
                list.get(0).set(i12, Integer.valueOf(intValue3));
            }
            deToolkitRGBPicker.j = z;
            Integer num = deToolkitRGBPicker.f;
            if (num != null) {
                deToolkitRGBPicker.setSelectedColor(num.intValue());
            }
            deToolkitRGBPicker.invalidate();
        }
    }

    public final void setOnColorSelectedListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.c = function1;
    }
}
