package com.oplus.gallery.collagepage.ui.guide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.aiunit.vision.d0m;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd4;
import com.oplus.aiunit.vision.qd4;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.td4;
import com.oplus.aiunit.vision.vd4;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.ui.AbsPermissionActivity;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CollagePopoutGuideActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/guide/CollagePopoutGuideActivity;", "Lcom/oplus/gallery/collagepage/ui/AbsPermissionActivity;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollagePopoutGuideActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutGuideActivity.kt\ncom/oplus/gallery/collagepage/ui/guide/CollagePopoutGuideActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,131:1\n75#2,13:132\n*S KotlinDebug\n*F\n+ 1 CollagePopoutGuideActivity.kt\ncom/oplus/gallery/collagepage/ui/guide/CollagePopoutGuideActivity\n*L\n53#1:132,13\n*E\n"})
/* loaded from: classes8.dex */
public final class CollagePopoutGuideActivity extends AbsPermissionActivity {
    public final ViewModelLazy D = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CollageGuideViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideActivity$special$$inlined$viewModels$default$2
        final /* synthetic */ ComponentActivity $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideActivity$special$$inlined$viewModels$default$1
        final /* synthetic */ ComponentActivity $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }, new Function0<CreationExtras>(null, this) { // from class: com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideActivity$special$$inlined$viewModels$default$3
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        {
            this.$extrasProducer = r1;
            this.$this_viewModels = r2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : creationExtras;
        }
    });

    /* compiled from: CollagePopoutGuideActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a extends hma {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CollagePopoutGuideActivity f13844a;

        public a(CollagePopoutGuideActivity collagePopoutGuideActivity) {
            this.f13844a = collagePopoutGuideActivity;
        }

        @Override // com.oplus.aiunit.vision.hma
        public final void o(WindowInsetsCompat windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Insets d = qol.d(windowInsetsCompat, true);
            this.f13844a.I0(d.left, qol.e(windowInsetsCompat, true), d.right, d.bottom);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        int i;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        ((CollageGuideViewModel) this.D.getValue()).A(this);
        boolean k = ogj.k(this);
        if (k) {
            i = 2;
        } else {
            i = 5;
        }
        setRequestedOrientation(i);
        kg8.c("CollageGuideActivity", 3, new qd4(k));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.collagepage.ui.AbsPermissionActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setTheme(d0m.c());
        setContentView(R$layout.activity_collage_guide);
        N0();
        q(false);
        I(false);
        y(ViewCompat.MEASURED_STATE_MASK);
        View findViewById = findViewById(16908290);
        findViewById.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        Intrinsics.checkNotNull(findViewById);
        vd4 vd4 = new vd4();
        ViewModelLazy viewModelLazy = this.D;
        CollageGuideViewModel collageGuideViewModel = (CollageGuideViewModel) viewModelLazy.getValue();
        pd4 pd4 = new pd4(this);
        Intrinsics.checkNotNullParameter(findViewById, "view");
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(collageGuideViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pd4, "onGuideFinished");
        COUIButton cOUIButton = (COUIButton) findViewById.findViewById(R$id.btn_guide_ok);
        cOUIButton.setOnClickListener(new View.OnClickListener(findViewById, pd4) { // from class: com.oplus.aiunit.vision.rd4
            public final /* synthetic */ View b;
            public final /* synthetic */ Function0 c;

            {
                this.b = r2;
                this.c = r3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r3v11 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryApplication galleryApplication;
                Object obj;
                CollageGuideViewModel collageGuideViewModel2 = CollageGuideViewModel.this;
                Intrinsics.checkNotNullParameter(collageGuideViewModel2, "$viewModel");
                View view2 = this.b;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Function0 function0 = this.c;
                Intrinsics.checkNotNullParameter(function0, "$onGuideFinished");
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                collageGuideViewModel2.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Context applicationContext = context.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(yla.class);
                } else {
                    obj = th;
                }
                yla yla = (yla) obj;
                if (yla != null) {
                    try {
                        yla.e8();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                function0.invoke();
            }
        });
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new td4(this, collageGuideViewModel, vd4, cOUIButton, (LinearLayout) findViewById.findViewById(R$id.guide_content_ll), (TextureView) findViewById.findViewById(R$id.guide_anim_view), (COUIRoundImageView) findViewById.findViewById(R$id.guide_anim_placeholder), null), 3, null);
        boolean k = ogj.k(this);
        if (k) {
            i = 2;
        } else {
            i = 5;
        }
        setRequestedOrientation(i);
        kg8.c("CollageGuideActivity", 3, new qd4(k));
        ((CollageGuideViewModel) viewModelLazy.getValue()).A(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((CollageGuideViewModel) this.D.getValue()).z(false);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        j0(this);
        ((CollageGuideViewModel) this.D.getValue()).z(true);
    }
}
