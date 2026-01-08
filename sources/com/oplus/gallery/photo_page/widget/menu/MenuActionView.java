package com.oplus.gallery.photo_page.widget.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import com.oplus.aiunit.vision.qwc;
import com.oplus.gallery.basebiz.widget.AnimatedReplacementView;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MenuActionView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/menu/MenuActionView;", "Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView;", "Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/a;", "getMenuItemState$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/a;", "getMenuItemState", "menuItemState", "", "setMenuItemState$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/a;)V", "setMenuItemState", "", "h", "Z", "getShouldGrayDisplay", "()Z", "setShouldGrayDisplay", "(Z)V", "shouldGrayDisplay", "", "getCurrentMenuItemId", "()Ljava/lang/Integer;", "currentMenuItemId", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMenuActionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuActionView.kt\ncom/oplus/gallery/photo_page/widget/menu/MenuActionView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,349:1\n1#2:350\n177#3,2:351\n177#3,2:353\n177#3,2:355\n*S KotlinDebug\n*F\n+ 1 MenuActionView.kt\ncom/oplus/gallery/photo_page/widget/menu/MenuActionView\n*L\n247#1:351,2\n261#1:353,2\n270#1:355,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MenuActionView extends AnimatedReplacementView {
    public boolean h;
    public MenuItem i;
    public Integer j;
    public Object k;
    public boolean l;
    public float m = 1.0f;
    public a n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuActionView(Context context) {
        super(context, null, 0, new AnimatedReplacementView.a(0.3f), new AnimatedReplacementView.a(0.25f), 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void i(MenuActionView menuActionView, MenuItem menuItem, Object obj, Drawable drawable, boolean z, boolean z2, boolean z3, long j, Function0 function0) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(obj, "iconKey");
        Intrinsics.checkNotNullParameter(function0, "onIconShown");
        menuActionView.h(menuItem, obj, z, false, function0, new qwc(menuActionView, drawable), z2, z3, j);
    }

    public final Integer getCurrentMenuItemId() {
        MenuItem menuItem = this.i;
        if (menuItem != null) {
            return Integer.valueOf(menuItem.getItemId());
        }
        return null;
    }

    public final a getMenuItemState$photo_page_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.n;
    }

    public final boolean getShouldGrayDisplay() {
        return this.h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0165, code lost:
        if (r11 == null) goto L_0x0167;
     */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x015d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(android.view.MenuItem r16, java.lang.Object r17, boolean r18, boolean r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<? extends android.view.View> r21, boolean r22, boolean r23, long r24) {
        /*
        // Method dump skipped, instructions count: 367
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.widget.menu.MenuActionView.h(android.view.MenuItem, java.lang.Object, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, long):void");
    }

    public final void setMenuItemState$photo_page_opporealmeDeviceallDomesticApilevelallRelease(a aVar) {
        this.n = aVar;
    }

    public final void setShouldGrayDisplay(boolean z) {
        this.h = z;
    }
}
