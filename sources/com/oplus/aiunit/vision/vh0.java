package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumReloadTask.kt */
/* loaded from: classes8.dex */
public abstract class vh0 extends BaseReloadTask<qlc, vbb> {

    /* compiled from: AlbumReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $startLoadingIndex;
        final /* synthetic */ vh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vh0 vh0, int i) {
            super(0);
            this.this$0 = vh0;
            this.$startLoadingIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadingReloadInfo entrance:");
            sb.append(this.this$0.a());
            sb.append(",task:");
            sb.append(this.this$0.getName());
            sb.append(",pri:");
            sb.append(this.this$0.b);
            sb.append(",load(");
            sb.append(this.$startLoadingIndex);
            sb.append(">=");
            return cic.a(sb, this.this$0.k.e, ") return");
        }
    }

    /* compiled from: AlbumReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $startLoadingIndex;
        final /* synthetic */ vh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vh0 vh0, int i) {
            super(0);
            this.this$0 = vh0;
            this.$startLoadingIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadingReloadInfo from:");
            sb.append(this.this$0.a());
            sb.append(",task:");
            sb.append(this.this$0.getName());
            sb.append(",pri:");
            sb.append(this.this$0.b);
            sb.append(",load(");
            sb.append(this.$startLoadingIndex);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            return cic.a(sb, this.this$0.k.e, ") items null");
        }
    }

    /* compiled from: AlbumReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $debugLog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(StringBuilder sb) {
            super(0);
            this.$debugLog = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadingReloadInfo. " + ((Object) this.$debugLog);
        }
    }

    /* compiled from: AlbumReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $startLoadingIndex;
        final /* synthetic */ long $timeStart;
        final /* synthetic */ vh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, vh0 vh0, long j) {
            super(0);
            this.$startLoadingIndex = i;
            this.this$0 = vh0;
            this.$timeStart = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadingReloadInfo load(");
            sb.append(this.$startLoadingIndex);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.this$0.k.e);
            sb.append("),cost=");
            long j = this.$timeStart;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, "ms,from:");
            sb.append(this.this$0.a());
            sb.append(",task:");
            sb.append(this.this$0.getName());
            sb.append(",pri:");
            return kj1.a(sb, this.this$0.b, FileHighlighter.PARAMS_DIVIDER);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vh0(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z, BaseReloadTask.a<qlc, vbb> aVar2, int i) {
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
    public String t() {
        return "AlbumReloadTask";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x01a9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r11v0. Raw type applied. Possible types: com.oplus.aiunit.vision.fu1<Data, ViewData>, com.oplus.aiunit.vision.fu1, java.lang.Object, com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb> */
    /* JADX DEBUG: Type inference failed for r1v8. Raw type applied. Possible types: com.oplus.gallery.framework.abilities.data.model.a<Data>, com.oplus.gallery.framework.abilities.data.model.a */
    /* JADX DEBUG: Type inference failed for r0v26. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask$a<Data, ViewData>, com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask$a */
    /* JADX DEBUG: Type inference failed for r0v30. Raw type applied. Possible types: TData */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.business_lib.model.data.base.MediaObject] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r0v33, types: [ViewData[]] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.oplus.gallery.business_lib.model.data.base.MediaObject, com.oplus.aiunit.vision.qlc, TData] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01a2, code lost:
        if (r1 == 0) goto L_0x01a9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01ea  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.fu1<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb> u(int r25, long r26) {
        /*
        // Method dump skipped, instructions count: 551
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vh0.u(int, long):com.oplus.aiunit.vision.fu1");
    }

    public abstract vbb x(int i, qlc qlc);

    public obb y(int i, long j, long j2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        return new obb(i, j, j2, qlc);
    }
}
