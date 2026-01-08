package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class rb6 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ub6 f9355a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ CharSequence e;

    public /* synthetic */ rb6(ub6 ub6, int i, int i2, boolean z, CharSequence charSequence) {
        this.f9355a = ub6;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = charSequence;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        i2a i2a;
        ub6 ub6 = this.f9355a;
        Intrinsics.checkNotNullParameter(ub6, "this$0");
        n2a n2a = ub6.B;
        if (n2a != null) {
            n2a.a(this.b);
        }
        if (this.d && (i2a = ub6.A) != null) {
            i2a.a(0, 1);
        }
        AiFilterMenuAdapter aiFilterMenuAdapter = ub6.D;
        if (aiFilterMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            aiFilterMenuAdapter = null;
        }
        int i2 = this.c;
        if (aiFilterMenuAdapter.getItemViewType(i2) != 2) {
            bm9.a("[removeItem] failed! position:", i2, "AiFilterMenuAdapter", null);
        } else if (i2 >= aiFilterMenuAdapter.getItemCount() || i2 < 0) {
            StringBuilder a2 = be8.a("[removeItem] failed! position:", i2, ", itemCount:");
            a2.append(aiFilterMenuAdapter.getItemCount());
            kg8.o("AiFilterMenuAdapter", a2.toString(), null);
        } else {
            aiFilterMenuAdapter.c.remove(i2);
            kg8.e("AiFilterMenuAdapter", "[removeItem] position=" + i2, null);
            aiFilterMenuAdapter.notifyItemRemoved(i2);
            if (aiFilterMenuAdapter.F() == i2) {
                aiFilterMenuAdapter.L(1);
            } else if (aiFilterMenuAdapter.F() > i2) {
                aiFilterMenuAdapter.k = aiFilterMenuAdapter.F() - 1;
            }
            if (i2 <= aiFilterMenuAdapter.getItemCount() - 1) {
                aiFilterMenuAdapter.notifyItemRangeChanged(i2, aiFilterMenuAdapter.getItemCount() - i2);
            }
            if ((aiFilterMenuAdapter.getItemCount() - 1) - 1 == 0) {
                aiFilterMenuAdapter.X(false);
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("delete_template", "1");
        hashMap.put("delete_name", String.valueOf(this.e));
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007028", hashMap);
    }
}
