package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.timelinepage.childview.PreferenceViewTipFragment;
import com.support.appcompat.R$anim;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gzn implements ljk.d, Preference.OnPreferenceClickListener, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4870a;

    public /* synthetic */ gzn(Object obj) {
        this.f4870a = obj;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        hzn hzn = (hzn) this.f4870a;
        Intrinsics.checkNotNullParameter(hzn, "this$0");
        if (z) {
            hzn.c.p(hzn.v);
            hzn.r0(hzn.p());
            if (yyl != null) {
                hzn.c.b.f = yyl;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.f4870a).toString();
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        Object obj;
        Activity activity;
        PreferenceViewTipFragment preferenceViewTipFragment = (PreferenceViewTipFragment) this.f4870a;
        int i = PreferenceViewTipFragment.f;
        Intrinsics.checkNotNullParameter(preferenceViewTipFragment, "this$0");
        Unit unit = null;
        kg8.e("FloatViewTipFragment", "onClick.phoneCloneViewPreferenceContainer", null);
        Context context = preferenceViewTipFragment.getContext();
        if (context != null) {
            Lazy lazy = y11.f.m;
            if (voe.g(context, (String) lazy.getValue())) {
                Intent intent = new Intent((String) y11.a.x.getValue());
                intent.putExtra("isDirectlyExit", true);
                intent.putExtra("package", context.getPackageName());
                try {
                    Result.Companion companion = Result.Companion;
                    context.startActivity(intent);
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    if (activity != null) {
                        activity.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.main_oplus_open_slide_exit_no_alpha);
                        unit = Unit.INSTANCE;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                if (r1 != null) {
                    kg8.K("FloatViewTipFragment", "jumpToPhoneClone. startActivity to photo clone failed!", r1);
                }
                Result.m98boximpl(obj);
            } else {
                r21.a(context, (String) lazy.getValue());
            }
        }
        return true;
    }
}
