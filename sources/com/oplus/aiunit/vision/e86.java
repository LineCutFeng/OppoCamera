package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditVideoOperation.kt */
/* loaded from: classes8.dex */
public final class e86 extends gxc<Unit> {
    public WeakReference<Fragment> i;
    public String j;
    public String k;
    public Uri l;
    public String m;
    public String n;
    public Integer o;
    public String p;
    public qlc q;
    public ITransitionBoundsProvider r;
    public long s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e86(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        Uri uri;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("video_uri");
        String str = null;
        if (obj instanceof Uri) {
            uri = (Uri) obj;
        } else {
            uri = null;
        }
        if (uri != null) {
            str = uri.toString();
        }
        hashMap.put("content_uri", str);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "edit_video";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        qlc qlc;
        String str;
        String str2;
        String str3;
        int i;
        ITransitionBoundsProvider iTransitionBoundsProvider;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, Object> map = this.b;
            Object obj2 = map.get("fragment");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<androidx.fragment.app.Fragment>");
            this.i = (WeakReference) obj2;
            Object obj3 = map.get("invoker");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            this.j = (String) obj3;
            Object obj4 = map.get("invoker_token");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            this.k = (String) obj4;
            Object obj5 = map.get("mediaItem");
            if (obj5 instanceof qlc) {
                qlc = (qlc) obj5;
            } else {
                qlc = null;
            }
            this.q = qlc;
            Object obj6 = map.get("video_uri");
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type android.net.Uri");
            this.l = (Uri) obj6;
            Object obj7 = map.get("chain_from");
            if (obj7 instanceof String) {
                str = (String) obj7;
            } else {
                str = null;
            }
            this.m = str;
            Object obj8 = map.get("media_model_type");
            if (obj8 instanceof String) {
                str2 = (String) obj8;
            } else {
                str2 = null;
            }
            this.n = str2;
            Object obj9 = map.get("media_item_path");
            if (obj9 instanceof String) {
                str3 = (String) obj9;
            } else {
                str3 = null;
            }
            this.p = str3;
            Object obj10 = map.get("thumbnail");
            if (obj10 instanceof Drawable) {
                Drawable drawable = (Drawable) obj10;
            }
            Object obj11 = map.get("init_screen_orientation");
            if (obj11 instanceof Integer) {
                i = (Integer) obj11;
            } else {
                i = null;
            }
            if (i == null) {
                i = 2;
            }
            this.o = i;
            Object obj12 = map.get("photo_position_for_editor");
            if (obj12 instanceof ITransitionBoundsProvider) {
                iTransitionBoundsProvider = (ITransitionBoundsProvider) obj12;
            } else {
                iTransitionBoundsProvider = null;
            }
            this.r = iTransitionBoundsProvider;
            Object obj13 = map.get("editor_type_tag");
            if (obj13 instanceof String) {
                String str4 = (String) obj13;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.o("EditVideoOperation", "onCheckAndPrepare :", r2);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        this.s = System.currentTimeMillis();
        qlc qlc = this.q;
        if (qlc == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", null), false, 10);
            kg8.s("EditVideoOperation", 3, null, d86.INSTANCE, 4);
        } else {
            WeakReference<Fragment> weakReference = this.i;
            if (weakReference == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentRef");
                weakReference = null;
            }
            Fragment fragment = weakReference.get();
            if (fragment != null) {
                new a7l.a((Object) fragment, (Bundle) null, new pkh("router://videoeditor/video_editor_intro_activity"), (Integer) 5, (Bundle) null, false, false, (Function1) new b86(this, qlc), 114).a();
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    activity.overridePendingTransition(R$anim.business_lib_open_slide_enter_no_alpha, R$anim.business_lib_open_slide_exit_no_alpha);
                }
                gxc.m(this, null, null, null, false, 15);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", null), false, 10);
                kg8.s("EditVideoOperation", 3, null, c86.INSTANCE, 4);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
