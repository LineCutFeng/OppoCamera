package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.view.ViewRootManager;
import com.support.appcompat.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurEffectHelp.kt */
@SourceDebugExtension({"SMAP\nBlurEffectHelp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurEffectHelp.kt\ncom/oplus/gallery/sharepage/view/BlurEffectHelp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
/* loaded from: classes10.dex */
public final class q72 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8838a;
    public final Lazy b = LazyKt.lazy(new b(this));
    public ViewRootManager c;
    public o72 d;
    public boolean e;

    /* compiled from: BlurEffectHelp.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Drawable $contentLayoutBlurDrawable;
        final /* synthetic */ q72 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Drawable drawable, q72 q72) {
            super(0);
            this.$contentLayoutBlurDrawable = drawable;
            this.$this_runCatching = q72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setBlurDrawable: set to default background, " + this.$contentLayoutBlurDrawable + " fallback: " + this.$this_runCatching.e;
        }
    }

    /* compiled from: BlurEffectHelp.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<WindowManager> {
        final /* synthetic */ q72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q72 q72) {
            super(0);
            this.this$0 = q72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final WindowManager invoke() {
            Object systemService = this.this$0.f8838a.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return (WindowManager) systemService;
        }
    }

    public q72(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8838a = context;
    }

    public static final void b(Context context, q72 q72, ViewGroup viewGroup, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(q72, "this$0");
        Intrinsics.checkNotNullParameter(viewGroup, "$it");
        kg8.b("BlurEffectHelp", 3, "addBlurDrawable:enabled:" + z);
        if (COUIDarkModeUtil.isNightMode(context)) {
            i = R$color.coui_list_dialog_background_color_no_blur_night;
        } else {
            i = R$color.coui_list_dialog_background_color_no_blur_light;
        }
        int color = COUIContextUtil.getColor(context, i);
        q72.getClass();
        int color2 = COUIContextUtil.getColor(context, com.oplus.gallery.sharepage.R$color.share_page_blur_color);
        int argb = Color.argb(230, Color.red(color2), Color.green(color2), Color.blue(color2));
        ViewRootManager viewRootManager = q72.c;
        if (viewRootManager != null) {
            if (z) {
                color = argb;
            }
            viewRootManager.setColor(color);
        }
        if (z) {
            q72.d(context, viewGroup);
        }
    }

    public static boolean c() {
        if (!nj1.b() || !csd.b(37)) {
            return false;
        }
        return true;
    }

    public final void a(Context context, ViewGroup viewGroup) {
        kg8.b("BlurEffectHelp", 3, "addBlurDrawable: ");
        if (viewGroup == null) {
            return;
        }
        if (!viewGroup.isHardwareAccelerated()) {
            kg8.l("BlurEffectHelp", 3, "Hardware accelerate is disabled! Set background blur failed", null);
            return;
        }
        this.c = new ViewRootManager(viewGroup);
        if (this.d == null) {
            this.d = new o72(context, viewGroup, this);
        }
        o72 o72 = this.d;
        if (o72 != null) {
            ((WindowManager) this.b.getValue()).addCrossWindowBlurEnabledListener(o72);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00f1, code lost:
        if (r18 == null) goto L_0x00fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f3, code lost:
        r18.setBackgroundColor(r3.intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fa, code lost:
        if (r18 == null) goto L_0x0101;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00fc, code lost:
        r1 = r18.getBackground();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0101, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0102, code lost:
        if (r1 != null) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0105, code lost:
        r1.setColorFilter(new android.graphics.BlendModeColorFilter(r11.intValue(), android.graphics.BlendMode.OVERLAY));
     */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(android.content.Context r17, android.view.ViewGroup r18) {
        /*
        // Method dump skipped, instructions count: 343
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q72.d(android.content.Context, android.view.ViewGroup):void");
    }
}
