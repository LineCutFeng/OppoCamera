package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerViewModel.kt */
/* loaded from: classes8.dex */
public final class mg7 extends Lambda implements Function1<String, a<wmc>> {
    final /* synthetic */ Function1<Integer, Unit> $beforeUpdateCallback;
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ Function2<Integer, AlbumViewData, Unit> $contentCallback;
    final /* synthetic */ Function1<Integer, Unit> $countGotCallback;
    final /* synthetic */ int $maxReloadCount;
    final /* synthetic */ String $type;
    final /* synthetic */ AlbumViewData[] $viewDataArrays;
    final /* synthetic */ ExplorerViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mg7(String str, Bundle bundle, ExplorerViewModel explorerViewModel, int i, AlbumViewData[] albumViewDataArr, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super AlbumViewData, Unit> function2, Function1<? super Integer, Unit> function12) {
        super(1);
        this.$type = str;
        this.$bundle = bundle;
        this.this$0 = explorerViewModel;
        this.$maxReloadCount = i;
        this.$viewDataArrays = albumViewDataArr;
        this.$countGotCallback = function1;
        this.$contentCallback = function2;
        this.$beforeUpdateCallback = function12;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(ExplorerViewModel explorerViewModel, String str, int i, AlbumViewData[] albumViewDataArr, Function1 function1, Function2 function2, Function1 function12, a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(explorerViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "$type");
        Intrinsics.checkNotNullParameter(albumViewDataArr, "$viewDataArrays");
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        aVar.setPositiveOrder(explorerViewModel.isPositiveOrderFromSetting());
        explorerViewModel.F(aVar, str, "onContentChanged", i, albumViewDataArr, function1, function2, function12);
    }

    public final a<wmc> invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        a<wmc> d = y45.d(this.$bundle, this.$type);
        ExplorerViewModel explorerViewModel = this.this$0;
        lg7 lg7 = new o9e(this.$type, this.$maxReloadCount, this.$viewDataArrays, this.$countGotCallback, this.$contentCallback, this.$beforeUpdateCallback) { // from class: com.oplus.aiunit.vision.lg7
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ AlbumViewData[] d;
            public final /* synthetic */ Function1 e;
            public final /* synthetic */ Function2 f;
            public final /* synthetic */ Function1 g;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar, Uri uri) {
                mg7.invoke$lambda$1$lambda$0(ExplorerViewModel.this, this.b, this.c, this.d, this.e, this.f, this.g, aVar, uri);
            }
        };
        d.registerContentChangedListener(lg7);
        ConcurrentHashMap<a<wmc>, o9e> concurrentHashMap = explorerViewModel.l;
        Intrinsics.checkNotNull(d);
        concurrentHashMap.put(d, lg7);
        return d;
    }
}
