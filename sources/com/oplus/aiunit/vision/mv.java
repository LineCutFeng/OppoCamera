package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustVM.kt */
/* loaded from: classes11.dex */
public final class mv extends Lambda implements Function0<ArrayList<sl6>> {
    final /* synthetic */ AdjustVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mv(AdjustVM adjustVM) {
        super(0);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<sl6> invoke() {
        AdjustVM adjustVM = this.this$0;
        Lazy<String> lazy = AdjustVM.n;
        Application application = adjustVM.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.content.Context");
        int[] b = ResourceUtils.b(R$array.picture3d_editor_array_enhance_adjust_state_id_array, application);
        Intrinsics.checkNotNullExpressionValue(b, "getResourceIdArrays(...)");
        Application application2 = adjustVM.getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type android.content.Context");
        int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_enhance_adjust_state_icon_array, application2);
        Intrinsics.checkNotNullExpressionValue(b2, "getResourceIdArrays(...)");
        Application application3 = adjustVM.getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type android.content.Context");
        int[] b3 = ResourceUtils.b(R$array.picture3d_editor_array_enhance_adjust_state_text_array, application3);
        Intrinsics.checkNotNullExpressionValue(b3, "getResourceIdArrays(...)");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = b.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(Integer.valueOf(b[i]));
            arrayList2.add(Integer.valueOf(Integer.valueOf(b2[i2]).intValue()));
            arrayList3.add(Integer.valueOf(Integer.valueOf(b3[i2]).intValue()));
            i++;
            i2++;
        }
        return kw6.q(arrayList, arrayList2, arrayList3);
    }
}
