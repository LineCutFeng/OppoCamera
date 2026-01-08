package com.oplus.gallery.widgetpage.ui.picturemanager;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.d15;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: CustomPictureManagerActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCustomPictureManagerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomPictureManagerActivity.kt\ncom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes11.dex */
public final class CustomPictureManagerActivity extends BasePermissionsActivity {
    public DialogFragment C;

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromUserOp] showCustomPictureManagerDialog";
        }
    }

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CTAHelper.CTAUserOp $op;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CTAHelper.CTAUserOp cTAUserOp) {
            super(0);
            this.$op = cTAUserOp;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromUserOp] op=" + this.$op;
        }
    }

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate] showCustomPictureManagerDialog";
        }
    }

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate] not showCustomPictureManagerDialog";
        }
    }

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showCustomPictureManagerDialog] dialogFragment not null return";
        }
    }

    /* compiled from: CustomPictureManagerActivity.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $widgetCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.$widgetCode = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[showCustomPictureManagerDialog] widgetCode="), this.$widgetCode, " invalid!");
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.permission.helper.CTAHelper.a
    public final void f(CTAHelper.CTAUserOp cTAUserOp, CTAHelper.CTARegion cTARegion, int i) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        Intrinsics.checkNotNullParameter(cTARegion, "region");
        super.f(cTAUserOp, cTARegion, i);
        if (cTAUserOp == CTAHelper.CTAUserOp.OP_PERMITTED || cTAUserOp == CTAHelper.CTAUserOp.OP_CANCELED) {
            kg8.c("CustomPictureManagerActivity", 3, a.INSTANCE);
            r0();
            return;
        }
        kg8.c("CustomPictureManagerActivity", 3, new b(cTAUserOp));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y(getColor(R$color.common_transparent));
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        if (!CTAHelper.j()) {
            kg8.c("CustomPictureManagerActivity", 3, c.INSTANCE);
            r0();
        } else {
            kg8.c("CustomPictureManagerActivity", 3, d.INSTANCE);
        }
        String g = p7b.g(getIntent(), "widget_code");
        if (g != null && p7b.d(0, getIntent(), "widget_mode") == 0) {
            IWidgetDM o = e01.o();
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            o.k(application, g);
            kg8.c("CustomPictureManagerActivity", 3, new d15(g));
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r0v8 int), (wrap: char : ?: SGET   kotlin.text.Typography.amp char), (r4v8 int), (wrap: char : ?: SGET   kotlin.text.Typography.amp char), (r5v1 int)] */
    public final void r0() {
        boolean z;
        if (this.C != null) {
            kg8.c("CustomPictureManagerActivity", 3, e.INSTANCE);
            return;
        }
        String g = p7b.g(getIntent(), "widget_code");
        if (g == null) {
            int d2 = p7b.d(-1, getIntent(), "cardType");
            int d3 = p7b.d(-1, getIntent(), "cardId");
            int d4 = p7b.d(-1, getIntent(), "hostId");
            StringBuilder sb = new StringBuilder();
            sb.append(d2);
            sb.append(Typography.amp);
            sb.append(d3);
            sb.append(Typography.amp);
            sb.append(d4);
            g = sb.toString();
        }
        if (g.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || Intrinsics.areEqual(g, "-1&-1&-1")) {
            kg8.s("CustomPictureManagerActivity", 3, null, new f(g), 4);
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Bundle a2 = yn.a("widget_code", g);
        Unit unit = Unit.INSTANCE;
        this.C = k53.a(supportFragmentManager, a2, new pkh("router://widget/mode_selection_dialog"), 8);
    }
}
