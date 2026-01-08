package com.oplus.gallery.pictureeditorpage;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Window;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dk4;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.ft;
import com.oplus.aiunit.vision.gj8;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.j3l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6b;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rrf;
import com.oplus.aiunit.vision.sk1;
import com.oplus.aiunit.vision.srf;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.trf;
import com.oplus.aiunit.vision.urf;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zya;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoEditorActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/PhotoEditorActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "Lcom/oplus/aiunit/vision/ypc$a;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoEditorActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoEditorActivity.kt\ncom/oplus/gallery/pictureeditorpage/PhotoEditorActivity\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,318:1\n50#2:319\n29#2:320\n29#2:322\n81#3:321\n81#3:323\n*S KotlinDebug\n*F\n+ 1 PhotoEditorActivity.kt\ncom/oplus/gallery/pictureeditorpage/PhotoEditorActivity\n*L\n88#1:319\n88#1:320\n163#1:322\n88#1:321\n163#1:323\n*E\n"})
/* loaded from: classes10.dex */
public final class PhotoEditorActivity extends BasePermissionsActivity implements ypc.a {
    public boolean C;
    public BaseFragment D;
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public boolean O;
    public boolean P;
    public final Lazy Q = LazyKt.lazy(new d(this));

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $editSkill;
        final /* synthetic */ PhotoEditorActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, PhotoEditorActivity photoEditorActivity) {
            super(0);
            this.$editSkill = str;
            this.this$0 = photoEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dealStartPage],  editSkill=" + this.$editSkill + " isFromPhotoPage=" + this.this$0.F;
        }
    }

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoEditorActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoEditorActivity photoEditorActivity) {
            super(0);
            this.this$0 = photoEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dealStartPage, isPhotoLoaded:" + this.this$0.C;
        }
    }

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class c extends zya {
        public final /* synthetic */ PhotoEditorActivity b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoEditorActivity photoEditorActivity) {
            super(photoEditorActivity);
            this.b = photoEditorActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void n() {
            super.n();
            PhotoEditorActivity photoEditorActivity = this.b;
            photoEditorActivity.f13991a.f14016a.b.d(2);
            photoEditorActivity.y(0);
        }
    }

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<p6b> {
        final /* synthetic */ PhotoEditorActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoEditorActivity photoEditorActivity) {
            super(0);
            this.this$0 = photoEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final p6b invoke() {
            p6b p6b = new p6b();
            PhotoEditorActivity photoEditorActivity = this.this$0;
            l6b a2 = p6b.a();
            a2.g.f6643a.invoke(-2);
            new gj8(photoEditorActivity, a2);
            new j3l(photoEditorActivity, p6b.a());
            return p6b;
        }
    }

    /* compiled from: PhotoEditorActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.PhotoEditorActivity$onCreate$1", f = "PhotoEditorActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoEditorActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoEditorActivity photoEditorActivity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = photoEditorActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                dk4.a(this.this$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoEditorActivity.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "MasterStyleDebug:[onDestroy]";
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context Z = super.Z(context);
        Intrinsics.checkNotNullParameter(this, "activity");
        return Z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public final void f(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion, int i) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        super.f(cTAUserOp, cTARegion, i);
        if (z7j.d(this)) {
            r0();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (this.G) {
            overridePendingTransition(R$anim.business_lib_close_slide_enter_no_alpha, com.support.appcompat.R$anim.coui_close_slide_exit);
        } else if (this.E) {
            overridePendingTransition(R$anim.common_camera_fade_in_for_push, R$anim.common_push_down_exit);
        } else if (this.F) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean g0() {
        if (this.F || this.O) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new c(this);
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        return getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    public final void o0(boolean z) {
        if (!CTAHelper.j()) {
            r0();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        BaseFragment baseFragment;
        super.onActivityResult(i, i2, intent);
        if (this.D == null) {
            Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R$id.base_fragment_container);
            if (findFragmentById instanceof BaseFragment) {
                baseFragment = (BaseFragment) findFragmentById;
            } else {
                baseFragment = null;
            }
            this.D = baseFragment;
        }
        BaseFragment baseFragment2 = this.D;
        if (baseFragment2 != null) {
            baseFragment2.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (this.P) {
            if (bq4.e("feature_is_support_hassel_device", false, 6)) {
                i = R$style.PhotoEditor_Theme_Hassel;
            } else {
                i = R$style.PhotoEditor_Theme;
            }
            setTheme(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        KeyguardManager keyguardManager;
        boolean z;
        super.onCreate(bundle);
        if (Intrinsics.areEqual(PhotoEditorType.WATERMARK_CAMERA.getTag(), p7b.g(getIntent(), "edit_skill"))) {
            Object systemService = getSystemService("keyguard");
            if (systemService instanceof KeyguardManager) {
                keyguardManager = (KeyguardManager) systemService;
            } else {
                keyguardManager = null;
            }
            if (keyguardManager != null) {
                z = keyguardManager.isKeyguardLocked();
            } else {
                z = false;
            }
            if (z) {
                setShowWhenLocked(true);
            }
        }
        ypc.c().d(this);
        qi8.b("BaseActivity.checkWideGamutColor", new sk1(this));
        int a2 = ft.a(p7b.d(2, getIntent(), "init_screen_orientation"));
        kg8.c("PhotoEditorActivity", 3, new urf(this, a2));
        if (getRequestedOrientation() != a2) {
            setRequestedOrientation(a2);
        }
        setContentView(R$layout.picture3d_activity_photo_editor);
        String g = p7b.g(getIntent(), "feature");
        if (Intrinsics.areEqual(g, "aiidphoto")) {
            getIntent().putExtra("edit_skill", "aiidphoto");
        } else if (Intrinsics.areEqual(g, "ai_repair")) {
            getIntent().putExtra("edit_skill", "ai_repair");
        }
        getIntent().removeExtra("feature");
        WeakReference<Activity> weakReference = this.l;
        rkb.f9520a.getClass();
        rkb.c("image_edit_page", weakReference);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onDestroy();
        if (bi8.e()) {
            kg8.c("PhotoEditorActivity", 3, f.INSTANCE);
        }
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = th;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa != null) {
            try {
                fqa.clearCache();
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        ypc.c().e(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        IScreen.IBrightenUniformityOperator.DetachOperate detachOperate;
        super.onPause();
        trf trf = new trf(this);
        IScreen.IBrightenUniformityOperator s0 = s0();
        if (s0 != null) {
            if (trf.invoke().booleanValue()) {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.KEEP;
            } else {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.RESET;
            }
            s0.c(detachOperate);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (getWindow() == null) {
            kg8.H("PhotoEditorActivity", 3, rrf.INSTANCE);
            return;
        }
        kg8.c("PhotoEditorActivity", 3, new srf(this));
        IScreen.IBrightenUniformityOperator s0 = s0();
        if (s0 != null) {
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            s0.b(window, Intrinsics.areEqual(this.H, "camera"));
        }
    }

    public final void r0() {
        int i;
        this.P = true;
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            i = R$style.PhotoEditor_Theme_Hassel;
        } else {
            i = R$style.PhotoEditor_Theme;
        }
        setTheme(i);
        if (!this.C) {
            this.C = true;
            p6b p6b = (p6b) this.Q.getValue();
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            p6b.getClass();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            p6b.b(new o6b(intent));
            this.E = Intrinsics.areEqual(p7b.g(getIntent(), TypedValues.TransitionType.S_FROM), y11.f.b());
            this.H = p7b.g(getIntent(), "chain_from");
            this.F = p7b.b("editor_from_photo", false, getIntent());
            String g = p7b.g(getIntent(), "edit_skill");
            this.G = Intrinsics.areEqual(g, PhotoEditorType.GIF_SYNTHESIS.getTag());
            this.O = Intrinsics.areEqual(g, PhotoEditorType.WATERMARK_CAMERA.getTag());
            kg8.c("PhotoEditorActivity", 3, new a(g, this));
            return;
        }
        kg8.H("PhotoEditorActivity", 3, new b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.gallery.framework.abilities.hardware.IScreen$IBrightenUniformityOperator] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final IScreen.IBrightenUniformityOperator s0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IScreen.IBrightenUniformityOperator iBrightenUniformityOperator;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        Context applicationContext = getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = th;
        }
        try {
            pba pba = (pba) autoCloseable;
            if (pba == null || (v5 = pba.v5()) == null) {
                iBrightenUniformityOperator = th;
            } else {
                iBrightenUniformityOperator = v5.i();
            }
            return iBrightenUniformityOperator;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
