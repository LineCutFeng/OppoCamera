package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.IconTipType;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTopMenuDecoration.kt */
@SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Menu.kt\nandroidx/core/view/MenuKt\n*L\n1#1,1782:1\n215#2,2:1783\n56#3,4:1785\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4\n*L\n484#1:1783,2\n493#1:1785,4\n*E\n"})
/* loaded from: classes9.dex */
public final class w1h extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Menu $menu;
    final /* synthetic */ m1h this$0;

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPrepareTopMenu] return, because currentMenuState isMenuItemDataValid is not true";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.menucontrol.a $currentMenuItemState;
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(m1h m1h, MenuItem menuItem, com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar) {
            super(0);
            this.this$0 = m1h;
            this.$menuItem = menuItem;
            this.$currentMenuItemState = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Context P;
            Drawable drawable;
            m1h m1h = this.this$0;
            MenuItem menuItem = this.$menuItem;
            com.oplus.gallery.photo_page.viewmodel.menucontrol.e a2 = this.$currentMenuItemState.a();
            int i = m1h.F;
            m1h.getClass();
            IconTipType iconTipType = null;
            if (a2 instanceof e.c) {
                m1h.m(menuItem);
                e.c cVar = (e.c) a2;
                COUIToolbar cOUIToolbar = m1h.j;
                if (cOUIToolbar != null) {
                    int itemId = menuItem.getItemId();
                    cVar.getClass();
                    cOUIToolbar.setRedDot(itemId, 0);
                }
            } else if (a2 instanceof e.d) {
                m1h.d.e(menuItem, (e.d) a2, new c2h(menuItem));
            } else if (a2 instanceof e.b) {
                COUIToolbar cOUIToolbar2 = m1h.j;
                if (cOUIToolbar2 != null) {
                    cOUIToolbar2.setRedDot(menuItem.getItemId(), -1);
                }
                m1h.m(menuItem);
            } else if (a2 instanceof e.a) {
                e.a aVar = (e.a) a2;
                if (!(aVar.f14622a != IconTipType.RESTRICT_WATERMARK || (P = m1h.f7006a.P()) == null || (drawable = aVar.b) == null)) {
                    View actionView = menuItem.getActionView();
                    MenuActionView menuActionView = actionView instanceof MenuActionView ? (MenuActionView) actionView : null;
                    if (menuActionView != null) {
                        int i2 = m1h.F;
                        if (menuActionView.findViewById(i2) == null) {
                            ImageView imageView = new ImageView(P);
                            imageView.setId(i2);
                            int dimensionPixelSize = P.getResources().getDimensionPixelSize(R$dimen.photopage_top_menu_icon_tips_height);
                            int dimensionPixelSize2 = P.getResources().getDimensionPixelSize(R$dimen.photopage_top_menu_icon_tips_margin_top);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, dimensionPixelSize);
                            layoutParams.gravity = 49;
                            imageView.setLayoutParams(layoutParams);
                            zln.p(imageView, 0, dimensionPixelSize2, 0, 0, 13);
                            imageView.setScaleType(ImageView.ScaleType.FIT_END);
                            imageView.setImageDrawable(drawable);
                            menuActionView.addView(imageView);
                        }
                    }
                }
            }
            com.oplus.gallery.photo_page.viewmodel.menucontrol.e a3 = this.$currentMenuItemState.a();
            e.a aVar2 = a3 instanceof e.a ? (e.a) a3 : null;
            if (aVar2 != null) {
                iconTipType = aVar2.f14622a;
            }
            if (iconTipType == IconTipType.RESTRICT_WATERMARK) {
                this.this$0.v = this.$menuItem;
            }
            this.this$0.d.d(false);
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    @SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4$3$3\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1782:1\n51#2:1783\n1855#3,2:1784\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4$3$3\n*L\n546#1:1783\n550#1:1784,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MenuItem menuItem, m1h m1h) {
            super(0);
            this.$menuItem = menuItem;
            this.this$0 = m1h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            List<Function0> list;
            View actionView = this.$menuItem.getActionView();
            MenuActionView menuActionView = actionView instanceof MenuActionView ? (MenuActionView) actionView : null;
            boolean z = false;
            if (menuActionView != null) {
                if (!(menuActionView.getChildCount() != 0)) {
                    z = true;
                }
            }
            if ((!z) && (list = (List) this.this$0.y.remove(Integer.valueOf(this.$menuItem.getItemId()))) != null) {
                for (Function0 function0 : list) {
                    function0.invoke();
                }
            }
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    @SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4$3$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1782:1\n1855#2,2:1783\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$onPrepareTopMenu$4$3$4$1\n*L\n575#1:1783,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(m1h m1h, MenuItem menuItem) {
            super(0);
            this.this$0 = m1h;
            this.$menuItem = menuItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            List<Function0> list = (List) this.this$0.y.remove(Integer.valueOf(this.$menuItem.getItemId()));
            if (list != null) {
                for (Function0 function0 : list) {
                    function0.invoke();
                }
            }
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ywc $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ywc ywc) {
            super(0);
            this.$it = ywc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPrepareBottomMenu] unimplemented for MenuIcon: " + Reflection.getOrCreateKotlinClass(this.$it.getClass()).getSimpleName();
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class f implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public float f11523a;
        public float b;
        public final int c;
        public final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.menucontrol.a d;
        public final /* synthetic */ m1h e;
        public final /* synthetic */ MenuItem f;

        public f(View view, com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar, m1h m1h, MenuItem menuItem) {
            this.d = aVar;
            this.e = m1h;
            this.f = menuItem;
            this.c = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar = this.d;
            if (aVar != null) {
                z = aVar.i;
            } else {
                z = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f11523a = motionEvent.getX();
                this.b = motionEvent.getY();
            } else if (action != 1) {
                if (action != 2) {
                    if ((action == 3 || action == 4) && aVar != null) {
                        aVar.i = false;
                    }
                } else if (rgc.a(this.f11523a, this.b, motionEvent.getX(), motionEvent.getY()) >= ((float) this.c) && aVar != null) {
                    aVar.i = false;
                }
            } else if (z) {
                this.e.f.invoke(Integer.valueOf(this.f.getItemId()));
                if (aVar != null) {
                    aVar.i = false;
                }
            }
            return false;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w1h(m1h m1h, Context context, Menu menu) {
        super(0);
        this.this$0 = m1h;
        this.$context = context;
        this.$menu = menu;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$6$lambda$3(m1h m1h, MenuItem menuItem, View view) {
        Intrinsics.checkNotNullParameter(m1h, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
        m1h.c(menuItem);
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$6$lambda$4(com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar, View view) {
        if (aVar != null) {
            aVar.i = true;
        }
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:319:0x057d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.oplus.gallery.photo_page.widget.menu.MenuActionView] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.oplus.gallery.photo_page.widget.menu.MenuActionView] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.oplus.gallery.photo_page.widget.menu.MenuActionView] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0334  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0344  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0363  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0366  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0470  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
        // Method dump skipped, instructions count: 1421
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w1h.invoke():void");
    }
}
