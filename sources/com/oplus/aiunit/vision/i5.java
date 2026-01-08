package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class i5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ v0 $this_apply;
    final /* synthetic */ AIBestTakeSection this$0;

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ v0 $this_apply;
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(v0 v0Var, AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.$this_apply = v0Var;
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            LinkedHashMap linkedHashMap = this.$this_apply.c;
            Iterator it = linkedHashMap.entrySet().iterator();
            if (!it.hasNext()) {
                obj = null;
            } else {
                obj = it.next();
                if (it.hasNext()) {
                    int a2 = r6.a((Rect) ((Map.Entry) obj).getKey());
                    do {
                        Object next = it.next();
                        int a3 = r6.a((Rect) ((Map.Entry) next).getKey());
                        if (a2 < a3) {
                            obj = next;
                            a2 = a3;
                        }
                    } while (it.hasNext());
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (true ^ Intrinsics.areEqual(entry2.getKey(), entry != null ? (Rect) entry.getKey() : null)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                e.a.a((COERuntimeShaderView) entry3.getValue(), "alpha-down", false, null, 6);
            }
            AIBestTakeSection aIBestTakeSection = this.this$0;
            aIBestTakeSection.P = true;
            gmd<Unit> gmd = aIBestTakeSection.t;
            if (gmd != null) {
                gmd.a(new Object[0]);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i5(AIBestTakeSection aIBestTakeSection, v0 v0Var) {
        super(0);
        this.this$0 = aIBestTakeSection;
        this.$this_apply = v0Var;
    }

    public static final void invoke$lambda$0(v0 v0Var, AIBestTakeSection aIBestTakeSection) {
        Intrinsics.checkNotNullParameter(v0Var, "$this_apply");
        Intrinsics.checkNotNullParameter(aIBestTakeSection, "this$0");
        for (Map.Entry entry : v0Var.c.entrySet()) {
            e.a.a((e) entry.getValue(), "focus-stop", false, null, 6);
        }
        a aVar = new a(v0Var, aIBestTakeSection);
        Intrinsics.checkNotNullParameter(aVar, "endCallback");
        w0 w0Var = new w0(aVar);
        AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
        if (aIBestTakeCOEView != null) {
            AIBestTakeCOEView.d(aIBestTakeCOEView, "end", false, new z0(w0Var), 2);
            v0Var.g = "end";
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AIBestTakeSection aIBestTakeSection = this.this$0;
        ll5 ll5 = new ll5(4, this.$this_apply, aIBestTakeSection);
        doj doj = AIBestTakeSection.l0;
        aIBestTakeSection.t0(ll5, 400);
    }
}
