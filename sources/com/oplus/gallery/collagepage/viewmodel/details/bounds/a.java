package com.oplus.gallery.collagepage.viewmodel.details.bounds;

import android.app.Application;
import com.oplus.aiunit.vision.a84;
import com.oplus.aiunit.vision.oj1;
import com.oplus.gallery.collagepage.R$array;
import com.oplus.gallery.collagepage.R$color;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageDetailsMenuBoundsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$1$1$2$1", f = "CollageDetailsMenuBoundsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageViewModel.FragmentState $it;
    int label;
    final /* synthetic */ CollageDetailsMenuBoundsViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, CollageViewModel.FragmentState fragmentState, Continuation<? super a> continuation) {
        super(2, continuation);
        this.this$0 = collageDetailsMenuBoundsViewModel;
        this.$it = fragmentState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = this.this$0;
            Application application = collageDetailsMenuBoundsViewModel.f13873a.getApplication();
            CollageViewModel.FragmentState fragmentState = this.$it;
            CollageDetailsMenuBoundsViewModel.c cVar = collageDetailsMenuBoundsViewModel.e;
            if (cVar != null) {
                collageDetailsMenuBoundsViewModel.c.setValue(cVar);
                collageDetailsMenuBoundsViewModel.d.setValue(cVar);
            } else {
                ArrayList arrayList = new ArrayList();
                int[] b = ResourceUtils.b(R$array.collage_details_menu_color_id_array, application);
                int[] b2 = ResourceUtils.b(R$array.collage_details_menu_icon_id_array, application);
                Intrinsics.checkNotNull(b);
                int length = b.length;
                boolean z = false;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    arrayList.add(new oj1(application.getColor(b[i2]), b2[i3]));
                    i2++;
                    i3++;
                }
                if (fragmentState == CollageViewModel.FragmentState.DETAILS_MENU) {
                    z = true;
                }
                a84 a84 = new a84(arrayList, application.getColor(R$color.collage_details_menu_color_list_item_white));
                List<CollageDetailsMenuBoundsViewModel.b> list = collageDetailsMenuBoundsViewModel.b;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (CollageDetailsMenuBoundsViewModel.b bVar : list) {
                    if (z) {
                        i = bVar.f13877a.getDefaultProgressInDetail();
                    } else {
                        i = bVar.f13877a.getDefaultProgress();
                    }
                    arrayList2.add(CollageDetailsMenuBoundsViewModel.b.a(bVar, i));
                }
                CollageDetailsMenuBoundsViewModel.c cVar2 = new CollageDetailsMenuBoundsViewModel.c(a84, new b(arrayList2));
                collageDetailsMenuBoundsViewModel.c.setValue(cVar2);
                collageDetailsMenuBoundsViewModel.d.setValue(cVar2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
