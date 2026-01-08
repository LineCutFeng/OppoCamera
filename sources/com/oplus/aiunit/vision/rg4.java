package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.Button;
import com.oplus.aiunit.vision.vg4;
import com.oplus.gallery.explorepage.memories.MemoriesHeaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rg4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9465a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rg4(int i, Object obj, Object obj2) {
        this.f9465a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2 = this.f9465a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                sg4 sg4 = (sg4) obj2;
                vg4.a aVar = (vg4.a) obj;
                Intrinsics.checkNotNullParameter(sg4, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "$data");
                sg4.b.invoke(aVar.f11244a);
                return;
            default:
                MemoriesHeaderView memoriesHeaderView = (MemoriesHeaderView) obj2;
                Button button = (Button) obj;
                int i3 = MemoriesHeaderView.g;
                Intrinsics.checkNotNullParameter(memoriesHeaderView, "this$0");
                Function0<Unit> function0 = memoriesHeaderView.f;
                if (function0 != null) {
                    function0.invoke();
                }
                StringBuilder sb = new StringBuilder("clicked: ");
                Function0<Unit> function02 = memoriesHeaderView.f;
                if (function02 != null) {
                    i = function02.hashCode();
                } else {
                    i = 0;
                }
                sb.append(i);
                sb.append(" + ");
                sb.append(button.hashCode());
                kg8.e("MemoriesHeaderView", sb.toString(), null);
                return;
        }
    }
}
