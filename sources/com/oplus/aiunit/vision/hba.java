package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IGifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public interface hba<ResData> {
    void a(Function1 function1, boolean z);

    void b(OperateMode operateMode, List<? extends ResData> list, Integer num, Function1<? super List<? extends ResData>, Unit> function1);

    void c(OperateMode operateMode, PlayOrder playOrder, GifSynthesisViewModel.t tVar);

    void clear();

    void d(OperateMode operateMode, ClipRatio clipRatio, GifSynthesisViewModel.r rVar);

    void e(OperateMode operateMode, float f, GifSynthesisViewModel.s sVar);
}
