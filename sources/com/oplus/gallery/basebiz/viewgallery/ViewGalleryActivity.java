package com.oplus.gallery.basebiz.viewgallery;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.Window;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ay2;
import com.oplus.aiunit.vision.b8n;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.fg2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6b;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.p1b;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.skb;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zvc;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.addon.osense.GalleryOsenseResEventClient;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;
import com.oplus.gallery.foundation.ui.R$style;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.Arrays;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ViewGalleryActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nViewGalleryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewGalleryActivity.kt\ncom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,423:1\n1#2:424\n50#3:425\n29#3:426\n81#4:427\n*S KotlinDebug\n*F\n+ 1 ViewGalleryActivity.kt\ncom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity\n*L\n372#1:425\n372#1:426\n372#1:427\n*E\n"})
/* loaded from: classes8.dex */
public class ViewGalleryActivity extends BasePermissionsActivity {
    public static final /* synthetic */ int Q = 0;
    public boolean C;
    public boolean D;
    public a E;
    public final Lazy F = LazyKt.lazy(c.INSTANCE);
    public final Lazy G = LazyKt.lazy(new b(this));
    public final Lazy H = LazyKt.lazy(d.INSTANCE);
    public final ViewGalleryActivity$screenOffReceiver$1 O = new ViewGalleryActivity$screenOffReceiver$1(this);
    public final GalleryOsenseResEventClient P = new GalleryOsenseResEventClient();

    /* compiled from: ViewGalleryActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13498a = true;
        public final boolean b;

        public a(boolean z) {
            this.b = z;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13498a == (aVar = (a) obj).f13498a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f13498a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SizeChangeSupporting(isChangingTextSizeSupported=");
            sb.append(this.f13498a);
            sb.append(", isChangingDisplaySizeSupported=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<p6b> {
        final /* synthetic */ ViewGalleryActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGalleryActivity viewGalleryActivity) {
            super(0);
            this.this$0 = viewGalleryActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final p6b invoke() {
            p6b p6b = new p6b();
            ViewGalleryActivity viewGalleryActivity = this.this$0;
            new p1b(viewGalleryActivity, p6b.a());
            new q1b(viewGalleryActivity, p6b.a());
            new ay2(viewGalleryActivity, p6b.a());
            new b8n(viewGalleryActivity, p6b.a());
            new zvc(viewGalleryActivity, p6b.a());
            new fg2(viewGalleryActivity, p6b.a());
            l6b a2 = p6b.a();
            a2.g.f6643a.invoke(-3);
            new d4n(viewGalleryActivity, a2);
            new lki(viewGalleryActivity, p6b.a());
            return p6b;
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_open_image_brightness_enhance", false, 6));
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity$onCreate$1", f = "ViewGalleryActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ViewGalleryActivity this$0;

        /* compiled from: ViewGalleryActivity.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<String, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                rkb rkb = rkb.f9520a;
                skb skb = new skb(str, null);
                rkb.f9520a.getClass();
                rkb.a("2006000024", skb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ViewGalleryActivity viewGalleryActivity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = viewGalleryActivity;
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
                if (((Boolean) this.this$0.F.getValue()).booleanValue()) {
                    this.this$0.P.registerEventCallback(a.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity$onDestroy$1", f = "ViewGalleryActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ViewGalleryActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ViewGalleryActivity viewGalleryActivity, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = viewGalleryActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) this.this$0.F.getValue()).booleanValue()) {
                    this.this$0.P.unregisterEventCallback();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ViewGalleryActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ViewGalleryActivity viewGalleryActivity) {
            super(0);
            this.this$0 = viewGalleryActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onStop] isSupportAloneBrightnessEnhance: ");
            ViewGalleryActivity viewGalleryActivity = this.this$0;
            int i = ViewGalleryActivity.Q;
            sb.append(((Boolean) viewGalleryActivity.H.getValue()).booleanValue());
            return sb.toString();
        }
    }

    /* compiled from: ViewGalleryActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity$onStop$2", f = "ViewGalleryActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nViewGalleryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewGalleryActivity.kt\ncom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity$onStop$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,423:1\n50#2:424\n29#2:425\n81#3:426\n*S KotlinDebug\n*F\n+ 1 ViewGalleryActivity.kt\ncom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity$onStop$2\n*L\n305#1:424\n305#1:425\n305#1:426\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ViewGalleryActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ViewGalleryActivity viewGalleryActivity, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = viewGalleryActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            com.oplus.gallery.framework.abilities.hardware.f v5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!nt.c()) {
                    ViewGalleryActivity viewGalleryActivity = this.this$0;
                    Context applicationContext = viewGalleryActivity.getApplicationContext();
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
                        if (!(pba == null || (v5 = pba.v5()) == null)) {
                            Window window = viewGalleryActivity.getWindow();
                            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                            v5.e(window, IScreen.BrightnessMode.ENHANCE);
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean U(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r0(context).b;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r0(context).f13498a;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a r0 = r0(context);
        if (!r0.f13498a || !r0.b) {
            return super.Z(context);
        }
        return context;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public final void b() {
        super.b();
        s0();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (p7b.b("key_view_gallery_exit_alpha_disable", false, getIntent())) {
            overridePendingTransition(R$anim.business_lib_close_slide_enter_no_alpha, com.support.appcompat.R$anim.coui_close_slide_exit);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    public final void o0(boolean z) {
        s0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z;
        a0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            z = extras.getBoolean("is_remove_animation");
        } else {
            z = false;
        }
        if (z) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        KeyguardManager keyguardManager;
        boolean z;
        qi8.d("ViewGalleryActivity.onCreate");
        CpuFrequencyManager.a(CpuFrequencyManager.Action.ACTIVITY_START, 1000);
        this.e = StringsKt__StringsJVMKt.equals("from_camera", p7b.g(getIntent(), "media-from"), true);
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
        this.f = z;
        if (!this.e || !z) {
            setShowWhenLocked(false);
        } else {
            kg8.e("ViewGalleryActivity", "setUpLockMode, setShowWhenLocked", null);
            this.C = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            nf2.f7573a.getClass();
            nf2.h(this, this.O, intentFilter);
        }
        boolean unused = StringsKt__StringsJVMKt.equals("com.android.bluetooth", p7b.g(getIntent(), "navigate_parent_package"), true);
        if (p7b.b("isActivityTransparent", false, getIntent())) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        if (p7b.d(0, getIntent(), "view_gallery_theme") == 1) {
            setTheme(R$style.CommonDefaultTheme);
        }
        super.onCreate(bundle);
        f0();
        s0();
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
        qi8.g();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.C) {
            nf2.f7573a.getClass();
            nf2.i(this, this.O);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new f(this, null), 2, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        StringBuilder sb = new StringBuilder("onRequestPermissionsResult, requestCode = ");
        sb.append(i);
        sb.append(", permissions = ");
        String arrays = Arrays.toString(strArr);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", grantResults = ");
        String arrays2 = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb.append(arrays2);
        kg8.F("ViewGalleryActivity", sb.toString());
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (i == 1) {
                Lazy lazy = owe.f8258a;
                Intrinsics.checkNotNullParameter(iArr, "grantResults");
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = true;
                        break;
                    }
                    if (iArr[i2] == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        z2 = false;
                        break;
                    }
                    i2++;
                }
                if (!z2 && this.e && this.f) {
                    this.A = true;
                    Intent intent = new Intent(this, PermissionsGuideActivity.class);
                    intent.putExtra("from_camera_keyguard", true);
                    intent.putExtra("key_permission_guide_type", 0);
                    startActivityForResult(intent, AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
                    return;
                }
            }
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        kg8.i("ViewGalleryActivity", new g(this), 2);
        if (!this.e && ((Boolean) this.H.getValue()).booleanValue()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new h(this, null), 3, null);
        }
        t0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.Display] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final a r0(Context context) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Display display;
        IDisplay p0;
        a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        boolean z = false;
        if (!bq4.e("is_multi_display", false, 6)) {
            Intrinsics.checkNotNullParameter(context, "context");
        } else {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Display display2 = context.getDisplay();
            Context applicationContext = context.getApplicationContext();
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
                if (pba == null || (p0 = pba.p0()) == null) {
                    display = th;
                } else {
                    display = p0.f();
                }
                if (display2 == null || display == 0) {
                    Intrinsics.checkNotNullParameter(context, "context");
                } else if (Intrinsics.areEqual(display2.getName(), display.getName()) && display2.getDisplayId() == display.getDisplayId()) {
                    z = true;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar2 = new a(z);
        this.E = aVar2;
        return aVar2;
    }

    public final void s0() {
        if (this.D) {
            kg8.e("ViewGalleryActivity", "initializeByIntent, has call initializeByIntent, return", null);
            return;
        }
        Intent intent = getIntent();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!owe.d(applicationContext) || !owe.b()) {
            kg8.e("ViewGalleryActivity", "initializeByIntent, no Permission, return", null);
            return;
        }
        boolean z = false;
        if (r8j.b(this, null, "key_show_manager_external_guide", false)) {
            if (this.e && this.f) {
                z = true;
            }
            v7j.a(this, z);
            v7j.f11127a = true;
            z = true;
        }
        if (!z) {
            this.D = true;
            p6b p6b = (p6b) this.G.getValue();
            Intrinsics.checkNotNull(intent);
            p6b.getClass();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            p6b.b(new o6b(intent));
        }
    }

    public final void t0() {
        if (this.e && this.f && !isFinishing() && !skh.c()) {
            kg8.e("ViewGalleryActivity", "tryFinish", null);
            finish();
        }
    }
}
