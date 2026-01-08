package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.m1h;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$color;
import com.support.toolbar.R$id;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class a2h extends Lambda implements Function0<Object> {
    final /* synthetic */ m1h.a $naviIconCache;
    final /* synthetic */ COUIToolbar $toolbar;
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
            return "[setUpNavView] nav view not found";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a2h(COUIToolbar cOUIToolbar, m1h m1h, m1h.a aVar) {
        super(0);
        this.$toolbar = cOUIToolbar;
        this.this$0 = m1h;
        this.$naviIconCache = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Drawable drawable;
        int i;
        COUIToolbar cOUIToolbar = this.$toolbar;
        m1h m1h = this.this$0;
        int i2 = m1h.F;
        if (m1h.k()) {
            m1h m1h2 = this.this$0;
            Context context = this.$toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            m1h.a aVar = this.$naviIconCache;
            int i3 = aVar.f7007a;
            int a2 = ogj.a(18);
            m1h2.getClass();
            m1h.b bVar = new m1h.b(i3, a2);
            ConcurrentHashMap concurrentHashMap = m1h2.q;
            drawable = (Drawable) concurrentHashMap.get(bVar);
            if (drawable == null) {
                drawable = m1h.q(context, a2, aVar.b);
                concurrentHashMap.put(bVar, drawable);
            }
        } else {
            drawable = this.$naviIconCache.b;
        }
        cOUIToolbar.setNavigationIcon(drawable);
        ImageButton imageButton = (ImageButton) this.$toolbar.findViewById(R$id.coui_toolbar_back_view);
        if (imageButton != null) {
            m1h m1h3 = this.this$0;
            imageButton.setLayoutDirection(ResourceUtils.e(imageButton.getContext()) ? 1 : 0);
            if (m1h3.k()) {
                i = ogj.a(30);
            } else {
                i = ogj.a(48);
            }
            if (imageButton.getLayoutParams().width != i) {
                ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
                layoutParams.width = i;
                layoutParams.height = i;
                imageButton.setLayoutParams(layoutParams);
            }
            if (m1h3.k()) {
                imageButton.setBackgroundColor(imageButton.getContext().getColor(R$color.photopage_menu_half_immersive_icon_bg));
                amn.b(imageButton);
                return imageButton;
            }
            Intrinsics.checkNotNullParameter(imageButton, "<this>");
            imageButton.setOutlineProvider(null);
            imageButton.setClipToOutline(false);
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(imageButton.getContext());
            cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(imageButton.getContext(), 0));
            imageButton.setBackground(cOUIMaskRippleDrawable);
            return imageButton;
        }
        kg8.H("PhotoTopMenuDecoration", 3, a.INSTANCE);
        return Unit.INSTANCE;
    }
}
