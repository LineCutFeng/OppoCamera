package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumListViewModel.kt */
/* loaded from: classes10.dex */
public final class zek extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ Function2<Integer, String, Unit> $errorCallback;
    final /* synthetic */ Function1<List<SharedAlbumResponse>, Unit> $successCallback;
    final /* synthetic */ afk this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse>, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zek(afk afk, Function1<? super List<SharedAlbumResponse>, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        super(2);
        this.this$0 = afk;
        this.$successCallback = function1;
        this.$errorCallback = function2;
    }

    public final void invoke(int i, String str) {
        kg8.o("SharedAlbumReloadTask", dl2.a("reload fail: code = ", i, ", msg = ", str), null);
        if (this.this$0.d()) {
            Function1<List<SharedAlbumResponse>, Unit> function1 = this.$successCallback;
            this.this$0.b.getClass();
            function1.invoke(mdk.e());
            this.this$0.e = true;
            return;
        }
        this.$errorCallback.invoke(Integer.valueOf(i), str);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }
}
