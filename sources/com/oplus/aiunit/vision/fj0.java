package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumSetSingleSelection.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.AlbumSetSingleSelection$getSelectedItemSpecifiedInfoAsync$2", f = "AlbumSetSingleSelection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAlbumSetSingleSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSingleSelection.kt\ncom/oplus/gallery/albumsetpage/selection/albums/AlbumSetSingleSelection$getSelectedItemSpecifiedInfoAsync$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1855#2,2:173\n*S KotlinDebug\n*F\n+ 1 AlbumSetSingleSelection.kt\ncom/oplus/gallery/albumsetpage/selection/albums/AlbumSetSingleSelection$getSelectedItemSpecifiedInfoAsync$2\n*L\n142#1:173,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fj0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
    final /* synthetic */ List<String> $infoKeys;
    int label;
    final /* synthetic */ ej0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fj0(ej0 ej0, List<String> list, Continuation<? super fj0> continuation) {
        super(2, continuation);
        this.this$0 = ej0;
        this.$infoKeys = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fj0(this.this$0, this.$infoKeys, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle = new Bundle();
            ej0 ej0 = this.this$0;
            List<String> list = this.$infoKeys;
            uln uln = ej0.b;
            if (uln != null) {
                fue b = fue.b(uln.getId());
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                Set mutableSetOf = SetsKt.mutableSetOf(b);
                int h = z1n.h(mutableSetOf);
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
                                bundle.putInt("key_image_count", mutableSetOf.size() - h);
                                break;
                            }
                        case 672195772:
                            if (!str.equals("key_olive_image_duration")) {
                                break;
                            } else {
                                bundle.putIntegerArrayList("key_olive_image_duration", z1n.g(mutableSetOf));
                                break;
                            }
                        case 1924025063:
                            if (!str.equals("key_olive_image_count")) {
                                break;
                            } else {
                                bundle.putInt("key_olive_image_count", z1n.f(mutableSetOf));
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
        return ((fj0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
