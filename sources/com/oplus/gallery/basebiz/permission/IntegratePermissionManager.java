package com.oplus.gallery.basebiz.permission;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import androidx.activity.ComponentDialog;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDialog;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.ahd;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.co;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.d4b;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.f4b;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.i4b;
import com.oplus.aiunit.vision.j4b;
import com.oplus.aiunit.vision.k4b;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l4b;
import com.oplus.aiunit.vision.m4b;
import com.oplus.aiunit.vision.muj;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.p4b;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q7b;
import com.oplus.aiunit.vision.r3b;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.t4b;
import com.oplus.aiunit.vision.txh;
import com.oplus.aiunit.vision.uij;
import com.oplus.aiunit.vision.w3b;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.y3b;
import com.oplus.aiunit.vision.y3c;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z3b;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.DelegateLaunchingActivity;
import com.oplus.gallery.foundation.authorizing.R$string;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.support.appcompat.R$attr;
import com.support.dialog.R$style;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: IntegratePermissionManager.kt */
@SourceDebugExtension({"SMAP\nIntegratePermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1038:1\n50#2:1039\n29#2:1040\n29#2:1042\n29#2:1044\n29#2:1046\n29#2:1048\n29#2:1050\n29#2:1052\n81#3:1041\n81#3:1043\n81#3:1045\n81#3:1047\n81#3:1049\n81#3:1051\n81#3:1053\n*S KotlinDebug\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager\n*L\n260#1:1039\n260#1:1040\n387#1:1042\n405#1:1044\n412#1:1046\n577#1:1048\n859#1:1050\n869#1:1052\n260#1:1041\n387#1:1043\n405#1:1045\n412#1:1047\n577#1:1049\n859#1:1051\n869#1:1053\n*E\n"})
/* loaded from: classes8.dex */
public final class IntegratePermissionManager {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f13458a;
    public final txh b;
    public AlertDialog f;
    public boolean i;
    public COUIUserStatementDialog k;
    public final f4b c = new f4b(this);
    public final Lazy d = LazyKt.lazy(new l4b(this));
    public final Lazy e = LazyKt.lazy(m4b.INSTANCE);
    public final int g = R$string.authorizing_option_agree_and_use;
    public final int h = R$string.authorizing_option_disagree;
    public final Lazy j = LazyKt.lazy(new p4b(this));
    public final Lazy l = LazyKt.lazy(new k4b(this));

    /* compiled from: IntegratePermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class DualDisplayContinuationPermissionTips implements b {

        /* renamed from: a  reason: collision with root package name */
        public final BaseActivity f13459a;
        public final boolean b;

        /* compiled from: IntegratePermissionManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[show]";
            }
        }

        /* compiled from: IntegratePermissionManager.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ ActivityResult $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ActivityResult activityResult) {
                super(0);
                this.$it = activityResult;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[show] finish, result=" + this.$it.getResultCode();
            }
        }

        public DualDisplayContinuationPermissionTips(BaseActivity baseActivity, boolean z) {
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            this.f13459a = baseActivity;
            this.b = z;
        }

        @Override // com.oplus.gallery.basebiz.permission.IntegratePermissionManager.b
        public final void show() {
            int i;
            kg8.i("DualDisplayContinuationPermissionTips", a.INSTANCE, 2);
            BaseActivity baseActivity = this.f13459a;
            String string = baseActivity.getResources().getString(com.oplus.gallery.basebiz.R$string.common_mask_tips_authorized_to_use_gallery);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Intent intent = new Intent("action_mask");
            intent.putExtra("oplus.intent.extra.DESCRIPTION", string);
            Intrinsics.checkNotNullParameter(baseActivity, "<this>");
            Display display = baseActivity.getDisplay();
            if (display != null) {
                i = display.getDisplayId();
            } else {
                i = 0;
            }
            IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1 integratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1 = new IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1(i);
            ActivityResultLauncher register = baseActivity.getActivityResultRegistry().register("DualDisplayContinuationPermissionTips", new ActivityResultContracts.StartActivityForResult(), new y3c(this, 1));
            Intrinsics.checkNotNullExpressionValue(register, "register(...)");
            register.launch(intent, integratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1);
        }
    }

    /* compiled from: IntegratePermissionManager.kt */
    @SourceDebugExtension({"SMAP\nIntegratePermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$DefaultMultiDisplayContinuationPermissionTips\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public final BaseActivity f13461a;
        public final boolean b;

        /* compiled from: IntegratePermissionManager.kt */
        /* renamed from: com.oplus.gallery.basebiz.permission.IntegratePermissionManager$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0638a extends Lambda implements Function0<String> {
            public static final C0638a INSTANCE = new C0638a();

            public C0638a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[show]";
            }
        }

        public a(BaseActivity baseActivity, boolean z) {
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            this.f13461a = baseActivity;
            this.b = z;
        }

        @Override // com.oplus.gallery.basebiz.permission.IntegratePermissionManager.b
        public final void show() {
            kg8.i("DefaultMultiDisplayContinuationPermissionTips", C0638a.INSTANCE, 2);
            BaseActivity baseActivity = this.f13461a;
            String string = baseActivity.getResources().getString(com.oplus.gallery.basebiz.R$string.common_mask_tips_authorized_to_use_gallery);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ActivityOptions makeBasic = ActivityOptions.makeBasic();
            makeBasic.setLaunchDisplayId(0);
            Bundle bundle = makeBasic.toBundle();
            Intent intent = new Intent(baseActivity.getIntent());
            intent.addFlags(603979776);
            Intent intent2 = new Intent(baseActivity, DelegateLaunchingActivity.class);
            q7b.a(805306368, intent2);
            intent2.putExtra("launchIntent", intent);
            intent2.putExtra("launchOptions", bundle);
            intent2.putExtra("oplus.intent.extra.DESCRIPTION", string);
            baseActivity.startActivity(intent2);
            if (this.b) {
                baseActivity.finish();
                baseActivity.overridePendingTransition(0, 0);
            }
        }
    }

    /* compiled from: IntegratePermissionManager.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void show();
    }

    /* compiled from: IntegratePermissionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.permission.IntegratePermissionManager$onPermittedBasicPrivacy$1", f = "IntegratePermissionManager.kt", i = {}, l = {Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, Constant.CODE_COMPLETE_SELECT_INCOMPLETE_PERSON}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isUserNoticeUpdate;
        int label;
        final /* synthetic */ IntegratePermissionManager this$0;

        /* compiled from: IntegratePermissionManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.basebiz.permission.IntegratePermissionManager$onPermittedBasicPrivacy$1$1", f = "IntegratePermissionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isUserNoticeUpdate;
            int label;
            final /* synthetic */ IntegratePermissionManager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(IntegratePermissionManager integratePermissionManager, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = integratePermissionManager;
                this.$isUserNoticeUpdate = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$isUserNoticeUpdate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IntegratePermissionManager integratePermissionManager = this.this$0;
                    boolean z = this.$isUserNoticeUpdate;
                    BaseActivity baseActivity = integratePermissionManager.f13458a;
                    er4.a aVar = new er4.a(baseActivity);
                    aVar.i(com.oplus.gallery.framework.datatmp.R$string.cloud_setting_auto_sync_close_and_remove_thumbnail_dialog_title);
                    aVar.l(com.oplus.gallery.framework.datatmp.R$string.cloud_setting_close_tips);
                    aVar.p(com.oplus.gallery.framework.datatmp.R$string.cloud_setting_remove_and_close_button, new w3b(integratePermissionManager, z));
                    aVar.n(R$string.authorizing_option_disagree_and_exit, new x3b(integratePermissionManager, 0));
                    aVar.f(false);
                    aVar.f8573a.setOnKeyListener(integratePermissionManager.c);
                    er4 k = aVar.a();
                    k.k();
                    k.i(-1, Integer.valueOf(COUIContextUtil.getAttrColor(baseActivity, R$attr.couiColorError)));
                    integratePermissionManager.a(k.b);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: IntegratePermissionManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.basebiz.permission.IntegratePermissionManager$onPermittedBasicPrivacy$1$2", f = "IntegratePermissionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isUserNoticeUpdate;
            int label;
            final /* synthetic */ IntegratePermissionManager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(IntegratePermissionManager integratePermissionManager, boolean z, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = integratePermissionManager;
                this.$isUserNoticeUpdate = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$isUserNoticeUpdate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IntegratePermissionManager integratePermissionManager = this.this$0;
                    integratePermissionManager.e(integratePermissionManager.f13458a, this.$isUserNoticeUpdate);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(IntegratePermissionManager integratePermissionManager, boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = integratePermissionManager;
            this.$isUserNoticeUpdate = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$isUserNoticeUpdate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Long l;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Pair<Long, Long> b0 = e01.c().b0();
                if (b0 != null) {
                    l = b0.getFirst();
                } else {
                    l = null;
                }
                if (l == null || l.longValue() <= 0) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    b bVar = new b(this.this$0, this.$isUserNoticeUpdate, null);
                    this.label = 2;
                    if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    a aVar = new a(this.this$0, this.$isUserNoticeUpdate, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1 || i == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: IntegratePermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isDualDisplayContinuationSupported;
        final /* synthetic */ boolean $isUnfoldedOnMultiDisplayDevice;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2) {
            super(0);
            this.$isUnfoldedOnMultiDisplayDevice = z;
            this.$isDualDisplayContinuationSupported = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showGotoDefaultDisplayTips] isUnfoldedOnMultiDisplayDevice=" + this.$isUnfoldedOnMultiDisplayDevice + ", isDualDisplayContinuationSupported=" + this.$isDualDisplayContinuationSupported;
        }
    }

    public IntegratePermissionManager(BaseActivity baseActivity, com.oplus.gallery.basebiz.permission.helper.b bVar) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
        this.f13458a = baseActivity;
        this.b = bVar;
    }

    public final void a(AppCompatDialog appCompatDialog) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        IntegratePermissionManager$addBackCallback$backCallback$1 integratePermissionManager$addBackCallback$backCallback$1 = new OnBackPressedCallback(appCompatDialog) { // from class: com.oplus.gallery.basebiz.permission.IntegratePermissionManager$addBackCallback$backCallback$1
            public final /* synthetic */ ComponentDialog b;

            {
                this.b = r2;
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                IntegratePermissionManager.this.b.d(this.b);
            }
        };
        if (appCompatDialog != null && (onBackPressedDispatcher = appCompatDialog.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(appCompatDialog, integratePermissionManager$addBackCallback$backCallback$1);
        }
    }

    public final n2l b(int i) {
        return new n2l(i, new int[]{com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_sharing_list}, new n2l.a[]{new y3b(this), new z3b(this)}, 8);
    }

    public final CharSequence c(int i, BaseActivity baseActivity) {
        StringBuilder sb = new StringBuilder();
        sb.append(baseActivity.getString(i));
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_check_details_msg_2;
        int i3 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy;
        String string = baseActivity.getString(i3);
        int i4 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_user_agreement;
        sb.append(baseActivity.getString(i2, string, baseActivity.getString(i4)));
        return new fel(sb.toString(), new int[]{i3, i4}, new fel.a[]{new uij(this, 1), new j4b(this)}).a(baseActivity);
    }

    public final boolean d() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        if (r0.isShowing() == true) goto L_0x000e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r8, boolean r9) {
        /*
            r7 = this;
            androidx.appcompat.app.AlertDialog r0 = r7.f
            r1 = 0
            if (r0 == 0) goto L_0x000d
            boolean r0 = r0.isShowing()
            r2 = 1
            if (r0 != r2) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            if (r2 == 0) goto L_0x0011
            return
        L_0x0011:
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_agree_use_of_batch_privacy_statement
            com.oplus.aiunit.vision.n2l r0 = r7.b(r0)
            java.lang.CharSequence r0 = r0.a(r8)
            com.oplus.aiunit.vision.wnb r2 = new com.oplus.aiunit.vision.wnb
            int r3 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_location_resolve_sub_title
            java.lang.String r3 = r8.getString(r3)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            int r5 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_location_resolve_sub_statement
            java.lang.String r5 = r8.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            java.lang.String r6 = "authorize_location_resolve"
            r2.<init>(r3, r5, r1, r6)
            com.oplus.aiunit.vision.wnb r3 = new com.oplus.aiunit.vision.wnb
            int r5 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_update_and_download_sub_title
            java.lang.String r5 = r8.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            int r6 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_update_and_download_sub_statement
            java.lang.String r6 = r8.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            java.lang.String r4 = "authorize_request_server_update_and_download"
            r3.<init>(r5, r6, r1, r4)
            com.oplus.aiunit.vision.wnb[] r1 = new com.oplus.aiunit.vision.wnb[]{r2, r3}
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder r2 = new com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder
            int r3 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            r2.<init>(r8, r3)
            android.widget.TextView r8 = r2.d
            if (r8 != 0) goto L_0x0063
            goto L_0x0066
        L_0x0063:
            r8.setText(r0)
        L_0x0066:
            r2.a(r1)
            int r8 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_batch_privacy_title
            r2.c(r8)
            com.oplus.aiunit.vision.q4b r8 = new com.oplus.aiunit.vision.q4b
            r8.<init>(r7, r9)
            int r0 = r7.g
            r2.b(r0, r8)
            com.oplus.aiunit.vision.a4b r8 = new com.oplus.aiunit.vision.a4b
            r8.<init>(r9)
            int r9 = r7.h
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r8 = r2.setNegativeButton(r9, r8)
            com.oplus.aiunit.vision.f4b r9 = r7.c
            androidx.appcompat.app.AlertDialog$Builder r8 = r8.setOnKeyListener(r9)
            androidx.appcompat.app.AlertDialog r8 = r8.show()
            r7.f = r8
            r7.a(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.permission.IntegratePermissionManager.e(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public final void f() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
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
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.P0(true);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        this.b.b();
    }

    public final void g(boolean z) {
        nl.f("onPermittedBasicPrivacy, isUserNoticeUpdate = ", z, "IntegratePermissionManager", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, z, null), 2, null);
        f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.oplus.gallery.basebiz.permission.IntegratePermissionManager] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if (r0.isShowing() == true) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(boolean r9) {
        /*
            r8 = this;
            java.lang.String r0 = "onPermittedPrimaryPrivacy, isUserNoticeUpdate = "
            java.lang.String r1 = "IntegratePermissionManager"
            r2 = 0
            com.oplus.aiunit.vision.nl.f(r0, r9, r1, r2)
            androidx.appcompat.app.AlertDialog r0 = r8.f
            r1 = 0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isShowing()
            r3 = 1
            if (r0 != r3) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r3 = r1
        L_0x0017:
            if (r3 == 0) goto L_0x001b
            goto L_0x00ea
        L_0x001b:
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_agree_use_of_batch_privacy_statement_without_net
            com.oplus.aiunit.vision.n2l r0 = r8.b(r0)
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3 = r8.f13458a
            java.lang.CharSequence r0 = r0.a(r3)
            android.content.Context r4 = r3.getApplicationContext()
            boolean r5 = r4 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r5 == 0) goto L_0x0032
            com.oplus.gallery.framework.app.GalleryApplication r4 = (com.oplus.gallery.framework.app.GalleryApplication) r4
            goto L_0x0033
        L_0x0032:
            r4 = r2
        L_0x0033:
            if (r4 == 0) goto L_0x003c
            java.lang.Class<com.oplus.gallery.framework.abilities.map.IMapAbility> r5 = com.oplus.gallery.framework.abilities.map.IMapAbility.class
            java.lang.AutoCloseable r4 = r4.a(r5)
            goto L_0x003d
        L_0x003c:
            r4 = r2
        L_0x003d:
            com.oplus.gallery.framework.abilities.map.IMapAbility r4 = (com.oplus.gallery.framework.abilities.map.IMapAbility) r4
            if (r4 == 0) goto L_0x0050
            boolean r5 = r4.T7()     // Catch: all -> 0x0049
            kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r2)
            goto L_0x0051
        L_0x0049:
            r8 = move-exception
            throw r8     // Catch: all -> 0x004b
        L_0x004b:
            r9 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r8)
            throw r9
        L_0x0050:
            r5 = r1
        L_0x0051:
            java.lang.String r2 = "authorize_face_scan"
            java.lang.String r4 = "getString(...)"
            if (r5 == 0) goto L_0x0090
            com.oplus.aiunit.vision.wnb r5 = new com.oplus.aiunit.vision.wnb
            int r6 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_title
            java.lang.String r6 = r3.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            int r7 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_statement
            java.lang.String r7 = r3.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            r5.<init>(r6, r7, r1, r2)
            com.oplus.aiunit.vision.wnb r2 = new com.oplus.aiunit.vision.wnb
            int r6 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_gallery_map_sub_title
            java.lang.String r6 = r3.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            int r7 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_gallery_map_sub_statement
            java.lang.String r7 = r3.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            java.lang.String r4 = "authorize_gallery_map"
            r2.<init>(r6, r7, r1, r4)
            com.oplus.aiunit.vision.wnb[] r1 = new com.oplus.aiunit.vision.wnb[]{r5, r2}
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            goto L_0x00af
        L_0x0090:
            com.oplus.aiunit.vision.wnb r5 = new com.oplus.aiunit.vision.wnb
            int r6 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_title
            java.lang.String r6 = r3.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            int r7 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_statement
            java.lang.String r7 = r3.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            r5.<init>(r6, r7, r1, r2)
            com.oplus.aiunit.vision.wnb[] r1 = new com.oplus.aiunit.vision.wnb[]{r5}
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r1)
        L_0x00af:
            com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder r2 = new com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder
            int r4 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            r2.<init>(r3, r4)
            android.widget.TextView r3 = r2.d
            if (r3 != 0) goto L_0x00bb
            goto L_0x00be
        L_0x00bb:
            r3.setText(r0)
        L_0x00be:
            r2.a(r1)
            int r0 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_batch_privacy_title
            r2.c(r0)
            com.oplus.aiunit.vision.u4b r0 = new com.oplus.aiunit.vision.u4b
            r0.<init>(r8, r9)
            int r1 = r8.g
            r2.b(r1, r0)
            com.oplus.aiunit.vision.s3b r0 = new com.oplus.aiunit.vision.s3b
            r0.<init>(r9)
            int r9 = r8.h
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r9 = r2.setNegativeButton(r9, r0)
            com.oplus.aiunit.vision.f4b r0 = r8.c
            androidx.appcompat.app.AlertDialog$Builder r9 = r9.setOnKeyListener(r0)
            androidx.appcompat.app.AlertDialog r9 = r9.show()
            r8.f = r9
            r8.a(r9)
        L_0x00ea:
            r8.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.permission.IntegratePermissionManager.h(boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if (r0.isShowing() == true) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i() {
        /*
            r5 = this;
            java.lang.String r0 = "IntegratePermissionManager"
            java.lang.String r1 = "showBasicFunctionDialog"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            androidx.appcompat.app.AlertDialog r0 = r5.f
            r1 = 0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isShowing()
            r3 = 1
            if (r0 != r3) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r3 = r1
        L_0x0017:
            if (r3 == 0) goto L_0x001a
            goto L_0x007a
        L_0x001a:
            boolean r0 = r5.d()
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3 = r5.f13458a
            if (r0 == 0) goto L_0x002c
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_basic_functions_statement
            java.lang.String r0 = r3.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L_0x0032
        L_0x002c:
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_basic_functions_statement
            java.lang.CharSequence r0 = r5.c(r0, r3)
        L_0x0032:
            boolean r4 = r5.d()
            if (r4 == 0) goto L_0x0044
            kotlin.Lazy r2 = r5.j
            java.lang.Object r2 = r2.getValue()
            com.oplus.aiunit.vision.n2l r2 = (com.oplus.aiunit.vision.n2l) r2
            java.lang.CharSequence r2 = r2.a(r3)
        L_0x0044:
            com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder r4 = new com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder
            r4.<init>(r3)
            r4.a(r0)
            r4.b(r2)
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_basic_functions_title
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r0 = r4.mo84setTitle(r0)
            int r2 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use_basic_functions
            com.oplus.aiunit.vision.g4b r3 = new com.oplus.aiunit.vision.g4b
            r3.<init>(r5, r1)
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r0 = r0.setPositiveButton(r2, r3)
            int r2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_back
            com.oplus.aiunit.vision.h4b r3 = new com.oplus.aiunit.vision.h4b
            r3.<init>(r5, r1)
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r0 = r0.setNegativeButton(r2, r3)
            com.oplus.aiunit.vision.f4b r1 = r5.c
            androidx.appcompat.app.AlertDialog$Builder r0 = r0.setOnKeyListener(r1)
            androidx.appcompat.app.AlertDialog r0 = r0.show()
            r5.f = r0
            r5.a(r0)
        L_0x007a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.permission.IntegratePermissionManager.i():void");
    }

    /* JADX INFO: finally extract failed */
    public final void j() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IDisplay.a aVar;
        b bVar;
        IDisplay p0;
        boolean b2 = csd.b(29);
        BaseActivity baseActivity = this.f13458a;
        Context applicationContext = baseActivity.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = null;
        }
        try {
            pba pba = (pba) autoCloseable;
            if (pba == null || (p0 = pba.p0()) == null) {
                aVar = null;
            } else {
                aVar = p0.d();
            }
            boolean z = !Intrinsics.areEqual(aVar, IDisplay.a.C0788a.f14136a);
            AutoCloseableKt.closeFinally(autoCloseable, null);
            boolean z2 = !((Boolean) this.e.getValue()).booleanValue();
            kg8.i("IntegratePermissionManager", new d(z, b2), 2);
            if (!b2 || !z) {
                bVar = new a(baseActivity, z2);
            } else {
                bVar = new DualDisplayContinuationPermissionTips(baseActivity, z2);
            }
            bVar.show();
            this.b.c();
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r0.isShowing() == true) goto L_0x0016;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(boolean r5) {
        /*
            r4 = this;
            java.lang.String r0 = "IntegratePermissionManager"
            java.lang.String r1 = "showLimitedFunctionDialog"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            androidx.appcompat.app.AlertDialog r0 = r4.f
            if (r0 == 0) goto L_0x0015
            boolean r0 = r0.isShowing()
            r1 = 1
            if (r0 != r1) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r1 = 0
        L_0x0016:
            if (r1 == 0) goto L_0x0019
            goto L_0x0079
        L_0x0019:
            boolean r0 = r4.d()
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r1 = r4.f13458a
            if (r0 == 0) goto L_0x002b
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_limited_functions_statement
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L_0x0031
        L_0x002b:
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_limited_functions_statement
            java.lang.CharSequence r0 = r4.c(r0, r1)
        L_0x0031:
            boolean r3 = r4.d()
            if (r3 == 0) goto L_0x0043
            kotlin.Lazy r2 = r4.j
            java.lang.Object r2 = r2.getValue()
            com.oplus.aiunit.vision.n2l r2 = (com.oplus.aiunit.vision.n2l) r2
            java.lang.CharSequence r2 = r2.a(r1)
        L_0x0043:
            com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder r3 = new com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder
            r3.<init>(r1)
            r3.a(r0)
            r3.b(r2)
            int r0 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_limited_functions_title
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r0 = r3.mo84setTitle(r0)
            int r1 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use_basic_functions
            com.oplus.aiunit.vision.t3b r2 = new com.oplus.aiunit.vision.t3b
            r2.<init>(r5)
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r5 = r0.setPositiveButton(r1, r2)
            int r0 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree_and_exit
            com.oplus.aiunit.vision.u3b r1 = new com.oplus.aiunit.vision.u3b
            r1.<init>()
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r5 = r5.setNegativeButton(r0, r1)
            com.oplus.aiunit.vision.f4b r0 = r4.c
            androidx.appcompat.app.AlertDialog$Builder r5 = r5.setOnKeyListener(r0)
            androidx.appcompat.app.AlertDialog r5 = r5.show()
            r4.f = r5
            r4.a(r5)
        L_0x0079:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.permission.IntegratePermissionManager.k(boolean):void");
    }

    public final void l() {
        if (d()) {
            new a7l.a((Object) this.f13458a, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        } else {
            j();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void m() {
        boolean z;
        kg8.e("IntegratePermissionManager", "showPrivacyStatementDialog", null);
        boolean d2 = d();
        int i = this.h;
        int i2 = this.g;
        BaseActivity baseActivity = this.f13458a;
        if (d2) {
            COUIUserStatementDialog cOUIUserStatementDialog = new COUIUserStatementDialog(this.f13458a, 0, 0.0f, 0.0f, 14, null);
            cOUIUserStatementDialog.setLogoDrawable(cOUIUserStatementDialog.getContext().getDrawable(R$drawable.app_icon_system_application_gallery3d));
            cOUIUserStatementDialog.setAppName(cOUIUserStatementDialog.getContext().getString(com.oplus.gallery.basebiz.R$string.base_app_name));
            cOUIUserStatementDialog.setTitleText(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_welcome_use);
            cOUIUserStatementDialog.setBottomButtonText(cOUIUserStatementDialog.getContext().getString(i2));
            cOUIUserStatementDialog.setExitButtonText(cOUIUserStatementDialog.getContext().getString(i));
            cOUIUserStatementDialog.setStatement(((n2l) this.l.getValue()).a(baseActivity));
            cOUIUserStatementDialog.setProtocolText(((n2l) this.j.getValue()).a(baseActivity));
            cOUIUserStatementDialog.setOnButtonClickListener(new t4b(this));
            cOUIUserStatementDialog.setOnCancelListener(new d4b(this, 0));
            a(cOUIUserStatementDialog);
            cOUIUserStatementDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.e4b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    IntegratePermissionManager integratePermissionManager = IntegratePermissionManager.this;
                    Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                    if (integratePermissionManager.i) {
                        integratePermissionManager.i = false;
                        integratePermissionManager.i();
                    }
                }
            });
            this.k = cOUIUserStatementDialog;
            if (!baseActivity.isFinishing() && !baseActivity.isDestroyed()) {
                COUIUserStatementDialog cOUIUserStatementDialog2 = this.k;
                if (cOUIUserStatementDialog2 != null) {
                    cOUIUserStatementDialog2.show();
                }
                this.b.c();
                return;
            }
            return;
        }
        AlertDialog alertDialog = this.f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb = new StringBuilder();
            int i3 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_full_statement_v6;
            int i4 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_basic_functions;
            sb.append(baseActivity.getString(i3, baseActivity.getString(i4)));
            int i5 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_check_details_msg_2;
            int i6 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy;
            String string = baseActivity.getString(i6);
            int i7 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_user_agreement;
            sb.append(baseActivity.getString(i5, string, baseActivity.getString(i7)));
            CharSequence a2 = new fel(sb.toString(), new int[]{i4, i6, i7}, new fel.a[]{new co(this), new ahd(this), new i4b(this)}).a(baseActivity);
            NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(baseActivity, R$style.COUIAlertDialog_BottomWarning);
            normalStatementBuilder.a(a2);
            AlertDialog show = normalStatementBuilder.mo84setTitle(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_title).setPositiveButton(i2, (DialogInterface.OnClickListener) new muj(this, 1)).setNegativeButton(i, (DialogInterface.OnClickListener) new r3b(this, 0)).setOnKeyListener(this.c).show();
            this.f = show;
            a(show);
        }
    }

    public final void n() {
        if (d()) {
            new a7l.a((Object) this.f13458a, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        } else {
            j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final void o(AlertDialog alertDialog, boolean z) {
        GalleryApplication galleryApplication;
        Object obj;
        BaseActivity baseActivity = this.f13458a;
        Context applicationContext = baseActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        r8j.h(applicationContext, "privacy_policy_alert", "privacy_policy_alert_should_show", false);
        Throwable th = null;
        kg8.e("IntegratePermissionManager", "statementDialogOp", th);
        CTAHelper.b = false;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener(this, z) { // from class: com.oplus.aiunit.vision.v3b

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f11084a;
                public final /* synthetic */ IntegratePermissionManager b;

                {
                    this.f11084a = r2;
                    this.b = r1;
                }

                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    IntegratePermissionManager integratePermissionManager = this.b;
                    Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                    if (this.f11084a) {
                        integratePermissionManager.b.e();
                    } else {
                        integratePermissionManager.b.onCanceled();
                    }
                }
            });
        }
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        Context applicationContext2 = baseActivity.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.g4();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void p(boolean z) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.f13458a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                if (z) {
                    bja.l2();
                } else {
                    bja.R0();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void q(boolean z) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.f13458a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                if (z) {
                    bja.w8();
                } else {
                    bja.k4();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
    }
}
