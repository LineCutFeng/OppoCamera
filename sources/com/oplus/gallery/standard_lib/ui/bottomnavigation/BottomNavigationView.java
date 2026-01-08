package com.oplus.gallery.standard_lib.ui.bottomnavigation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.f53;
import com.oplus.aiunit.vision.fxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.y5i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomNavigationView.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u001d\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eB%\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0011R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/bottomnavigation/BottomNavigationView;", "Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", "Lcom/oplus/aiunit/vision/fxc;", "c", "Lkotlin/Lazy;", "getMPopupWindow", "()Lcom/oplus/aiunit/vision/fxc;", "mPopupWindow", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BottomNavigationView extends COUINavigationView {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f15556a;
    public final PathInterpolator b = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public final Lazy c = LazyKt.lazy(new a(this));
    public int d;

    /* compiled from: BottomNavigationView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<fxc> {
        final /* synthetic */ BottomNavigationView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomNavigationView bottomNavigationView) {
            super(0);
            this.this$0 = bottomNavigationView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fxc invoke() {
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fxc fxc = new fxc(context);
            fxc.setDismissTouchOutside(true);
            return fxc;
        }
    }

    public BottomNavigationView(Context context) {
        super(context);
    }

    private final fxc getMPopupWindow() {
        return (fxc) this.c.getValue();
    }

    public final boolean a() {
        if (getVisibility() == 0 || this.f15556a) {
            return true;
        }
        return false;
    }

    public final void b(int i, Function1<? super List<cxc>, Unit> function1, Function2<? super Integer, ? super cxc, Unit> function2) {
        String str;
        Intrinsics.checkNotNullParameter(function1, "fillItemList");
        fxc mPopupWindow = getMPopupWindow();
        View findViewById = findViewById(i);
        mPopupWindow.getClass();
        Intrinsics.checkNotNullParameter(function1, "fillItemList");
        ArrayList<cxc> arrayList = mPopupWindow.f4328a;
        arrayList.clear();
        function1.invoke(arrayList);
        if (!arrayList.isEmpty()) {
            if (findViewById != null) {
                Context context = findViewById.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ArrayList arrayList2 = new ArrayList();
                Iterator<cxc> it = arrayList.iterator();
                while (it.hasNext()) {
                    cxc next = it.next();
                    if (next.f3034a != 0) {
                        str = context.getResources().getString(next.f3034a);
                    } else {
                        str = "";
                    }
                    Intrinsics.checkNotNull(str);
                    PopupListItem popupListItem = new PopupListItem((Drawable) null, str, next.c);
                    if (next.b) {
                        popupListItem.setRedDotAmount(0);
                        popupListItem.setHintType(0);
                    } else {
                        popupListItem.setRedDotAmount(-1);
                        popupListItem.setHintType(-1);
                    }
                    arrayList2.add(popupListItem);
                }
                mPopupWindow.setItemList(arrayList2);
            }
            mPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(function2) { // from class: com.oplus.aiunit.vision.exc
                public final /* synthetic */ Function2 b;

                {
                    this.b = r2;
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                    fxc fxc = fxc.this;
                    Intrinsics.checkNotNullParameter(fxc, "this$0");
                    if (fxc.f4328a.get(i2).c) {
                        Function2 function22 = this.b;
                        if (function22 != null) {
                            Integer valueOf = Integer.valueOf(i2);
                            cxc cxc = fxc.f4328a.get(i2);
                            Intrinsics.checkNotNullExpressionValue(cxc, "get(...)");
                            function22.invoke(valueOf, cxc);
                        }
                        fxc.dismiss();
                    }
                }
            });
            mPopupWindow.setUseBackgroundBlur(true);
            mPopupWindow.show(findViewById);
        }
    }

    @Override // com.coui.appcompat.bottomnavigation.COUINavigationView
    @MainThread
    public final void hide(boolean z) {
        if (getVisibility() == 8) {
            kg8.e("BottomNavigationView", "hide. skip, already hiding.", null);
            return;
        }
        if (z) {
            post(new f53(this, 7));
        } else {
            setVisibility(8);
        }
        this.f15556a = false;
    }

    @Override // com.coui.appcompat.bottomnavigation.COUINavigationView, com.coui.appcompat.material.navigation.NavigationBarView
    public final void inflateMenu(int i) {
        this.d = i;
        super.inflateMenu(i);
    }

    @Override // com.coui.appcompat.bottomnavigation.COUINavigationView, com.coui.appcompat.material.navigation.NavigationBarView, android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 81;
            } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(14);
            } else if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                ((CoordinatorLayout.LayoutParams) layoutParams).gravity = 81;
            } else if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.leftToLeft = 0;
                layoutParams2.topToTop = -1;
                layoutParams2.rightToRight = 0;
                layoutParams2.bottomToBottom = 0;
            } else {
                throw new IllegalStateException("BottomNavigationView don't support LayoutParams of " + layoutParams.getClass());
            }
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.coui.appcompat.bottomnavigation.COUINavigationView
    @MainThread
    public final void show(boolean z) {
        if (getVisibility() == 8 || !this.f15556a) {
            if (z) {
                setVisibility(4);
                post(new y5i(this, 5));
            } else {
                setVisibility(0);
            }
            this.f15556a = true;
            return;
        }
        kg8.e("BottomNavigationView", "show. skip, already showing.", null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
