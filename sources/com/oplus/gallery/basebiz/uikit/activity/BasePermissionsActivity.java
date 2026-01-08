package com.oplus.gallery.basebiz.uikit.activity;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.b9n;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.hw8;
import com.oplus.aiunit.vision.j79;
import com.oplus.aiunit.vision.joj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lmc;
import com.oplus.aiunit.vision.mmc;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.pa7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yr2;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BasePermissionsActivity.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "Lcom/oplus/gallery/basebiz/permission/helper/CTAHelper$a;", "<init>", "()V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBasePermissionsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePermissionsActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,312:1\n1855#2,2:313\n1855#2,2:315\n1855#2,2:317\n1855#2,2:319\n1855#2,2:321\n1855#2,2:323\n*S KotlinDebug\n*F\n+ 1 BasePermissionsActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity\n*L\n236#1:313,2\n245#1:315,2\n254#1:317,2\n269#1:319,2\n298#1:321,2\n308#1:323,2\n*E\n"})
/* loaded from: classes8.dex */
public class BasePermissionsActivity extends BaseActivity implements CTAHelper.a {
    public boolean A;
    public boolean B;

    /* compiled from: BasePermissionsActivity.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13486a;

        static {
            int[] iArr = new int[CTAHelper.CTAUserOp.values().length];
            try {
                iArr[CTAHelper.CTAUserOp.OP_BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CTAHelper.CTAUserOp.OP_CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CTAHelper.CTAUserOp.OP_PERMITTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13486a = iArr;
        }
    }

    /* compiled from: BasePermissionsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity$checkNecessaryPermission$1", f = "BasePermissionsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BasePermissionsActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BasePermissionsActivity basePermissionsActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = basePermissionsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.e("BasePermissionActivity", "checkNecessaryPermission: call onNecessaryPermissionOK", null);
                this.this$0.o0(false);
                this.this$0.i0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BasePermissionsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity$onPermittedAccessMedia$1", f = "BasePermissionsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBasePermissionsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePermissionsActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity$onPermittedAccessMedia$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,312:1\n29#2:313\n81#3:314\n*S KotlinDebug\n*F\n+ 1 BasePermissionsActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity$onPermittedAccessMedia$1\n*L\n93#1:313\n93#1:314\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BasePermissionsActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BasePermissionsActivity basePermissionsActivity, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = basePermissionsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r5v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context applicationContext = this.this$0.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(yla.class);
                } else {
                    obj2 = th;
                }
                yla yla = (yla) obj2;
                if (yla != null) {
                    try {
                        yla.U6(this.this$0, "is_support_media_store_camera_quick_uri");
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
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BasePermissionsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity$userOpPermitted$1", f = "BasePermissionsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                j79.a(csd.b(34));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void k0(BaseFragment baseFragment) {
        List<Fragment> fragments = baseFragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                k0((BaseFragment) fragment);
            }
        }
    }

    public static void l0(int i, String[] strArr, int[] iArr, Fragment fragment) {
        fragment.onRequestPermissionsResult(i, strArr, iArr);
        List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment2 : fragments) {
            Intrinsics.checkNotNull(fragment2);
            l0(i, strArr, iArr, fragment2);
        }
    }

    public static void m0(BaseFragment baseFragment, CTAHelper.CTAUserOp cTAUserOp) {
        baseFragment.v2(cTAUserOp);
        List<Fragment> fragments = baseFragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                m0((BaseFragment) fragment, cTAUserOp);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public void b() {
        Object obj;
        kg8.e("BasePermissionActivity", "onPermittedAccessMedia", null);
        if (owe.b()) {
            e01.f().v();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new c(this, null), 2, null);
            ContentResolver contentResolver = getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            try {
                Result.Companion companion = Result.Companion;
                contentResolver.call(MediaStore.AUTHORITY_URI, "gallery_allow_access_media", (String) null, (Bundle) null);
                kg8.x("MediaProviderNotifier", 3, lmc.INSTANCE);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.s("MediaProviderNotifier", 3, null, mmc.INSTANCE, 4);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public void f(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion, int i) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        int i2 = a.f13486a[cTAUserOp.ordinal()];
        if (i2 == 1) {
            finish();
        } else if (i2 == 2) {
            CTAHelper.CTAUserOp cTAUserOp2 = CTAHelper.CTAUserOp.OP_CANCELED;
            if (cTARegion == CTAHelper.CTARegion.REGION_CHINA || cTARegion == CTAHelper.CTARegion.REGION_OTHER) {
                q0(cTAUserOp2);
            }
            fh2.b.a(new pa7(CTAHelper.g));
        } else if (i2 == 3) {
            q0(CTAHelper.CTAUserOp.OP_PERMITTED);
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                m0((BaseFragment) fragment, cTAUserOp);
            }
        }
    }

    public final void i0() {
        boolean z;
        qi8.d("BasePermissionActivity.checkManageExternalStoragePermission");
        Lazy lazy = owe.f8258a;
        if (!z7j.c()) {
            boolean z2 = this.e;
            boolean z3 = this.f;
            Handler handler = CTAHelper.f13463a;
            Intrinsics.checkNotNullParameter(this, "activity");
            if (!isFinishing() && !isDestroyed()) {
                long currentTimeMillis = System.currentTimeMillis();
                WeakHashMap<Activity, Boolean> weakHashMap = CTAHelper.i;
                Boolean bool = weakHashMap.get(this);
                if (!CTAHelper.c && !CTAHelper.d) {
                    Boolean bool2 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, bool2) && !v7j.f11127a && z7j.d(this)) {
                        if (!z2 || !z3) {
                            z = false;
                        } else {
                            z = true;
                        }
                        joj b2 = v7j.b(this, z, CTAHelper.e, new yr2(this));
                        CTAHelper.e = b2;
                        if (b2 != null) {
                            weakHashMap.put(this, bool2);
                        }
                        StringBuilder sb = new StringBuilder("onRequestManageExternalStorage cost time = ");
                        kg8 kg8 = kg8.f6299a;
                        xn.c(currentTimeMillis, sb, "CTAHelper", null);
                    }
                }
            }
        }
        qi8.g();
    }

    public final void j0() {
        if (owe.d(this)) {
            LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new b(this, null));
        } else if (!this.B && !this.A) {
            Handler handler = CTAHelper.f13463a;
            if (!CTAHelper.h()) {
                this.B = true;
                requestPermissions(owe.a(this), 1);
            }
        }
    }

    public final void n0() {
        if (owe.d(this)) {
            o0(true);
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (fragment instanceof BaseFragment) {
                    k0((BaseFragment) fragment);
                }
            }
        }
        i0();
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent("com.oplus.gallery.permission_granted"));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        kg8.e("BasePermissionActivity", cfi.a("onActivityResult requestCode = ", i, " , resultCode = ", i2), null);
        if (i2 == 133) {
            n0();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x00ee */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder, com.coui.appcompat.dialog.COUIAlertDialogBuilder] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.CharSequence] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r8) {
        /*
        // Method dump skipped, instructions count: 429
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CTAHelper.f13463a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        StringBuilder a2 = be8.a("onRequestPermissionsResult, requestCode = ", i, ", permissions = ");
        a2.append(Arrays.toString(strArr));
        a2.append(", grantResults = ");
        a2.append(Arrays.toString(iArr));
        kg8.F("BasePermissionActivity", a2.toString());
        boolean z3 = false;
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
                        z3 = true;
                        break;
                    }
                    if (iArr[i2] == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        break;
                    }
                    i2++;
                }
                nl.f("onRequestPermissionsResult, isRequestPermissionAllGranted = ", z3, "BasePermissionActivity", null);
                if (z3) {
                    n0();
                    return;
                }
                this.A = true;
                startActivityForResult(new Intent(this, PermissionsGuideActivity.class), AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
                return;
            }
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                Intrinsics.checkNotNull(fragment);
                l0(i, strArr, iArr, fragment);
            }
        }
    }

    public final void p0(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        fh2.b.a(new pa7(CTAHelper.g));
    }

    public final void q0(CTAHelper.CTAUserOp cTAUserOp) {
        boolean z;
        CTAHelper.CTAUserOp cTAUserOp2 = CTAHelper.CTAUserOp.OP_PERMITTED;
        if (cTAUserOp == cTAUserOp2) {
            ContentResolver contentResolver = getContentResolver();
            Handler handler = CTAHelper.f13463a;
            contentResolver.notifyChange(hh2.b(), null);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            hw8.d(context);
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            ovc.r(context2);
            e01.h().d();
        }
        if (owe.b()) {
            e01.f().v();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new d(null), 2, null);
        }
        j0();
        fh2 fh2 = fh2.b;
        fh2.a(new pa7(CTAHelper.g));
        if (cTAUserOp == cTAUserOp2) {
            z = true;
        } else {
            z = false;
        }
        fh2.a(new b9n(z));
    }

    public void o0(boolean z) {
    }
}
