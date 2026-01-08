package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.liftandshift.LnSMenuType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSActionMenu.kt */
/* loaded from: classes9.dex */
public final class tob {

    /* renamed from: a  reason: collision with root package name */
    public final View f10444a;
    public final yob b;
    public ActionMode e;
    public MenuItem g;
    public MenuItem h;
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public LnSMenuType f = LnSMenuType.DEFAULT_TYPE;
    public final uob i = new uob(this);

    /* compiled from: LnSActionMenu.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10445a;

        static {
            int[] iArr = new int[LnSMenuType.values().length];
            try {
                iArr[LnSMenuType.DEFAULT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LnSMenuType.CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10445a = iArr;
        }
    }

    /* compiled from: LnSActionMenu.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $curSelectedSubsContentRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Rect rect) {
            super(0);
            this.$curSelectedSubsContentRect = rect;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[show] curSelectedSubsContentRect=" + this.$curSelectedSubsContentRect + ", cancel show menu";
        }
    }

    public tob(View view, vxf vxf) {
        Intrinsics.checkNotNullParameter(view, "parentView");
        Intrinsics.checkNotNullParameter(vxf, "lnsActionMenuListener");
        this.f10444a = view;
        this.b = vxf;
    }

    public final void a(long j) {
        ActionMode actionMode = this.e;
        if (actionMode != null) {
            actionMode.hide(j);
        }
        ActionMode actionMode2 = this.e;
        if (actionMode2 != null) {
            actionMode2.finish();
        }
        this.e = null;
    }

    public final void b(LnSMenuType lnSMenuType) {
        MenuItem menuItem;
        int i = a.f10445a[lnSMenuType.ordinal()];
        View view = this.f10444a;
        if (i == 1) {
            if (csd.b(34)) {
                MenuItem menuItem2 = this.g;
                if (menuItem2 != null) {
                    menuItem2.setIcon((Drawable) null);
                }
                MenuItem menuItem3 = this.h;
                if (menuItem3 != null) {
                    menuItem3.setIcon((Drawable) null);
                }
            }
            float f = view.getContext().getResources().getConfiguration().fontScale;
            boolean e = bq4.e("is_tablet", false, 6);
            boolean e2 = bq4.e("is_fold", false, 6);
            if (csd.b(37) && ((double) f) > 1.6d && !e && !e2 && (menuItem = this.h) != null) {
                menuItem.setIcon(ContextCompat.getDrawable(view.getContext(), R$drawable.photopage_ic_menu_share));
            }
            MenuItem menuItem4 = this.g;
            if (menuItem4 != null) {
                menuItem4.setShowAsAction(1);
            }
            MenuItem menuItem5 = this.h;
            if (menuItem5 != null) {
                menuItem5.setShowAsAction(1);
            }
        } else if (i == 2) {
            if (csd.b(34)) {
                MenuItem menuItem6 = this.g;
                if (menuItem6 != null) {
                    menuItem6.setIcon(ContextCompat.getDrawable(view.getContext(), R$drawable.ic_photo_menu_copy));
                }
                MenuItem menuItem7 = this.h;
                if (menuItem7 != null) {
                    menuItem7.setIcon(ContextCompat.getDrawable(view.getContext(), R$drawable.photopage_ic_menu_share));
                }
            }
            MenuItem menuItem8 = this.g;
            if (menuItem8 != null) {
                menuItem8.setShowAsAction(0);
            }
            MenuItem menuItem9 = this.h;
            if (menuItem9 != null) {
                menuItem9.setShowAsAction(0);
            }
        }
    }

    @MainThread
    public final void c(Rect rect, Rect rect2, boolean z) {
        LnSMenuType lnSMenuType;
        Intrinsics.checkNotNullParameter(rect, "currentPageContentRect");
        Intrinsics.checkNotNullParameter(rect2, "curSelectedSubsContentRect");
        if (rect2.isEmpty()) {
            kg8.u("LnSActionMenu", null, new b(rect2), 2);
            return;
        }
        if (z) {
            lnSMenuType = LnSMenuType.CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE;
        } else {
            lnSMenuType = LnSMenuType.DEFAULT_TYPE;
        }
        this.f = lnSMenuType;
        this.c.set(rect);
        this.d.set(rect2);
        ActionMode actionMode = this.e;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.e = this.f10444a.startActionMode(this.i, 1);
    }

    public final void d(Menu menu, boolean z) {
        LnSMenuType lnSMenuType;
        if (menu == null) {
            kg8.P("LnSActionMenu", null, vob.INSTANCE, 2);
            return;
        }
        MenuItem findItem = menu.findItem(R$id.lns_menu_action_select_all);
        if (findItem != null) {
            findItem.setVisible(z);
        }
        if (z) {
            lnSMenuType = LnSMenuType.CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE;
        } else {
            lnSMenuType = LnSMenuType.DEFAULT_TYPE;
        }
        this.f = lnSMenuType;
        b(lnSMenuType);
    }
}
