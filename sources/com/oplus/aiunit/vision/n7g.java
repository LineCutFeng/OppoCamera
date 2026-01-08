package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ys9;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class n7g extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hdrImageSwitchState;
    final /* synthetic */ boolean $isBrightEnable;
    final /* synthetic */ boolean $isFocusSupportHdrImage;
    final /* synthetic */ boolean $isNeverRemind;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7g(x6g x6g, boolean z, boolean z2, boolean z3, qlc qlc, boolean z4) {
        super(0);
        this.this$0 = x6g;
        this.$isBrightEnable = z;
        this.$hdrImageSwitchState = z2;
        this.$isNeverRemind = z3;
        this.$mediaItem = qlc;
        this.$isFocusSupportHdrImage = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("brightenState:");
        sb.append(this.this$0.c.C().j());
        sb.append(",SUPPORT_NOTIFY_BRIGHTNESS_SCALE:");
        Lazy<Boolean> lazy = ys9.f;
        sb.append(ys9.b.a());
        sb.append(",isSupportHdrImagePresent:");
        sb.append(this.this$0.c.C().r());
        sb.append("，isBrightEnable:");
        sb.append(this.$isBrightEnable);
        sb.append(",switch:");
        sb.append(this.$hdrImageSwitchState);
        sb.append(", isNeverRemind:");
        sb.append(this.$isNeverRemind);
        sb.append(",isHdrImageResource:");
        x6g x6g = this.this$0;
        qlc qlc = this.$mediaItem;
        VideoEditSpecHelper videoEditSpecHelper = x6g.z;
        x6g.getClass();
        sb.append(x6g.A(qlc));
        sb.append(",isFocusSupportHdrImage:");
        sb.append(this.$isFocusSupportHdrImage);
        return sb.toString();
    }
}
