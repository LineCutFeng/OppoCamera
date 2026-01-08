package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: DetailsOperation.kt */
/* loaded from: classes8.dex */
public final class wf5 extends gxc<Unit> implements if5 {
    public qlc i;
    public BaseActivity j;
    public Function1<? super if5, Unit> k;
    public sf5 l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wf5(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        rf5 rf5;
        PanelDialog panelDialog;
        sf5 sf5 = this.l;
        if (!(sf5 == null || (panelDialog = (rf5 = sf5.f9898a).e) == null)) {
            panelDialog.f = null;
            panelDialog.k = null;
            panelDialog.dismiss();
            rf5.e = null;
        }
        Function1<? super if5, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        qlc qlc;
        fue fue;
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc == null || (fue = qlc.b) == null) {
            return null;
        }
        return gxc.d(CollectionsKt.arrayListOf(fue));
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "details";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        qlc qlc;
        Unit unit;
        Function1<? super if5, Unit> function1;
        Unit unit2;
        WeakReference weakReference;
        Unit unit3;
        BaseActivity baseActivity;
        Map<String, Object> map = this.b;
        Object obj = map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            this.i = qlc;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("DetailsOperation", "onCheckAndPrepare, mediaItem is invalid", null, "failed_param_no_data", "mediaItem is invalid"), false, 10);
            return false;
        }
        Object obj2 = map.get("details_operation_register");
        if (TypeIntrinsics.isFunctionOfArity(obj2, 1)) {
            function1 = (Function1) obj2;
        } else {
            function1 = null;
        }
        if (function1 != null) {
            this.k = function1;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("DetailsOperation", "onCheckAndPrepare, closeCallbackRegister is null", null, "failed_param_no_data", "closeCallbackRegister is null"), false, 10);
            return false;
        }
        Object obj3 = map.get("activity");
        if (obj3 instanceof WeakReference) {
            weakReference = (WeakReference) obj3;
        } else {
            weakReference = null;
        }
        if (weakReference == null || (baseActivity = (BaseActivity) weakReference.get()) == null) {
            unit3 = null;
        } else {
            this.j = baseActivity;
            unit3 = Unit.INSTANCE;
        }
        if (unit3 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("DetailsOperation", "onCheckAndPrepare, BaseActivity is null", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        if (((Boolean) bi8.e.getValue()).booleanValue()) {
            gxc.m(this, null, null, null, false, 15);
        } else {
            Function1<? super if5, Unit> function1 = this.k;
            if (function1 != null) {
                function1.invoke(this);
            }
            qlc qlc = this.i;
            qlc qlc2 = null;
            if (qlc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc = null;
            }
            BaseActivity baseActivity = this.j;
            if (baseActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                baseActivity = null;
            }
            vjc f = qlc.f(baseActivity.getApplicationContext());
            BaseActivity baseActivity2 = this.j;
            if (baseActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                baseActivity2 = null;
            }
            qlc qlc3 = this.i;
            if (qlc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc3 = null;
            }
            qlc3.e();
            sf5 sf5 = new sf5(baseActivity2, f);
            o4b o4b = new o4b(this);
            rf5 rf5 = sf5.f9898a;
            rf5.b = o4b;
            BuildersKt.launch(rf5.k, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.mf5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    rf5 rf52 = rf5.this;
                    rf52.getClass();
                    rf52.f9442a.runOnUiThread(new g31(rf52, 3));
                    return null;
                }
            });
            PanelDialog panelDialog = rf5.e;
            if (!(panelDialog == null || panelDialog.P1() == null)) {
                rf5.e.P1().clearFlags(131072);
            }
            this.l = sf5;
            qlc qlc4 = this.i;
            if (qlc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc4 = null;
            }
            if (qlc4.F() > 0) {
                qlc qlc5 = this.i;
                if (qlc5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                    qlc5 = null;
                }
                boolean z = true;
                if (qlc5.G() == 1) {
                    qlc qlc6 = this.i;
                    if (qlc6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                        qlc6 = null;
                    }
                    String w = qlc6.w();
                    if (!(w == null || w.length() == 0)) {
                        z = false;
                    }
                    if (!z) {
                        IMediaDBSyncDM f2 = e01.f();
                        qlc qlc7 = this.i;
                        if (qlc7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                            qlc7 = null;
                        }
                        long F = (long) qlc7.F();
                        qlc qlc8 = this.i;
                        if (qlc8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                            qlc8 = null;
                        }
                        String w2 = qlc8.w();
                        Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
                        qlc qlc9 = this.i;
                        if (qlc9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                            qlc9 = null;
                        }
                        long q = qlc9.q();
                        qlc qlc10 = this.i;
                        if (qlc10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                        } else {
                            qlc2 = qlc10;
                        }
                        f2.e(F, q, qlc2.p(), w2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
