package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$getSelectedItemSpecifiedInfoAsync$2", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$getSelectedItemSpecifiedInfoAsync$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1811:1\n1855#2,2:1812\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$getSelectedItemSpecifiedInfoAsync$2\n*L\n1161#1:1812,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lgm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
    final /* synthetic */ List<String> $infoKeys;
    int label;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lgm(TimelineViewModel timelineViewModel, List<String> list, Continuation<? super lgm> continuation) {
        super(2, continuation);
        this.this$0 = timelineViewModel;
        this.$infoKeys = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lgm(this.this$0, this.$infoKeys, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle = new Bundle();
            TimelineViewModel timelineViewModel = this.this$0;
            List<String> list = this.$infoKeys;
            Set<fue> p = timelineViewModel.getSelectionModel().p(false);
            if (p != null) {
                int h = z1n.h(p);
                for (String str : list) {
                    switch (str.hashCode()) {
                        case -1815894421:
                            if (!str.equals("key_video_count")) {
                                break;
                            } else {
                                bundle.putInt("key_video_count", h);
                                break;
                            }
                        case -683470005:
                            if (!str.equals("key_image_count")) {
                                break;
                            } else {
                                bundle.putInt("key_image_count", p.size() - h);
                                break;
                            }
                        case 672195772:
                            if (!str.equals("key_olive_image_duration")) {
                                break;
                            } else {
                                bundle.putIntegerArrayList("key_olive_image_duration", z1n.g(p));
                                break;
                            }
                        case 1924025063:
                            if (!str.equals("key_olive_image_count")) {
                                break;
                            } else {
                                bundle.putInt("key_olive_image_count", z1n.f(p));
                                break;
                            }
                    }
                }
            }
            return bundle;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
        return ((lgm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
