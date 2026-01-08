package com.oplus.gallery.photopager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.axk;
import com.oplus.aiunit.vision.e8d;
import com.oplus.aiunit.vision.tfg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* compiled from: SlotHolder.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photopager/PhotoItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/oplus/aiunit/vision/axk;", "photopager_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ClickableViewAccessibility"})
/* loaded from: classes10.dex */
public class PhotoItemHolder extends RecyclerView.ViewHolder implements axk {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15176a;
    public final ViewGroup b;
    public final tfg c = null;
    public final boolean d = false;
    public d e;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoItemHolder(android.content.Context r4) {
        /*
            r3 = this;
            com.oplus.aiunit.vision.n5n r0 = new com.oplus.aiunit.vision.n5n
            r0.<init>(r4)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r0.setLayoutParams(r1)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "decorItemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r3.<init>(r0)
            r3.f15176a = r4
            r3.b = r0
            r4 = 0
            r3.c = r4
            r4 = 0
            r3.d = r4
            com.oplus.aiunit.vision.fv5 r4 = new com.oplus.aiunit.vision.fv5
            r1 = 1
            r4.<init>(r3, r1)
            r0.setOnTouchListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.PhotoItemHolder.<init>(android.content.Context):void");
    }

    @Override // com.oplus.aiunit.vision.axk
    public final void A(d dVar) {
        boolean z;
        boolean z2;
        if (!Intrinsics.areEqual(this.e, dVar)) {
            d dVar2 = this.e;
            tfg tfg = e8d.f3580a;
            String str = null;
            boolean z3 = true;
            ViewGroup viewGroup = this.b;
            if (dVar2 != null) {
                viewGroup.removeView(dVar2.f());
                dVar2.p(null);
                dVar2.s(tfg);
                z = true;
            } else {
                z = false;
            }
            this.e = dVar;
            if (dVar != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(dVar.f(), new ViewGroup.LayoutParams(-2, -2));
                dVar.p(viewGroup);
                tfg tfg2 = this.c;
                if (tfg2 != null) {
                    tfg = tfg2;
                }
                dVar.s(tfg);
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && !z) {
                z3 = false;
            }
            if (z3) {
                this.itemView.requestLayout();
            }
            if (this.d) {
                TextView textView = new TextView(this.f15176a);
                textView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                textView.setTextColor(-1);
                textView.setTextSize(18.0f);
                textView.setAlpha(0.5f);
                textView.setPadding(30, 15, 30, 15);
                textView.setTextAlignment(5);
                textView.setGravity(16);
                StringBuilder sb = new StringBuilder("\n\n\n\nslot: ");
                sb.append(getAdapterPosition());
                sb.append(" , holder: ");
                if (dVar != null) {
                    str = dVar.h();
                }
                sb.append(str);
                sb.append(",\nparent: 0x");
                String num = Integer.toString(viewGroup.hashCode(), CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(num, "toString(this, checkRadix(radix))");
                sb.append(num);
                textView.setText(sb.toString());
                viewGroup.addView(textView, -1, 600);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.axk
    public final d k() {
        return this.e;
    }
}
