package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.gjh;
import com.oplus.aiunit.vision.hjh;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.draganddrop.R$color;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: SlotView.kt */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0003\b\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B.\b\u0007\u0012\b\u0010Ë\u0001\u001a\u00030Ê\u0001\u0012\f\b\u0002\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u0001\u0012\t\b\u0002\u0010Î\u0001\u001a\u00020\u0007¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u0012\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0002J\b\u0010 \u001a\u00020\u0007H\u0002R\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R*\u0010/\u001a\u00020'2\u0006\u0010(\u001a\u00020'8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00106\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010:\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R*\u0010<\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u00103\"\u0004\b=\u00105R*\u0010?\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b>\u00101\u001a\u0004\b?\u00103\"\u0004\b@\u00105R*\u0010B\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u00103\"\u0004\bC\u00105R*\u0010E\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\bD\u00101\u001a\u0004\bE\u00103\"\u0004\bF\u00105R$\u0010M\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010T\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010X\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bU\u0010O\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR\"\u0010\\\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010Q\"\u0004\b[\u0010SR\"\u0010`\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b]\u0010O\u001a\u0004\b^\u0010Q\"\u0004\b_\u0010SR\"\u0010d\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\ba\u0010O\u001a\u0004\bb\u0010Q\"\u0004\bc\u0010SR.\u0010h\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\be\u0010H\u001a\u0004\bf\u0010J\"\u0004\bg\u0010LR*\u0010l\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\bi\u00101\u001a\u0004\bj\u00103\"\u0004\bk\u00105R\"\u0010p\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bm\u00101\u001a\u0004\bn\u00103\"\u0004\bo\u00105R\"\u0010t\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bq\u0010O\u001a\u0004\br\u0010Q\"\u0004\bs\u0010SR\"\u0010x\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bu\u0010O\u001a\u0004\bv\u0010Q\"\u0004\bw\u0010SR.\u0010|\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\by\u0010H\u001a\u0004\bz\u0010J\"\u0004\b{\u0010LR+\u0010\u0001\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b}\u00101\u001a\u0004\b~\u00103\"\u0004\b\u00105R.\u0010\u0001\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u00101\u001a\u0005\b\u0001\u00103\"\u0005\b\u0001\u00105R.\u0010\u0001\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u00101\u001a\u0005\b\u0001\u00103\"\u0005\b\u0001\u00105R2\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010H\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010LR(\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010H\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010LR&\u0010\u0001\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u00101\u001a\u0005\b\u0001\u00103\"\u0005\b\u0001\u00105R(\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010H\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010LR(\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010H\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010LR&\u0010 \u0001\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010O\u001a\u0005\b\u0001\u0010Q\"\u0005\b\u0001\u0010SR&\u0010¤\u0001\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010O\u001a\u0005\b¢\u0001\u0010Q\"\u0005\b£\u0001\u0010SR&\u0010¨\u0001\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010O\u001a\u0005\b¦\u0001\u0010Q\"\u0005\b§\u0001\u0010SR&\u0010¬\u0001\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010O\u001a\u0005\bª\u0001\u0010Q\"\u0005\b«\u0001\u0010SR&\u0010°\u0001\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b­\u0001\u0010O\u001a\u0005\b®\u0001\u0010Q\"\u0005\b¯\u0001\u0010SR\u001d\u0010³\u0001\u001a\u00020\u00078\u0004X\u0004¢\u0006\u000e\n\u0005\b±\u0001\u0010O\u001a\u0005\b²\u0001\u0010QR&\u0010·\u0001\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010*\u001a\u0005\bµ\u0001\u0010,\"\u0005\b¶\u0001\u0010.R \u0010¼\u0001\u001a\u00030¸\u00018DX\u0002¢\u0006\u000f\n\u0005\b¹\u0001\u0010#\u001a\u0006\bº\u0001\u0010»\u0001R \u0010Á\u0001\u001a\u00030½\u00018BX\u0002¢\u0006\u000f\n\u0005\b¾\u0001\u0010#\u001a\u0006\b¿\u0001\u0010À\u0001R*\u0010É\u0001\u001a\u00030Â\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ñ\u0001"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/SlotView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/widget/Checkable;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/oplus/aiunit/vision/gjh;", "", "getTagRectCornerRadius", "", "color", "", "setTagRectColor", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "setMediaIconMaskDrawable", "getSelectedCheckBoxDrawable", "", "checked", "setChecked", "", "getAccessibilityClassName", "getType", "getBarrierDirection", "Landroid/graphics/Rect;", "getDisplayFrame", "getOutsets", "enable", "setPopupMenuRuleEnabled", "getPopupMenuRuleEnabled", "offsetX", "setOffsetX", "getTextWidth", "getTypeIconWidthIfHave", "Lcom/oplus/aiunit/vision/hjh;", "b", "Lkotlin/Lazy;", "getPopupMenuConfigRuleImpl", "()Lcom/oplus/aiunit/vision/hjh;", "popupMenuConfigRuleImpl", "", "value", "h", "Ljava/lang/String;", "getDurationText", "()Ljava/lang/String;", "setDurationText", "(Ljava/lang/String;)V", "durationText", "i", "Z", "getShowTimeText", "()Z", "setShowTimeText", "(Z)V", "showTimeText", "j", "getNeedTagRect", "setNeedTagRect", "needTagRect", "k", "isCheckboxShow", "setCheckboxShow", "l", "isCloudIconShow", "setCloudIconShow", "m", "isZoomInIconShow", "setZoomInIconShow", "n", "isMaskVisible", "setMaskVisible", "o", "Landroid/graphics/drawable/Drawable;", "getCheckBoxDrawable", "()Landroid/graphics/drawable/Drawable;", "setCheckBoxDrawable", "(Landroid/graphics/drawable/Drawable;)V", "checkBoxDrawable", "p", "I", "getCheckBoxToSelectDrawableId", "()I", "setCheckBoxToSelectDrawableId", "(I)V", "checkBoxToSelectDrawableId", "q", "getCheckboxWidth", "setCheckboxWidth", "checkboxWidth", "r", "getCheckboxHeight", "setCheckboxHeight", "checkboxHeight", "s", "getCheckboxMarginEnd", "setCheckboxMarginEnd", "checkboxMarginEnd", "t", "getCheckboxMarginBottom", "setCheckboxMarginBottom", "checkboxMarginBottom", "u", "getTypeIconDrawable", "setTypeIconDrawable", "typeIconDrawable", "v", "getShowTypeIcon", "setShowTypeIcon", "showTypeIcon", ExifInterface.LONGITUDE_EAST, "getTypeIconWithCircleBg", "setTypeIconWithCircleBg", "typeIconWithCircleBg", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getTypeIconWidth", "setTypeIconWidth", "typeIconWidth", "G", "getTypeIconHeight", "setTypeIconHeight", "typeIconHeight", "P", "getRightTopMarkIconDrawable", "setRightTopMarkIconDrawable", "rightTopMarkIconDrawable", "Q", "getShowRightTopMarkIcon", "setShowRightTopMarkIcon", "showRightTopMarkIcon", "R", "getShowRightBottomMarkIcon", "setShowRightBottomMarkIcon", "showRightBottomMarkIcon", ExifInterface.LATITUDE_SOUTH, "getShowMediaIconMaskCover", "setShowMediaIconMaskCover", "showMediaIconMaskCover", ExifInterface.GPS_DIRECTION_TRUE, "getMarkIconRightBottomDrawable", "setMarkIconRightBottomDrawable", "markIconRightBottomDrawable", "e0", "getDrmIconDrawable", "setDrmIconDrawable", "drmIconDrawable", "f0", "getShowDrmIcon", "setShowDrmIcon", "showDrmIcon", "g0", "getCloudIconDrawable", "setCloudIconDrawable", "cloudIconDrawable", "h0", "getZoomInIconDrawable", "setZoomInIconDrawable", "zoomInIconDrawable", "j0", "getTagRectMarginBottom", "setTagRectMarginBottom", "tagRectMarginBottom", "k0", "getTagRectMarginStart", "setTagRectMarginStart", "tagRectMarginStart", "l0", "getTagRectPaddingTop", "setTagRectPaddingTop", "tagRectPaddingTop", "m0", "getTagRectPaddingStart", "setTagRectPaddingStart", "tagRectPaddingStart", "n0", "getTagRectHeight", "setTagRectHeight", "tagRectHeight", "t0", "getMaskColor", "maskColor", "v0", "getDebugInfo", "setDebugInfo", "debugInfo", "Landroid/text/TextPaint;", "w0", "getPaintDebug", "()Landroid/text/TextPaint;", "paintDebug", "Lcom/coui/appcompat/pressfeedback/COUIPressFeedbackHelper;", "x0", "getFeedbackHelper", "()Lcom/coui/appcompat/pressfeedback/COUIPressFeedbackHelper;", "feedbackHelper", "", "z0", "[I", "getOriginDrawableState", "()[I", "setOriginDrawableState", "([I)V", "originDrawableState", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSlotView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotView.kt\ncom/oplus/gallery/basebiz/widget/SlotView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,840:1\n1#2:841\n*E\n"})
/* loaded from: classes8.dex */
public class SlotView extends AppCompatImageView implements Checkable, com.oplus.gallery.foundation.uikit.responsiveui.c, gjh {
    public static final int[] B0 = {16842912};
    public static final int[] C0 = {-16842912};
    public static final double D0 = Math.sin(Math.toRadians(45.0d));
    public final int A;
    public final SlotView$touchHelper$1 A0;
    public final int B;
    public final int C;
    public final int D;
    public boolean E;
    public int F;
    public int G;
    public final boolean H;
    public Drawable O;
    public Drawable P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Drawable T;
    public final int U;
    public final int V;
    public final int W;

    /* renamed from: a  reason: collision with root package name */
    public Rect f13520a;
    public final int a0;
    public final Lazy b;
    public final int b0;
    public boolean c;
    public final int c0;
    public final Paint d;
    public final int d0;
    public final Paint e;
    public Drawable e0;
    public int f;
    public boolean f0;
    public float g;
    public Drawable g0;
    public String h;
    public Drawable h0;
    public boolean i;
    public final float i0;
    public boolean j;
    public int j0;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public boolean n;
    public int n0;
    public Drawable o;
    public final int o0;
    @DrawableRes
    public int p;
    public final int p0;
    public int q;
    public final int q0;
    public int r;
    public final int r0;
    public int s;
    public final int s0;
    public int t;
    public final int t0;
    public Drawable u;
    public final int u0;
    public boolean v;
    public String v0;
    public final boolean w;
    public final Lazy w0;
    public final int x;
    public final Lazy x0;
    public final int y;
    public final int y0;
    public final int z;
    public int[] z0;

    /* compiled from: SlotView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<COUIPressFeedbackHelper> {
        final /* synthetic */ SlotView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlotView slotView) {
            super(0);
            this.this$0 = slotView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIPressFeedbackHelper invoke() {
            return new COUIPressFeedbackHelper(this.this$0, 0);
        }
    }

    /* compiled from: SlotView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDraw drawable.bitmap can not show! bitmap maybe is recycled";
        }
    }

    /* compiled from: SlotView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<TextPaint> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextPaint invoke() {
            TextPaint textPaint = new TextPaint(5);
            textPaint.setTextSize(20.0f);
            return textPaint;
        }
    }

    /* compiled from: SlotView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<hjh> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SlotView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SlotView slotView, Context context) {
            super(0);
            this.this$0 = slotView;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hjh invoke() {
            return new hjh(this.this$0, this.$context);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final COUIPressFeedbackHelper getFeedbackHelper() {
        return (COUIPressFeedbackHelper) this.x0.getValue();
    }

    private final hjh getPopupMenuConfigRuleImpl() {
        return (hjh) this.b.getValue();
    }

    private final float getTextWidth() {
        Paint paint = this.e;
        String str = this.h;
        return paint.measureText(str, 0, str.length());
    }

    private final int getTypeIconWidthIfHave() {
        if (this.u != null) {
            return this.F;
        }
        return 0;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.j.b()) {
            this.o = null;
        }
    }

    public final void c(Canvas canvas) {
        Pair pair;
        Drawable drawable = this.o;
        if (drawable == null) {
            drawable = getSelectedCheckBoxDrawable();
            if (drawable != null) {
                drawable.setState(this.z0);
                drawable.setState(getDrawableState());
                this.o = drawable;
            } else {
                drawable = null;
            }
            if (drawable == null) {
                return;
            }
        }
        int i = this.s;
        if (i == 0 || this.t == 0) {
            double d2 = D0;
            pair = new Pair(Integer.valueOf((int) ((((double) (((float) getWidth()) * 0.5f)) - (((double) (((float) getWidth()) * 0.5f)) * d2)) - ((double) (((float) this.q) * 0.5f)))), Integer.valueOf((int) ((((double) (((float) getHeight()) * 0.5f)) + (((double) (((float) getHeight()) * 0.5f)) * d2)) - ((double) (((float) this.r) * 0.5f)))));
        } else {
            pair = new Pair(Integer.valueOf(i), Integer.valueOf((getHeight() - this.r) - this.t));
        }
        d(canvas, drawable, this.q, this.r, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
    }

    public final void d(Canvas canvas, Drawable drawable, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (!ResourceUtils.e(getContext())) {
            i3 = (getWidth() - i) - i3;
        }
        drawable.setBounds(i3, i4, i + i3, i2 + i4);
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        AccessibilityDelegateCompat accessibilityDelegate = ViewCompat.getAccessibilityDelegate(this);
        SlotView$touchHelper$1 slotView$touchHelper$1 = this.A0;
        if (accessibilityDelegate == null) {
            ViewCompat.setAccessibilityDelegate(this, slotView$touchHelper$1);
        }
        if (slotView$touchHelper$1.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.setState(getDrawableState());
        }
        if (zln.h(this)) {
            invalidate();
        }
    }

    public final void e(Canvas canvas, Drawable drawable) {
        if (drawable != null) {
            if (drawable.getAlpha() != 255) {
                drawable.setAlpha(255);
            }
            boolean e = ResourceUtils.e(getContext());
            int i = this.r0;
            if (e) {
                i = (getWidth() - drawable.getIntrinsicWidth()) - i;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i2 = this.s0;
            Rect rect = new Rect(i, i2, drawable.getIntrinsicWidth() + i, intrinsicHeight + i2);
            this.f13520a = rect;
            drawable.setBounds(rect);
            drawable.draw(canvas);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.graphics.Canvas r16) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.SlotView.f(android.graphics.Canvas):void");
    }

    public void g(Canvas canvas) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.Q && (drawable = this.P) != null) {
            if (drawable.getAlpha() != 255) {
                drawable.setAlpha(255);
            }
            d(canvas, drawable, this.U, this.V, this.a0, this.W);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        String name = SlotView.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        return getPopupMenuConfigRuleImpl().getBarrierDirection();
    }

    public final Drawable getCheckBoxDrawable() {
        return this.o;
    }

    public final int getCheckBoxToSelectDrawableId() {
        return this.p;
    }

    public final int getCheckboxHeight() {
        return this.r;
    }

    public final int getCheckboxMarginBottom() {
        return this.t;
    }

    public final int getCheckboxMarginEnd() {
        return this.s;
    }

    public final int getCheckboxWidth() {
        return this.q;
    }

    public final Drawable getCloudIconDrawable() {
        return this.g0;
    }

    public final String getDebugInfo() {
        return this.v0;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getDisplayFrame() {
        return getPopupMenuConfigRuleImpl().getDisplayFrame();
    }

    public final Drawable getDrmIconDrawable() {
        return this.e0;
    }

    public final String getDurationText() {
        return this.h;
    }

    public final Drawable getMarkIconRightBottomDrawable() {
        return this.T;
    }

    public final int getMaskColor() {
        return this.t0;
    }

    public final boolean getNeedTagRect() {
        return this.j;
    }

    public final int[] getOriginDrawableState() {
        return this.z0;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getOutsets() {
        return getPopupMenuConfigRuleImpl().c;
    }

    public final TextPaint getPaintDebug() {
        return (TextPaint) this.w0.getValue();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return getPopupMenuConfigRuleImpl().d;
    }

    public final Drawable getRightTopMarkIconDrawable() {
        return this.P;
    }

    public Drawable getSelectedCheckBoxDrawable() {
        return getContext().getDrawable(this.p);
    }

    public final boolean getShowDrmIcon() {
        return this.f0;
    }

    public final boolean getShowMediaIconMaskCover() {
        return this.S;
    }

    public final boolean getShowRightBottomMarkIcon() {
        return this.R;
    }

    public final boolean getShowRightTopMarkIcon() {
        return this.Q;
    }

    public final boolean getShowTimeText() {
        return this.i;
    }

    public final boolean getShowTypeIcon() {
        return this.v;
    }

    public final float getTagRectCornerRadius() {
        return this.i0;
    }

    public final int getTagRectHeight() {
        return this.n0;
    }

    public final int getTagRectMarginBottom() {
        return this.j0;
    }

    public final int getTagRectMarginStart() {
        return this.k0;
    }

    public final int getTagRectPaddingStart() {
        return this.m0;
    }

    public final int getTagRectPaddingTop() {
        return this.l0;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        getPopupMenuConfigRuleImpl().getClass();
        return 2;
    }

    public final Drawable getTypeIconDrawable() {
        return this.u;
    }

    public final int getTypeIconHeight() {
        return this.G;
    }

    public final int getTypeIconWidth() {
        return this.F;
    }

    public final boolean getTypeIconWithCircleBg() {
        return this.E;
    }

    public final Drawable getZoomInIconDrawable() {
        return this.h0;
    }

    public final void h(Canvas canvas) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            Result.Companion companion = Result.Companion;
            g(canvas);
            if (this.R && (drawable = this.T) != null) {
                if (drawable.getAlpha() != 255) {
                    drawable.setAlpha(255);
                }
                d(canvas, drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this.d0, (getHeight() - this.b0) - this.c0);
            }
            if (this.m) {
                e(canvas, this.h0);
            } else if (this.l) {
                e(canvas, this.g0);
            } else if (this.f0) {
                e(canvas, this.e0);
            }
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void i(boolean z) {
        if (z) {
            setColorFilter(this.t0);
            return;
        }
        clearColorFilter();
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getColorFilter() != null) {
            getDrawable().clearColorFilter();
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.c;
    }

    public final int j(float f) {
        boolean z = this.v;
        int i = this.p0;
        if (z) {
            if (this.i) {
                return (int) (((float) getTypeIconWidthIfHave()) + f + ((float) this.q0) + ((float) i) + ((float) this.m0));
            }
            return RangesKt.coerceAtLeast(this.o0, this.m0 + getTypeIconWidthIfHave() + this.m0);
        } else if (!this.i) {
            return 0;
        } else {
            float f2 = (float) i;
            return (int) (f + f2 + f2);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, B0);
        } else {
            View.mergeDrawableStates(onCreateDrawableState, C0);
        }
        Intrinsics.checkNotNull(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0037 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0077 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:3:0x0007, B:5:0x0011, B:6:0x0023, B:8:0x002a, B:13:0x0037, B:14:0x003f, B:15:0x0042, B:17:0x0049, B:19:0x004d, B:20:0x0058, B:22:0x005c, B:23:0x005f, B:25:0x0067, B:26:0x006a, B:28:0x006e, B:29:0x0071, B:31:0x0077, B:33:0x00d4, B:34:0x00eb, B:35:0x010c), top: B:42:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.ImageView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r11) {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.SlotView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (isEnabled() && this.H) {
            bt7.b(getFeedbackHelper(), motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setCheckBoxDrawable(Drawable drawable) {
        this.o = drawable;
    }

    public final void setCheckBoxToSelectDrawableId(int i) {
        this.p = i;
    }

    public final void setCheckboxHeight(int i) {
        this.r = i;
    }

    public final void setCheckboxMarginBottom(int i) {
        this.t = i;
    }

    public final void setCheckboxMarginEnd(int i) {
        this.s = i;
    }

    public final void setCheckboxShow(boolean z) {
        if (this.k != z) {
            this.k = z;
            invalidate();
        }
    }

    public final void setCheckboxWidth(int i) {
        this.q = i;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.c != z) {
            this.c = z;
            refreshDrawableState();
        }
    }

    public final void setCloudIconDrawable(Drawable drawable) {
        this.g0 = drawable;
    }

    public final void setCloudIconShow(boolean z) {
        if (this.l != z) {
            this.l = z;
            invalidate();
        }
    }

    public final void setDebugInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.v0 = str;
    }

    public final void setDrmIconDrawable(Drawable drawable) {
        this.e0 = drawable;
    }

    public final void setDurationText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (!Intrinsics.areEqual(this.h, str)) {
            this.h = str;
            float textWidth = getTextWidth();
            this.g = textWidth;
            this.f = j(textWidth);
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        i(this.n);
    }

    public final void setMarkIconRightBottomDrawable(Drawable drawable) {
        if (!Intrinsics.areEqual(this.T, drawable)) {
            this.T = drawable;
            invalidate();
        }
    }

    public final void setMaskVisible(boolean z) {
        i(z);
        this.n = z;
    }

    public final void setMediaIconMaskDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.O = drawable;
    }

    public final void setNeedTagRect(boolean z) {
        if (this.j != z) {
            this.j = z;
            invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.gjh
    public void setOffsetX(int i) {
        getPopupMenuConfigRuleImpl().e = i;
    }

    public final void setOriginDrawableState(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.z0 = iArr;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        getPopupMenuConfigRuleImpl().d = z;
    }

    public final void setRightTopMarkIconDrawable(Drawable drawable) {
        if (!Intrinsics.areEqual(this.P, drawable)) {
            this.P = drawable;
            invalidate();
        }
    }

    public final void setShowDrmIcon(boolean z) {
        this.f0 = z;
    }

    public final void setShowMediaIconMaskCover(boolean z) {
        if (this.S != z) {
            this.S = z;
            invalidate();
        }
    }

    public final void setShowRightBottomMarkIcon(boolean z) {
        if (this.R != z) {
            this.R = z;
            invalidate();
        }
    }

    public final void setShowRightTopMarkIcon(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            invalidate();
        }
    }

    public final void setShowTimeText(boolean z) {
        if (this.i != z) {
            this.i = z;
            float textWidth = getTextWidth();
            this.g = textWidth;
            this.f = j(textWidth);
            invalidate();
        }
    }

    public final void setShowTypeIcon(boolean z) {
        if (this.v != z) {
            this.v = z;
            float textWidth = getTextWidth();
            this.g = textWidth;
            this.f = j(textWidth);
            invalidate();
        }
    }

    public final void setTagRectColor(int i) {
        this.d.setColor(i);
    }

    public final void setTagRectHeight(int i) {
        this.n0 = i;
    }

    public final void setTagRectMarginBottom(int i) {
        this.j0 = i;
    }

    public final void setTagRectMarginStart(int i) {
        this.k0 = i;
    }

    public final void setTagRectPaddingStart(int i) {
        this.m0 = i;
    }

    public final void setTagRectPaddingTop(int i) {
        this.l0 = i;
    }

    public final void setTypeIconDrawable(Drawable drawable) {
        if (!Intrinsics.areEqual(this.u, drawable)) {
            this.u = drawable;
            invalidate();
        }
    }

    public final void setTypeIconHeight(int i) {
        this.G = i;
    }

    public final void setTypeIconWidth(int i) {
        this.F = i;
    }

    public final void setTypeIconWithCircleBg(boolean z) {
        this.E = z;
    }

    public final void setZoomInIconDrawable(Drawable drawable) {
        this.h0 = drawable;
    }

    public final void setZoomInIconShow(boolean z) {
        if (this.m != z) {
            this.m = z;
            invalidate();
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.c);
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        if (super.verifyDrawable(drawable) || drawable == this.o) {
            return true;
        }
        return false;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SlotView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13520a = new Rect();
        this.b = LazyKt.lazy(new d(this, context));
        Paint paint = new Paint(5);
        this.d = paint;
        Paint paint2 = new Paint(5);
        paint2.setTypeface((Typeface) c2n.e.getValue());
        this.e = paint2;
        this.h = "";
        this.j = true;
        this.w = true;
        this.E = true;
        this.H = true;
        this.p0 = getResources().getDimensionPixelSize(R$dimen.base_list_slot_view_duration_text_no_type_icon_padding_right);
        this.q0 = getResources().getDimensionPixelSize(R$dimen.base_list_slot_view_duration_text_padding_left);
        this.r0 = getResources().getDimensionPixelSize(R$dimen.base_timeline_media_overlay_favorite_margin_end);
        this.s0 = getResources().getDimensionPixelSize(R$dimen.base_timeline_media_overlay_favorite_margin_top);
        this.t0 = context.getColor(R$color.common_drag_item_selected_mask);
        this.u0 = getResources().getDimensionPixelSize(R$dimen.base_timeline_media_overlay_bg_margin_start);
        this.v0 = "";
        this.w0 = LazyKt.lazy(c.INSTANCE);
        this.x0 = LazyKt.lazy(new a(this));
        this.y0 = 48;
        int[] drawableState = getDrawableState();
        Intrinsics.checkNotNullExpressionValue(drawableState, "getDrawableState(...)");
        this.z0 = drawableState;
        this.A0 = new SlotView$touchHelper$1(this, context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.base_SlotView, i, R$style.SlotViewStyle);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.i0 = obtainStyledAttributes.getDimension(R$styleable.base_SlotView_tagRectCornerRadius, 0.0f);
        paint.setColor(obtainStyledAttributes.getColor(R$styleable.base_SlotView_tagRectColor, 0));
        this.j0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectMarginBottom, 0);
        this.k0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectMarginStart, 0);
        this.l0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectPaddingTop, 0);
        this.m0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectPaddingStart, 0);
        this.n0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectHeight, 0);
        this.o0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_tagRectWidth, 0);
        this.q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_checkboxWidth, 0);
        this.r = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_checkboxHeight, 0);
        this.s = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_checkboxMarginEnd, 0);
        this.t = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_checkboxMarginBottom, 0);
        this.F = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_typeIconWidth, 0);
        this.G = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_typeIconHeight, 0);
        this.H = obtainStyledAttributes.getBoolean(R$styleable.base_SlotView_enablePressAnim, true);
        this.p = obtainStyledAttributes.getResourceId(R$styleable.base_SlotView_checkboxToSelectDrawable, R$drawable.base_shape_btn_check);
        obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_markIconMarginBottom, 0);
        this.W = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_markIconMarginTop, 0);
        this.a0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_markIconMarginEnd, 0);
        this.U = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_markIconWidth, 0);
        this.V = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_markIconHeight, 0);
        this.c0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_rightBottomMarkIconMarginBottom, 0);
        this.d0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_rightBottomMarkIconMarginEnd, 0);
        obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_rightBottomMarkIconWidth, 0);
        this.b0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_SlotView_rightBottomMarkIconHeight, 0);
        this.y0 = obtainStyledAttributes.getInt(R$styleable.base_SlotView_durationTextGravity, 48);
        paint2.setTextSize(obtainStyledAttributes.getDimension(R$styleable.base_SlotView_durationTextSize, 0.0f));
        paint2.setColor(obtainStyledAttributes.getColor(R$styleable.base_SlotView_durationTextColor, 0));
        paint2.setAntiAlias(true);
        this.x = this.F;
        this.y = this.G;
        this.z = this.n0;
        this.A = this.k0;
        this.B = this.j0;
        this.C = this.m0;
        this.D = this.l0;
    }
}
