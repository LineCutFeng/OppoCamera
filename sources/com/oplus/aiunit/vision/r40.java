package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoBeautyManager.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoBeautyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoBeautyManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoBeautyManager$initIpuProcessor$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes10.dex */
public final class r40 extends Lambda implements Function2<List<FaceBeautyBean>, m9b, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ p40 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r40(p40 p40, Context context) {
        super(2);
        this.$this_run = p40;
        this.$context = context;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<FaceBeautyBean> list, m9b m9b) {
        invoke(list, m9b);
        return Unit.INSTANCE;
    }

    public final void invoke(List<FaceBeautyBean> list, m9b m9b) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(m9b, "data");
        this.$this_run.h = new ArrayList();
        List<FaceBeautyBean> list2 = this.$this_run.h;
        if (list2 != null) {
            list2.addAll(list);
        }
        p40 p40 = this.$this_run;
        Context context = this.$context;
        ArrayList<sl6> arrayList = p40.g;
        arrayList.clear();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sl6 A = gq1.A((FaceBeautyBean) obj, context);
            if (A != null) {
                arrayList.add(A);
            }
            i = i2;
        }
        p40 p402 = this.$this_run;
        if (p402.e == null) {
            p402.e = new p9b(p402.f8332a, m9b);
            Unit unit = Unit.INSTANCE;
        }
    }
}
