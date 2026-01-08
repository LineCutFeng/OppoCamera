package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetReloadTask.kt */
/* loaded from: classes8.dex */
public abstract class bj0 extends BaseReloadTask<wmc, AlbumViewData> {

    /* compiled from: AlbumSetReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $startLoadingIndex;
        final /* synthetic */ bj0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bj0 bj0, int i) {
            super(0);
            this.this$0 = bj0;
            this.$startLoadingIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadingReloadInfo entrance:" + ((AlbumSetViewModel.g) this.this$0).v + ", taskName:" + ((AlbumSetViewModel.g) this.this$0).t + ", pri:" + this.this$0.b + ",start=" + this.$startLoadingIndex + " reloadCount=" + this.this$0.k.e;
        }
    }

    /* compiled from: AlbumSetReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ bj0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bj0 bj0, long j) {
            super(0);
            this.this$0 = bj0;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadingReloadInfo entrance:");
            sb.append(((AlbumSetViewModel.g) this.this$0).v);
            sb.append(", taskName:");
            sb.append(((AlbumSetViewModel.g) this.this$0).t);
            sb.append(", pri:");
            sb.append(this.this$0.b);
            sb.append(", costTime = ");
            return lh0.a(System.currentTimeMillis(), this.$startTime, sb, " ms");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bj0(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, fu1<wmc, AlbumViewData> fu1, boolean z, BaseReloadTask.a<wmc, AlbumViewData> aVar2, int i) {
        super(aVar, fu1, z, aVar2, i);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        Intrinsics.checkNotNullParameter(aVar2, "reloadCallback");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    public final int r() {
        fu1<Data, ViewData> fu1 = this.k;
        if (this.l) {
            return fu1.n;
        }
        return fu1.g;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    public final String t() {
        return "AlbumSetReloadTask";
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [com.oplus.gallery.business_lib.model.data.base.MediaObject, java.lang.Object, com.oplus.aiunit.vision.wmc, TData] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.wmc, com.oplus.gallery.basebiz.uikit.AlbumViewData> u(int r26, long r27) {
        /*
        // Method dump skipped, instructions count: 500
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bj0.u(int, long):com.oplus.aiunit.vision.fu1");
    }
}
