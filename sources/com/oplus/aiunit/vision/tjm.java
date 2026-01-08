package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.ewi;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class tjm implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ojm f10386a;
    public final /* synthetic */ ch6 b;

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromUser;
        final /* synthetic */ int $progress;
        final /* synthetic */ ojm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, ojm ojm, boolean z) {
            super(0);
            this.$progress = i;
            this.this$0 = ojm;
            this.$isFromUser = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onProgressChanged] progress: " + this.$progress + ", resolutionListSize: " + this.this$0.l().size() + ", isFromUser: " + this.$isFromUser;
        }
    }

    public tjm(ch6 ch6, ojm ojm) {
        this.f10386a = ojm;
        this.b = ch6;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
        ojm ojm = this.f10386a;
        kg8.c("TopActionbarSection", 3, new a(i, ojm, z));
        if (i < ojm.l().size()) {
            ewi.b bVar = ojm.l().get(i);
            ojm.i = bVar.b;
            this.b.t().setNodeResolution(ojm.i);
            String n = ojm.n(bVar.d);
            brj brj = ojm.p;
            brj.getClass();
            Intrinsics.checkNotNullParameter(n, "description");
            Object value = brj.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SuitableSizeG2TextView) value).setText(n);
            ojm.t();
            ojm.q();
            ojm.r();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
    }
}
