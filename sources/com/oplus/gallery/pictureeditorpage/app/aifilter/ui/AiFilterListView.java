package com.oplus.gallery.pictureeditorpage.app.aifilter.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.gao;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterListView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aifilter/ui/AiFilterListView;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView;", "Lcom/oplus/aiunit/vision/gao;", "getFloatWindowManager", "", "H", "Z", "isDownOutManageRect", "()Z", "setDownOutManageRect", "(Z)V", "Landroid/graphics/Rect;", "getManageRect", "()Landroid/graphics/Rect;", "manageRect", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiFilterListView extends EditorLinearListView {
    public final Context F;
    public int G;
    public boolean H;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiFilterListView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final gao getFloatWindowManager() {
        BaseActivity baseActivity;
        Context context = this.F;
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            return baseActivity.T();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AiFilterMenuAdapter aiFilterMenuAdapter;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RecyclerView.Adapter adapter = getAdapter();
        AiFilterMenuAdapter aiFilterMenuAdapter2 = null;
        if (adapter instanceof AiFilterMenuAdapter) {
            aiFilterMenuAdapter = (AiFilterMenuAdapter) adapter;
        } else {
            aiFilterMenuAdapter = null;
        }
        boolean z5 = true;
        if (aiFilterMenuAdapter == null || !aiFilterMenuAdapter.W()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (motionEvent == null || motionEvent.getAction() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (motionEvent == null || motionEvent.getAction() != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    if (motionEvent == null || motionEvent.getAction() != 1) {
                        z5 = false;
                    }
                    if (z5) {
                        gao floatWindowManager = getFloatWindowManager();
                        if (floatWindowManager != null) {
                            z4 = floatWindowManager.d();
                        } else {
                            z4 = false;
                        }
                        if (this.H && !getManageRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && !z4) {
                            RecyclerView.Adapter adapter2 = getAdapter();
                            if (adapter2 instanceof AiFilterMenuAdapter) {
                                aiFilterMenuAdapter2 = (AiFilterMenuAdapter) adapter2;
                            }
                            if (aiFilterMenuAdapter2 != null) {
                                aiFilterMenuAdapter2.X(false);
                            }
                        }
                        this.H = false;
                    }
                } else if (this.H && Math.abs(((int) motionEvent.getRawX()) - this.G) > 10) {
                    this.H = false;
                }
            } else if (!getManageRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.H = true;
                this.G = (int) motionEvent.getRawX();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        if (com.oplus.aiunit.vision.ogj.l(r8) != false) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Rect getManageRect() {
        /*
            r8 = this;
            int r0 = r8.getChildCount()
            r1 = 2
            if (r0 <= r1) goto L_0x00ab
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2 = 0
            android.view.View r3 = r8.getChildAt(r2)
            boolean r3 = r3.isEnabled()
            if (r3 != 0) goto L_0x00a7
            r3 = 1
            r4 = r3
        L_0x0019:
            r5 = 3
            if (r4 >= r5) goto L_0x0031
            android.view.View r5 = r8.getChildAt(r4)
            boolean r5 = r5.isEnabled()
            if (r5 == 0) goto L_0x002e
            android.view.View r4 = r8.getChildAt(r4)
            r4.getGlobalVisibleRect(r0)
            goto L_0x0031
        L_0x002e:
            int r4 = r4 + 1
            goto L_0x0019
        L_0x0031:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            int r5 = r8.getChildCount()
            int r5 = r5 - r3
            android.view.View r5 = r8.getChildAt(r5)
            r5.getGlobalVisibleRect(r4)
            boolean r5 = r8.e
            if (r5 != 0) goto L_0x0054
            android.graphics.Rect r8 = new android.graphics.Rect
            int r1 = r0.left
            int r0 = r0.top
            int r2 = r4.right
            int r3 = r4.bottom
            r8.<init>(r1, r0, r2, r3)
            goto L_0x00b0
        L_0x0054:
            android.content.Context r5 = r8.F
            java.lang.String r6 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            r7 = r5
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r7 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r7
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r7 = r7.k()
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r7 = r7.e
            T r7 = r7.f14056a
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 == r1) goto L_0x007d
            android.content.Context r8 = r8.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
            boolean r8 = com.oplus.aiunit.vision.ogj.l(r8)
            if (r8 == 0) goto L_0x0089
        L_0x007d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r5 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r5
            boolean r8 = r5.isInMultiWindowMode()
            if (r8 != 0) goto L_0x0089
            r2 = r3
        L_0x0089:
            if (r2 == 0) goto L_0x0099
            android.graphics.Rect r8 = new android.graphics.Rect
            int r1 = r4.left
            int r0 = r0.top
            int r2 = r4.right
            int r3 = r4.bottom
            r8.<init>(r1, r0, r2, r3)
            goto L_0x00b0
        L_0x0099:
            android.graphics.Rect r8 = new android.graphics.Rect
            int r1 = r4.left
            int r2 = r0.top
            int r0 = r0.right
            int r3 = r4.bottom
            r8.<init>(r1, r2, r0, r3)
            goto L_0x00b0
        L_0x00a7:
            r8.getGlobalVisibleRect(r0)
            return r0
        L_0x00ab:
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
        L_0x00b0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterListView.getManageRect():android.graphics.Rect");
    }

    public final void setDownOutManageRect(boolean z) {
        this.H = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiFilterListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AiFilterListView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiFilterListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.F = context;
    }
}
