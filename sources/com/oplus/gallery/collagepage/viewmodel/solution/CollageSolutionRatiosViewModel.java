package com.oplus.gallery.collagepage.viewmodel.solution;

import com.oplus.aiunit.vision.cg4;
import com.oplus.aiunit.vision.pg4;
import com.oplus.aiunit.vision.y61;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.R$drawable;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageSolutionRatiosViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageSolutionRatiosViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionRatiosViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionRatiosViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n53#2:128\n55#2:132\n50#3:129\n55#3:131\n107#4:130\n1549#5:133\n1620#5,3:134\n*S KotlinDebug\n*F\n+ 1 CollageSolutionRatiosViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionRatiosViewModel\n*L\n99#1:128\n99#1:132\n99#1:129\n99#1:131\n99#1:130\n111#1:133\n111#1:134,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageSolutionRatiosViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f13889a;
    public final List<cg4> b;
    public final MutableStateFlow<List<cg4>> c;
    public final MutableStateFlow<cg4> d;
    public final CollageSolutionRatiosViewModel$special$$inlined$map$1 e;

    public CollageSolutionRatiosViewModel(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f13889a = collageViewModel;
        List<cg4> listOf = CollectionsKt.listOf((Object[]) new cg4[]{new cg4(R$drawable.collage_ratio_selector_3_4, true, new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_3_4, 3, 4), new pg4(R$dimen.collage_ratio_3_4_solution_width, R$dimen.collage_ratio_3_4_solution_height)), new cg4(R$drawable.collage_ratio_selector_1_1, false, new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_1_1, 1, 1), new pg4(R$dimen.collage_ratio_1_1_solution_width, R$dimen.collage_ratio_1_1_solution_height)), new cg4(R$drawable.collage_ratio_selector_4_3, false, new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_4_3, 4, 3), new pg4(R$dimen.collage_ratio_4_3_solution_width, R$dimen.collage_ratio_4_3_solution_height)), new cg4(R$drawable.collage_ratio_selector_2_3, false, new y61.a("2:3", 2, 3), new pg4(R$dimen.collage_ratio_2_3_solution_width, R$dimen.collage_ratio_2_3_solution_height)), new cg4(R$drawable.collage_ratio_selector_3_2, false, new y61.a("3:2", 3, 2), new pg4(R$dimen.collage_ratio_3_2_solution_width, R$dimen.collage_ratio_3_2_solution_height)), new cg4(R$drawable.collage_ratio_selector_16_9, false, new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_16_9, 16, 9), new pg4(R$dimen.collage_ratio_16_9_solution_width, R$dimen.collage_ratio_16_9_solution_height)), new cg4(R$drawable.collage_ratio_selector_9_16, false, new y61.a(VideoUtils.STRING_VIDEO_ASPECT_RATIO_9_16, 9, 16), new pg4(R$dimen.collage_ratio_9_16_solution_width, R$dimen.collage_ratio_9_16_solution_height)), new cg4(R$drawable.collage_ratio_selector_3_5, false, new y61.a("3:5", 3, 5), new pg4(R$dimen.collage_ratio_3_5_solution_width, R$dimen.collage_ratio_3_5_solution_height))});
        this.b = listOf;
        this.c = StateFlowKt.MutableStateFlow(listOf);
        this.d = StateFlowKt.MutableStateFlow(CollectionsKt.first((List<? extends Object>) listOf));
        this.e = new CollageSolutionRatiosViewModel$special$$inlined$map$1(collageViewModel.M().b);
    }
}
