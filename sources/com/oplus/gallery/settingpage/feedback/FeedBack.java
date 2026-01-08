package com.oplus.gallery.settingpage.feedback;

import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.customer.feedback.sdk.FeedbackHelper;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qs7;
import com.oplus.aiunit.vision.rs7;
import com.oplus.aiunit.vision.v8l;
import com.oplus.aiunit.vision.vid;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedBack.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/feedback/FeedBack;", "Lcom/oplus/gallery/settingpage/feedback/IFeedBack;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FeedBack implements IFeedBack {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f15404a;

    public static void d(FragmentActivity fragmentActivity) {
        Object obj;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            FeedbackHelper.Companion companion2 = FeedbackHelper.Companion;
            companion2.setThemeColor(COUIContextUtil.getAttrColor(fragmentActivity, R$attr.couiColorPrimary));
            if (ps7.h()) {
                i = 0;
            } else if (((Boolean) ps7.R.getValue()).booleanValue()) {
                i = 1;
            } else if (((Boolean) ps7.S.getValue()).booleanValue()) {
                i = 2;
            } else {
                i = 3;
            }
            companion2.setDataSavedCountry(i);
            Lazy<v8l> lazy = v8l.i;
            companion2.setId(v8l.b.a().e);
            FeedbackHelper instance = companion2.getInstance(fragmentActivity);
            if (instance == null || instance.setNetworkStatusListener(new qs7()) == null) {
                kg8.o("FeedbackUtils", "initFeedback, in the feedback, FeedbackHelper instance is empty", null);
                Unit unit = Unit.INSTANCE;
            }
            kg8.F("FeedbackUtils", "FeedbackSDK: 14.0.4  FeedbackHelper Object create success");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("FeedbackUtils", "FeedbackSDK: 14.0.4  FeedbackHelper Object create failed ", r3);
        }
    }

    @Override // com.oplus.gallery.settingpage.feedback.IFeedBack
    public final void a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        FeedbackHelper.Companion.clearPrivacyBehaviorAgree(fragmentActivity);
    }

    @Override // com.oplus.gallery.settingpage.feedback.IFeedBack
    public final void b(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        if (!this.f15404a) {
            d(fragmentActivity);
            this.f15404a = true;
        }
        FeedbackHelper.Companion companion = FeedbackHelper.Companion;
        companion.setNetworkUserAgree(vid.d());
        companion.setRequestMadeListener(new rs7());
        FeedbackHelper instance = companion.getInstance(fragmentActivity);
        if (instance != null) {
            instance.setCommonOrientationType(2);
            if (instance.openFeedback(fragmentActivity) != null) {
                return;
            }
        }
        kg8.o("FeedbackUtils", "startFeedback, in the feedback, FeedbackHelper instance is empty", null);
        Unit unit = Unit.INSTANCE;
    }

    @Override // com.oplus.gallery.settingpage.feedback.IFeedBack
    public final void c(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        if (!this.f15404a) {
            d(fragmentActivity);
            this.f15404a = true;
        }
        FeedbackHelper.Companion companion = FeedbackHelper.Companion;
        companion.setNetworkUserAgree(vid.d());
        companion.setRequestMadeListener(new rs7());
        FeedbackHelper instance = companion.getInstance(fragmentActivity);
        if (instance == null || instance.openFeedbackRedirect(fragmentActivity, true, "2006", "/myFeedback?homePage=myFeedback") == null) {
            kg8.l("FeedbackUtils", 3, "startMyFeedback, in the feedback, FeedbackHelper instance is empty", null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
