package com.oplus.gallery.collagepage.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.aqe;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d0m;
import com.oplus.aiunit.vision.dg4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.i74;
import com.oplus.aiunit.vision.k74;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n84;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qc4;
import com.oplus.aiunit.vision.qi7;
import com.oplus.aiunit.vision.sf4;
import com.oplus.aiunit.vision.ty3;
import com.oplus.aiunit.vision.ua4;
import com.oplus.aiunit.vision.uh4;
import com.oplus.aiunit.vision.va4;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.z84;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportVideoSubErrorType;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import com.oplus.gallery.collagepage.R$bool;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CollageActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/CollageActivity;", "Lcom/oplus/gallery/collagepage/ui/AbsPermissionActivity;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageActivity.kt\ncom/oplus/gallery/collagepage/ui/CollageActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,308:1\n75#2,13:309\n1549#3:322\n1620#3,3:323\n51#4,8:326\n*S KotlinDebug\n*F\n+ 1 CollageActivity.kt\ncom/oplus/gallery/collagepage/ui/CollageActivity\n*L\n56#1:309,13\n112#1:322\n112#1:323,3\n141#1:326,8\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageActivity extends AbsPermissionActivity {
    public static final int F = new a().hashCode();
    public final ViewModelLazy D = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CollageViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.CollageActivity$special$$inlined$viewModels$default$2
        final /* synthetic */ ComponentActivity $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.CollageActivity$special$$inlined$viewModels$default$1
        final /* synthetic */ ComponentActivity $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }, new Function0<CreationExtras>(null, this) { // from class: com.oplus.gallery.collagepage.ui.CollageActivity$special$$inlined$viewModels$default$3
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
    public boolean E;

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onActivityResult] guide canceled, finish collage";
        }
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate] savedInstanceState is null";
        }
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showPopoutGuideIfNeed] jump to CollageGuideActivity";
        }
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryCollectInputArgument]";
        }
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Intent $intent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Intent intent) {
            super(0);
            this.$intent = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryCollectInputArgument] Not as expected action, action=" + this.$intent.getAction();
        }
    }

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryCollectInputArgument] intent is null";
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (bi8.f2380a && strArr != null) {
            CollageViewModel l0 = l0();
            l0.getClass();
            Intrinsics.checkNotNullParameter(strArr, Constants.MessagerConstants.ARGS_KEY);
            Uri parse = Uri.parse("");
            ExportMediaType exportMediaType = ExportMediaType.AUTO;
            h3b h3b = qi7.l;
            h3b h3b2 = qi7.m;
            ExportPixelFormat exportPixelFormat = ExportPixelFormat.ARGB_8888;
            CollageViewModel.g gVar = new CollageViewModel.g(new qi7(exportMediaType, parse, h3b, h3b2, exportPixelFormat, exportPixelFormat, null, null, 1538));
            for (String str2 : strArr) {
                int hashCode = str2.hashCode();
                Lazy lazy = l0.f;
                switch (hashCode) {
                    case -2038471847:
                        if (!str2.equals("debug_dump_replace_transcode_encoder_or_decoder_init_error")) {
                            break;
                        } else {
                            l0.J().b(sf4.e.f9891a);
                            break;
                        }
                    case -1053555992:
                        if (!str2.equals("debug_dump_import_transcode_encoder_or_decoder_init_error")) {
                            break;
                        } else {
                            l0.J().a(sf4.e.f9891a);
                            break;
                        }
                    case -333263071:
                        if (!str2.equals("debug_dump_export_encoder_or_decoder_init_error")) {
                            break;
                        } else {
                            ((z84) lazy.getValue()).d(new ty3.i(gVar, ExportVideoSubErrorType.EXPORT_VIDEO_ENCODER_CREATE_ERROR));
                            break;
                        }
                    case 27643113:
                        if (!str2.equals("debug_dump_replace_unknown_error")) {
                            break;
                        } else {
                            l0.J().b(dg4.a.f3255a);
                            break;
                        }
                    case 465582568:
                        if (!str2.equals("debug_dump_export_space_insufficient")) {
                            break;
                        } else {
                            Uri uri = Uri.EMPTY;
                            Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
                            ((z84) lazy.getValue()).d(new ty3.g(gVar, uri));
                            break;
                        }
                    case 650724138:
                        if (!str2.equals("debug_dump_import_io_error")) {
                            break;
                        } else {
                            l0.J().a(ua4.g.f10720a);
                            break;
                        }
                    case 1372549970:
                        if (!str2.equals("debug_dump_import_encoder_or_decoder_init_error")) {
                            break;
                        } else {
                            l0.J().a(ua4.c.f10716a);
                            break;
                        }
                    case 1944273915:
                        if (!str2.equals("debug_dump_export_io_error")) {
                            break;
                        } else {
                            l0.E().b(n84.a(new ty3.c(gVar)));
                            ((z84) lazy.getValue()).d(new ty3.c(gVar));
                            break;
                        }
                }
            }
        }
    }

    @Override // com.oplus.gallery.collagepage.ui.AbsPermissionActivity
    public final void k0() {
        super.k0();
        l0().J().b.setValue(qc4.a.C0410a.f8911a);
    }

    public final CollageViewModel l0() {
        return (CollageViewModel) this.D.getValue();
    }

    public final void m0() {
        l0().getClass();
        boolean z = false;
        boolean e2 = bq4.e("feature_is_support_collage_popout", false, 6);
        uh4 uh4 = uh4.INSTANCE;
        if (e2 && uh4.invoke().booleanValue()) {
            z = true;
        }
        if (z) {
            kg8.x("CollageActivity", 3, d.INSTANCE);
            new a7l.a((Object) this, new Bundle(), new pkh("router://collage/collage_popout_guide_activity"), Integer.valueOf(F), (Bundle) null, false, false, (Function1) null, (int) Downloads.Impl.STATUS_HTTP_EXCEPTION).a();
        }
    }

    public final void n0() {
        boolean z;
        kg8.c("CollageActivity", 3, e.INSTANCE);
        Intent intent = getIntent();
        if (intent == null) {
            kg8.c("CollageActivity", 3, g.INSTANCE);
            finish();
        } else if (!(StringsKt__StringsJVMKt.contentEquals("com.oppo.gallery.collage.action", intent.getAction(), true))) {
            kg8.c("CollageActivity", 3, new f(intent));
            finish();
        } else {
            Window window = getWindow();
            if (window != null) {
                z = window.isWideColorGamut();
            } else {
                z = false;
            }
            intent.putExtra("isWideColorGamut", z);
            CollageInputArgumentViewModel I = l0().I();
            I.getClass();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(I.f13883a), null, null, new va4(I, intent, null), 3, null);
        }
    }

    public final void o0(FragmentTransaction fragmentTransaction, boolean z, int i, Function0<? extends Fragment> function0) {
        boolean z2;
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(i);
        if (!z || findFragmentById != null) {
            boolean z3 = true;
            if (z) {
                if (findFragmentById == null || findFragmentById.isVisible()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    fragmentTransaction.show(findFragmentById);
                    return;
                }
            }
            if (!z) {
                if (findFragmentById == null || !findFragmentById.isVisible()) {
                    z3 = false;
                }
                if (z3) {
                    fragmentTransaction.hide(findFragmentById);
                    return;
                }
                return;
            }
            return;
        }
        fragmentTransaction.replace(i, (Fragment) function0.invoke());
    }

    @Override // com.oplus.gallery.collagepage.ui.AbsPermissionActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == F && i2 != -1) {
            kg8.x("CollageActivity", 3, b.INSTANCE);
            finish();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onBackPressed() {
        l0().P();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        setTheme(d0m.c());
        if (this.E != getResources().getBoolean(R$bool.collagepage_use_split_layout)) {
            recreate();
        }
    }

    @Override // com.oplus.gallery.collagepage.ui.AbsPermissionActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getDelegate().setLocalNightMode(2);
        setContentView(R$layout.activity_collage);
        setTheme(d0m.c());
        q(false);
        I(false);
        this.E = getResources().getBoolean(R$bool.collagepage_use_split_layout);
        l0().S(aqe.a.f2029a);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new k74(this, null), 3, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new i74(this, null), 3, null);
        if (bundle == null) {
            kg8.c("CollageActivity", 5, c.INSTANCE);
            n0();
            m0();
        } else if (bundle.getInt("view_model_hash", 0) != l0().hashCode()) {
            Intent intent = getIntent();
            ArrayList<String> stringArrayList = bundle.getStringArrayList("asset_paths");
            if (stringArrayList != null) {
                intent.putStringArrayListExtra("IMAGE_PATH_LIST", stringArrayList);
            }
            n0();
            m0();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l0().S(aqe.b.f2030a);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        j0(this);
        if (!isFinishing() && !isDestroyed() && !this.A && z7j.d(this)) {
            l0().J().i.tryEmit(qc4.c.b.f8919a);
        }
        l0().S(aqe.c.f2031a);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("view_model_hash", l0().hashCode());
        List<fue> value = l0().I().c.getValue();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        for (fue fue : value) {
            arrayList2.add(fue.toString());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        if (mutableList instanceof ArrayList) {
            arrayList = (ArrayList) mutableList;
        } else {
            arrayList = null;
        }
        bundle.putStringArrayList("asset_paths", arrayList);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        l0().S(aqe.d.f2032a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        l0().S(aqe.e.f2033a);
    }
}
