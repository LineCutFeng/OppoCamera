package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.ijm;
import com.oplus.channel.client.utils.Constants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PaletteButton.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001bB\u001d\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0002J\u001a\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012¨\u0006\u001c"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "", "status", "", "setStatus", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton$BrushType;", "type", "setBrushType", "", TtmlNode.TAG_STYLE, "setPaletteButtonStyle", "", "r", "setButtonAlpha", "listener", "setOnPaletteClickListener", "Lkotlin/Function1;", Constants.METHOD_CALLBACK, "setOnStableColorSelected", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "BrushType", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPaletteButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaletteButton.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,357:1\n215#2,2:358\n215#2,2:360\n215#2,2:362\n*S KotlinDebug\n*F\n+ 1 PaletteButton.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton\n*L\n122#1:358,2\n176#1:360,2\n300#1:362,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PaletteButton extends LinearLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public int f16289a;
    public final DeToolkitCheckedImageView b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final DeToolkitCheckedImageView e;
    public final DeToolkitCheckedImageView f;
    public final DeToolkitCheckedImageView g;
    public final DeToolkitCheckedImageView h;
    public final DeToolkitCheckedImageView i;
    public final DeToolkitCheckedImageView j;
    public final LinkedHashMap k;
    public final Drawable l;
    public DeToolkitCheckedImageView m;
    public boolean n;
    public BrushType o;
    public View.OnClickListener p;
    public Function1<? super Integer, Unit> q;

    /* compiled from: PaletteButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton$BrushType;", "", "(Ljava/lang/String;I)V", "PAINT", "ERASER", "LASSO", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum BrushType {
        PAINT,
        ERASER,
        LASSO
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaletteButton(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(View view) {
        Function1<? super Integer, Unit> function1;
        c(view);
        this.e.setForeground(this.l);
        for (Map.Entry entry : this.k.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            if (Intrinsics.areEqual((DeToolkitCheckedImageView) entry.getValue(), view) && (function1 = this.q) != null) {
                function1.invoke(Integer.valueOf(intValue));
            }
        }
    }

    public final void b(int i) {
        Object obj;
        Object obj2;
        DeToolkitCheckedImageView deToolkitCheckedImageView = this.b;
        Drawable drawable = deToolkitCheckedImageView.getDrawable();
        if (drawable != null) {
            try {
                Result.Companion companion = Result.Companion;
                ((LayerDrawable) drawable).findDrawableByLayerId(R$id.paint_pick_color).setTint(ijm.c(i));
                deToolkitCheckedImageView.invalidate();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Result.m98boximpl(obj);
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.e;
        Drawable drawable2 = deToolkitCheckedImageView2.getDrawable();
        if (drawable2 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                ((LayerDrawable) drawable2).findDrawableByLayerId(R$id.paint_pick_color).setTint(ijm.c(i));
                deToolkitCheckedImageView2.invalidate();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m98boximpl(obj2);
        }
    }

    public final void c(View view) {
        int i;
        if (view instanceof DeToolkitCheckedImageView) {
            DeToolkitCheckedImageView deToolkitCheckedImageView = (DeToolkitCheckedImageView) view;
            int hashCode = deToolkitCheckedImageView.hashCode();
            DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.m;
            if (deToolkitCheckedImageView2 != null) {
                i = deToolkitCheckedImageView2.hashCode();
            } else {
                i = 0;
            }
            if (hashCode != i) {
                DeToolkitCheckedImageView deToolkitCheckedImageView3 = this.m;
                if (deToolkitCheckedImageView3 != null) {
                    deToolkitCheckedImageView3.setChecked(false);
                }
                this.m = deToolkitCheckedImageView;
                if (deToolkitCheckedImageView != null) {
                    deToolkitCheckedImageView.setChecked(true);
                }
            }
        }
    }

    public final void d(Integer num) {
        if (num != null) {
            DeToolkitCheckedImageView deToolkitCheckedImageView = this.e;
            deToolkitCheckedImageView.setNeedAnimator$paint_release(false);
            c(deToolkitCheckedImageView);
            deToolkitCheckedImageView.setForeground(null);
            deToolkitCheckedImageView.setNeedAnimator$paint_release(true);
            b(num.intValue());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        Log.d("PAINT:PaletteButton", "onclick status: " + this.n + "  brushType:" + this.o);
        BrushType brushType = this.o;
        if (brushType == BrushType.ERASER) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ijm.e(R$string.de_toolkit_eraser_disable_colorpicker, context);
        } else if (brushType == BrushType.LASSO) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ijm.e(R$string.de_toolkit_lasso_disable_colorpicker, context2);
        } else {
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i = R$id.palette_btn;
            if (num != null && num.intValue() == i) {
                View.OnClickListener onClickListener = this.p;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            }
            int i2 = R$id.palette_plenty_btn_1;
            if (num != null && num.intValue() == i2) {
                c(view);
                View.OnClickListener onClickListener2 = this.p;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                    return;
                }
                return;
            }
            a(view);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 0));
        super.onDraw(canvas);
    }

    public final void setBrushType(BrushType brushType) {
        Intrinsics.checkNotNullParameter(brushType, "type");
        Log.d("PAINT:PaletteButton", "setBrushType: " + brushType);
        this.o = brushType;
    }

    public final void setButtonAlpha(float f) {
        if (this.f16289a == 0) {
            this.b.setAlpha(f);
            return;
        }
        this.e.setAlpha(f);
        this.f.setAlpha(f);
        this.g.setAlpha(f);
        this.h.setAlpha(f);
        this.i.setAlpha(f);
        this.j.setAlpha(f);
    }

    public final void setOnPaletteClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "listener");
        this.p = onClickListener;
    }

    public final void setOnStableColorSelected(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.q = function1;
    }

    public final void setPaletteButtonStyle(int i) {
        if (i == 0 || i == 1) {
            this.f16289a = i;
            LinearLayout linearLayout = this.d;
            LinearLayout linearLayout2 = this.c;
            DeToolkitCheckedImageView deToolkitCheckedImageView = this.b;
            if (i == 0) {
                deToolkitCheckedImageView.setVisibility(0);
                linearLayout2.setVisibility(8);
                linearLayout.setVisibility(8);
                return;
            }
            deToolkitCheckedImageView.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(0);
            return;
        }
        throw new IllegalArgumentException("set palette button style error!");
    }

    public final void setStatus(boolean z) {
        this.n = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaletteButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16289a = -1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.k = linkedHashMap;
        this.n = true;
        this.o = BrushType.PAINT;
        if (getOrientation() == 0) {
            LayoutInflater.from(context).inflate(R$layout.de_toolkit_palette_horizontal, this);
        } else {
            LayoutInflater.from(context).inflate(R$layout.de_toolkit_palette_vertical, this);
        }
        Log.d("PAINT:PaletteButton", "PaletteButton init");
        View findViewById = findViewById(R$id.palette_btn);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.palette_btn)");
        DeToolkitCheckedImageView deToolkitCheckedImageView = (DeToolkitCheckedImageView) findViewById;
        this.b = deToolkitCheckedImageView;
        deToolkitCheckedImageView.setOnClickListener(this);
        int i = R$drawable.de_toolkit_palette;
        deToolkitCheckedImageView.setImageResource(i);
        int i2 = R$drawable.de_toolkit_palette_rainbow_ring_selector;
        deToolkitCheckedImageView.setBackgroundResource(i2);
        int i3 = R$string.de_toolkit_palette;
        deToolkitCheckedImageView.setContentDescription(context.getString(i3));
        deToolkitCheckedImageView.setChecked(true);
        View findViewById2 = findViewById(R$id.palette_plenty_row1);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.palette_plenty_row1)");
        this.c = (LinearLayout) findViewById2;
        View findViewById3 = findViewById(R$id.palette_plenty_row2);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.palette_plenty_row2)");
        this.d = (LinearLayout) findViewById3;
        View findViewById4 = findViewById(R$id.palette_plenty_btn_1);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.palette_plenty_btn_1)");
        DeToolkitCheckedImageView deToolkitCheckedImageView2 = (DeToolkitCheckedImageView) findViewById4;
        this.e = deToolkitCheckedImageView2;
        View findViewById5 = findViewById(R$id.palette_plenty_btn_2);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.palette_plenty_btn_2)");
        DeToolkitCheckedImageView deToolkitCheckedImageView3 = (DeToolkitCheckedImageView) findViewById5;
        this.f = deToolkitCheckedImageView3;
        View findViewById6 = findViewById(R$id.palette_plenty_btn_3);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.palette_plenty_btn_3)");
        DeToolkitCheckedImageView deToolkitCheckedImageView4 = (DeToolkitCheckedImageView) findViewById6;
        this.g = deToolkitCheckedImageView4;
        View findViewById7 = findViewById(R$id.palette_plenty_btn_4);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.palette_plenty_btn_4)");
        DeToolkitCheckedImageView deToolkitCheckedImageView5 = (DeToolkitCheckedImageView) findViewById7;
        this.h = deToolkitCheckedImageView5;
        View findViewById8 = findViewById(R$id.palette_plenty_btn_5);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.palette_plenty_btn_5)");
        DeToolkitCheckedImageView deToolkitCheckedImageView6 = (DeToolkitCheckedImageView) findViewById8;
        this.i = deToolkitCheckedImageView6;
        View findViewById9 = findViewById(R$id.palette_plenty_btn_6);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(R.id.palette_plenty_btn_6)");
        DeToolkitCheckedImageView deToolkitCheckedImageView7 = (DeToolkitCheckedImageView) findViewById9;
        this.j = deToolkitCheckedImageView7;
        int i4 = R$string.de_toolkit_switch_color;
        deToolkitCheckedImageView3.setContentDescription(context.getString(i4));
        deToolkitCheckedImageView4.setContentDescription(context.getString(i4));
        deToolkitCheckedImageView5.setContentDescription(context.getString(i4));
        deToolkitCheckedImageView6.setContentDescription(context.getString(i4));
        deToolkitCheckedImageView7.setContentDescription(context.getString(i4));
        deToolkitCheckedImageView2.setOnClickListener(this);
        deToolkitCheckedImageView3.setOnClickListener(this);
        deToolkitCheckedImageView4.setOnClickListener(this);
        deToolkitCheckedImageView5.setOnClickListener(this);
        deToolkitCheckedImageView6.setOnClickListener(this);
        deToolkitCheckedImageView7.setOnClickListener(this);
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.de_toolkit_palette_rainbow_selector);
        this.l = drawable;
        deToolkitCheckedImageView2.setImageResource(i);
        deToolkitCheckedImageView2.setForeground(drawable);
        deToolkitCheckedImageView2.setBackgroundResource(i2);
        deToolkitCheckedImageView2.setForegroundGravity(17);
        deToolkitCheckedImageView2.setContentDescription(context.getString(i3));
        linkedHashMap.put(-100280, deToolkitCheckedImageView3);
        linkedHashMap.put(-14710019, deToolkitCheckedImageView4);
        linkedHashMap.put(-13389755, deToolkitCheckedImageView5);
        linkedHashMap.put(-868560, deToolkitCheckedImageView6);
        linkedHashMap.put(Integer.valueOf((int) ViewCompat.MEASURED_STATE_MASK), deToolkitCheckedImageView7);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((DeToolkitCheckedImageView) entry.getValue()).setImageColor(((Number) entry.getKey()).intValue());
        }
    }
}
