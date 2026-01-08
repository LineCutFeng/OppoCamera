package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.rc5;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.FileDescriptor;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageExportViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageExportViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageExportViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/export/CollageExportViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,712:1\n1#2:713\n1#2:730\n29#3:714\n81#4:715\n1855#5,2:716\n1855#5,2:718\n1603#5,9:720\n1855#5:729\n1856#5:731\n1612#5:732\n1747#5,3:733\n*S KotlinDebug\n*F\n+ 1 CollageExportViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/export/CollageExportViewModel\n*L\n541#1:730\n313#1:714\n313#1:715\n517#1:716,2\n523#1:718,2\n541#1:720,9\n541#1:729\n541#1:731\n541#1:732\n542#1:733,3\n*E\n"})
/* loaded from: classes8.dex */
public final class z84 {
    public static final List<String> g = CollectionsKt.listOf((Object[]) new String[]{ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL});
    public static final List<String> h = CollectionsKt.listOf((Object[]) new String[]{ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF});
    public static final h3b i = new h3b(3840, 3840);

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f12881a;
    public xi7 b;
    public final MutableStateFlow<a> c = StateFlowKt.MutableStateFlow(a.c.f12884a);
    public bw7 d;
    public volatile long e;
    public boolean f;

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: CollageExportViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.z84$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0594a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f12882a;
            public final int b = 100;

            public C0594a(int i) {
                this.f12882a = i;
            }

            public final boolean equals(Object obj) {
                C0594a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0594a) && this.f12882a == (aVar = (C0594a) obj).f12882a && this.b == aVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f12882a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Exporting(progress=");
                sb.append(this.f12882a);
                sb.append(", max=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: CollageExportViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public final m84 f12883a;

            public b(m84 m84) {
                Intrinsics.checkNotNullParameter(m84, "exportError");
                this.f12883a = m84;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && Intrinsics.areEqual(this.f12883a, ((b) obj).f12883a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f12883a.hashCode();
            }

            public final String toString() {
                return "Fail(exportError=" + this.f12883a + ')';
            }
        }

        /* compiled from: CollageExportViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final c f12884a = new c();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return 1598225088;
            }

            public final String toString() {
                return "Idle";
            }
        }

        /* compiled from: CollageExportViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final d f12885a = new d();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            public final int hashCode() {
                return -1984928010;
            }

            public final String toString() {
                return "Start";
            }
        }

        /* compiled from: CollageExportViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class e extends a {

            /* renamed from: a  reason: collision with root package name */
            public final Uri f12886a;
            public final qlc b;
            public final long c;

            public e(Uri uri, qlc qlc, long j) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.f12886a = uri;
                this.b = qlc;
                this.c = j;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                if (Intrinsics.areEqual(this.f12886a, eVar.f12886a) && Intrinsics.areEqual(this.b, eVar.b) && this.c == eVar.c) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int hashCode = this.f12886a.hashCode() * 31;
                qlc qlc = this.b;
                if (qlc == null) {
                    i = 0;
                } else {
                    i = qlc.hashCode();
                }
                return Long.hashCode(this.c) + ((hashCode + i) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Success(uri=");
                sb.append(this.f12886a);
                sb.append(", mediaItem=");
                sb.append(this.b);
                sb.append(", exportSession=");
                return mu7.a(sb, this.c, ')');
            }
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.export.CollageExportViewModel$launchDeleteFileJob$1$1", f = "CollageExportViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ tt7 $file;
        final /* synthetic */ bw7 $fileResponse;
        int label;
        final /* synthetic */ z84 this$0;

        /* compiled from: CollageExportViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ tt7 $file;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(tt7 tt7) {
                super(0);
                this.$file = tt7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[launchDeleteFileJob] delete file failed: " + que.b.a(this.$file.f());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(z84 z84, bw7 bw7, tt7 tt7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = z84;
            this.$fileResponse = bw7;
            this.$file = tt7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$fileResponse, this.$file, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Application application = this.this$0.f12881a.getApplication();
                rc5.a aVar = new rc5.a();
                bw7 bw7 = this.$fileResponse;
                aVar.c = bw7.c;
                aVar.f9367a = bw7.e;
                if (!x16.f(application, new rc5(aVar))) {
                    kg8.s("CollageExportViewModel", 5, null, new a(this.$file), 4);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateContentValuesFromExif] skip update tagFlags, maybe tagFlags is invalid for " + this.$uri;
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateContentValuesFromExif] failed for " + this.$uri;
        }
    }

    public z84(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f12881a = collageViewModel;
    }

    public static void a(ContentValues contentValues, Uri uri, tt7 tt7) {
        long parseId = ContentUris.parseId(uri);
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new s7a(parseId, contentValues, tt7) { // from class: com.oplus.aiunit.vision.y84

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ContentValues f12448a;
            public final /* synthetic */ tt7 b;
            public final /* synthetic */ long c;

            {
                this.f12448a = r3;
                this.b = r4;
                this.c = r1;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r5 = (Void) obj;
                ContentValues contentValues2 = this.f12448a;
                Intrinsics.checkNotNullParameter(contentValues2, "$contentValues");
                tt7 tt72 = this.b;
                contentValues2.put("_data", tt72.f());
                contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(this.c));
                contentValues2.put("media_type", (Integer) 1);
                contentValues2.put("mime_type", "image/jpeg");
                contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt72.t()));
                contentValues2.put("bucket_id", a.c(tt72));
                contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt72));
                contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.q(tt72.f()));
                contentValues2.put("relative_path", a.t(tt72.f(), true));
                contentValues2.put("sync_status", (Integer) 1);
                return contentValues2;
            }
        };
        kg8.c("CollageExportViewModel", 3, new f94(uri, new x2b(aVar).a(), parseId, tt7));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005d, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(java.util.ArrayList r6, java.util.List r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L_0x0004:
            boolean r0 = r7.hasNext()
            r1 = 1
            if (r0 == 0) goto L_0x0060
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r6.iterator()
        L_0x001a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0030
            java.lang.Object r4 = r3.next()
            com.oplus.aiunit.vision.qyc r4 = (com.oplus.aiunit.vision.qyc) r4
            java.lang.Object r4 = r4.a(r0)
            if (r4 == 0) goto L_0x001a
            r2.add(r4)
            goto L_0x001a
        L_0x0030:
            int r0 = r2.size()
            int r3 = r6.size()
            r4 = 0
            if (r0 != r3) goto L_0x005f
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x0042
            goto L_0x005c
        L_0x0042:
            java.util.Iterator r0 = r2.iterator()
        L_0x0046:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x005c
            java.lang.Object r3 = r0.next()
            java.lang.Object r5 = kotlin.collections.CollectionsKt.first(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            r3 = r3 ^ r1
            if (r3 == 0) goto L_0x0046
            goto L_0x005d
        L_0x005c:
            r1 = r4
        L_0x005d:
            if (r1 == 0) goto L_0x0004
        L_0x005f:
            return r4
        L_0x0060:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z84.b(java.util.ArrayList, java.util.List):boolean");
    }

    /* JADX INFO: finally extract failed */
    public static void e(Application application, qwb qwb) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        sxi b2 = txi.b(qwb);
        kg8.c("CollageExportViewModel", 3, new p94(qwb, b2));
        if (b2 == null) {
            kg8.c("CollageExportViewModel", 3, q94.INSTANCE);
            return;
        }
        Context applicationContext = application.getApplicationContext();
        Unit unit = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka != null) {
            try {
                rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
                rxi.f9686a = m6m.b();
                yu2.f fVar = yu2.f.b;
                Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                rxi.g = fVar;
                if (dka.I(b2, rxi, null, null) != null) {
                    kg8.c("CollageExportViewModel", 3, r94.INSTANCE);
                } else {
                    kg8.c("CollageExportViewModel", 3, s94.INSTANCE);
                }
                Unit unit2 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(dka, null);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(dka, th);
                    throw th2;
                }
            }
        }
        if (unit == null) {
            kg8.c("CollageExportViewModel", 3, t94.INSTANCE);
        }
    }

    public static void f(Uri uri, ContentValues contentValues) {
        boolean z;
        Unit unit;
        long j;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ParcelFileDescriptor d2 = oc7.d(context, uri, OpenFileMode.MODE_READ.getMode(), "CollageExportViewModel");
        if (d2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                android.media.ExifInterface exifInterface = new android.media.ExifInterface(d2.getFileDescriptor());
                Long valueOf = Long.valueOf(ae7.b(exifInterface, d2.getFileDescriptor(), pd7.f8442a));
                if (valueOf.longValue() != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    long longValue = valueOf.longValue();
                    if (!vd7.a(longValue, 2097152)) {
                        FileDescriptor fileDescriptor = d2.getFileDescriptor();
                        Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                        if (ihe.g(fileDescriptor)) {
                            longValue |= 2097152;
                        }
                    }
                    contentValues.put("tagflags", Long.valueOf(longValue));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.s("CollageExportViewModel", 5, null, new c(uri), 4);
                }
                Pattern pattern = com.oplus.gallery.foundation.exif.raw.b.f13975a;
                Long valueOf2 = Long.valueOf(com.oplus.gallery.foundation.exif.raw.b.o(exifInterface.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL), exifInterface.getAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL), exifInterface.getAttribute(ExifInterface.TAG_OFFSET_TIME_ORIGINAL)));
                if (!uam.D(valueOf2.longValue())) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    j = valueOf2.longValue();
                } else {
                    j = System.currentTimeMillis();
                }
                contentValues.put("datetaken", Long.valueOf(j));
                Object r12 = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r4 = Result.m102exceptionOrNullimpl(r12);
                if (r4 != null) {
                    kg8.m("CollageExportViewModel", 5, r4, new d(uri));
                }
                Result.m98boximpl(r12);
                CloseableKt.closeFinally(d2, null);
            }
        }
    }

    public final Job c(bw7 bw7) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f12881a), Dispatchers.getIO(), null, new b(this, bw7, bw7.e, null), 2, null);
    }

    public final void d(ty3 ty3) {
        Intrinsics.checkNotNullParameter(ty3, "error");
        this.c.setValue(new a.b(n84.a(ty3)));
    }
}
