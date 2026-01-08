package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumSetSingleSelection.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSingleSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSingleSelection.kt\ncom/oplus/gallery/albumsetpage/selection/albums/AlbumSetSingleSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* loaded from: classes8.dex */
public final class ej0 implements nrj {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f3705a;
    public uln b;

    /* compiled from: AlbumSetSingleSelection.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.AlbumSetSingleSelection$getSelectedItemSpecifiedInfo$1", f = "AlbumSetSingleSelection.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Bundle, Unit> $handleFun;
        final /* synthetic */ List<String> $infoKeys;
        int label;
        final /* synthetic */ ej0 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ej0 ej0, List<String> list, Function1<? super Bundle, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = ej0;
            this.$infoKeys = list;
            this.$handleFun = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$infoKeys, this.$handleFun, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ej0 ej0 = this.this$0;
                List<String> list = this.$infoKeys;
                this.label = 1;
                ej0.getClass();
                obj = BuildersKt.withContext(tfj.b(Dispatchers.INSTANCE), new fj0(ej0, list, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$handleFun.invoke((Bundle) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ej0() {
        this(y41.f12395a);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final int enterSelectionMode() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final int getSelectedItemCount() {
        if (this.b != null) {
            return 1;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void getSelectedItemImageAndVideoCount(Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count"}), function1);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void getSelectedItemSpecifiedInfo(List<String> list, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "infoKeys");
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f3705a, tfj.i(Dispatchers.INSTANCE), null, new a(this, list, function1, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final Set<fue> getSelectedItems() {
        Set<fue> mutableSetOf;
        uln uln = this.b;
        if (uln == null || (mutableSetOf = SetsKt.mutableSetOf(fue.b(uln.getId()))) == null) {
            return SetsKt.emptySet();
        }
        return mutableSetOf;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean isItemSelected(int i) {
        uln uln = this.b;
        boolean z = false;
        if (uln != null && uln.getPosition() == i) {
            z = true;
        }
        return !z;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i, boolean z) {
        throw new UnsupportedOperationException("SingleSelection not support selectItem,pls call selectItem(Path)");
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        throw new UnsupportedOperationException("SingleSelection not support selectItems,pls call selectItem(Path)");
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void submitSelection(Function1<? super Set<fue>, Unit> function1) {
        Set set;
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        kg8.b("SingleSelection", 3, "selectionManager, submit");
        uln uln = this.b;
        if (uln == null || (set = SetsKt.mutableSetOf(fue.b(uln.getId()))) == null) {
            set = SetsKt.emptySet();
        }
        function1.invoke(set);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean toggleItemSelection(int i) {
        return isItemSelected(i);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean unselectItem(int i, boolean z) {
        Set mutableSetOf = SetsKt.mutableSetOf(Integer.valueOf(i));
        uln uln = this.b;
        if (uln != null) {
            if (!mutableSetOf.contains(Integer.valueOf(uln.getPosition()))) {
                uln = null;
            }
            if (uln != null) {
                this.b = null;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        uln uln = this.b;
        if (uln == null) {
            return false;
        }
        if (!set.contains(Integer.valueOf(uln.getPosition()))) {
            uln = null;
        }
        if (uln == null) {
            return false;
        }
        this.b = null;
        return false;
    }

    public ej0(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "lifecycleScope");
        this.f3705a = coroutineScope;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final void exitSelectionMode() {
    }
}
