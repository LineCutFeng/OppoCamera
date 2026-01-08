package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$startPersonPetSelectionFragment$2$1$1", f = "PersonPetAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$startPersonPetSelectionFragment$2$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1110:1\n11065#2:1111\n11400#2,3:1112\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetAlbumSetFragment$startPersonPetSelectionFragment$2$1$1\n*L\n296#1:1111\n296#1:1112,3\n*E\n"})
/* loaded from: classes8.dex */
public final class nye extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String[] $stringPathList;
    int label;
    final /* synthetic */ PersonPetAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nye(String[] strArr, PersonPetAlbumSetFragment personPetAlbumSetFragment, Continuation<? super nye> continuation) {
        super(2, continuation);
        this.$stringPathList = strArr;
        this.this$0 = personPetAlbumSetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nye(this.$stringPathList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.$stringPathList;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(fue.b(str));
            }
            PersonPetAlbumSetFragment personPetAlbumSetFragment = this.this$0;
            int i = PersonPetAlbumSetFragment.Q0;
            personPetAlbumSetFragment.L4(arrayList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nye) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
