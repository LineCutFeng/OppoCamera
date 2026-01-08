package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSViewSaveResultOperation.kt */
/* loaded from: classes8.dex */
public final class bsb extends gxc<Unit> {
    public WeakReference<BaseFragment> i;
    public Integer j;
    public String k;
    public Uri l;

    /* compiled from: LnSViewSaveResultOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] fail, cause activity = null";
        }
    }

    /* compiled from: LnSViewSaveResultOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] fail, exception: ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bsb(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "default_null";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        WeakReference<BaseFragment> weakReference;
        Object obj2;
        Integer num;
        String str;
        Map<String, Object> map = this.b;
        try {
            Result.Companion companion = Result.Companion;
            Object obj3 = map.get("action_lns_fragment_ref");
            Uri uri = null;
            if (obj3 instanceof WeakReference) {
                weakReference = (WeakReference) obj3;
            } else {
                weakReference = null;
            }
            this.i = weakReference;
            if (weakReference == null) {
                kg8.u("LnSViewSaveResultOperation", null, a.INSTANCE, 2);
                gxc.m(this, "result_failed", null, null, true, 6);
                obj2 = Boolean.FALSE;
            } else {
                Object obj4 = map.get("action_lns_request_code");
                if (obj4 instanceof Integer) {
                    num = (Integer) obj4;
                } else {
                    num = null;
                }
                this.j = num;
                Object obj5 = map.get("action_lns_package_name");
                if (obj5 instanceof String) {
                    str = (String) obj5;
                } else {
                    str = null;
                }
                this.k = str;
                Object obj6 = map.get("action_lns_save_result_uri");
                if (obj6 instanceof Uri) {
                    uri = (Uri) obj6;
                }
                this.l = uri;
                obj2 = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            gxc.m(this, "result_failed", null, null, true, 6);
            kg8.q("LnSViewSaveResultOperation", r2, b.INSTANCE);
        }
        if (Result.m106isSuccessimpl(obj)) {
            gxc.m(this, "result_success", null, null, false, 14);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003c  */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
            r13 = this;
            java.lang.ref.WeakReference<com.oplus.gallery.basebiz.uikit.fragment.BaseFragment> r0 = r13.i
            r1 = 0
            if (r0 == 0) goto L_0x0039
            java.lang.Object r0 = r0.get()
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r0 = (com.oplus.gallery.basebiz.uikit.fragment.BaseFragment) r0
            if (r0 == 0) goto L_0x0039
            com.oplus.aiunit.vision.a7l$a r12 = new com.oplus.aiunit.vision.a7l$a
            r4 = 0
            com.oplus.aiunit.vision.pkh r5 = new com.oplus.aiunit.vision.pkh
            java.lang.String r2 = "router://main/view_gallery_activity"
            r5.<init>(r2)
            java.lang.Integer r6 = r13.j
            r7 = 0
            r8 = 0
            r9 = 0
            com.oplus.aiunit.vision.asb r10 = new com.oplus.aiunit.vision.asb
            r10.<init>(r13)
            r11 = 242(0xf2, float:3.39E-43)
            r2 = r12
            r3 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.a()
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L_0x0039
            r2 = 0
            r0.overridePendingTransition(r2, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x003a
        L_0x0039:
            r0 = r1
        L_0x003a:
            if (r0 != 0) goto L_0x004f
            com.oplus.aiunit.vision.csb r0 = com.oplus.aiunit.vision.csb.INSTANCE
            r2 = 2
            java.lang.String r3 = "LnSViewSaveResultOperation"
            com.oplus.aiunit.vision.kg8.u(r3, r1, r0, r2)
            java.lang.String r5 = "result_error_no_data"
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 6
            r4 = r13
            com.oplus.aiunit.vision.gxc.m(r4, r5, r6, r7, r8, r9)
        L_0x004f:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bsb.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
