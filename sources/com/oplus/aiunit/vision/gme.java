package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y11;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.FinishOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.IntentType;
import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OutputVM.kt */
@SourceDebugExtension({"SMAP\nOutputVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutputVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/OutputVM\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1347:1\n859#1:1380\n859#1:1381\n859#1:1382\n859#1:1383\n859#1:1384\n859#1:1385\n859#1:1386\n859#1:1387\n859#1:1388\n859#1:1389\n859#1:1390\n859#1:1391\n859#1:1392\n77#2:1348\n1747#3,3:1349\n1726#3,3:1374\n1726#3,3:1377\n766#3:1398\n857#3,2:1399\n1747#3,3:1401\n1549#3:1404\n1620#3,3:1405\n45#4,4:1352\n45#4,4:1356\n45#4,4:1360\n45#4,4:1364\n45#4,4:1368\n45#4,4:1394\n364#5:1372\n1#6:1373\n1#6:1393\n*S KotlinDebug\n*F\n+ 1 OutputVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/OutputVM\n*L\n727#1:1380\n729#1:1381\n730#1:1382\n731#1:1383\n732#1:1384\n733#1:1385\n734#1:1386\n735#1:1387\n736#1:1388\n737#1:1389\n738#1:1390\n739#1:1391\n740#1:1392\n390#1:1348\n656#1:1349,3\n725#1:1374,3\n726#1:1377,3\n903#1:1398\n903#1:1399,2\n909#1:1401,3\n917#1:1404\n917#1:1405,3\n665#1:1352,4\n667#1:1356,4\n699#1:1360,4\n701#1:1364,4\n703#1:1368,4\n870#1:1394,4\n706#1:1372\n706#1:1373\n*E\n"})
/* loaded from: classes10.dex */
public final class gme extends s96 {
    public static final long o;
    public static final long p;
    public static final /* synthetic */ int q = 0;
    public k8i<lcj> f;
    public Job g;
    public com.oplus.gallery.framework.abilities.editing.sink.d h;
    public com.oplus.gallery.framework.abilities.editing.sink.d i;
    public volatile laj j;
    public final f k = new f(this);
    public final c l = new c(this);
    public final d m = new d(this);
    public final e n = new e(this);

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4651a;

        static {
            int[] iArr = new int[FinishOperation.values().length];
            try {
                iArr[FinishOperation.TO_SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FinishOperation.TO_PHOTO_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4651a = iArr;
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $bestTakeStatus;
        final /* synthetic */ boolean $isDeReflectioned;
        final /* synthetic */ boolean $isDeblured;
        final /* synthetic */ boolean $isEnhanced;
        final /* synthetic */ long $passerbyStatus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2, boolean z3, long j, boolean z4) {
            super(0);
            this.$isDeblured = z;
            this.$isDeReflectioned = z2;
            this.$isEnhanced = z3;
            this.$passerbyStatus = j;
            this.$bestTakeStatus = z4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectDataForAIFunc] isDeblurd:" + this.$isDeblured + ", isDeReflectioned:" + this.$isDeReflectioned + ", isEnhanced:" + this.$isEnhanced + ", passerbyStatus：" + this.$passerbyStatus + ", besttakeByStatus: " + this.$bestTakeStatus;
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<Intent> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gme f4652a;

        public c(gme gme) {
            this.f4652a = gme;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Intent b() {
            f2b.a aVar;
            FinishOperation finishOperation;
            int i;
            lcj lcj;
            f2b.a aVar2;
            lcj lcj2;
            b65 b65;
            String str;
            f2b.a aVar3;
            w9a w9a;
            gme gme = this.f4652a;
            xpa xpa = gme.c;
            Uri uri = null;
            if (xpa != null) {
                aVar = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit");
            } else {
                aVar = null;
            }
            if (aVar == null || (w9a = aVar.b) == null) {
                finishOperation = null;
            } else {
                finishOperation = w9a.c();
            }
            if (finishOperation == null) {
                i = -1;
            } else {
                i = a.f4651a[finishOperation.ordinal()];
            }
            Application application = gme.d;
            boolean z = false;
            boolean z2 = true;
            if (i == 1) {
                if (xpa != null) {
                    lcj = (lcj) han.b(xpa, "OutputVM/SaveResult");
                } else {
                    lcj = null;
                }
                if (lcj != null && lcj.f6709a == 0) {
                    z = true;
                }
                if (!z) {
                    kg8.s("OutputVM", 3, null, qme.INSTANCE, 4);
                    return null;
                }
                Intent intent = new Intent();
                if (!(xpa == null || (aVar2 = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit")) == null)) {
                    aVar2.b.b(IntentType.FOR_LAUNCH_SHARE, intent);
                }
                fjd fjd = lcj.c;
                if (fjd != null) {
                    uri = fjd.f4166a;
                }
                intent.setDataAndType(uri, "image/jpeg");
                intent.setAction((String) y11.a.y.getValue());
                intent.setPackage(application.getPackageName());
                return intent;
            } else if (i != 2) {
                return null;
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("navigate_title_id", R$string.common_back);
                intent2.setPackage(application.getPackageName());
                if (xpa != null) {
                    lcj2 = (lcj) han.b(xpa, "OutputVM/SaveResult");
                } else {
                    lcj2 = null;
                }
                if (xpa != null) {
                    b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource");
                } else {
                    b65 = null;
                }
                if (lcj2 == null || lcj2.f6709a != 0) {
                    z2 = false;
                }
                if (!z2) {
                    if (b65 != null) {
                        uri = b65.f2226a;
                    }
                    intent2.setDataAndType(uri, VideoUtils.IMAGE_UNSPECIFIED);
                } else {
                    fjd fjd2 = lcj2.c;
                    if (fjd2 != null) {
                        uri = fjd2.f4166a;
                    }
                    intent2.setDataAndType(uri, VideoUtils.IMAGE_UNSPECIFIED);
                }
                intent2.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                if (!(xpa == null || (aVar3 = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit")) == null)) {
                    aVar3.b.b(IntentType.FOR_LAUNCH_PHOTO_PAGE, intent2);
                }
                if (!(xpa == null || (str = (String) han.d(xpa, "InputArgumentsVM/CollectPhotoPageAction", new Object[0])) == null)) {
                    intent2.setAction(str);
                }
                return intent2;
            }
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<Size, n6b> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gme f4653a;

        public d(gme gme) {
            this.f4653a = gme;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final n6b b(Size size) {
            String str;
            lcj lcj;
            Object[] objArr;
            f2b.a aVar;
            qlc qlc;
            rba rba;
            Rect rect;
            Object[] objArr2;
            rba rba2;
            qlc qlc2;
            Size size2 = size;
            Intrinsics.checkNotNullParameter(size2, BusinessConstants.PARAM_ARG);
            gme gme = this.f4653a;
            xpa xpa = gme.c;
            rba rba3 = null;
            r1 = null;
            r1 = null;
            n6b n6b = null;
            rba3 = null;
            rba3 = null;
            if (xpa != null) {
                str = (String) han.b(xpa, "InputArgumentsVM/EditType");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, PhotoEditorType.WATERMARK_CAMERA.getTag())) {
                Intent intent = new Intent();
                intent.putExtra("is_cancel_from_edit", false);
                return new n6b(intent);
            }
            if (xpa != null) {
                lcj = (lcj) han.b(xpa, "OutputVM/SaveResult");
            } else {
                lcj = null;
            }
            kg8.c("OutputVM", 3, new dne(lcj));
            if (lcj == null || lcj.f6709a != 0) {
                objArr = null;
            } else {
                objArr = 1;
            }
            xpa xpa2 = gme.c;
            if (objArr == null) {
                if (lcj == null || lcj.f6709a != 6) {
                    objArr2 = null;
                } else {
                    objArr2 = 1;
                }
                if (objArr2 == null) {
                    if (xpa2 == null || (rba2 = (rba) han.b(xpa2, "InputArgumentsVM/HdrDrawable")) == null || !vp9.b(rba2)) {
                        rba2 = null;
                    }
                    if (!(rba2 == null || xpa == null || (qlc2 = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
                        Bundle r = gme.r(qlc2, rba2);
                        Intent intent2 = new Intent();
                        intent2.putExtra(GalleryOpenProvider.COLUMN_MEDIA_ID, qlc2.F());
                        intent2.putExtra("rotation", qlc2.K());
                        intent2.putExtra("brighten_metadata", rba2.getMetadata());
                        intent2.putExtra("is_cancel_from_edit", true);
                        intent2.putExtras(r);
                        f2b.a aVar2 = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit");
                        if (aVar2 != null) {
                            aVar2.b.b(IntentType.FOR_RESULT, intent2);
                        }
                        n6b = new n6b(intent2);
                    }
                    return n6b;
                }
            }
            Intent intent3 = new Intent();
            fjd fjd = lcj.c;
            if (fjd != null) {
                intent3.setData(fjd.f4166a);
                fue fue = fjd.b;
                if (fue != null) {
                    intent3.putExtra("media-item-path", fue.toString());
                }
                fue fue2 = fjd.c;
                if (fue2 != null) {
                    intent3.putExtra("media-set-path", fue2.toString());
                }
                Bitmap bitmap = fjd.e;
                if (bitmap != null) {
                    float a2 = oya.a(bitmap.getWidth(), bitmap.getHeight(), 960, 960);
                    if (a2 < 1.0f) {
                        bitmap = Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * a2), (int) (((float) bitmap.getHeight()) * a2), true);
                    }
                    p7b.h(intent3, new TransBitmapBinder(bitmap));
                    Size size3 = new Size(bitmap.getWidth(), bitmap.getHeight());
                    if (!(xpa == null || (rect = (Rect) han.d(xpa, "TransitionVM/CollectExitBounds", size2, size3)) == null)) {
                        intent3.putExtra("media-item-rect", rect);
                    }
                }
            }
            if (!(xpa2 == null || (rba = (rba) han.b(xpa2, "InputArgumentsVM/HdrDrawable")) == null || !vp9.b(rba))) {
                rba3 = rba;
            }
            if (!(rba3 == null || xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
                Bundle r2 = gme.r(qlc, rba3);
                intent3.putExtra("brighten_metadata", rba3.getMetadata());
                intent3.putExtras(r2);
            }
            intent3.putExtra("is_cancel_from_edit", false);
            if (!(xpa == null || (aVar = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit")) == null)) {
                aVar.b.b(IntentType.FOR_RESULT, intent3);
            }
            return new n6b(intent3);
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<laj, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gme f4654a;

        public e(gme gme) {
            this.f4654a = gme;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(laj laj) {
            laj laj2 = laj;
            Intrinsics.checkNotNullParameter(laj2, BusinessConstants.PARAM_ARG);
            k8i<lcj> k8i = this.f4654a.f;
            if (k8i != null) {
                k8i.a(gme.t(laj2, 6));
            }
            laj2.f6685a.clear();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class f implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gme f4655a;

        public f(gme gme) {
            this.f4655a = gme;
        }

        /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00be  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00dc  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00fa A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x0109  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0110  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x014d  */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x0157  */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r18) {
            /*
            // Method dump skipped, instructions count: 418
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gme.f.a(java.lang.Object[]):java.lang.Object");
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        o = DurationKt.toDuration(60L, durationUnit);
        p = DurationKt.toDuration(30L, durationUnit);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gme(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:294:0x0658 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v44, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v48, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v49, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v51, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v100, resolved type: java.util.concurrent.TimeUnit */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, com.oplus.aiunit.vision.yh7] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r7v87, types: [long] */
    /* JADX WARN: Type inference failed for: r4v102, types: [long] */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x032f, code lost:
        if ((r5 != null && r5.o) != false) goto L_0x0334;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0590, code lost:
        if (r8 != null) goto L_0x05a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0356 A[LOOP:2: B:146:0x0350->B:148:0x0356, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x036f  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x0601  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x0617  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x068e  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x0696  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x06a7  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x06aa  */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x06ad  */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x06e5  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x06fa  */
    /* JADX WARNING: Removed duplicated region for block: B:460:0x095a  */
    /* JADX WARNING: Removed duplicated region for block: B:499:0x0337 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o(com.oplus.aiunit.vision.gme r58, com.oplus.aiunit.vision.rba r59, android.graphics.Bitmap r60, com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType r61, int r62, com.oplus.aiunit.vision.gne.b.a r63) {
        /*
        // Method dump skipped, instructions count: 2559
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gme.o(com.oplus.aiunit.vision.gme, com.oplus.aiunit.vision.rba, android.graphics.Bitmap, com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType, int, com.oplus.aiunit.vision.gne$b$a):void");
    }

    public static final void p(gme gme, laj laj) {
        gme.getClass();
        SaveType saveType = (SaveType) laj.a("KEY_SAVE_TYPE", "OutputVM");
        kg8.c("OutputVM", 3, new rme(saveType));
        if (saveType == null) {
            kg8.s("OutputVM", 3, null, sme.INSTANCE, 4);
        } else {
            gme.g = BuildersKt__Builders_commonKt.launch$default(gme, Dispatchers.getIO().plus(new CoroutineName("OutputVM")).plus(tfj.f10336a), null, new tme(laj, saveType, gme, null), 2, null);
        }
    }

    public static Bundle r(qlc qlc, rba rba) {
        Bundle bundle = new Bundle();
        Bitmap f2 = rba.f();
        Bitmap B = w52.B(f2, -qlc.K(), f2.getConfig(), true);
        Intrinsics.checkNotNull(B);
        bundle.putBinder("brighten_gray_image", new TransBitmapBinder(B));
        return bundle;
    }

    public static lcj t(laj laj, int i) {
        Uri uri = (Uri) laj.a("KEY_RESULT_URI", "OutputVM");
        fue fue = (fue) laj.a("KEY_ITEM_PATH", "OutputVM");
        fue fue2 = (fue) laj.a("KEY_ALBUM_PATH", "OutputVM");
        String str = (String) laj.a("KEY_FILE_PATH", "OutputVM");
        Bitmap bitmap = (Bitmap) laj.a("KEY_PREVIEW_BITMAP", "OutputVM");
        if (uri != null) {
            return new lcj(i, null, new fjd(uri, fue, fue2, str, bitmap), 2);
        }
        return new lcj(3, "after save,no result uri", null, 4);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = xpa.j(null, "OutputVM/SaveResult");
            xpa.o("OutputVM/SaveFile", this.k);
            xpa.o("OutputVM/CollectIntentResult", this.m);
            xpa.o("OutputVM/CollectIntentForLaunch", this.l);
            xpa.o("OutputVM/LookExportFile", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        xpa xpa = this.c;
        if (xpa != null) {
            han.p(xpa, "OutputVM/SaveResult", this.f);
            xpa.b("OutputVM/SaveFile", this.k);
            xpa.b("OutputVM/CollectIntentResult", this.m);
            xpa.b("OutputVM/CollectIntentForLaunch", this.l);
            xpa.b("OutputVM/LookExportFile", this.n);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(android.util.ArrayMap<java.lang.String, java.lang.Object> r19) {
        /*
        // Method dump skipped, instructions count: 531
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gme.q(android.util.ArrayMap):void");
    }
}
