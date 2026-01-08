package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.SizeF;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.meicam.sdk.NvsFxDescription;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeMaskView;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class e5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $animationBmp;
    final /* synthetic */ AIBestTakeSection this$0;

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onRecognizing: callback";
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "has destroyed no need show stateView";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Context context;
            AIBestTakeMaskView aIBestTakeMaskView = this.this$0.G;
            if (aIBestTakeMaskView != null) {
                aIBestTakeMaskView.setHollowEnable(false);
            }
            AIBestTakeSection aIBestTakeSection = this.this$0;
            if (aIBestTakeSection.H == null && (context = aIBestTakeSection.h) != null) {
                AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = new AIBestTakeCapsuleStateView(context, null);
                aIBestTakeSection.f0(aIBestTakeCapsuleStateView, null);
                AppUiResponder.b k = aIBestTakeSection.c.Y().k();
                Intrinsics.checkNotNullParameter(k, "appUiConfig");
                boolean t = kw6.t(k);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AIBestTakeCapsuleStateView.o(k), -2);
                if (t) {
                    layoutParams.addRule(5, R$id.default_preview_area);
                } else {
                    layoutParams.addRule(14);
                }
                aIBestTakeCapsuleStateView.setLayoutParams(layoutParams);
                dp3 dp3 = new dp3(aIBestTakeSection, 2);
                aIBestTakeSection.getClass();
                aIBestTakeCapsuleStateView.setActionNextClickListener(dp3);
                aIBestTakeSection.H = aIBestTakeCapsuleStateView;
            }
            AIBestTakeSection aIBestTakeSection2 = this.this$0;
            AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView2 = aIBestTakeSection2.H;
            if (aIBestTakeCapsuleStateView2 == null) {
                return;
            }
            if (aIBestTakeSection2.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                kg8.c("AIBestTakeSection", 3, a.INSTANCE);
                return;
            }
            aIBestTakeCapsuleStateView2.g();
            aIBestTakeSection2.M0();
            aIBestTakeCapsuleStateView2.p(AIBestTakeState.RECOGNIZING);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5(AIBestTakeSection aIBestTakeSection, Bitmap bitmap) {
        super(0);
        this.this$0 = aIBestTakeSection;
        this.$animationBmp = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        RectF rectF;
        COERenderer renderer;
        this.this$0.R = System.currentTimeMillis();
        ImageButton imageButton = this.this$0.E;
        if (imageButton != null) {
            imageButton.setEnabled(false);
        }
        kg8.c("AIBestTakeSection", 3, a.INSTANCE);
        v0 v0Var = this.this$0.F;
        COERenderer cOERenderer = null;
        if (v0Var == null) {
            return null;
        }
        Bitmap bitmap = this.$animationBmp;
        Intrinsics.checkNotNullExpressionValue(bitmap, "$animationBmp");
        hm5 hm5 = (hm5) han.b(this.this$0.j, "PreviewVM/DisplayRectWrapper");
        if (hm5 == null || (rectF = hm5.f5135a) == null) {
            rectF = new RectF();
        }
        boolean D0 = this.this$0.D0();
        b bVar = new b(this.this$0);
        Intrinsics.checkNotNullParameter(bitmap, "thumbnail");
        Intrinsics.checkNotNullParameter(rectF, "displayArea");
        Intrinsics.checkNotNullParameter(bVar, "startCallback");
        v0Var.e = bVar;
        AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
        if (aIBestTakeCOEView != null) {
            cOERenderer = aIBestTakeCOEView.getRenderer();
        }
        if (cOERenderer != null) {
            cOERenderer.setEnable(true);
        }
        if (D0) {
            AIBestTakeCOEView aIBestTakeCOEView2 = v0Var.b;
            if (aIBestTakeCOEView2 != null) {
                aIBestTakeCOEView2.setFPS(30);
            }
            AIBestTakeCOEView aIBestTakeCOEView3 = v0Var.b;
            if (!(aIBestTakeCOEView3 == null || (renderer = aIBestTakeCOEView3.getRenderer()) == null)) {
                renderer.setParameter(1, "u_enableDot", 0);
            }
        }
        AIBestTakeCOEView aIBestTakeCOEView4 = v0Var.b;
        if (aIBestTakeCOEView4 != null) {
            Intrinsics.checkNotNullParameter(bitmap, "pic");
            Intrinsics.checkNotNullParameter("PicTexture", NvsFxDescription.ParamInfoObject.PARAM_NAME);
            TexCreateInfo texCreateInfo = new TexCreateInfo();
            texCreateInfo.setFlipY(true);
            texCreateInfo.setBitmap(bitmap);
            texCreateInfo.setWrapMode(TexCreateInfo.WrapMode.BORDER);
            Texture createTexture = aIBestTakeCOEView4.createTexture(texCreateInfo);
            COERenderer renderer2 = aIBestTakeCOEView4.getRenderer(0);
            if (renderer2 != null) {
                renderer2.setParameter(1, "PicTexture", createTexture);
            }
            texCreateInfo.getBitmap().getWidth();
            texCreateInfo.getBitmap().getHeight();
        }
        v0Var.f = new SizeF((float) bitmap.getWidth(), (float) bitmap.getHeight());
        v0Var.i = rectF;
        AIBestTakeCOEView aIBestTakeCOEView5 = v0Var.b;
        if (aIBestTakeCOEView5 != null) {
            aIBestTakeCOEView5.setVisibility(0);
            if (!ViewCompat.isLaidOut(aIBestTakeCOEView5) || aIBestTakeCOEView5.isLayoutRequested()) {
                aIBestTakeCOEView5.addOnLayoutChangeListener(new b1(v0Var));
            } else {
                v0.a(v0Var, new a1(v0Var));
            }
        }
        return Unit.INSTANCE;
    }
}
