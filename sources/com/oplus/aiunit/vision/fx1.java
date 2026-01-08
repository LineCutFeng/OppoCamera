package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.business_lib.ui.fragment.SidePaneAnimationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTimeNodeFragment.kt */
@SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$initSidePaneAccessor$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2057:1\n1#2:2058\n*E\n"})
/* loaded from: classes8.dex */
public final class fx1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 100L;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx1(BaseTimeNodeFragment baseTimeNodeFragment) {
        super(0);
        this.this$0 = baseTimeNodeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
        int i = BaseTimeNodeFragment.R0;
        fma Z2 = baseTimeNodeFragment.Z2();
        if (Z2 == null) {
            return null;
        }
        if (!this.this$0.g3()) {
            Z2 = null;
        }
        if (Z2 == null) {
            return null;
        }
        BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
        new SidePaneAnimationController(baseTimeNodeFragment2, baseTimeNodeFragment2.P3(), Z2);
        View view = baseTimeNodeFragment2.v;
        if (view == null) {
            return null;
        }
        new PageLayoutDisabledAdjust(baseTimeNodeFragment2, Z2, a.INSTANCE).v(view);
        return Unit.INSTANCE;
    }
}
