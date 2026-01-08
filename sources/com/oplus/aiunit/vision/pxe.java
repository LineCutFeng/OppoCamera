package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PersonAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class pxe extends lm0 {
    public final Lazy r;

    /* compiled from: PersonAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ColorDrawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorDrawable invoke() {
            return rmn.c(this.$context);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pxe(Context context, ina ina, Function0<Boolean> function0, Function0<Boolean> function02) {
        super(context, false, ina, function0, function02, 0, 34);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
        this.r = LazyKt.lazy(new a(context));
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        boolean z;
        Bundle supportedAbilities;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.e(baseListViewHolder, i, albumViewData);
        View i2 = i();
        TextView textView = this.m;
        TextView textView2 = this.n;
        boolean b = rmn.b(h());
        SlotView slotView = this.l;
        boolean z2 = false;
        if (slotView != null) {
            z = slotView.isChecked();
        } else {
            z = false;
        }
        if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
            z2 = supportedAbilities.getBoolean("isOtherPersonAlbumSet", false);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msl(textView, true, textView2, !z2, z, b, i2, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.base_person_albumset_item, viewGroup, false);
        this.l = (SlotView) inflate.findViewById(R$id.base_album_set_item);
        this.m = (TextView) inflate.findViewById(R$id.albumset_title);
        this.n = (TextView) inflate.findViewById(R$id.albumset_detail);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.l, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        if (r0 == false) goto L_0x002e;
     */
    @Override // com.oplus.aiunit.vision.bob
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l() {
        /*
            r4 = this;
            android.view.View r0 = r4.i()
            java.lang.Object r0 = r0.getTag()
            boolean r1 = r0 instanceof com.oplus.gallery.basebiz.uikit.AlbumViewData
            r2 = 0
            if (r1 == 0) goto L_0x0010
            com.oplus.gallery.basebiz.uikit.AlbumViewData r0 = (com.oplus.gallery.basebiz.uikit.AlbumViewData) r0
            goto L_0x0011
        L_0x0010:
            r0 = r2
        L_0x0011:
            if (r0 == 0) goto L_0x0049
            int r1 = r4.h()
            boolean r1 = com.oplus.aiunit.vision.rmn.b(r1)
            if (r1 == 0) goto L_0x002e
            android.os.Bundle r0 = r0.getSupportedAbilities()
            r1 = 0
            if (r0 == 0) goto L_0x002b
            java.lang.String r3 = "isOtherPersonAlbumSet"
            boolean r0 = r0.getBoolean(r3, r1)
            goto L_0x002c
        L_0x002b:
            r0 = r1
        L_0x002c:
            if (r0 != 0) goto L_0x002f
        L_0x002e:
            r1 = 1
        L_0x002f:
            android.view.View r0 = r4.i()
            r0.setEnabled(r1)
            android.view.View r0 = r4.i()
            if (r1 == 0) goto L_0x003d
            goto L_0x0046
        L_0x003d:
            kotlin.Lazy r4 = r4.r
            java.lang.Object r4 = r4.getValue()
            r2 = r4
            android.graphics.drawable.ColorDrawable r2 = (android.graphics.drawable.ColorDrawable) r2
        L_0x0046:
            r0.setForeground(r2)
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pxe.l():void");
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: v */
    public final bob<AlbumViewData> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new pxe(context, this.f, this.h, this.i);
    }
}
