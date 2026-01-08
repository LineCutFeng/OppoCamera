package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SelectionActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealCloudSyncSelect$1", f = "SelectionActivity.kt", i = {}, l = {406}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rrj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selectedItems;
    int label;
    final /* synthetic */ SelectionActivity this$0;

    /* compiled from: SelectionActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealCloudSyncSelect$1$1", f = "SelectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSelectionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionActivity.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionActivity$dealCloudSyncSelect$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,569:1\n1620#2,3:570\n*S KotlinDebug\n*F\n+ 1 SelectionActivity.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionActivity$dealCloudSyncSelect$1$1\n*L\n410#1:570,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<fue> $selectedItems;
        int label;
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionActivity selectionActivity, Set<fue> set, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = selectionActivity;
            this.$selectedItems = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$selectedItems, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ICloudSyncProxyDM c = e01.c();
                WeakReference<? extends Activity> weakReference = new WeakReference<>(this.this$0);
                Bundle extras = this.this$0.getIntent().getExtras();
                if (extras != null) {
                    str = extras.getString("add_in_album_client_groupId");
                } else {
                    str = null;
                }
                Set<fue> set = this.$selectedItems;
                ArrayList<String> arrayList = new ArrayList<>();
                for (fue fue : set) {
                    arrayList.add(fue.b.toString());
                }
                c.B(weakReference, str, arrayList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rrj(SelectionActivity selectionActivity, Set<fue> set, Continuation<? super rrj> continuation) {
        super(2, continuation);
        this.this$0 = selectionActivity;
        this.$selectedItems = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rrj(this.this$0, this.$selectedItems, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$selectedItems, null);
            this.label = 1;
            if (BuildersKt.withContext(b, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SelectionActivity selectionActivity = this.this$0;
        int i2 = SelectionActivity.H;
        selectionActivity.s0();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rrj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
