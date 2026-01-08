package com.oplus.gallery.cshot_page.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.kk;
import com.oplus.gallery.basebiz.widget.AppUiObserverCheckBox;
import com.oplus.gallery.cshot_page.widget.CShotAppUiObserverCheckBox;
import com.oplus.gallery.photo_page.R$dimen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CShotAppUiObserverCheckBox.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/cshot_page/widget/CShotAppUiObserverCheckBox;", "Lcom/oplus/gallery/basebiz/widget/AppUiObserverCheckBox;", "", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "setPhotoRatio", "", "b", "Lkotlin/Lazy;", "getDefaultMargin", "()I", "defaultMargin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CShotAppUiObserverCheckBox extends AppUiObserverCheckBox {
    public final Lazy b;
    public int c;
    public boolean d;
    public float e;

    /* compiled from: CShotAppUiObserverCheckBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ CShotAppUiObserverCheckBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CShotAppUiObserverCheckBox cShotAppUiObserverCheckBox) {
            super(0);
            this.this$0 = cShotAppUiObserverCheckBox;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.this$0.getResources().getDimension(R$dimen.photopage_cshot_page_checkbox_margin));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CShotAppUiObserverCheckBox(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void b(ViewGroup viewGroup, int i, CShotAppUiObserverCheckBox cShotAppUiObserverCheckBox) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(viewGroup, "$parentView");
        Intrinsics.checkNotNullParameter(cShotAppUiObserverCheckBox, "this$0");
        int width = viewGroup.getWidth();
        float f = (float) i;
        float f2 = (float) width;
        int coerceAtMost = (int) RangesKt.coerceAtMost(cShotAppUiObserverCheckBox.e * f, f2);
        int coerceAtMost2 = (int) RangesKt.coerceAtMost(f, f2 / cShotAppUiObserverCheckBox.e);
        ViewGroup.LayoutParams layoutParams = cShotAppUiObserverCheckBox.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = kk.b(i, coerceAtMost2, 2, cShotAppUiObserverCheckBox.getDefaultMargin());
            marginLayoutParams.setMarginEnd(((width - coerceAtMost) / 2) + cShotAppUiObserverCheckBox.getDefaultMargin());
            cShotAppUiObserverCheckBox.setLayoutParams(marginLayoutParams);
        }
    }

    private final int getDefaultMargin() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup;
        super.onLayout(z, i, i2, i3, i4);
        if (Float.compare(this.e, 0.0f) != 0) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                int height = viewGroup.getHeight();
                if (this.c != height || this.d) {
                    this.c = height;
                    this.d = false;
                    post(new Runnable(viewGroup, height, this) { // from class: com.oplus.aiunit.vision.fn2

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ ViewGroup f4212a;
                        public final /* synthetic */ int b;
                        public final /* synthetic */ CShotAppUiObserverCheckBox c;

                        {
                            this.f4212a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            CShotAppUiObserverCheckBox.b(this.f4212a, this.b, this.c);
                        }
                    });
                }
            }
        }
    }

    public final void setPhotoRatio(float f) {
        boolean z;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z && Float.compare(f, this.e) != 0) {
            this.e = f;
            this.d = true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CShotAppUiObserverCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt.lazy(new a(this));
    }
}
