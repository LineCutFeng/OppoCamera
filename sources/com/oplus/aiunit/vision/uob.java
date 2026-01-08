package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$menu;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSActionMenu.kt */
/* loaded from: classes9.dex */
public final class uob extends ActionMode.Callback2 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10913a;
    public final Lazy b;
    public final /* synthetic */ tob c;

    /* compiled from: LnSActionMenu.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ tob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tob tob) {
            super(0);
            this.this$0 = tob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f10444a.getContext().getResources().getDimension(R$dimen.photopage_lns_subject_bottom_secure_space));
        }
    }

    /* compiled from: LnSActionMenu.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ tob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tob tob) {
            super(0);
            this.this$0 = tob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f10444a.getContext().getResources().getDimension(R$dimen.photopage_lns_subject_top_secure_space));
        }
    }

    /* compiled from: LnSActionMenu.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $outRect;
        final /* synthetic */ tob this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Rect rect, tob tob) {
            super(0);
            this.$outRect = rect;
            this.this$0 = tob;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGetContentRect] print menu position arg:\noutRect=" + this.$outRect + ", selectedSubsContentRect=" + this.this$0.d + ", pageContentRect=" + this.this$0.c;
        }
    }

    public uob(tob tob) {
        this.c = tob;
        this.f10913a = LazyKt.lazy(new b(tob));
        this.b = LazyKt.lazy(new a(tob));
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        return this.c.b.c(menuItem.getItemId());
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        MenuInflater menuInflater = actionMode.getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(menuInflater, "getMenuInflater(...)");
        menuInflater.inflate(R$menu.photo_page_lns_menu, menu);
        tob tob = this.c;
        tob.b.b(tob, menu);
        tob.g = menu.findItem(R$id.lns_menu_action_copy);
        tob.h = menu.findItem(R$id.lns_menu_action_share);
        tob.b(tob.f);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
        this.c.b.a(actionMode);
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        boolean z;
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rect, "outRect");
        tob tob = this.c;
        int i = tob.c.top;
        Rect rect2 = tob.d;
        int abs = Math.abs(i - rect2.top);
        Rect rect3 = tob.c;
        int abs2 = Math.abs(rect3.bottom - rect2.bottom);
        boolean z2 = true;
        if (((float) abs) >= ((Number) this.f10913a.getValue()).floatValue()) {
            z = true;
        } else {
            z = false;
        }
        if (((float) abs2) < ((Number) this.b.getValue()).floatValue()) {
            z2 = false;
        }
        if (!z && !z2) {
            rect.set(rect2.centerX(), rect2.centerY(), rect2.centerX(), rect2.centerY());
        } else if (!z && z2) {
            rect.set(rect2.left, rect3.top, rect2.right, rect2.bottom);
        } else if (!z || z2) {
            rect.set(rect2);
        } else {
            rect.set(rect2.left, rect2.top, rect2.right, rect3.bottom);
        }
        if (bi8.G()) {
            kg8.i("LnSActionMenu", new c(rect, tob), 2);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        return false;
    }
}
