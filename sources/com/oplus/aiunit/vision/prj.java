package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SelectionActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealActionGetContent$1", f = "SelectionActivity.kt", i = {0}, l = {421}, m = "invokeSuspend", n = {"rtnIntent"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class prj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectInputData $selectInputData;
    final /* synthetic */ Set<fue> $selectedItems;
    Object L$0;
    int label;
    final /* synthetic */ SelectionActivity this$0;

    /* compiled from: SelectionActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealActionGetContent$1$1", f = "SelectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSelectionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionActivity.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionActivity$dealActionGetContent$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,569:1\n1620#2,3:570\n*S KotlinDebug\n*F\n+ 1 SelectionActivity.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionActivity$dealActionGetContent$1$1\n*L\n433#1:570,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ Intent $rtnIntent;
        final /* synthetic */ SelectInputData $selectInputData;
        final /* synthetic */ Set<fue> $selectedItems;
        int label;
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionActivity selectionActivity, SelectInputData selectInputData, Set<fue> set, Intent intent, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = selectionActivity;
            this.$selectInputData = selectInputData;
            this.$selectedItems = set;
            this.$rtnIntent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$selectInputData, this.$selectedItems, this.$rtnIntent, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke(coroutineScope, (Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<String> arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectionActivity selectionActivity = this.this$0;
                qqm qqm = new qqm(selectionActivity, selectionActivity.O(), TransformMode.APP_CACHE);
                if (this.$selectInputData.getSelectMulti()) {
                    Uri uri = null;
                    ArrayList arrayList2 = null;
                    if (Intrinsics.areEqual(CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME, this.this$0.getCallingPackage())) {
                        Pair b = new ave().convert(this.$selectedItems);
                        Intent intent = this.$rtnIntent;
                        if (b != null) {
                            arrayList = (ArrayList) b.getFirst();
                        } else {
                            arrayList = null;
                        }
                        intent.putStringArrayListExtra("media-file-list", arrayList);
                        Intent intent2 = this.$rtnIntent;
                        if (b != null) {
                            arrayList2 = (ArrayList) b.getSecond();
                        }
                        intent2.putExtra("media-uri-list", arrayList2);
                        Intent intent3 = this.$rtnIntent;
                        Set<fue> set = this.$selectedItems;
                        ArrayList<Integer> arrayList3 = new ArrayList<>();
                        for (fue fue : set) {
                            String str = fue.b;
                            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                            arrayList3.add(Boxing.boxInt(Integer.parseInt(str)));
                        }
                        Intent putIntegerArrayListExtra = intent3.putIntegerArrayListExtra("media-id-list", arrayList3);
                        Intrinsics.checkNotNull(putIntegerArrayListExtra);
                        return putIntegerArrayListExtra;
                    }
                    ClipData c = new zue(this.this$0, qqm).convert(this.$selectedItems);
                    boolean z = true;
                    if (this.$selectedItems.size() == 1) {
                        if (c == null || c.getItemCount() != 1) {
                            z = false;
                        }
                        if (z) {
                            Intent intent4 = this.$rtnIntent;
                            ClipData.Item itemAt = c.getItemAt(0);
                            if (itemAt != null) {
                                uri = itemAt.getUri();
                            }
                            intent4.setData(uri);
                        }
                    }
                    this.$rtnIntent.setClipData(c);
                    return Unit.INSTANCE;
                }
                this.$rtnIntent.setData(new vue(this.this$0, qqm).convert((fue) CollectionsKt.last(this.$selectedItems)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public prj(SelectionActivity selectionActivity, SelectInputData selectInputData, Set<fue> set, Continuation<? super prj> continuation) {
        super(2, continuation);
        this.this$0 = selectionActivity;
        this.$selectInputData = selectInputData;
        this.$selectedItems = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new prj(this.this$0, this.$selectInputData, this.$selectedItems, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Intent addFlags = new Intent().addFlags(1);
            Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
            CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$selectInputData, this.$selectedItems, addFlags, null);
            this.L$0 = addFlags;
            this.label = 1;
            if (BuildersKt.withContext(b, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intent = addFlags;
        } else if (i == 1) {
            intent = (Intent) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kg8.e("SelectionActivity", "save result is " + intent, null);
        this.this$0.setResult(-1, intent);
        this.this$0.s0();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((prj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
