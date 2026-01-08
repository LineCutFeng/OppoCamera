package com.oplus.gallery.pictureeditorpage.app.preview.section;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.di6;
import com.oplus.aiunit.vision.fq6;
import com.oplus.aiunit.vision.fq9;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.gr9;
import com.oplus.aiunit.vision.h16;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.kb6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nwn;
import com.oplus.aiunit.vision.rth;
import com.oplus.aiunit.vision.ssn;
import com.oplus.aiunit.vision.sth;
import com.oplus.aiunit.vision.sua;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wy5;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PreviewHdrImageSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewHdrImageSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewHdrImageSection extends BasePreviewSheetSection {
    public final vn6 b;
    public final fq9 c;
    public Job d;

    /* compiled from: PreviewHdrImageSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15313a;

        static {
            int[] iArr = new int[CropPosition.values().length];
            try {
                iArr[CropPosition.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CropPosition.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CropPosition.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CropPosition.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15313a = iArr;
        }
    }

    /* compiled from: PreviewHdrImageSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $withoutWatermarkBitmap;
        final /* synthetic */ PreviewHdrImageSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PreviewHdrImageSection previewHdrImageSection, Bitmap bitmap) {
            super(0);
            this.this$0 = previewHdrImageSection;
            this.$withoutWatermarkBitmap = bitmap;
        }

        /* JADX WARNING: Removed duplicated region for block: B:31:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0077  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 250
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewHdrImageSection.b.invoke():void");
        }
    }

    /* compiled from: PreviewHdrImageSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewHdrImageSection$updateCropDrawable$1", f = "PreviewHdrImageSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ gr9 $localHdrEntry;
        int label;
        final /* synthetic */ PreviewHdrImageSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PreviewHdrImageSection previewHdrImageSection, gr9 gr9, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = previewHdrImageSection;
            this.$localHdrEntry = gr9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$localHdrEntry, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.e("PreviewLocalHdrSection", "[updateCropDrawable]", null);
                PreviewHdrImageSection previewHdrImageSection = this.this$0;
                gr9 gr9 = this.$localHdrEntry;
                Rect rect = gr9.g;
                previewHdrImageSection.getClass();
                PreviewHdrImageSection.k(gr9, rect);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewHdrImageSection(BaseActivity baseActivity, vn6 vn6, fq9 fq9) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(fq9, "hdrScene");
        this.b = vn6;
        this.c = fq9;
    }

    public static void k(gr9 gr9, Rect rect) {
        Bitmap bitmap;
        up9 up9 = gr9.f4714a;
        if (up9 != null) {
            gr9.g.set(rect);
            up9 up92 = gr9.f4714a;
            if (up92 != null && (bitmap = up92.f10921a) != null) {
                long currentTimeMillis = System.currentTimeMillis();
                Bitmap l = w52.l(bitmap, rect);
                if (l == null) {
                    kg8.o("PreviewLocalHdrSection", "[cropHdrImgDrawable] don't crop drawable because crop bitmap error", null);
                    return;
                }
                gr9.b = new up9(l, up9.b);
                wy5.a(currentTimeMillis, new StringBuilder("[cropHdrImgDrawable] cost time: "), "ms", "PreviewLocalHdrSection", null);
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final <T extends zd6> void a(Class<T> cls) {
        boolean z;
        boolean z2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(cls, "nextState");
        Intrinsics.checkNotNullParameter(cls, "nextState");
        if (Intrinsics.areEqual(cls, fq6.class)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(cls, di6.class);
        }
        if (z) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(cls, kb6.class);
        }
        if (!z2) {
            gr9 l = l();
            if (l != null) {
                l.d = false;
            }
        } else if (m()) {
            kg8.e("PreviewLocalHdrSection", "[swapToCropDrawable]", null);
            gr9 l2 = l();
            if (l2 != null) {
                if (l2.b == null) {
                    kg8.o("PreviewLocalHdrSection", "[swapToCropDrawable] can't swap because cropDrawable is null", null);
                } else {
                    l2.c = true;
                }
            }
        }
        StringBuilder sb = new StringBuilder("[beforeChangeState] enable: ");
        gr9 l3 = l();
        if (l3 != null) {
            bool = Boolean.valueOf(l3.d);
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(", nextState: ");
        sb.append(cls.getSimpleName());
        kg8.e("PreviewLocalHdrSection", sb.toString(), null);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void b() {
        this.d = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new rth(this, null), 2, null);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void d() {
        Bitmap bitmap = this.b.f11337a.c;
        if (m() && bitmap != null) {
            b bVar = new b(this, bitmap);
            Job job = this.d;
            Unit unit = null;
            if (job != null) {
                Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new sth(job, bVar, null), 1, null);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                bVar.invoke();
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void e(g4j g4j) {
        n();
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void i(g4j g4j) {
        n();
    }

    public final gr9 l() {
        h16 c2 = this.b.b.c(EditCacheType.HDR_IMAGE);
        if (c2 instanceof gr9) {
            return (gr9) c2;
        }
        return null;
    }

    public final boolean m() {
        isn isn;
        jsn jsn;
        nwn nwn;
        sua sua = this.b.b.f11340a;
        WatermarkPattern watermarkPattern = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (!(isn == null || (jsn = isn.e) == null || (nwn = jsn.b) == null)) {
            watermarkPattern = nwn.f7819a;
        }
        return ssn.b(watermarkPattern);
    }

    public final void n() {
        gr9 l = l();
        if (l != null && m()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new c(this, l, null), 2, null);
        }
    }
}
