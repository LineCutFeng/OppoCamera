package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorUIExecutor.kt */
@SourceDebugExtension({"SMAP\nEditorUIExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorUIExecutor.kt\ncom/oplus/gallery/business_lib/template/editor/ui/EditorUIExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1#2:156\n1855#3,2:157\n*S KotlinDebug\n*F\n+ 1 EditorUIExecutor.kt\ncom/oplus/gallery/business_lib/template/editor/ui/EditorUIExecutor\n*L\n126#1:157,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lw6 {

    /* renamed from: a  reason: collision with root package name */
    public LayoutInflater f6943a;
    public BaseActivity b;
    public final HashMap<Integer, View> c = new HashMap<>();
    public int d;
    public h9a e;
    public pd6 f;

    public final void a(pd6 pd6) {
        Unit unit;
        View view;
        Intrinsics.checkNotNullParameter(pd6, "config");
        h9a h9a = this.e;
        if (h9a != null) {
            int C = h9a.C(pd6.f8441a);
            if (!(this.d == C || C == 0)) {
                HashMap<Integer, View> hashMap = this.c;
                if (!hashMap.containsKey(Integer.valueOf(C))) {
                    LayoutInflater layoutInflater = this.f6943a;
                    if (layoutInflater == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutInflater");
                        layoutInflater = null;
                    }
                    View inflate = layoutInflater.inflate(C, h9a.e(), false);
                    Integer valueOf = Integer.valueOf(C);
                    Intrinsics.checkNotNull(inflate);
                    hashMap.put(valueOf, inflate);
                }
                View view2 = hashMap.get(Integer.valueOf(C));
                if (view2 != null) {
                    this.d = C;
                    ViewGroup e = h9a.e();
                    for (Number number : h9a.r()) {
                        int intValue = number.intValue();
                        View findViewById = view2.findViewById(intValue);
                        if (findViewById != null) {
                            Intrinsics.checkNotNull(findViewById);
                            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                            if (e != null) {
                                view = e.findViewById(intValue);
                            } else {
                                view = null;
                            }
                            if (view != null) {
                                Intrinsics.checkNotNull(view);
                                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                if (layoutParams2 != null) {
                                    Intrinsics.checkNotNull(layoutParams2);
                                    if (Intrinsics.areEqual(layoutParams2.getClass(), layoutParams.getClass())) {
                                        view.setLayoutParams(layoutParams);
                                    } else {
                                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                                        layoutParams3.width = layoutParams.width;
                                        layoutParams3.height = layoutParams.height;
                                        view.setLayoutParams(layoutParams3);
                                    }
                                    view.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop(), findViewById.getPaddingRight(), findViewById.getPaddingBottom());
                                }
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            kg8.e("EditorUIExecutor", "checkUpdateLayout, strategy.onUIConfigChanged \n config = " + pd6, null);
            BaseActivity baseActivity = this.b;
            if (baseActivity != null) {
                h9a.b0(baseActivity, C, pd6);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.l("EditorUIExecutor", 3, "checkUpdateLayout, baseActivity is null", null);
            }
        }
    }

    public final View b(int i) {
        return this.c.get(Integer.valueOf(i));
    }

    public final void c(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.b = baseActivity;
        Object systemService = baseActivity.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.f6943a = (LayoutInflater) systemService;
        this.f = new pd6(baseActivity.k(), false);
    }

    public final void d(h9a h9a, HashMap<Integer, View> hashMap) {
        if (!Intrinsics.areEqual(this.e, h9a)) {
            HashMap<Integer, View> hashMap2 = this.c;
            hashMap2.clear();
            this.d = 0;
            if (hashMap != null) {
                hashMap2.putAll(hashMap);
            }
            this.e = h9a;
            BaseActivity baseActivity = this.b;
            if (baseActivity == null) {
                kg8.l("EditorUIExecutor", 3, "setScheme, baseActivity is null", null);
                return;
            }
            pd6 pd6 = this.f;
            if (pd6 != null) {
                AppUiResponder.b k = baseActivity.k();
                Intrinsics.checkNotNullParameter(k, "appUiConfig");
                pd6.f8441a = k;
                pd6.b = false;
                a(pd6);
            }
        }
    }
}
