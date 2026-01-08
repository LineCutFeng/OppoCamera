package com.oplus.gallery.videoeditorpage.video.business.cover;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.oplus.aiunit.vision.ag6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mkn;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.p09;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.tv7;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.xod;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorCoverHelper.kt */
@SourceDebugExtension({"SMAP\nEditorCoverHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,609:1\n1#2:610\n29#3:611\n*S KotlinDebug\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper\n*L\n390#1:611\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorCoverHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final EditorCoverHelper f15729a = new EditorCoverHelper();
    public static Job b;
    public static Bitmap c;
    public static WeakReference<Context> d;
    public static WeakReference<ch6> e;

    /* compiled from: EditorCoverHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper$CoverMode;", "", "(Ljava/lang/String;I)V", "DEFAULT_COVER", "VIDEO_COVER", "GALLERY_COVER", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class CoverMode extends Enum<CoverMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CoverMode[] $VALUES;
        public static final CoverMode DEFAULT_COVER = new CoverMode("DEFAULT_COVER", 0);
        public static final CoverMode VIDEO_COVER = new CoverMode("VIDEO_COVER", 1);
        public static final CoverMode GALLERY_COVER = new CoverMode("GALLERY_COVER", 2);

        private static final /* synthetic */ CoverMode[] $values() {
            return new CoverMode[]{DEFAULT_COVER, VIDEO_COVER, GALLERY_COVER};
        }

        static {
            CoverMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CoverMode(String str, int i) {
        }

        public static EnumEntries<CoverMode> getEntries() {
            return $ENTRIES;
        }

        public static CoverMode valueOf(String str) {
            return (CoverMode) Enum.valueOf(CoverMode.class, str);
        }

        public static CoverMode[] values() {
            return (CoverMode[]) $VALUES.clone();
        }
    }

    /* compiled from: EditorCoverHelper.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15730a;

        static {
            int[] iArr = new int[CoverMode.values().length];
            try {
                iArr[CoverMode.DEFAULT_COVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CoverMode.VIDEO_COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CoverMode.GALLERY_COVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15730a = iArr;
        }
    }

    /* compiled from: EditorCoverHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper$editorCoverJob$1", f = "EditorCoverHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEditorCoverHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper$editorCoverJob$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,609:1\n17#2,5:610\n22#2:616\n1#3:615\n*S KotlinDebug\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper$editorCoverJob$1\n*L\n263#1:610,5\n263#1:616\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoverMode $coverMode;
        final /* synthetic */ ch6 $editorEngine;
        final /* synthetic */ long $frameTime;
        final /* synthetic */ boolean $isThumbnail;
        final /* synthetic */ String $pathStr;
        final /* synthetic */ Function4<Boolean, Bitmap, Long, String, Unit> $request;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: EditorCoverHelper.kt */
        /* loaded from: classes11.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15731a;

            static {
                int[] iArr = new int[CoverMode.values().length];
                try {
                    iArr[CoverMode.DEFAULT_COVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CoverMode.VIDEO_COVER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CoverMode.GALLERY_COVER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15731a = iArr;
            }
        }

        /* compiled from: EditorCoverHelper.kt */
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper$b$b  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1034b extends Lambda implements Function2<Boolean, String, Unit> {
            final /* synthetic */ Ref.LongRef $coverTime;
            final /* synthetic */ ch6 $editorEngine;
            final /* synthetic */ boolean $isThumbnail;
            final /* synthetic */ Ref.ObjectRef<Bitmap> $requestBitmap;
            final /* synthetic */ mkn $uhdrEngine;

            /* compiled from: EditorCoverHelper.kt */
            /* renamed from: com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper$b$b$a */
            /* loaded from: classes11.dex */
            public static final class a extends Lambda implements Function2<Bitmap, Long, Unit> {
                final /* synthetic */ Ref.LongRef $coverTime;
                final /* synthetic */ ch6 $editorEngine;
                final /* synthetic */ Ref.ObjectRef<Bitmap> $requestBitmap;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref.LongRef longRef, Ref.ObjectRef<Bitmap> objectRef, ch6 ch6) {
                    super(2);
                    this.$coverTime = longRef;
                    this.$requestBitmap = objectRef;
                    this.$editorEngine = ch6;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Long l) {
                    invoke(bitmap, l.longValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r2v2, types: [T, android.graphics.Bitmap] */
                public final void invoke(Bitmap bitmap, long j) {
                    if (bitmap != null) {
                        Ref.LongRef longRef = this.$coverTime;
                        Ref.ObjectRef<Bitmap> objectRef = this.$requestBitmap;
                        ch6 ch6 = this.$editorEngine;
                        longRef.element = j;
                        EditorCoverHelper.f15729a.getClass();
                        objectRef.element = EditorCoverHelper.b(bitmap, ch6, true);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1034b(boolean z, Ref.LongRef longRef, mkn mkn, Ref.ObjectRef<Bitmap> objectRef, ch6 ch6) {
                super(2);
                this.$isThumbnail = z;
                this.$coverTime = longRef;
                this.$uhdrEngine = mkn;
                this.$requestBitmap = objectRef;
                this.$editorEngine = ch6;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                invoke(bool.booleanValue(), str);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r7v5, types: [T, android.graphics.Bitmap] */
            public final void invoke(boolean z, String str) {
                int i;
                if (!z || str == null) {
                    if (this.$isThumbnail) {
                        EditorCoverHelper.f15729a.getClass();
                        i = EditorCoverHelper.e();
                    } else {
                        i = 0;
                    }
                    long j = this.$coverTime.element;
                    WeakReference<ch6> weakReference = EditorCoverHelper.e;
                    this.$requestBitmap.element = new p09(j, weakReference != null ? weakReference.get() : null, this.$uhdrEngine, i).b().c;
                    return;
                }
                EditorCoverHelper.a(EditorCoverHelper.f15729a, str, new a(this.$coverTime, this.$requestBitmap, this.$editorEngine));
            }
        }

        /* compiled from: EditorCoverHelper.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function2<Bitmap, Long, Unit> {
            final /* synthetic */ Ref.LongRef $coverTime;
            final /* synthetic */ ch6 $editorEngine;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref.LongRef longRef, ch6 ch6) {
                super(2);
                this.$coverTime = longRef;
                this.$editorEngine = ch6;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Long l) {
                invoke(bitmap, l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, long j) {
                if (bitmap != null) {
                    Ref.LongRef longRef = this.$coverTime;
                    ch6 ch6 = this.$editorEngine;
                    longRef.element = j;
                    EditorCoverHelper.f15729a.getClass();
                    EditorCoverHelper.c = EditorCoverHelper.b(bitmap, ch6, true);
                }
            }
        }

        /* compiled from: EditorCoverHelper.kt */
        /* loaded from: classes11.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[editorCoverJob] currentTimeline is null.";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super android.graphics.Bitmap, ? super java.lang.Long, ? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoverMode coverMode, long j, boolean z, String str, ch6 ch6, Function4<? super Boolean, ? super Bitmap, ? super Long, ? super String, Unit> function4, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$coverMode = coverMode;
            this.$frameTime = j;
            this.$isThumbnail = z;
            this.$pathStr = str;
            this.$editorEngine = ch6;
            this.$request = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$coverMode, this.$frameTime, this.$isThumbnail, this.$pathStr, this.$editorEngine, this.$request, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v49, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r0v60, types: [T, android.graphics.Bitmap] */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x0265  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x0151  */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x0158  */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x015d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
            // Method dump skipped, instructions count: 731
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void a(EditorCoverHelper editorCoverHelper, String str, Function2 function2) {
        long j;
        editorCoverHelper.getClass();
        try {
            Result.Companion companion = Result.Companion;
            Intrinsics.checkNotNullParameter(str, "filePath");
            xod xod = new xod(new tv7(str));
            npd b2 = xod.b();
            if (b2 != null) {
                j = b2.i;
            } else {
                j = 0;
            }
            Bitmap decodeFile = BitmapFactory.decodeFile(str);
            if (decodeFile != null) {
                Intrinsics.checkNotNull(decodeFile);
                function2.invoke(decodeFile, Long.valueOf(j));
                return;
            }
            kg8.l("EditorCoverHelper", 3, "[oliveCover] error!! inputStreamSrc is null, oriOliveDecode:" + xod, null);
            function2.invoke(null, 0L);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("EditorCoverHelper", 3, null, new ag6(c2), 4);
                function2.invoke(null, 0L);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:76:0x0253 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap b(android.graphics.Bitmap r27, com.oplus.aiunit.vision.ch6 r28, boolean r29) {
        /*
        // Method dump skipped, instructions count: 635
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper.b(android.graphics.Bitmap, com.oplus.aiunit.vision.ch6, boolean):android.graphics.Bitmap");
    }

    @WorkerThread
    public static void c(Context context, ch6 ch6, CoverMode coverMode, long j, String str, boolean z, Function4 function4) {
        EditorActivity editorActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(coverMode, "coverMode");
        Intrinsics.checkNotNullParameter(function4, SearchProtocol.ARG_REQUEST);
        if (str == null) {
            int i = a.f15730a[coverMode.ordinal()];
            if (i == 1) {
                d(context, ch6, CoverMode.DEFAULT_COVER, 0, null, z, function4);
            } else if (i == 2) {
                d(context, ch6, CoverMode.VIDEO_COVER, j, null, z, function4);
            } else if (i == 3) {
                if (context instanceof EditorActivity) {
                    editorActivity = (EditorActivity) context;
                } else {
                    editorActivity = null;
                }
                if (editorActivity == null) {
                    kg8.b("EditorCoverHelper", 3, "[gotoGallerySelection] context is not EditorActivity. context = ".concat(context.getClass().getName()));
                    return;
                }
                b bVar = new b(context, ch6, z, function4);
                FragmentManager supportFragmentManager = editorActivity.getSupportFragmentManager();
                Bundle createBundle = new SelectInputData(0, false, true, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, editorActivity.getString(R$string.videoeditor_settings_cover_select_project), 0, null, null, null, null, null, "from_video_editor", null, false, 0, 0, false, false, 133160947, null).createBundle();
                createBundle.putString("request_key", "videoEditorPicker.requestKey");
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                if (panelDialog != null) {
                    panelDialog.R1("videoEditorPicker.requestKey", new FragmentResultListener(bVar) { // from class: com.oplus.aiunit.vision.zf6

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Function1 f12972a;

                        {
                            this.f12972a = r1;
                        }

                        @Override // androidx.fragment.app.FragmentResultListener
                        public final void onFragmentResult(String str2, Bundle bundle) {
                            String string;
                            Function1 function1 = this.f12972a;
                            Intrinsics.checkNotNullParameter(function1, "$invoke");
                            Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            kg8.b("EditorCoverHelper", 3, "[gotoGallerySelectionCover] result = " + bundle);
                            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1 && (string = bundle.getString("result_data")) != null) {
                                function1.invoke(string);
                            }
                        }
                    });
                }
            }
        } else {
            d(context, ch6, coverMode, j, str, z, function4);
        }
    }

    public static void d(Context context, ch6 ch6, CoverMode coverMode, long j, String str, boolean z, Function4 function4) {
        EditorActivity editorActivity;
        boolean z2;
        Job job;
        if (context instanceof EditorActivity) {
            editorActivity = (EditorActivity) context;
        } else {
            editorActivity = null;
        }
        if (editorActivity == null) {
            kg8.b("EditorCoverHelper", 3, "[gotoGallerySelection] context is not EditorActivity. context = ".concat(context.getClass().getName()));
            function4.invoke(Boolean.FALSE, null, null, null);
            return;
        }
        Job job2 = b;
        if (job2 == null || !job2.isActive()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && (job = b) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        d = new WeakReference<>(context);
        e = new WeakReference<>(ch6);
        Lifecycle lifecycle = editorActivity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        b = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getIO(), null, new b(coverMode, j, z, str, ch6, function4, null), 2, null);
    }

    public static int e() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return context.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_image_cover_size);
    }
}
