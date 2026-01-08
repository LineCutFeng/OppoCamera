package com.oplus.gallery.business_lib.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import com.coui.appcompat.state.DrawableStateProxy;
import com.oplus.aiunit.vision.ind;
import com.oplus.aiunit.vision.zxk;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.framework.abilities.draganddrop.R$color;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotWithSortView.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014R*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0013\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/view/SlotWithSortView;", "Lcom/oplus/gallery/basebiz/widget/SlotView;", "Landroid/widget/Checkable;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/coui/appcompat/poplist/PopupMenuConfigRule;", "Landroid/graphics/drawable/Drawable;", "getSelectedCheckBoxDrawable", "", "value", "E0", "I", "getSortNumber", "()I", "setSortNumber", "(I)V", "sortNumber", "", "F0", "Z", "isImportShow", "()Z", "setImportShow", "(Z)V", "Lcom/oplus/aiunit/vision/zxk;", "G0", "Lkotlin/Lazy;", "getSlotOverlayDrawer", "()Lcom/oplus/aiunit/vision/zxk;", "slotOverlayDrawer", "Lcom/oplus/aiunit/vision/ind;", "I0", "getNumberedCheckBoxDrawable", "()Lcom/oplus/aiunit/vision/ind;", "numberedCheckBoxDrawable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSlotWithSortView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotWithSortView.kt\ncom/oplus/gallery/business_lib/ui/view/SlotWithSortView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes8.dex */
public final class SlotWithSortView extends SlotView implements PopupMenuConfigRule {
    public int E0;
    public boolean F0;
    public final Lazy G0;
    public final int H0;
    public final Lazy I0;

    /* compiled from: SlotWithSortView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ind> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ind invoke() {
            return new ind(this.$context);
        }
    }

    /* compiled from: SlotWithSortView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<zxk> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zxk invoke() {
            return new zxk(this.$context);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotWithSortView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ind getNumberedCheckBoxDrawable() {
        return (ind) this.I0.getValue();
    }

    private final zxk getSlotOverlayDrawer() {
        return (zxk) this.G0.getValue();
    }

    @Override // com.oplus.gallery.basebiz.widget.SlotView
    public final void g(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.F0) {
            super.g(canvas);
        }
    }

    @Override // com.oplus.gallery.basebiz.widget.SlotView
    public Drawable getSelectedCheckBoxDrawable() {
        Object obj;
        Drawable drawable;
        Drawable selectedCheckBoxDrawable = super.getSelectedCheckBoxDrawable();
        if (!(selectedCheckBoxDrawable instanceof StateListDrawable)) {
            return selectedCheckBoxDrawable;
        }
        AnimatedStateListDrawable animatedStateListDrawable = new AnimatedStateListDrawable();
        int[] iArr = {DrawableStateProxy.STATE_ENABLED, 16842912};
        StateListDrawable stateListDrawable = (StateListDrawable) selectedCheckBoxDrawable;
        int stateCount = stateListDrawable.getStateCount();
        for (int i = 0; i < stateCount; i++) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(((StateListDrawable) selectedCheckBoxDrawable).getStateSet(i));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            int[] iArr2 = (int[]) obj;
            if (iArr2 != null) {
                if (Arrays.equals(iArr2, iArr)) {
                    drawable = getNumberedCheckBoxDrawable();
                } else {
                    drawable = stateListDrawable.getStateDrawable(i);
                }
                animatedStateListDrawable.addState(iArr2, drawable);
            }
        }
        return animatedStateListDrawable;
    }

    public final int getSortNumber() {
        return this.E0;
    }

    @Override // com.oplus.gallery.basebiz.widget.SlotView
    public final void i(boolean z) {
        if (!z) {
            clearColorFilter();
            Drawable drawable = getDrawable();
            if (drawable != null && drawable.getColorFilter() != null) {
                getDrawable().clearColorFilter();
            }
        } else if (this.E0 == -1) {
            setColorFilter(getMaskColor());
        } else {
            setColorFilter(this.H0);
        }
    }

    @Override // com.oplus.gallery.basebiz.widget.SlotView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getSlotOverlayDrawer().b = getWidth();
        getSlotOverlayDrawer().c = getHeight();
        if (this.F0) {
            getSlotOverlayDrawer().d(canvas);
        }
    }

    public final void setImportShow(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            invalidate();
        }
    }

    public final void setSortNumber(int i) {
        if (this.E0 != i) {
            this.E0 = i;
            ind numberedCheckBoxDrawable = getNumberedCheckBoxDrawable();
            numberedCheckBoxDrawable.f = i;
            numberedCheckBoxDrawable.invalidateSelf();
            invalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotWithSortView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SlotWithSortView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotWithSortView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.E0 = -1;
        this.G0 = LazyKt.lazy(new b(context));
        this.H0 = context.getColor(R$color.common_drag_item_selected_mask_night);
        this.I0 = LazyKt.lazy(new a(context));
    }
}
