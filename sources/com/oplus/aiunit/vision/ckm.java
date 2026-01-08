package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ewi;
import com.oplus.gallery.videoeditorpage.R$string;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TopActionbarSection.kt */
@SourceDebugExtension({"SMAP\nTopActionbarSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopActionbarSection.kt\ncom/oplus/gallery/videoeditorpage/video/section/TopActionbarSection$videoFpsList$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,598:1\n1#2:599\n*E\n"})
/* loaded from: classes11.dex */
public final class ckm extends Lambda implements Function0<ArrayList<ewi.a>> {
    final /* synthetic */ ch6 $editorEngine;
    final /* synthetic */ ojm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ckm(ch6 ch6, ojm ojm) {
        super(0);
        this.$editorEngine = ch6;
        this.this$0 = ojm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<ewi.a> invoke() {
        int i;
        Float valueOf = Float.valueOf(this.$editorEngine.t().getNodeFps());
        int i2 = 1;
        if (!(valueOf.floatValue() > 0.0f)) {
            valueOf = null;
        }
        int floatValue = valueOf != null ? (int) valueOf.floatValue() : 30;
        fin fin = (fin) this.this$0.r.getValue();
        String[] strArr = ewi.f3872a;
        Intrinsics.checkNotNullParameter(fin, "spec");
        float f = fin.c;
        if (120.0f <= f) {
            i2 = 6;
        } else if (90.0f <= f) {
            i2 = 5;
        } else if (60.0f <= f) {
            i2 = 4;
        } else if (50.0f <= f) {
            i2 = 3;
        } else if (30.0f <= f || 24.0f > f) {
            i2 = 2;
        }
        ArrayList<ewi.a> arrayList = new ArrayList<>();
        for (int i3 = 0; i3 < i2; i3++) {
            StringBuilder sb = new StringBuilder();
            int[] iArr = ewi.c;
            String a2 = cic.a(sb, iArr[i3], " fps");
            int i4 = iArr[i3];
            if (i4 < floatValue) {
                i = R$string.videoeditor_save_video_tips_fps_lower;
            } else {
                i = R$string.videoeditor_save_video_tips_fps_higher;
            }
            arrayList.add(new ewi.a(i3, a2, i4, i));
        }
        kg8.c("ResolutionUtil", 3, new hwi(fin, i2));
        return arrayList;
    }
}
