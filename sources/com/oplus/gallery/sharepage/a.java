package com.oplus.gallery.sharepage;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mhc;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.owj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SendMediaFragment.kt */
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$initializeViewModel$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1154:1\n1#2:1155\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
    final /* synthetic */ SendMediaFragment this$0;

    /* compiled from: SendMediaFragment.kt */
    /* renamed from: com.oplus.gallery.sharepage.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1002a extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<qlc, vbb>.a $activeDataInfo;
        final /* synthetic */ Integer $lastTotalCount;
        final /* synthetic */ int $totalCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1002a(int i, Integer num, ListViewModel<qlc, vbb>.a aVar) {
            super(0);
            this.$totalCount = i;
            this.$lastTotalCount = num;
            this.$activeDataInfo = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initializeViewModel. totalCount Changed.new=" + this.$totalCount + ",old=" + this.$lastTotalCount + ",differ=" + this.$activeDataInfo.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SendMediaFragment sendMediaFragment) {
        super(1);
        this.this$0 = sendMediaFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ListViewModel<qlc, vbb>.a aVar) {
        ShareGalleryAdapter.d dVar;
        ShareGalleryAdapter.d dVar2;
        ShareGalleryAdapter shareGalleryAdapter = this.this$0.F;
        Integer valueOf = (shareGalleryAdapter == null || (dVar2 = shareGalleryAdapter.r) == null) ? null : Integer.valueOf(dVar2.f15469a);
        int totalSize = this.this$0.M2().getTotalSize();
        kg8.i("SendMediaFragment", new C1002a(totalSize, valueOf, aVar), 2);
        boolean z = (totalSize == 0 || valueOf == null || valueOf.intValue() != totalSize) && mhc.e(aVar.b);
        SendMediaFragment sendMediaFragment = this.this$0;
        ShareGalleryAdapter shareGalleryAdapter2 = sendMediaFragment.F;
        if (!(shareGalleryAdapter2 == null || (dVar = shareGalleryAdapter2.r) == null)) {
            int totalSize2 = sendMediaFragment.M2().getTotalSize();
            IntRange e = this.this$0.M2().v.j.e();
            ArrayList arrayList = new ArrayList();
            CollectionsKt.addAll(arrayList, aVar.f13734a);
            Unit unit = Unit.INSTANCE;
            int i = this.this$0.M2().v.n;
            Intrinsics.checkNotNullParameter(e, "activeRange");
            Intrinsics.checkNotNullParameter(arrayList, "activeData");
            dVar.f15469a = totalSize2;
            dVar.b = e;
            dVar.c = arrayList;
            dVar.d = i;
        }
        if (z) {
            ShareGalleryAdapter shareGalleryAdapter3 = this.this$0.F;
            if (shareGalleryAdapter3 != null) {
                shareGalleryAdapter3.notifyDataSetChanged();
                return;
            }
            return;
        }
        SectionDiffer<qlc> sectionDiffer = aVar.b;
        if (sectionDiffer != null) {
            SendMediaFragment sendMediaFragment2 = this.this$0;
            sendMediaFragment2.Q2();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment2), tfj.f(Dispatchers.INSTANCE), null, new owj(sendMediaFragment2, false, true, null, null), 2, null);
            Set<fue> selectedItems = sendMediaFragment2.M2().getSelectedItems();
            OneTouchShareController oneTouchShareController = sendMediaFragment2.W;
            if (oneTouchShareController != null) {
                oneTouchShareController.j(selectedItems);
            }
            mj5 mj5 = sendMediaFragment2.Z;
            if (mj5 != null) {
                sectionDiffer.b(mj5);
            }
        }
        ShareGalleryAdapter shareGalleryAdapter4 = this.this$0.F;
        if (shareGalleryAdapter4 != null) {
            shareGalleryAdapter4.B();
        }
    }
}
