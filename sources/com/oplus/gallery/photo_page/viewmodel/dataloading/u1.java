package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.a8a;
import com.oplus.aiunit.vision.f45;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDataLoadingViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$initPhotoData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1958:1\n1#2:1959\n*E\n"})
/* loaded from: classes7.dex */
public final class u1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoInputArgumentsViewModel.DataSource $dataSource;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.DataSource $dataSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInputArgumentsViewModel.DataSource dataSource) {
            super(0);
            this.$dataSource = dataSource;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initPhotoData]init photo data , data source : " + this.$dataSource;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ f45 $dataKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f45 f45) {
            super(0);
            this.$dataKey = f45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initPhotoData] Empty path detected when getting data session, dataKey: " + this.$dataKey;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[initPhotoData]init dataSession failed , dataSession : ");
            sb.append(this.this$0.l);
            sb.append(" , ability : ");
            sb.append(j.i(this.this$0));
            sb.append(" , data manager : ");
            a8a i = j.i(this.this$0);
            sb.append(i != null ? i.getData() : null);
            return sb.toString();
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initPhotoData] failed to register dataSession , cause dataSession is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[initPhotoData]init shareSession failed , shareSession : ");
            sb.append(this.this$0.m);
            sb.append(" , ability : ");
            sb.append(j.i(this.this$0));
            sb.append(" , share manager : ");
            a8a i = j.i(this.this$0);
            sb.append(i != null ? i.W() : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u1(j jVar, PhotoInputArgumentsViewModel.DataSource dataSource) {
        super(0);
        this.this$0 = jVar;
        this.$dataSource = dataSource;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0131  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.u1.invoke():void");
    }
}
