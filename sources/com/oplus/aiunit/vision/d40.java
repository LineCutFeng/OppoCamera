package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterListView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterSheet.kt */
/* loaded from: classes10.dex */
public final class d40 implements g2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a40 f3107a;

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ e10 $entry;
        final /* synthetic */ a40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a40 a40, e10 e10) {
            super(0);
            this.this$0 = a40;
            this.$entry = e10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AiFilterMenuAdapter aiFilterMenuAdapter;
            ub6 ub6 = this.this$0.t;
            if (ub6 != null) {
                e10 e10 = this.$entry;
                Intrinsics.checkNotNullParameter(e10, TrackHelper.KEY_ENTRY);
                AiFilterMenuAdapter aiFilterMenuAdapter2 = ub6.D;
                if (aiFilterMenuAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter2 = null;
                }
                sl6 sl6 = new sl6(e10.f3500a, true, true, false, 0, e10.b, 0, -1, e10.c, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16776704, null);
                aiFilterMenuAdapter2.getClass();
                Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
                kg8.e("AiFilterMenuAdapter", "[addItem] id=" + sl6.getViewId(), null);
                aiFilterMenuAdapter2.c.add(sl6);
                aiFilterMenuAdapter2.notifyItemInserted(aiFilterMenuAdapter2.c.size() + -1);
                AiFilterMenuAdapter aiFilterMenuAdapter3 = ub6.D;
                if (aiFilterMenuAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter3 = null;
                }
                AiFilterMenuAdapter aiFilterMenuAdapter4 = ub6.D;
                if (aiFilterMenuAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter4 = null;
                }
                aiFilterMenuAdapter3.L(aiFilterMenuAdapter4.getItemCount() - 1);
                AiFilterListView aiFilterListView = ub6.C;
                if (aiFilterListView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listView");
                    aiFilterListView = null;
                }
                AiFilterMenuAdapter aiFilterMenuAdapter5 = ub6.D;
                if (aiFilterMenuAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter = null;
                } else {
                    aiFilterMenuAdapter = aiFilterMenuAdapter5;
                }
                aiFilterListView.smoothScrollToPosition(aiFilterMenuAdapter.getItemCount() - 1);
            }
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ a40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a40 a40) {
            super(0);
            this.this$0 = a40;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.e.j.a(0);
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $code;
        final /* synthetic */ a40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a40 a40, int i) {
            super(0);
            this.this$0 = a40;
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            a40.b0(this.this$0, this.$code);
        }
    }

    public d40(a40 a40) {
        this.f3107a = a40;
    }

    @Override // com.oplus.aiunit.vision.g2a
    public final void a(e10 e10, int i) {
        Intrinsics.checkNotNullParameter(e10, TrackHelper.KEY_ENTRY);
        a40 a40 = this.f3107a;
        a aVar = new a(a40, e10);
        a40.getClass();
        a40.c0(aVar);
        HashMap hashMap = new HashMap();
        hashMap.put("add_result", "1");
        hashMap.put("template_number", String.valueOf(i + 1));
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007026", hashMap);
        a40.a0(a40, e10.f3500a, i, new b(a40));
    }

    @Override // com.oplus.aiunit.vision.g2a
    public final void b(int i) {
        if (i != 0) {
            a40 a40 = this.f3107a;
            c cVar = new c(a40, i);
            a40.getClass();
            a40.c0(cVar);
            a40.e.j.a(0);
            HashMap hashMap = new HashMap();
            hashMap.put("add_result", "0");
            hashMap.put("add_fail_reason", String.valueOf(i));
            kge<Integer> kge = c9h.f2690a;
            c9h.a("2006007026", hashMap);
        }
    }
}
