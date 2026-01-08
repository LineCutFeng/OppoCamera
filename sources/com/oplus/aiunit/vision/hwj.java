package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.SendMediaFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SendMediaFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$setUpFocusPosition$2", f = "SendMediaFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$setUpFocusPosition$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1154:1\n1549#2:1155\n1620#2,3:1156\n766#2:1159\n857#2,2:1160\n*S KotlinDebug\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$setUpFocusPosition$2\n*L\n708#1:1155\n708#1:1156,3\n709#1:1159\n709#1:1160,2\n*E\n"})
/* loaded from: classes10.dex */
public final class hwj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ a<qlc> $albumModel;
    final /* synthetic */ Function1<Integer, Unit> $setFocus;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SendMediaFragment this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwj(SendMediaFragment sendMediaFragment, a<qlc> aVar, Function1<? super Integer, Unit> function1, Continuation<? super hwj> continuation) {
        super(2, continuation);
        this.this$0 = sendMediaFragment;
        this.$albumModel = aVar;
        this.$setFocus = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        hwj hwj = new hwj(this.this$0, this.$albumModel, this.$setFocus, continuation);
        hwj.L$0 = obj;
        return hwj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        boolean z;
        fue fue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            GalleryShareDialog galleryShareDialog = this.this$0.E;
            int i = 0;
            if (galleryShareDialog == null || (fue = galleryShareDialog.z) == null) {
                unit = null;
            } else {
                this.$setFocus.invoke(Boxing.boxInt(this.$albumModel.getIndexOfItem(fue, 0)));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                a<qlc> aVar = this.$albumModel;
                SendMediaFragment sendMediaFragment = this.this$0;
                Function1<Integer, Unit> function1 = this.$setFocus;
                List<fue> allPath = aVar.getAllPath();
                Set<fue> selectedItems = sendMediaFragment.M2().getSelectedItems();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedItems, 10));
                for (fue fue2 : selectedItems) {
                    arrayList.add(Boxing.boxInt(allPath.indexOf(fue2)));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) next).intValue() != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList2.add(next);
                    }
                }
                List sorted = CollectionsKt.sorted(arrayList2);
                if (sendMediaFragment.M2().isPositiveOrderFromSetting()) {
                    Integer num = (Integer) CollectionsKt.lastOrNull((List<? extends Object>) sorted);
                    i = num != null ? num.intValue() : sendMediaFragment.M2().getTotalSize() - 1;
                } else {
                    Integer num2 = (Integer) CollectionsKt.firstOrNull((List<? extends Object>) sorted);
                    if (num2 != null) {
                        i = num2.intValue();
                    }
                }
                function1.invoke(Boxing.boxInt(i));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hwj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
