package com.oplus.gallery.settingpage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.R;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.bxh;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zlk;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.support.appcompat.R$drawable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: InformationShareWithFunctionDetailActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/InformationShareWithFunctionDetailActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "InformationShareWithFunctionDetailFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nInformationShareWithFunctionDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InformationShareWithFunctionDetailActivity.kt\ncom/oplus/gallery/settingpage/InformationShareWithFunctionDetailActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n27#2,5:190\n32#2,6:196\n1#3:195\n*S KotlinDebug\n*F\n+ 1 InformationShareWithFunctionDetailActivity.kt\ncom/oplus/gallery/settingpage/InformationShareWithFunctionDetailActivity\n*L\n68#1:190,5\n68#1:196,6\n*E\n"})
/* loaded from: classes10.dex */
public final class InformationShareWithFunctionDetailActivity extends BaseActivity {
    public static final /* synthetic */ int B = 0;
    public String A;

    /* compiled from: InformationShareWithFunctionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class InformationShareWithFunctionDetailFragment extends BasePreferenceWithAppbarFragment {

        /* compiled from: InformationShareWithFunctionDetailActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment$loadDataInIO$1", f = "InformationShareWithFunctionDetailActivity.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<Context, Integer, String> $loadSummary;
            int label;
            final /* synthetic */ InformationShareWithFunctionDetailFragment this$0;

            /* compiled from: InformationShareWithFunctionDetailActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment$loadDataInIO$1$1", f = "InformationShareWithFunctionDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0995a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $summaryStr;
                int label;
                final /* synthetic */ InformationShareWithFunctionDetailFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0995a(InformationShareWithFunctionDetailFragment informationShareWithFunctionDetailFragment, String str, Continuation<? super C0995a> continuation) {
                    super(2, continuation);
                    this.this$0 = informationShareWithFunctionDetailFragment;
                    this.$summaryStr = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0995a(this.this$0, this.$summaryStr, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        COUIPreference cOUIPreference = (COUIPreference) this.this$0.findPreference("pref_key_information_share_with_function_content");
                        if (cOUIPreference != null) {
                            String str = this.$summaryStr;
                            cOUIPreference.setVisible(true);
                            cOUIPreference.setSummary(str);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0995a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.Integer, java.lang.String> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(InformationShareWithFunctionDetailFragment informationShareWithFunctionDetailFragment, Function2<? super Context, ? super Integer, String> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = informationShareWithFunctionDetailFragment;
                this.$loadSummary = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$loadSummary, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Bundle arguments = this.this$0.getArguments();
                    if (arguments != null) {
                        i = arguments.getInt("key_model_type");
                    } else {
                        i = 0;
                    }
                    MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
                    C0995a aVar = new C0995a(this.this$0, this.$loadSummary.invoke(this.this$0.getContext(), Boxing.boxInt(i)), null);
                    this.label = 1;
                    if (BuildersKt.withContext(i3, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final void O1(Function2<? super Context, ? super Integer, String> function2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, function2, null), 2, null);
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            int i;
            Resources resources = getResources();
            Bundle arguments = getArguments();
            if (arguments != null) {
                i = arguments.getInt("title_res_id");
            } else {
                i = R$string.information_share_with_function;
            }
            String string = resources.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            String str2;
            int i;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_information_share_with_function_detail);
            Bundle arguments = getArguments();
            if (arguments != null) {
                str2 = arguments.getString("key_id");
            } else {
                str2 = null;
            }
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1462909699:
                        if (str2.equals("pref_key_token")) {
                            O1(new h(bxh.f2578a));
                            return;
                        }
                        break;
                    case -1258309215:
                        if (str2.equals("pref_key_expressage_tel_number")) {
                            O1(new f(bxh.f2578a));
                            return;
                        }
                        break;
                    case -47770185:
                        if (str2.equals("pref_key_aaid")) {
                            O1(new k(bxh.f2578a));
                            return;
                        }
                        break;
                    case -47382777:
                        if (str2.equals("pref_key_name")) {
                            O1(new g(bxh.f2578a));
                            return;
                        }
                        break;
                    case -47353111:
                        if (str2.equals("pref_key_oaid")) {
                            O1(new j(bxh.f2578a));
                            return;
                        }
                        break;
                    case -47171482:
                        if (str2.equals("pref_key_udid")) {
                            O1(new i(bxh.f2578a));
                            return;
                        }
                        break;
                }
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                i = arguments2.getInt("key_model_type");
            } else {
                i = 0;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new l(this, i, null), 2, null);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNullParameter(preference, "preference");
            return false;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        if (j0()) {
            return new ape(this);
        }
        return new tgd(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        if (r1.equals("pref_key_name") == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r1.equals("pref_key_aaid") == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
        if (r1.equals("pref_key_expressage_tel_number") != false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        if (r1.equals("pref_key_token") == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return com.oplus.gallery.basebiz.R$string.link_personal_detail_info;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
        if (r1.equals("pref_key_udid") == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        if (r1.equals("pref_key_oaid") == false) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i0() {
        /*
            r1 = this;
            java.lang.String r1 = r1.A
            if (r1 == 0) goto L_0x0045
            int r0 = r1.hashCode()
            switch(r0) {
                case -1462909699: goto L_0x0039;
                case -1258309215: goto L_0x0030;
                case -47770185: goto L_0x0027;
                case -47382777: goto L_0x001e;
                case -47353111: goto L_0x0015;
                case -47171482: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0045
        L_0x000c:
            java.lang.String r0 = "pref_key_udid"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0042
            goto L_0x0045
        L_0x0015:
            java.lang.String r0 = "pref_key_oaid"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0042
            goto L_0x0045
        L_0x001e:
            java.lang.String r0 = "pref_key_name"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0042
            goto L_0x0045
        L_0x0027:
            java.lang.String r0 = "pref_key_aaid"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0042
            goto L_0x0045
        L_0x0030:
            java.lang.String r0 = "pref_key_expressage_tel_number"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0045
            goto L_0x0042
        L_0x0039:
            java.lang.String r0 = "pref_key_token"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0042
            goto L_0x0045
        L_0x0042:
            int r1 = com.oplus.gallery.basebiz.R$string.link_personal_detail_info
            goto L_0x0047
        L_0x0045:
            int r1 = com.oplus.gallery.basebiz.R$string.information_share_with_function
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity.i0():int");
    }

    public final boolean j0() {
        String str;
        boolean z;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            str = extras.getString("key_id");
        } else {
            str = null;
        }
        boolean areEqual = Intrinsics.areEqual(str, "pref_key_information_share_with_location");
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            z = extras2.getBoolean("key_has_information");
        } else {
            z = false;
        }
        if (z || areEqual) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        Bundle bundle2 = null;
        if (extras != null) {
            str = extras.getString("key_id");
        } else {
            str = null;
        }
        this.A = str;
        if (j0()) {
            setContentView(R$layout.setting_preference_no_information);
            COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
            if (cOUIToolbar != null) {
                cOUIToolbar.setNavigationContentDescription(R.string.abc_action_bar_up_description);
                cOUIToolbar.setNavigationIcon(R$drawable.coui_back_arrow);
                cOUIToolbar.setNavigationOnClickListener(new zlk(this, 5));
                cOUIToolbar.setTitle(cOUIToolbar.getResources().getString(i0()));
            }
            COUIEmptyStateView cOUIEmptyStateView = (COUIEmptyStateView) findViewById(R$id.empty_page_view);
            if (cOUIEmptyStateView != null) {
                cOUIEmptyStateView.playAnimation();
                return;
            }
            return;
        }
        setContentView(R$layout.view_fragment_container);
        String str2 = this.A;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1462909699:
                    if (!str2.equals("pref_key_token")) {
                        return;
                    }
                    break;
                case -1258309215:
                    if (!str2.equals("pref_key_expressage_tel_number")) {
                        return;
                    }
                    break;
                case -47770185:
                    if (!str2.equals("pref_key_aaid")) {
                        return;
                    }
                    break;
                case -47382777:
                    if (!str2.equals("pref_key_name")) {
                        return;
                    }
                    break;
                case -47353111:
                    if (!str2.equals("pref_key_oaid")) {
                        return;
                    }
                    break;
                case -47171482:
                    if (!str2.equals("pref_key_udid")) {
                        return;
                    }
                    break;
                case 759506242:
                    if (!str2.equals("pref_key_information_share_with_function")) {
                        return;
                    }
                    break;
                case 1279611167:
                    if (str2.equals("pref_key_information_share_with_location")) {
                        bxh bxh = bxh.f2578a;
                        Intrinsics.checkNotNullParameter(this, "activity");
                        Intrinsics.checkNotNullParameter("router://main/memories_album_set_fragment", "routerName");
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        i58.e(supportFragmentManager, null, R$id.base_fragment_container, new pkh("router://main/memories_album_set_fragment"), null, null, null, this, true, null, 0, 793);
                        return;
                    }
                    return;
                default:
                    return;
            }
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            FragmentTransaction beginTransaction = supportFragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
            int i = R$id.base_fragment_container;
            InformationShareWithFunctionDetailFragment informationShareWithFunctionDetailFragment = new InformationShareWithFunctionDetailFragment();
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null) {
                extras2.putInt("title_res_id", i0());
                bundle2 = extras2;
            }
            informationShareWithFunctionDetailFragment.setArguments(bundle2);
            Unit unit = Unit.INSTANCE;
            beginTransaction.replace(i, informationShareWithFunctionDetailFragment);
            beginTransaction.commit();
        }
    }
}
