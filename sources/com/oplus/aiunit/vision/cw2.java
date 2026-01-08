package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ContentProviderClient;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CallCameraImpl.kt */
@SourceDebugExtension({"SMAP\nCallCameraImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallCameraImpl.kt\ncom/oplus/gallery/framework/abilities/ipc/CallCameraImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,446:1\n1#2:447\n1#2:458\n1603#3,9:448\n1855#3:457\n1856#3:459\n1612#3:460\n17#4,6:461\n*S KotlinDebug\n*F\n+ 1 CallCameraImpl.kt\ncom/oplus/gallery/framework/abilities/ipc/CallCameraImpl\n*L\n86#1:458\n86#1:448,9\n86#1:457\n86#1:459\n86#1:460\n198#1:461,6\n*E\n"})
/* loaded from: classes9.dex */
public final class cw2 implements aca.a {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f3011a = Uri.parse("content://com.oplus.camera.gallery.info.provider");

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
        final /* synthetic */ int $focusMediaId;
        final /* synthetic */ boolean $isBrowsing;
        final /* synthetic */ boolean $isBrowsingFinal;
        final /* synthetic */ long $timeStamp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, boolean z, ArrayList<Integer> arrayList, boolean z2, long j) {
            super(1);
            this.$focusMediaId = i;
            this.$isBrowsingFinal = z;
            this.$adjacentMediaIdList = arrayList;
            this.$isBrowsing = z2;
            this.$timeStamp = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putString("source", "Gallery");
            bundle.putInt("mediaId", this.$focusMediaId);
            bundle.putBoolean("isBrowsingFinal", this.$isBrowsingFinal);
            bundle.putIntegerArrayList("adjacentMediaIdList", this.$adjacentMediaIdList);
            bundle.putBoolean("isBrowsing", this.$isBrowsing);
            bundle.putLong("galleryTimestamp", this.$timeStamp);
        }
    }

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Rect $region;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Rect rect) {
            super(1);
            this.$region = rect;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putParcelable("photo_region", this.$region);
        }
    }

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ int $mediaId;
        final /* synthetic */ int $rotation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(1);
            this.$mediaId = i;
            this.$rotation = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putInt(GalleryOpenProvider.COLUMN_MEDIA_ID, this.$mediaId);
            bundle.putInt("photo_rotation", this.$rotation);
            bundle.putInt("photo_state", 1);
        }
    }

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ ArrayList<Integer> $quickMediaIdList;
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ArrayList<Integer> arrayList, int i) {
            super(1);
            this.$quickMediaIdList = arrayList;
            this.$state = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putString("source", "Gallery");
            bundle.putIntegerArrayList("batchMediaIdList", this.$quickMediaIdList);
            bundle.putInt("batchProcessState", this.$state);
        }
    }

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ boolean $newValue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(1);
            this.$newValue = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putBoolean("pro_xdr_state", this.$newValue);
        }
    }

    /* compiled from: CallCameraImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ long $groupId;
        final /* synthetic */ int $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, long j) {
            super(1);
            this.$mediaId = i;
            this.$groupId = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
            bundle.putInt("mediaId", this.$mediaId);
            bundle.putLong("groupId", this.$groupId);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle a(Context context, Bundle bundle, String str, String str2) {
        Object obj;
        T t;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f3011a);
            if (acquireUnstableContentProviderClient != null) {
                Bundle call = acquireUnstableContentProviderClient.call(str, str2, bundle);
                AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, null);
                t = call;
            } else {
                t = 0;
            }
            objectRef.element = t;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("CallCameraImpl", 3, null, new bw2(str, str2, bundle, r9), 4);
        }
        kg8.c("CallCameraImpl", 5, new aw2(str, System.currentTimeMillis() - currentTimeMillis, str2, bundle, objectRef));
        return (Bundle) objectRef.element;
    }

    public static Bundle c(cw2 cw2, Context context, String str, Function1 function1) {
        cw2.getClass();
        Bundle bundle = new Bundle();
        function1.invoke(bundle);
        return a(context, bundle, str, null);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void A7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context, null, "prepareReturningFromGallery", null);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void C2(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        c(this, context, "pro_xdr_state_changed", new e(z));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void G2(String str, int i, Context context, int i2, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "renderingStatusStr");
        c(this, context, "photo_loading_completed", new hw2(i, str, j, i2));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void K4(Context context, int i, long j, boolean z, ArrayList arrayList, long j2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "adjacentMediaIdList");
        c(this, context, "browseMedia", new dw2(i, j, z, arrayList, true, j2));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void K5(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        c(this, application, "browseMedia", ew2.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void N6(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        c(this, application, "browseMedia", fw2.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void T4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context, null, "resetTransitionView", null);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final Rect W5(Context context) {
        String string;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle a2 = a(context, null, "thumbnail_rect", null);
        if (a2 == null || (string = a2.getString("thumbnail_rect")) == null) {
            return null;
        }
        kg8.b("CallCameraImpl", 5, "[loadTransitionThumbRegion] transitionThumbRegion=".concat(string));
        List<String> list = StringsKt__StringsKt.split$default(string, new String[]{SysPerformanceCollector.APP_CPU_INFO_SEPARATOR}, false, 0, 6, (Object) null);
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        if (arrayList.size() >= 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            arrayList = null;
        }
        if (arrayList != null) {
            return new Rect(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), ((Number) arrayList.get(2)).intValue(), ((Number) arrayList.get(3)).intValue());
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final aca.a.C0088a X2(Context context, ArrayList arrayList, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "mediaIds");
        Bundle c2 = c(this, context, "photo_state_changed", new gw2(arrayList, i, 1));
        if (c2 == null || c2.getInt("result") != 1) {
            return null;
        }
        return new aca.a.C0088a();
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void Z2(Context context, int i, ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        c(this, context, "photo_batch_process", new d(arrayList, i));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void e7(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "configBundle");
        a(context, bundle, "gallery_camera_config_info", null);
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void o7(Context context, int i, boolean z, ArrayList<Integer> arrayList, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "adjacentMediaIdList");
        c(this, context, "browseMedia", new a(i, z, arrayList, z2, j));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void q7(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        c(this, context, "photo_state_changed", new c(i, i2));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void q8(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        c(this, context, "photo_state_changed", new iw2(i, i2, 1));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void v0(Context context, int i, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        c(this, context, "browseMedia", new f(i, j));
    }

    @Override // com.oplus.aiunit.vision.aca.a
    public final void v2(Context context, Rect rect) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rect, "region");
        c(this, context, "photo_region_changed", new b(rect));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
