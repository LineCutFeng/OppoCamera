package com.oplus.gallery.videoeditorpage.video.business.transition;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.nqk;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.videoeditorpage.resource.data.TransitionResponseBean;
import com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorTransitionVM.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transition/EditorTransitionVM;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/TransitionItem;", "Lcom/oplus/gallery/videoeditorpage/resource/data/TransitionResponseBean;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorTransitionVM extends BaseResourceViewModel<TransitionItem, TransitionResponseBean> {
    public final TransitionResourceManager d;
    public final MutableLiveData<List<TransitionEntity>> e = new MutableLiveData<>(new ArrayList());
    public final MutableLiveData<TransitionEntity> f = new MutableLiveData<>();
    public final Lazy g = LazyKt.lazy(new b(this));
    public final Lazy h = LazyKt.lazy(new a(this));

    /* compiled from: EditorTransitionVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<C1046a> {
        final /* synthetic */ EditorTransitionVM this$0;

        /* compiled from: EditorTransitionVM.kt */
        @SourceDebugExtension({"SMAP\nEditorTransitionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTransitionVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/transition/EditorTransitionVM$onLoadDataListener$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1549#2:104\n1620#2,3:105\n*S KotlinDebug\n*F\n+ 1 EditorTransitionVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/transition/EditorTransitionVM$onLoadDataListener$2$1\n*L\n79#1:104\n79#1:105,3\n*E\n"})
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionVM$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1046a extends nqk<TransitionItem> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ EditorTransitionVM f15841a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1046a(EditorTransitionVM editorTransitionVM) {
                super(null, 1, null);
                this.f15841a = editorTransitionVM;
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onLoadRefresh(List<TransitionItem> list) {
                Intrinsics.checkNotNullParameter(list, "items");
                MutableLiveData<List<TransitionEntity>> mutableLiveData = this.f15841a.e;
                List<TransitionItem> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (TransitionItem transitionItem : list2) {
                    arrayList.add(transitionItem.toEntity());
                }
                mutableLiveData.postValue(CollectionsKt.toMutableList((Collection) arrayList));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorTransitionVM editorTransitionVM) {
            super(0);
            this.this$0 = editorTransitionVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C1046a invoke() {
            return new C1046a(this.this$0);
        }
    }

    /* compiled from: EditorTransitionVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ EditorTransitionVM this$0;

        /* compiled from: EditorTransitionVM.kt */
        /* loaded from: classes11.dex */
        public static final class a implements oae<TransitionItem> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ EditorTransitionVM f15842a;

            public a(EditorTransitionVM editorTransitionVM) {
                this.f15842a = editorTransitionVM;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.oplus.aiunit.vision.oae
            public final void onCancel(TransitionItem transitionItem) {
                TransitionItem transitionItem2 = transitionItem;
                Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new c(this.f15842a, transitionItem2, null), 2, null);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, java.lang.Object] */
            @Override // com.oplus.aiunit.vision.oae
            public final void onError(ErrorCode errorCode, TransitionItem transitionItem) {
                TransitionItem transitionItem2 = transitionItem;
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                if (transitionItem2 != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new d(this.f15842a, transitionItem2, null), 2, null);
                }
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.oplus.aiunit.vision.oae
            public final void onFinish(TransitionItem transitionItem) {
                TransitionItem transitionItem2 = transitionItem;
                Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new e(this.f15842a, transitionItem2, null), 2, null);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
            @Override // com.oplus.aiunit.vision.oae
            public final void onProgress(int i, TransitionItem transitionItem) {
                TransitionItem transitionItem2 = transitionItem;
                Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new f(this.f15842a, transitionItem2, null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorTransitionVM editorTransitionVM) {
            super(0);
            this.this$0 = editorTransitionVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTransitionVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.d = new TransitionResourceManager(application);
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.bv1' to match base method */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel
    public final bv1<TransitionItem> A() {
        return this.d;
    }

    public final void B(boolean z) {
        this.d.loadDefault(z, (a.C1046a) this.h.getValue(), (b.a) this.g.getValue());
    }
}
