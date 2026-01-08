package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.net.Uri;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OutUriConvert.kt */
@SourceDebugExtension({"SMAP\nOutUriConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/PathsToClipDataConvert\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,184:1\n1855#2,2:185\n1855#2,2:189\n37#3,2:187\n*S KotlinDebug\n*F\n+ 1 OutUriConvert.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/PathsToClipDataConvert\n*L\n135#1:185,2\n143#1:189,2\n142#1:187,2\n*E\n"})
/* loaded from: classes8.dex */
public final class zue extends cme<Collection<? extends fue>, ClipData> {

    /* compiled from: OutUriConvert.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<ClipData.Item> $clipDataItems;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<ClipData.Item> list) {
            super(0);
            this.$clipDataItems = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$clipDataItems, new StringBuilder("convert: will return size:"));
        }
    }

    /* compiled from: OutUriConvert.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.PathsToClipDataConvert$convert$map$1", f = "OutUriConvert.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_EXP}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<fue, ? extends Uri>>, Object> {
        final /* synthetic */ Collection<fue> $original;
        int label;
        final /* synthetic */ zue this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zue zue, Collection<fue> collection, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = zue;
            this.$original = collection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$original, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zue zue = this.this$0;
                Collection<fue> collection = this.$original;
                this.label = 1;
                obj = zue.b(collection, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<fue, ? extends Uri>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zue(SelectionActivity selectionActivity, qqm qqm) {
        super(selectionActivity, qqm);
        Intrinsics.checkNotNullParameter(selectionActivity, "activity");
    }

    /* renamed from: c */
    public final ClipData convert(Collection<fue> collection) {
        if (collection == null) {
            return null;
        }
        ArrayList<ClipData.Item> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map map = (Map) BuildersKt__BuildersKt.runBlocking$default(null, new b(this, collection, null), 1, null);
        for (fue fue : collection) {
            qlc h = fwb.h(fue);
            if (h != null) {
                Uri uri = (Uri) map.get(fue);
                if (uri == null) {
                    uri = vlc.f(h);
                }
                arrayList.add(new ClipData.Item(uri));
                String H = h.H();
                Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                arrayList2.add(H);
            }
        }
        kg8.c("PathsToClipDataConvert", 3, new a(arrayList));
        ClipData clipData = new ClipData("Gallery Picker ClipData", (String[]) arrayList2.toArray(new String[0]), (ClipData.Item) CollectionsKt.removeFirstOrNull(arrayList));
        for (ClipData.Item item : arrayList) {
            clipData.addItem(item);
        }
        return clipData;
    }
}
