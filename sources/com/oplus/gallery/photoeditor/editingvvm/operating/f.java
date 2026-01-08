package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Gainmap;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.a0k;
import com.oplus.aiunit.vision.b65;
import com.oplus.aiunit.vision.bge;
import com.oplus.aiunit.vision.cee;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.cwc;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.em4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gfe;
import com.oplus.aiunit.vision.gm4;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.hfe;
import com.oplus.aiunit.vision.hnd;
import com.oplus.aiunit.vision.ie7;
import com.oplus.aiunit.vision.iii;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.jee;
import com.oplus.aiunit.vision.jfe;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kab;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lcj;
import com.oplus.aiunit.vision.lee;
import com.oplus.aiunit.vision.lfe;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.n67;
import com.oplus.aiunit.vision.nee;
import com.oplus.aiunit.vision.nfe;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nwn;
import com.oplus.aiunit.vision.oa3;
import com.oplus.aiunit.vision.opn;
import com.oplus.aiunit.vision.pjk;
import com.oplus.aiunit.vision.pnn;
import com.oplus.aiunit.vision.ps;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.qjh;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qs;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.rde;
import com.oplus.aiunit.vision.ree;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.see;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tm4;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.vhi;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vp9;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w5f;
import com.oplus.aiunit.vision.w9a;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.whi;
import com.oplus.aiunit.vision.x18;
import com.oplus.aiunit.vision.xde;
import com.oplus.aiunit.vision.xfi;
import com.oplus.aiunit.vision.xhi;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.yfe;
import com.oplus.aiunit.vision.yh7;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zfe;
import com.oplus.aiunit.vision.zfi;
import com.oplus.aiunit.vision.zhi;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.LocalHdrInfoStruct;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.CancelOperation;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.OriginThumbnailParseState;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import com.oplus.gallery.photoeditor.editingvvm.operating.e;
import com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType;
import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.airepair.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: OperatingVM.kt */
@SourceDebugExtension({"SMAP\nOperatingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2449:1\n29#2:2450\n81#3:2451\n56#4,3:2452\n1#5:2455\n1360#6:2456\n1446#6,5:2457\n766#6:2462\n857#6,2:2463\n1477#6:2465\n1502#6,3:2466\n1505#6,3:2476\n1549#6:2479\n1620#6,3:2480\n766#6:2483\n857#6,2:2484\n1549#6:2486\n1620#6,3:2487\n1747#6,2:2490\n288#6,2:2492\n1749#6:2494\n1855#6,2:2495\n372#7,7:2469\n372#7,7:2497\n*S KotlinDebug\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM\n*L\n854#1:2450\n854#1:2451\n929#1:2452,3\n1199#1:2456\n1199#1:2457,5\n1199#1:2462\n1199#1:2463,2\n1201#1:2465\n1201#1:2466,3\n1201#1:2476,3\n1201#1:2479\n1201#1:2480,3\n1209#1:2483\n1209#1:2484,2\n1289#1:2486\n1289#1:2487,3\n1296#1:2490,2\n1297#1:2492,2\n1296#1:2494\n1925#1:2495,2\n1201#1:2469,7\n2230#1:2497,7\n*E\n"})
/* loaded from: classes10.dex */
public final class f extends s96 {
    public final x0 B;
    public final RecoverPreviewManager C;
    public final q D;
    public final l E;
    public final e1 F;
    public final d G;
    public final r H;
    public final b1 O;
    public final o0 P;
    public final i Q;
    public final h R;
    public final a1 S;
    public final w T;
    public final b0 U;
    public final a0 V;
    public final z W;
    public final x X;
    public final u Y;
    public final m0 Z;
    public final t a0;
    public final y b0;
    public final v c0;
    public final lee f;
    public final k8i<CompareTarget> g;
    public final k8i<e> h;
    public final d0 i;
    public final k8i<bge> j;
    public final k8i<BackType> k;
    public final z0 k0;
    public final k8i<syn> l;
    public final k8i<d4a> m;
    public final k8i<Boolean> n;
    public final k8i<cee> o;
    public final k8i<z86> p;
    public final k8i<SaveStatus> q;
    public final k8i<rde> r;
    public final k8i<xde> t;
    public k8i<mse> u;
    public boolean v;
    public boolean w;
    public final long y;
    public xde s = new xde(0);
    public int x = -1;
    public int z = -1;
    public final LinkedHashMap A = new LinkedHashMap();
    public final y0 d0 = new y0(this);
    public final l0 e0 = new l0(this);
    public final o f0 = new o(this);
    public final c0 g0 = new c0(this);
    public final v0 h0 = new v0(this);
    public final q0 i0 = new q0(this);
    public final c1 j0 = new c1(this);
    public final w0 l0 = new w0(this);
    public final LinkedHashMap m0 = new LinkedHashMap();

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14934a;
        public final int b;
        public final int c;
        public final Integer d;
        public final Integer e;
        public final Integer f;
        public final Integer g;
        public final Boolean h;

        public a(boolean z, int i, int i2, Integer num, Integer num2, Boolean bool, int i3) {
            Integer num3;
            i2 = (i3 & 4) != 0 ? R$string.picture3d_editor_save_dialog_title : i2;
            num = (i3 & 8) != 0 ? Integer.valueOf(R$string.picture3d_editor_save_dialog_msg) : num;
            num2 = (i3 & 16) != 0 ? Integer.valueOf(R$string.picture3d_editor_save_dialog_as_new) : num2;
            Integer num4 = null;
            if ((i3 & 32) != 0) {
                num3 = Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel);
            } else {
                num3 = null;
            }
            num4 = (i3 & 64) != 0 ? Integer.valueOf(R$string.picture3d_editor_save_dialog_overwrite_original) : num4;
            bool = (i3 & 128) != 0 ? Boolean.TRUE : bool;
            this.f14934a = z;
            this.b = i;
            this.c = i2;
            this.d = num;
            this.e = num2;
            this.f = num3;
            this.g = num4;
            this.h = bool;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14934a == (aVar = (a) obj).f14934a && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int a2 = l65.a(this.c, l65.a(this.b, Boolean.hashCode(this.f14934a) * 31, 31), 31);
            int i5 = 0;
            Integer num = this.d;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            int i6 = (a2 + i) * 31;
            Integer num2 = this.e;
            if (num2 == null) {
                i2 = 0;
            } else {
                i2 = num2.hashCode();
            }
            int i7 = (i6 + i2) * 31;
            Integer num3 = this.f;
            if (num3 == null) {
                i3 = 0;
            } else {
                i3 = num3.hashCode();
            }
            int i8 = (i7 + i3) * 31;
            Integer num4 = this.g;
            if (num4 == null) {
                i4 = 0;
            } else {
                i4 = num4.hashCode();
            }
            int i9 = (i8 + i4) * 31;
            Boolean bool = this.h;
            if (bool != null) {
                i5 = bool.hashCode();
            }
            return i9 + i5;
        }

        public final String toString() {
            return "SaveDialogActionInfo(needShowDialog=" + this.f14934a + ", uiSaveMode=" + this.b + ", titleResId=" + this.c + ", msgResId=" + this.d + ", positiveButtonTextResId=" + this.e + ", negativeButtonTextResId=" + this.f + ", neutralButtonTextResId=" + this.g + ", isShowCheckBox=" + this.h + ')';
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends n67<yde> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14935a;

        public a0(f fVar) {
            this.f14935a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final yde b() {
            return this.f14935a.f.peek();
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a1 implements kui<yde> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14936a;

        public a1(f fVar) {
            this.f14936a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final yde a(Object[] objArr) {
            Function0 function0;
            Boolean bool;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[0];
            if (TypeIntrinsics.isFunctionOfArity(obj, 0)) {
                function0 = (Function0) obj;
            } else {
                function0 = null;
            }
            boolean z = true;
            Object obj2 = objArr[1];
            if (obj2 instanceof Boolean) {
                bool = (Boolean) obj2;
            } else {
                bool = null;
            }
            if (bool != null) {
                z = bool.booleanValue();
            }
            f fVar = this.f14936a;
            yde s = fVar.f.a();
            if (s == null) {
                return null;
            }
            fVar.P(s, z);
            fVar.M(null, "performUndo");
            if (function0 != null) {
                function0.invoke();
            }
            return s;
        }
    }

    /* compiled from: OperatingVM.kt */
    @SourceDebugExtension({"SMAP\nOperatingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$SrcFileBitmapInfo\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2449:1\n45#2,4:2450\n1#3:2454\n*S KotlinDebug\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$SrcFileBitmapInfo\n*L\n2323#1:2450,4\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f14937a;
        public rba b;
        public final int c;

        public b(Bitmap bitmap, rba rba, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.f14937a = bitmap;
            this.b = rba;
            this.c = i;
        }

        public final void a(EditingVM editingVM) {
            rba rba;
            Unit unit;
            byte[] bArr;
            up9 up9;
            HdrImageType hdrImageType;
            up9 up92;
            float f;
            Intrinsics.checkNotNullParameter(editingVM, "editingVM");
            rba rba2 = this.b;
            if (h01.c()) {
                Gainmap gainmap = this.f14937a.getGainmap();
                byte[] bArr2 = null;
                r2 = null;
                UltraHdrInfo ultraHdrInfo = null;
                if (gainmap == null) {
                    kg8.K("getOrLog", "getOrLog:  is null.", null);
                    gainmap = null;
                }
                if (gainmap != null) {
                    UHdrMetadataPack uHdrMetadataPack = new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.e(gainmap));
                    Bitmap gainmapContents = gainmap.getGainmapContents();
                    Intrinsics.checkNotNullExpressionValue(gainmapContents, "getGainmapContents(...)");
                    rba = new up9(gainmapContents, uHdrMetadataPack);
                    unit = Unit.INSTANCE;
                } else {
                    rba = rba2;
                    unit = null;
                }
                if (unit == null && (editingVM.z().w() & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    a0k z = editingVM.z();
                    MetadataType metadataType = MetadataType.EXTENDED;
                    Object t = z.t(metadataType, "src.local.hdr.linear.mask");
                    if (t instanceof byte[]) {
                        bArr = (byte[]) t;
                    } else {
                        bArr = null;
                    }
                    if (bArr != null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.ALPHA_8;
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        w52.G(this.f14937a);
                        if (decodeByteArray != null) {
                            rba rba3 = this.b;
                            if (rba3 instanceof up9) {
                                up9 = (up9) rba3;
                            } else {
                                up9 = null;
                            }
                            if (up9 != null) {
                                hdrImageType = up9.a();
                            } else {
                                hdrImageType = null;
                            }
                            HdrImageType hdrImageType2 = HdrImageType.UHDR;
                            a0k a0k = editingVM.b;
                            if (hdrImageType == hdrImageType2) {
                                LocalHdrInfoStruct localHdrInfoStruct = (LocalHdrInfoStruct) a0k.v(metadataType, "local.hdr.meta.data");
                                if (localHdrInfoStruct != null) {
                                    f = localHdrInfoStruct.a().f9184a;
                                } else {
                                    f = 0.0f;
                                }
                                if (f > 4.0f) {
                                    Object t2 = a0k.t(metadataType, "ultra.hdr.info");
                                    if (t2 != null) {
                                        if (t2 instanceof Pair) {
                                            Pair pair = (Pair) t2;
                                            if (pair.getSecond() instanceof UltraHdrInfo) {
                                                Object second = pair.getSecond();
                                                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.oplus.gallery.addon.graphics.UltraHdrInfo");
                                                ultraHdrInfo = (UltraHdrInfo) second;
                                            }
                                        }
                                        kg8.H("OperatingVM", 3, new g(t2));
                                    }
                                    if (ultraHdrInfo != null) {
                                        up92 = new up9(decodeByteArray, new UHdrMetadataPack(ultraHdrInfo));
                                        rba2 = up92;
                                    }
                                }
                            }
                            Object t3 = a0k.t(metadataType, "local.hdr.meta.data");
                            if (t3 instanceof byte[]) {
                                bArr2 = (byte[]) t3;
                            }
                            if (bArr2 != null) {
                                up92 = new up9(decodeByteArray, new LHdrMetadataPack(bArr2));
                                if (!Boolean.getBoolean("feature_is_support_local_hdr_only")) {
                                    Gainmap c = vp9.c(decodeByteArray, this.f14937a, bArr2);
                                    if (c != null) {
                                        UltraHdrInfo e = com.oplus.gallery.addon.graphics.a.e(c);
                                        Bitmap gainmapContents2 = c.getGainmapContents();
                                        Intrinsics.checkNotNullExpressionValue(gainmapContents2, "getGainmapContents(...)");
                                        rba2 = new up9(gainmapContents2, new UHdrMetadataPack(e));
                                    } else {
                                        return;
                                    }
                                }
                                rba2 = up92;
                            }
                        } else {
                            return;
                        }
                    }
                }
                rba2 = rba;
            }
            this.b = rba2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14937a, bVar.f14937a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f14937a.hashCode() * 31;
            rba rba = this.b;
            if (rba == null) {
                i = 0;
            } else {
                i = rba.hashCode();
            }
            return Integer.hashCode(this.c) + ((hashCode + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SrcFileBitmapInfo(bitmap=");
            sb.append(this.f14937a);
            sb.append(", hdrImageContent=");
            sb.append(this.b);
            sb.append(", responseCode=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends n67<yh7> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14938a;

        public b0(f fVar) {
            this.f14938a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x01e3  */
        /* JADX WARNING: Removed duplicated region for block: B:114:0x01e6  */
        /* JADX WARNING: Removed duplicated region for block: B:132:0x022a A[LOOP:6: B:130:0x0224->B:132:0x022a, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:139:0x0254  */
        /* JADX WARNING: Removed duplicated region for block: B:147:0x026a  */
        /* JADX WARNING: Removed duplicated region for block: B:194:0x013d A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x0138  */
        @Override // com.oplus.aiunit.vision.n67
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.yh7 b() {
            /*
            // Method dump skipped, instructions count: 793
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.b0.b():java.lang.Object");
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b1 extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14939a;

        public b1(f fVar) {
            this.f14939a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            f.u(this.f14939a, num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14940a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EffectPattern.values().length];
            try {
                iArr[EffectPattern.SINGLE_EFFECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EffectPattern.SINGLE_EFFECT_WITH_CONTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EffectPattern.MULTI_EFFECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EffectPattern.MULTI_EFFECT_WITH_CONTEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14940a = iArr;
            int[] iArr2 = new int[FileSaveType.values().length];
            try {
                iArr2[FileSaveType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FileSaveType.SPECIALIZED_TO_NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[RecordFindType.values().length];
            try {
                iArr3[RecordFindType.FIND_LAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[RecordFindType.FIND_LAST_UNTIL_NON_PARAMETRIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[RecordFindType.FIND_FIRST.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[RecordFindType.FIND_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            c = iArr3;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function1<b65, Unit> {
        final /* synthetic */ f this$0;

        /* compiled from: OperatingVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$inputSourceObserver$1$1", f = "OperatingVM.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ b65 $it;
            int label;
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar, b65 b65, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = fVar;
                this.$it = b65;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecoverPreviewManager recoverPreviewManager = this.this$0.C;
                    b65 b65 = this.$it;
                    this.label = 1;
                    recoverPreviewManager.getClass();
                    Object collect = FlowKt.flowOn(FlowKt.flow(new RecoverPreviewManager$parseExtendData$2(recoverPreviewManager, b65, null)), Dispatchers.getIO()).collect(new xhi(recoverPreviewManager), this);
                    if (collect != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b65 b65) {
            invoke(b65);
            return Unit.INSTANCE;
        }

        public final void invoke(b65 b65) {
            Intrinsics.checkNotNullParameter(b65, "it");
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getIO(), null, new a(this.this$0, b65, null), 2, null);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c1 extends Lambda implements Function1<jsn, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c1(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jsn jsn) {
            invoke(jsn);
            return Unit.INSTANCE;
        }

        public final void invoke(jsn jsn) {
            this.this$0.C.m = jsn;
            kg8.c("RecoverPreviewManager", 3, iii.INSTANCE);
            this.this$0.I(jsn);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<qde, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14941a;

        public d(f fVar) {
            this.f14941a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:103:0x01e0  */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x023d  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x010c  */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x0120  */
        /* JADX WARNING: Removed duplicated region for block: B:85:0x0196  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.qde r29) {
            /*
            // Method dump skipped, instructions count: 1119
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.d.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends irk<e, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14942a;

        public d0(f fVar) {
            this.f14942a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(e eVar) {
            e eVar2 = eVar;
            Intrinsics.checkNotNullParameter(eVar2, BusinessConstants.PARAM_ARG);
            f fVar = this.f14942a;
            k8i<e> k8i = fVar.h;
            if (k8i != null) {
                k8i.a(eVar2);
            }
            fVar.T();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d1 extends Lambda implements Function1<yde, Boolean> {
        public static final d1 INSTANCE = new d1();

        public d1() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            String e = yde.e();
            AvEffect.c0.f14097a.getClass();
            return Boolean.valueOf(Intrinsics.areEqual(e, AvEffect.c0.b));
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ jsn $watermarkInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(jsn jsn) {
            super(0);
            this.$watermarkInfo = jsn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addWatermarkIfNeedWhenUndo: hasWatermark=");
            jsn jsn = this.$watermarkInfo;
            sb.append(jsn != null ? Boolean.valueOf(jsn.i()) : null);
            return sb.toString();
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final e0 INSTANCE = new e0();

        public e0() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            boolean z;
            Intrinsics.checkNotNullParameter(entry, "it");
            if (entry.getKey() instanceof syn) {
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                if (((syn) key).o()) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e1 extends irk<bge, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14943a;

        public e1(f fVar) {
            this.f14943a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(bge bge) {
            bge bge2 = bge;
            Intrinsics.checkNotNullParameter(bge2, BusinessConstants.PARAM_ARG);
            k8i<bge> k8i = this.f14943a.j;
            if (k8i != null) {
                k8i.a(bge2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.operating.f$f  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0951f extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final C0951f INSTANCE = new C0951f();

        public C0951f() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            boolean z;
            Intrinsics.checkNotNullParameter(entry, "it");
            if (entry.getKey() instanceof syn) {
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                if (((syn) key).o()) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OperatingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$notifyToSave$1", f = "OperatingVM.kt", i = {}, l = {759}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class f0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $editorSaveStatus;
        int label;
        final /* synthetic */ f this$0;

        /* compiled from: OperatingVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ ContentEditFileProcessType $contentEditProcess;
            final /* synthetic */ int $editorSaveStatus;
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar, ContentEditFileProcessType contentEditFileProcessType, int i) {
                super(0);
                this.this$0 = fVar;
                this.$contentEditProcess = contentEditFileProcessType;
                this.$editorSaveStatus = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                xpa xpa = this.this$0.c;
                if (xpa != null) {
                    han.e(xpa, "OutputVM/SaveFile", this.$contentEditProcess, Integer.valueOf(this.$editorSaveStatus));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(f fVar, int i, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.this$0 = fVar;
            this.$editorSaveStatus = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f0(this.this$0, this.$editorSaveStatus, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x0052  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x008a  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00b3  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00c7  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00ca  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00db  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00e3  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00e7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
            // Method dump skipped, instructions count: 242
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.f0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ yde $nextRecord;
        final /* synthetic */ yde $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(yde yde, yde yde2) {
            super(0);
            this.$record = yde;
            this.$nextRecord = yde2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "applyEffect: record = " + this.$record + " , nextRecord = " + this.$nextRecord;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g0 implements ie7 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14944a;
        public final /* synthetic */ gmd<Unit> b;

        public g0(f fVar, gmd<Unit> gmd) {
            this.f14944a = fVar;
            this.b = gmd;
        }

        @Override // com.oplus.aiunit.vision.ie7
        public final void a(boolean z, boolean z2) {
            nl.f("[cancel] onExitPage: isConfirm = ", z, "OperatingVM", null);
            f fVar = this.f14944a;
            xpa xpa = fVar.c;
            if (xpa != null) {
                xpa.m("OperatingAction/Cancel", this.b);
            }
            fVar.C(z);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14945a;

        public h(f fVar) {
            this.f14945a = fVar;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            yde yde;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 2) {
                Object obj = objArr[0];
                Boolean bool = null;
                if (obj instanceof yde) {
                    yde = (yde) obj;
                } else {
                    yde = null;
                }
                if (yde != null) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        bool = (Boolean) obj2;
                    }
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        f fVar = this.f14945a;
                        fVar.f9810a.b.m(yde, booleanValue);
                        lee lee = fVar.f;
                        yde p = lee.peek();
                        kg8.c("OperatingVM", 5, new gfe(yde, p));
                        if (Intrinsics.areEqual(p, yde)) {
                            lee.pop();
                        } else if (p != null && !Intrinsics.areEqual(p, yde)) {
                            kg8.H("OperatingVM", 5, hfe.INSTANCE);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Integer $autoSelectStrategyID;
        final /* synthetic */ Integer $currentStrategyID;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(Integer num, Integer num2) {
            super(0);
            this.$currentStrategyID = num;
            this.$autoSelectStrategyID = num2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(this.$currentStrategyID, this.$autoSelectStrategyID));
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class i implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14946a;

        public i(f fVar) {
            this.f14946a = fVar;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            yde yde;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 2) {
                Object obj = objArr[0];
                Boolean bool = null;
                if (obj instanceof yde) {
                    yde = (yde) obj;
                } else {
                    yde = null;
                }
                if (yde != null) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        bool = (Boolean) obj2;
                    }
                    if (bool != null) {
                        this.f14946a.f9810a.b.m(yde, bool.booleanValue());
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends irk<rde, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14947a;

        public i0(f fVar) {
            this.f14947a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(rde rde) {
            rde rde2 = rde;
            Intrinsics.checkNotNullParameter(rde2, BusinessConstants.PARAM_ARG);
            k8i<rde> k8i = this.f14947a.r;
            if (k8i != null) {
                k8i.a(rde2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasNotOliveEdit;
        final /* synthetic */ boolean $isOlive;
        final /* synthetic */ FileSaveType $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(FileSaveType fileSaveType, boolean z, boolean z2) {
            super(0);
            this.$it = fileSaveType;
            this.$isOlive = z;
            this.$hasNotOliveEdit = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOliveSaveTypeIfNeed] fileSaveType = " + this.$it + ", isOlive = " + this.$isOlive + ", hasNotOliveEdit = " + this.$hasNotOliveEdit;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        final /* synthetic */ yde $lastRecord;
        final /* synthetic */ yde $parentRecord;
        final /* synthetic */ yde $redoRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(yde yde, yde yde2, yde yde3) {
            super(0);
            this.$lastRecord = yde;
            this.$redoRecord = yde2;
            this.$parentRecord = yde3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "performRedo.redoSingle: lastRecord = " + this.$lastRecord + " , redoRecord = " + this.$redoRecord + ", parentRecord = " + this.$parentRecord;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<yde, Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            String e = yde.e();
            AvEffect.z.f14127a.getClass();
            return Boolean.valueOf(!Intrinsics.areEqual(e, AvEffect.z.b));
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends Lambda implements Function1<yde, Boolean> {
        final /* synthetic */ yde $redoRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(yde yde) {
            super(1);
            this.$redoRecord = yde;
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            return Boolean.valueOf(yde.k(this.$redoRecord) && this.$redoRecord != yde);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends irk<CompareTarget, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14948a;

        public l(f fVar) {
            this.f14948a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(CompareTarget compareTarget) {
            CompareTarget compareTarget2 = compareTarget;
            Intrinsics.checkNotNullParameter(compareTarget2, BusinessConstants.PARAM_ARG);
            k8i<CompareTarget> k8i = this.f14948a.g;
            if (k8i != null) {
                k8i.a(compareTarget2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class l0 extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.b, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            bge bge;
            Intrinsics.checkNotNullParameter(bVar, "it");
            f fVar = this.this$0;
            xpa xpa = fVar.c;
            if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
                bge = new bge(0);
            }
            boolean e = l22.e(bge.f2357a);
            kg8.c("OperatingVM", 3, new lfe(bVar, e));
            if (e) {
                boolean z = bVar instanceof b.C0955b;
                k8i<CompareTarget> k8i = fVar.g;
                if (z) {
                    CompareTarget compareTarget = CompareTarget.RecoverEffect;
                    if (k8i != null) {
                        k8i.a(compareTarget);
                    }
                } else if (bVar instanceof b.a) {
                    CompareTarget compareTarget2 = CompareTarget.PreEffect;
                    if (k8i != null) {
                        k8i.a(compareTarget2);
                    }
                }
            }
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[confirm] confirmed at firstPage，ignore";
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class m0 implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14949a;

        public m0(f fVar) {
            this.f14949a = fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:66:0x0143  */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x014f  */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r10) {
            /*
            // Method dump skipped, instructions count: 412
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.m0.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class n implements ie7 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14950a;
        public final /* synthetic */ gmd<Unit> b;
        public final /* synthetic */ Function1<Boolean, Unit> c;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public n(f fVar, gmd<Unit> gmd, Function1<? super Boolean, Unit> function1) {
            this.f14950a = fVar;
            this.b = gmd;
            this.c = function1;
        }

        @Override // com.oplus.aiunit.vision.ie7
        public final void a(boolean z, boolean z2) {
            nl.f("[confirm] onExitPage: isConfirm = ", z, "OperatingVM", null);
            f fVar = this.f14950a;
            xpa xpa = fVar.c;
            if (xpa != null) {
                xpa.m("OperatingAction/Confirm", this.b);
            }
            if (!z2) {
                fVar.w = false;
            } else {
                this.c.invoke(Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends Lambda implements Function1<yde, Boolean> {
        public static final n0 INSTANCE = new n0();

        public n0() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            return Boolean.TRUE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            Intrinsics.checkNotNullParameter(ioa, "it");
            this.this$0.T();
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends irk<zde, d4a> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14951a;

        public o0(f fVar) {
            this.f14951a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final d4a b(zde zde) {
            zde zde2 = zde;
            Intrinsics.checkNotNullParameter(zde2, BusinessConstants.PARAM_ARG);
            f fVar = this.f14951a;
            yde yde = null;
            if (fVar.v) {
                kg8.G(3, "OperatingVM", "notifyRecordStep: current is exiting, no need apply this record, return null.");
                return null;
            }
            yde yde2 = zde2.f12955a;
            boolean j = yde2.j();
            jfe jfe = new jfe(yde2);
            lee lee = fVar.f;
            if (j) {
                yde = lee.l(jfe, true);
            } else {
                e9a h = fVar.h();
                if (h != null) {
                    int u = h.u();
                    lee.getClass();
                    Intrinsics.checkNotNullParameter(jfe, "predicate");
                    yde = (yde) CollectionsKt.firstOrNull((List<? extends Object>) lee.o(lee, u, true, jfe, false, true, 4));
                }
            }
            OperatingType operatingType = zde2.b;
            boolean applyEffect = operatingType.getApplyEffect();
            boolean z = zde2.c;
            if (applyEffect) {
                fVar.w(yde2, yde, z);
            } else if (operatingType.getUndoEffect()) {
                fVar.P(yde2, z);
            }
            if (operatingType.getApplyRecord() && yde2 != yde) {
                lee.push(yde2);
                fVar.M(yde2, "notifyRecordStep");
                fVar.T();
            }
            return fVar.f9810a.b.r(yde2);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<List<? extends yde>, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends yde> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends yde> list) {
            Intrinsics.checkNotNullParameter(list, "abandonedRecords");
            this.this$0.N(list, true);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class p0 implements RecoverPreviewManager.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14952a;

        public p0(f fVar) {
            this.f14952a = fVar;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.b
        public final void a(oa3 oa3) {
            OriginThumbnailParseState originThumbnailParseState;
            boolean z;
            f fVar = this.f14952a;
            xpa xpa = fVar.c;
            if (xpa != null) {
                originThumbnailParseState = (OriginThumbnailParseState) han.b(xpa, "InputArgumentsVM/OriginFileParseState");
            } else {
                originThumbnailParseState = null;
            }
            if (originThumbnailParseState == OriginThumbnailParseState.HAS_PARSE) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f.r(fVar, true, oa3);
            } else if (oa3 != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.f14952a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new n(fVar, true, oa3, null), 2, null);
            } else {
                f.r(fVar, true, oa3);
            }
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.b
        public final void b(mse mse) {
            boolean z;
            b65 b65;
            Intrinsics.checkNotNullParameter(mse, "parametricDataSource");
            f fVar = this.f14952a;
            k8i<mse> k8i = fVar.u;
            if (k8i != null) {
                k8i.a(mse);
            }
            xpa xpa = fVar.c;
            if (xpa == null || (b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource")) == null) {
                z = false;
            } else {
                z = b65.i;
            }
            if (!fVar.f.f6730a.e().isEmpty()) {
                return;
            }
            if (mse.b || z) {
                f.u(fVar, 0);
            }
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends irk<z86, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14953a;

        public q(f fVar) {
            this.f14953a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(z86 z86) {
            z86 z862 = z86;
            Intrinsics.checkNotNullParameter(z862, BusinessConstants.PARAM_ARG);
            k8i<z86> k8i = this.f14953a.p;
            if (k8i != null) {
                k8i.a(z862);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class q0 extends Lambda implements Function1<jsn, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jsn jsn) {
            invoke(jsn);
            return Unit.INSTANCE;
        }

        public final void invoke(jsn jsn) {
            RecoverPreviewManager recoverPreviewManager = this.this$0.C;
            recoverPreviewManager.m = jsn;
            recoverPreviewManager.f |= 8;
            Job unused = BuildersKt__Builders_commonKt.launch$default(recoverPreviewManager, null, null, new zhi(recoverPreviewManager, null), 3, null);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14954a;

        public r(f fVar) {
            this.f14954a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            this.f14954a.f.i();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class r0 extends Lambda implements Function0<String> {
        public static final r0 INSTANCE = new r0();

        public r0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeRecordList: list is null or empty, got nothing to remove.";
        }
    }

    /* compiled from: OperatingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$exitCurrentPage$1", f = "OperatingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class s extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<yde> $list;
        final /* synthetic */ qlc $mediaItem;
        int label;
        final /* synthetic */ f this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(qlc qlc, List<? extends yde> list, f fVar, Continuation<? super s> continuation) {
            super(2, continuation);
            this.$mediaItem = qlc;
            this.$list = list;
            this.this$0 = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.$mediaItem, this.$list, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int i;
            String str;
            int i2;
            String str2;
            String str3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qlc qlc = this.$mediaItem;
                List<yde> list = this.$list;
                f fVar = this.this$0;
                int i3 = fVar.x;
                LinkedHashMap linkedHashMap = fVar.A;
                Intrinsics.checkNotNullParameter(linkedHashMap, "secondEditCompletionMap");
                tm4 tm4 = new tm4();
                boolean z2 = true;
                String str4 = "";
                if (qlc != null) {
                    String w = qlc.w();
                    if (w == null) {
                        w = str4;
                    } else {
                        Intrinsics.checkNotNull(w);
                    }
                    if (w.length() > 100) {
                        str2 = w.substring(w.length() - 100, w.length());
                        Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
                    } else {
                        str2 = w;
                    }
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    tm4.f10415a = str2;
                    String str5 = qlc.R() + " x " + qlc.y();
                    Intrinsics.checkNotNullParameter(str5, "<set-?>");
                    tm4.d = str5;
                    String valueOf = String.valueOf(qlc.q());
                    Intrinsics.checkNotNullParameter(valueOf, "<set-?>");
                    tm4.c = valueOf;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    Intrinsics.checkNotNullParameter(w, "filePath");
                    Intrinsics.checkNotNullParameter(context, "context");
                    ArrayList e = cjj.e(w);
                    if (e == null || !(!e.isEmpty())) {
                        z2 = false;
                    }
                    if (z2) {
                        String string = context.getString(com.oplus.gallery.basebiz.R$string.base_join_symbol);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        str3 = CollectionsKt___CollectionsKt.joinToString$default(e, string, null, null, 0, null, null, 62, null);
                    } else {
                        str3 = str4;
                    }
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    tm4.i = str3;
                }
                if (list != null) {
                    int i4 = 0;
                    boolean z3 = false;
                    String str6 = str4;
                    for (yde yde : list) {
                        if (i4 < 6) {
                            if (Intrinsics.areEqual(yde.e(), "FilterEffect")) {
                                str = String.valueOf(yde.d().get("key_old_filter_type"));
                            } else {
                                str = str4;
                            }
                            if (!Intrinsics.areEqual(yde.e(), "FilterEffect") || !Intrinsics.areEqual(str, str4)) {
                                if (Intrinsics.areEqual("AiRepairEffect", yde.e())) {
                                    StringBuilder a2 = wdo.a(str6);
                                    Object obj2 = yde.d().get(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND);
                                    if (Intrinsics.areEqual(obj2, Constant.CMD_DEBLUR)) {
                                        i2 = 32;
                                    } else if (Intrinsics.areEqual(obj2, Constant.CMD_DEREFRESH)) {
                                        i2 = 33;
                                    } else {
                                        i2 = 0;
                                    }
                                    str6 = kj1.a(a2, i2, '|');
                                } else if (gm4.a(yde.e()) > 0) {
                                    StringBuilder a3 = wdo.a(str6);
                                    a3.append(gm4.a(yde.e()));
                                    a3.append('|');
                                    str6 = a3.toString();
                                }
                                i4++;
                            }
                        }
                        if (!z3 && Intrinsics.areEqual(yde.e(), "AdjustEffect")) {
                            ArrayMap<String, Object> d = yde.d();
                            StringBuffer stringBuffer = new StringBuffer("one:");
                            Object obj3 = d.get(Const.KEY_ADJUSTMENT_AUTO);
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj3).floatValue()));
                            stringBuffer.append("|br:");
                            Object obj4 = d.get(Const.KEY_ADJUSTMENT_BRIGHTNESS);
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj4).floatValue()));
                            stringBuffer.append("|bril:");
                            Object obj5 = d.get(Const.KEY_ADJUSTMENT_BRILLIANCE);
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj5).floatValue()));
                            stringBuffer.append("|con:");
                            Object obj6 = d.get(Const.KEY_ADJUSTMENT_CONTRAST);
                            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj6).floatValue()));
                            stringBuffer.append("|sa:");
                            Object obj7 = d.get(Const.KEY_ADJUSTMENT_SATURATION);
                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj7).floatValue()));
                            stringBuffer.append("|nsa:");
                            Object obj8 = d.get(Const.KEY_ADJUSTMENT_VIBRANCE);
                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj8).floatValue()));
                            stringBuffer.append("|exp:");
                            Object obj9 = d.get(Const.KEY_ADJUSTMENT_EXPOSURE);
                            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj9).floatValue()));
                            stringBuffer.append("|hi:");
                            Object obj10 = d.get(Const.KEY_ADJUSTMENT_HIGHLIGHT);
                            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj10).floatValue()));
                            stringBuffer.append("|bl:");
                            Object obj11 = d.get(Const.KEY_ADJUSTMENT_BLACKPOINT);
                            Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj11).floatValue()));
                            stringBuffer.append("|sha:");
                            Object obj12 = d.get(Const.KEY_ADJUSTMENT_SHADOW);
                            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj12).floatValue()));
                            stringBuffer.append("|tem:");
                            Object obj13 = d.get(Const.KEY_ADJUSTMENT_TEMPERATURE);
                            Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj13).floatValue()));
                            stringBuffer.append("|tint:");
                            Object obj14 = d.get(Const.KEY_ADJUSTMENT_TINT);
                            Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj14).floatValue()));
                            stringBuffer.append("|sha:");
                            Object obj15 = d.get(Const.KEY_ADJUSTMENT_SHARPEN);
                            Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj15).floatValue()));
                            stringBuffer.append("|noi:");
                            Object obj16 = d.get(Const.KEY_ADJUSTMENT_DENOISE);
                            Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj16).floatValue()));
                            stringBuffer.append("|cla:");
                            Object obj17 = d.get(Const.KEY_ADJUSTMENT_DEFINITION);
                            Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj17).floatValue()));
                            stringBuffer.append("|vig:");
                            Object obj18 = d.get(Const.KEY_ADJUSTMENT_VIGNETTE);
                            Intrinsics.checkNotNull(obj18, "null cannot be cast to non-null type kotlin.Float");
                            stringBuffer.append(gm4.b(((Float) obj18).floatValue()));
                            String stringBuffer2 = stringBuffer.toString();
                            Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
                            Intrinsics.checkNotNullParameter(stringBuffer2, "<set-?>");
                            tm4.e = stringBuffer2;
                            z3 = true;
                        }
                    }
                    str4 = str6;
                }
                if (str4.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str7 = StringsKt__StringsKt.substringBeforeLast$default(str4, "|", (String) null, 2, (Object) null);
                    Intrinsics.checkNotNullParameter(str7, "<set-?>");
                    tm4.f = str7;
                }
                if (qlc != null) {
                    if (vlc.r(qlc)) {
                        i = 1;
                    } else if (t0d.h(qlc.H())) {
                        i = 2;
                    }
                    tm4.b = i;
                    String valueOf2 = String.valueOf(System.currentTimeMillis() - fVar.y);
                    Intrinsics.checkNotNullParameter(valueOf2, "<set-?>");
                    tm4.g = valueOf2;
                    tm4.h = i3;
                    String str8 = StringsKt__StringsJVMKt.replace$default(linkedHashMap.toString(), "=", "：", false, 4, (Object) null);
                    Intrinsics.checkNotNullParameter(str8, "<set-?>");
                    tm4.j = str8;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new em4(tm4, null), 2, null);
                    return Unit.INSTANCE;
                }
                i = 0;
                tm4.b = i;
                String valueOf2 = String.valueOf(System.currentTimeMillis() - fVar.y);
                Intrinsics.checkNotNullParameter(valueOf2, "<set-?>");
                tm4.g = valueOf2;
                tm4.h = i3;
                String str8 = StringsKt__StringsJVMKt.replace$default(linkedHashMap.toString(), "=", "：", false, 4, (Object) null);
                Intrinsics.checkNotNullParameter(str8, "<set-?>");
                tm4.j = str8;
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new em4(tm4, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class s0 extends Lambda implements Function1<a0k, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $abandonEffect;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s0(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$abandonEffect = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a0k a0k) {
            invoke(a0k);
            return Unit.INSTANCE;
        }

        public final void invoke(a0k a0k) {
            Intrinsics.checkNotNullParameter(a0k, "$this$renderOnce");
            this.$abandonEffect.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends irk<String, List<? extends yde>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14955a;

        public t(f fVar) {
            this.f14955a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final List<? extends yde> b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            return lee.k(this.f14955a.f, 0, new j(str2), 3);
        }
    }

    /* compiled from: OperatingVM.kt */
    @SourceDebugExtension({"SMAP\nOperatingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$removeRecordList$abandonEffect$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2449:1\n1360#2:2450\n1446#2,5:2451\n1855#2,2:2456\n*S KotlinDebug\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$removeRecordList$abandonEffect$1\n*L\n1119#1:2450\n1119#1:2451,5\n1119#1:2456,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class t0 extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ List<yde> $abandonedRecords;
        final /* synthetic */ Function2<yde, Boolean, Unit> $removeAbandonedEffect;
        final /* synthetic */ f this$0;

        /* compiled from: OperatingVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<yde, Boolean> {
            final /* synthetic */ yde $abandoned;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(yde yde) {
                super(1);
                this.$abandoned = yde;
            }

            public final Boolean invoke(yde yde) {
                Intrinsics.checkNotNullParameter(yde, "it");
                return Boolean.valueOf(yde.k(this.$abandoned));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.yde, ? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t0(List<? extends yde> list, Function2<? super yde, ? super Boolean, Unit> function2, f fVar) {
            super(1);
            this.$abandonedRecords = list;
            this.$removeAbandonedEffect = function2;
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            yde yde;
            ArrayList arrayList = new ArrayList();
            for (yde yde2 : this.$abandonedRecords) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, yde2.m());
            }
            Function2<yde, Boolean, Unit> function2 = this.$removeAbandonedEffect;
            f fVar = this.this$0;
            for (yde yde3 : CollectionsKt.reversed(arrayList)) {
                if (!yde3.i()) {
                    function2.invoke(yde3, Boolean.valueOf(z));
                } else {
                    boolean j = yde3.j();
                    a aVar = new a(yde3);
                    lee lee = fVar.f;
                    if (j) {
                        yde = lee.l(aVar, true);
                    } else {
                        e9a h = fVar.h();
                        if (h != null) {
                            int u = h.u();
                            lee.getClass();
                            Intrinsics.checkNotNullParameter(aVar, "predicate");
                            yde = (yde) CollectionsKt.firstOrNull((List<? extends Object>) lee.o(lee, u, true, aVar, false, true, 4));
                        } else {
                            yde = null;
                        }
                    }
                    if (yde == null) {
                        function2.invoke(yde3, Boolean.valueOf(z));
                    } else if (yde.d().isEmpty()) {
                        function2.invoke(yde3, Boolean.valueOf(z));
                    } else {
                        a0k.C(fVar.f9810a.b, yde3, yde, false, 12);
                    }
                }
            }
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends irk<String, List<? extends yde>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14956a;

        public u(f fVar) {
            this.f14956a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final List<? extends yde> b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            return lee.k(this.f14956a.f, 0, new k(str2), 3);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class u0 extends Lambda implements Function2<yde, Boolean, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u0(f fVar) {
            super(2);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(yde yde, Boolean bool) {
            invoke(yde, bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(yde yde, boolean z) {
            Intrinsics.checkNotNullParameter(yde, "abandoned");
            this.this$0.f9810a.b.G(yde, true, z, true);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends irk<String, List<? extends yde>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14957a;

        public v(f fVar) {
            this.f14957a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final List<? extends yde> b(String str) {
            Intrinsics.checkNotNullParameter(str, BusinessConstants.PARAM_ARG);
            return this.f14957a.f.c;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class v0 extends Lambda implements Function1<lcj, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(lcj lcj) {
            invoke(lcj);
            return Unit.INSTANCE;
        }

        public final void invoke(lcj lcj) {
            Intrinsics.checkNotNullParameter(lcj, "it");
            t58.c(new StringBuilder("[saveResultObserver] resultDesc:"), lcj.b, "OperatingVM", 3);
            f fVar = this.this$0;
            fVar.getClass();
            kg8.c("OperatingVM", 3, nfe.INSTANCE);
            k8i<SaveStatus> k8i = fVar.q;
            if (k8i != null) {
                k8i.a(SaveStatus.SAVE_COMPLETE);
            }
            pnn.b();
            int i = lcj.f6709a;
            if (i == 0) {
                this.this$0.C(true);
            } else if (i == 1) {
                f.q(this.this$0, com.oplus.gallery.basebiz.R$string.common_collage_low_memory_to_save);
            } else if (i == 2) {
                f.q(this.this$0, com.oplus.gallery.basebiz.R$string.common_collage_too_large_to_save);
            } else if (i == 3) {
                f.q(this.this$0, com.oplus.gallery.basebiz.R$string.common_saving_failure);
            } else if (i == 6) {
                k8i<BackType> k8i2 = this.this$0.k;
                if (k8i2 != null) {
                    k8i2.a(BackType.LAST_PAGE);
                }
                k8i<BackType> k8i3 = this.this$0.k;
                if (k8i3 != null) {
                    k8i3.a(BackType.FINISH_PAGE);
                }
            }
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends irk<String, yde> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14958a;

        public w(f fVar) {
            this.f14958a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final yde b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            return this.f14958a.f.l(new l(str2), false);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class w0 extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ f this$0;

        /* compiled from: OperatingVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$sessionCreateObserver$1$1", f = "OperatingVM.kt", i = {}, l = {587}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecoverPreviewManager recoverPreviewManager = this.this$0.C;
                    this.label = 1;
                    recoverPreviewManager.getClass();
                    Object collect = FlowKt.flowOn(FlowKt.flow(new vhi(recoverPreviewManager, null)), Dispatchers.getIO()).collect(new whi(recoverPreviewManager), this);
                    if (collect != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            f fVar = this.this$0;
            Job unused = BuildersKt__Builders_commonKt.launch$default(fVar, null, null, new a(fVar, null), 3, null);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class x extends irk<String, yde> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14959a;

        public x(f fVar) {
            this.f14959a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final yde b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            return this.f14959a.f.l(new m(str2), true);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class x0 extends irk<qs, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14960a;

        public x0(f fVar) {
            this.f14960a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(qs qsVar) {
            qs qsVar2 = qsVar;
            Intrinsics.checkNotNullParameter(qsVar2, BusinessConstants.PARAM_ARG);
            LinkedHashMap linkedHashMap = this.f14960a.m0;
            Integer valueOf = Integer.valueOf(qsVar2.f9140a);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(valueOf, obj);
            }
            Set set = (Set) obj;
            boolean z = qsVar2 instanceof qs.a;
            ps psVar = qsVar2.b;
            if (z) {
                set.add(psVar);
            } else if (qsVar2 instanceof qs.b) {
                set.remove(psVar);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class y extends irk<String, List<? extends yde>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14961a;

        public y(f fVar) {
            this.f14961a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final List<? extends yde> b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            lee lee = this.f14961a.f;
            lee.getClass();
            Intrinsics.checkNotNullParameter(str2, "effectName");
            return lee.o(lee, 0, false, new jee(str2), true, false, 39);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class y0 extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y0(f fVar) {
            super(1);
            this.this$0 = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.T();
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends irk<x18, List<? extends yde>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14962a;

        public z(f fVar) {
            this.f14962a = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final List<? extends yde> b(x18 x18) {
            x18 x182 = x18;
            Intrinsics.checkNotNullParameter(x182, BusinessConstants.PARAM_ARG);
            return this.f14962a.D(x182);
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class z0 implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f14963a;

        public z0(f fVar) {
            this.f14963a = fVar;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            yde yde;
            Boolean bool;
            boolean z;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            boolean z2 = false;
            Object obj = objArr[0];
            Boolean bool2 = null;
            if (obj instanceof yde) {
                yde = (yde) obj;
            } else {
                yde = null;
            }
            if (yde != null) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Boolean) {
                    bool = (Boolean) obj2;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = false;
                }
                Object obj3 = objArr[2];
                if (obj3 instanceof Boolean) {
                    bool2 = (Boolean) obj3;
                }
                if (bool2 != null) {
                    z2 = bool2.booleanValue();
                }
                kg8.c("OperatingVM", 3, new p(yde, z));
                f fVar = this.f14963a;
                if (z2 && Intrinsics.areEqual(fVar.f.peek(), yde)) {
                    fVar.f.pop();
                }
                fVar.P(yde, z);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        lee lee = new lee();
        this.f = lee;
        d0 d0Var = new d0(this);
        this.i = d0Var;
        x0 x0Var = new x0(this);
        this.B = x0Var;
        this.C = new RecoverPreviewManager(lee, editingVM, this.d, new p0(this));
        q qVar = new q(this);
        this.D = qVar;
        i0 i0Var = new i0(this);
        l lVar = new l(this);
        this.E = lVar;
        e1 e1Var = new e1(this);
        this.F = e1Var;
        d dVar = new d(this);
        this.G = dVar;
        r rVar = new r(this);
        this.H = rVar;
        b1 b1Var = new b1(this);
        this.O = b1Var;
        o0 o0Var = new o0(this);
        this.P = o0Var;
        i iVar = new i(this);
        this.Q = iVar;
        h hVar = new h(this);
        this.R = hVar;
        a1 a1Var = new a1(this);
        this.S = a1Var;
        w wVar = new w(this);
        this.T = wVar;
        b0 b0Var = new b0(this);
        this.U = b0Var;
        a0 a0Var = new a0(this);
        this.V = a0Var;
        z zVar = new z(this);
        this.W = zVar;
        x xVar = new x(this);
        this.X = xVar;
        u uVar = new u(this);
        this.Y = uVar;
        m0 m0Var = new m0(this);
        this.Z = m0Var;
        t tVar = new t(this);
        this.a0 = tVar;
        y yVar = new y(this);
        this.b0 = yVar;
        v vVar = new v(this);
        this.c0 = vVar;
        z0 z0Var = new z0(this);
        this.k0 = z0Var;
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.k("OperatingVM/CompareTarget", lVar);
            this.j = xpa.k("OperatingVM/OperatingViewState", e1Var);
            this.k = xpa.j(null, "OperatingVM/BackType");
            this.l = xpa.j(null, "OperatingVM/WatermarkRecordRecoverEffect");
            this.m = xpa.j(null, "OperatingVM/EffectUsage");
            this.n = xpa.j(null, "OperatingVM/ModifyState");
            this.o = xpa.j(null, "OperatingVM/Record");
            this.t = xpa.j(null, "OperatingVM/OperatingMemo");
            this.q = xpa.j(null, "OperatingAction/SaveStatus");
            this.p = xpa.k("OperatingVM/ImagePack", qVar);
            this.r = xpa.k("OperatingVM/OperatingAnimatorUpdate", i0Var);
            this.h = xpa.k("OperatingVM/UpdateModifyStrategy", d0Var);
            xpa.o("OperatingVM/SetInterceptor", x0Var);
            xpa.o("OperatingVM/Action", dVar);
            xpa.o("OperatingVM/EnterSub", rVar);
            xpa.o("OperatingVM/RecordStep", o0Var);
            xpa.o("OperatingVM/CancelEffect", iVar);
            xpa.o("OperatingVM/CancelEffectAndRecord", hVar);
            xpa.o("OperatingVM/UndoStackAndEffect", a1Var);
            xpa.o("OperatingVM/UpdateRecoverBtn", b1Var);
            xpa.o("OperatingVM/FindRecord", wVar);
            xpa.o("OperatingVM/FindTopRecord", a0Var);
            xpa.o("OperatingVM/FindSpecificRecords", zVar);
            xpa.o("OperatingVM/FindRecordUntilNonParametric", xVar);
            xpa.o("OperatingVM/FindALLRecord", uVar);
            xpa.o("OperatingVM/CollectContentEdit", m0Var);
            xpa.o("OperatingVM/FindALLOperatingRecords", tVar);
            xpa.o("OperatingVM/FindRecordsAfterNonparametric", yVar);
            xpa.o("OperatingVM/FindImportRecords", vVar);
            xpa.o("OperatingVM/ExportData", b0Var);
            xpa.o("Pipeline/EffectOnlyUndo", z0Var);
            this.y = System.currentTimeMillis();
        }
    }

    public static final void L(f fVar, yde yde, yde yde2) {
        yde l2 = fVar.f.l(new k0(yde), yde.i());
        kg8.c("OperatingVM", 3, new j0(l2, yde, yde2));
        fVar.w(yde, l2, false);
        fVar.U(yde, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object o(com.oplus.gallery.photoeditor.editingvvm.operating.f r7, kotlin.coroutines.Continuation r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.oplus.gallery.photoeditor.editingvvm.operating.h
            if (r0 == 0) goto L_0x0016
            r0 = r8
            com.oplus.gallery.photoeditor.editingvvm.operating.h r0 = (com.oplus.gallery.photoeditor.editingvvm.operating.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.photoeditor.editingvvm.operating.h r0 = new com.oplus.gallery.photoeditor.editingvvm.operating.h
            r0.<init>(r7, r8)
        L_0x001b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0082
        L_0x0031:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0039:
            java.lang.Object r7 = r0.L$0
            com.oplus.gallery.photoeditor.editingvvm.operating.f r7 = (com.oplus.gallery.photoeditor.editingvvm.operating.f) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0069
        L_0x0041:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r7
            r0.label = r4
            kotlin.coroutines.SafeContinuation r8 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r8.<init>(r2)
            com.oplus.aiunit.vision.tee r2 = new com.oplus.aiunit.vision.tee
            r2.<init>(r8)
            r7.z(r2)
            java.lang.Object r8 = r8.getOrThrow()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r2) goto L_0x0066
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L_0x0066:
            if (r8 != r1) goto L_0x0069
            goto L_0x0092
        L_0x0069:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            int r2 = com.oplus.gallery.photoeditor.R$id.editor_id_text_action_done
            r5 = 0
            r0.L$0 = r5
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r7 = r7.A(r2, r0)
            if (r7 != r1) goto L_0x007f
            goto L_0x0092
        L_0x007f:
            r6 = r8
            r8 = r7
            r7 = r6
        L_0x0082:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x008d
            if (r7 == 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r4 = 0
        L_0x008e:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
        L_0x0092:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.o(com.oplus.gallery.photoeditor.editingvvm.operating.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object p(com.oplus.gallery.photoeditor.editingvvm.operating.f r12, kotlin.coroutines.Continuation r13) {
        /*
            r12.getClass()
            boolean r0 = r13 instanceof com.oplus.gallery.photoeditor.editingvvm.operating.i
            if (r0 == 0) goto L_0x0016
            r0 = r13
            com.oplus.gallery.photoeditor.editingvvm.operating.i r0 = (com.oplus.gallery.photoeditor.editingvvm.operating.i) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.photoeditor.editingvvm.operating.i r0 = new com.oplus.gallery.photoeditor.editingvvm.operating.i
            r0.<init>(r12, r13)
        L_0x001b:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r6) goto L_0x003c
            if (r2 != r5) goto L_0x0034
            boolean r12 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x00a4
        L_0x0034:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003c:
            java.lang.Object r12 = r0.L$0
            com.oplus.gallery.photoeditor.editingvvm.operating.f r12 = (com.oplus.gallery.photoeditor.editingvvm.operating.f) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x008c
        L_0x0044:
            kotlin.ResultKt.throwOnFailure(r13)
            r0.L$0 = r12
            r0.label = r6
            kotlin.coroutines.SafeContinuation r13 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r13.<init>(r2)
            com.oplus.aiunit.vision.uee r2 = new com.oplus.aiunit.vision.uee
            r2.<init>(r13)
            java.lang.String r7 = "OperatingVM/OnSave"
            com.oplus.aiunit.vision.xpa r8 = r12.c
            if (r8 == 0) goto L_0x0064
            com.oplus.aiunit.vision.gmd r9 = com.oplus.aiunit.vision.han.k(r8, r7)
            goto L_0x0065
        L_0x0064:
            r9 = r4
        L_0x0065:
            if (r9 != 0) goto L_0x006d
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r2.invoke(r7)
            goto L_0x007c
        L_0x006d:
            java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch: all -> 0x00b4
            r9.a(r10)     // Catch: all -> 0x00b4
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch: all -> 0x00b4
            r2.invoke(r10)     // Catch: all -> 0x00b4
            if (r8 == 0) goto L_0x007c
            r8.m(r7, r9)
        L_0x007c:
            java.lang.Object r13 = r13.getOrThrow()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r2) goto L_0x0089
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L_0x0089:
            if (r13 != r1) goto L_0x008c
            goto L_0x00b3
        L_0x008c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            int r2 = com.oplus.gallery.photoeditor.R$id.editor_id_text_action_save
            r0.L$0 = r4
            r0.Z$0 = r13
            r0.label = r5
            java.lang.Object r12 = r12.A(r2, r0)
            if (r12 != r1) goto L_0x00a1
            goto L_0x00b3
        L_0x00a1:
            r11 = r13
            r13 = r12
            r12 = r11
        L_0x00a4:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x00af
            if (r12 == 0) goto L_0x00af
            r3 = r6
        L_0x00af:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
        L_0x00b3:
            return r1
        L_0x00b4:
            r12 = move-exception
            if (r8 == 0) goto L_0x00ba
            r8.m(r7, r9)
        L_0x00ba:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.p(com.oplus.gallery.photoeditor.editingvvm.operating.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void q(f fVar, int i2) {
        xpa xpa = fVar.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(i2), null, null, 6));
        }
    }

    public static final void r(f fVar, boolean z2, oa3 oa3) {
        Unit unit;
        w5f w5f;
        jsn jsn;
        jsn jsn2 = null;
        if (oa3 != null) {
            xde xde = fVar.s;
            boolean z3 = xde.f12068a;
            xde.getClass();
            fVar.s = new xde(z3, z2, oa3);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            xde xde2 = fVar.s;
            boolean z4 = xde2.f12068a;
            oa3 oa32 = xde2.c;
            xde2.getClass();
            fVar.s = new xde(z4, z2, oa32);
        }
        k8i<xde> k8i = fVar.t;
        if (k8i != null) {
            k8i.a(fVar.s);
        }
        kg8.e("OperatingVM", "[setAndPublishOperatingMemo] operatingMemo = " + fVar.s, null);
        if (z2 && oa3 != null) {
            xpa xpa = fVar.c;
            if (xpa != null && (jsn = (jsn) han.b(xpa, "OperatingVM/UpdateWatermarkEffect")) != null) {
                jsn2 = jsn;
            } else if (xpa != null) {
                jsn2 = (jsn) han.b(xpa, "OperatingVM/RecoverWatermarkEffect");
            }
            if (xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null) {
                w5f = new w5f((String) null, false, false, false, false, 0, 127);
            }
            cwc<Bitmap> cwc = syn.n;
            syn a2 = syn.a.a(jsn2, w5f, true);
            k8i<syn> k8i2 = fVar.l;
            if (k8i2 != null) {
                k8i2.a(a2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void t(f fVar, int i2) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = fVar.d.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.k3(i2);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005b, code lost:
        if (r23 == 0) goto L_0x005f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void u(com.oplus.gallery.photoeditor.editingvvm.operating.f r22, int r23) {
        /*
            r0 = r22
            com.oplus.aiunit.vision.xpa r1 = r0.c
            r2 = 0
            if (r1 == 0) goto L_0x0011
            java.lang.String r3 = "OperatingVM/OperatingViewState"
            java.lang.Object r3 = com.oplus.aiunit.vision.han.b(r1, r3)
            com.oplus.aiunit.vision.bge r3 = (com.oplus.aiunit.vision.bge) r3
            if (r3 != 0) goto L_0x0016
        L_0x0011:
            com.oplus.aiunit.vision.bge r3 = new com.oplus.aiunit.vision.bge
            r3.<init>(r2)
        L_0x0016:
            r4 = r3
            if (r1 == 0) goto L_0x0026
            java.lang.String r3 = "InputArgumentsVM/DataSource"
            java.lang.Object r3 = com.oplus.aiunit.vision.han.b(r1, r3)
            com.oplus.aiunit.vision.b65 r3 = (com.oplus.aiunit.vision.b65) r3
            if (r3 == 0) goto L_0x0026
            boolean r3 = r3.i
            goto L_0x0027
        L_0x0026:
            r3 = r2
        L_0x0027:
            if (r1 == 0) goto L_0x0036
            java.lang.String r5 = "InputArgumentsVM/ParametricDataSource"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.b(r1, r5)
            com.oplus.aiunit.vision.mse r5 = (com.oplus.aiunit.vision.mse) r5
            if (r5 == 0) goto L_0x0036
            boolean r5 = r5.d
            goto L_0x0037
        L_0x0036:
            r5 = r2
        L_0x0037:
            com.oplus.aiunit.vision.e9a r6 = r22.h()
            r7 = 1
            if (r6 == 0) goto L_0x0048
            int r6 = r6.e()
            int r8 = com.oplus.gallery.photoeditor.R$id.strategy_editing_page
            if (r6 != r8) goto L_0x0048
            r6 = r7
            goto L_0x0049
        L_0x0048:
            r6 = r2
        L_0x0049:
            if (r5 != 0) goto L_0x004d
            if (r3 == 0) goto L_0x005e
        L_0x004d:
            if (r1 == 0) goto L_0x0058
            boolean r1 = com.oplus.aiunit.vision.i4f.a(r1)
            r1 = r1 ^ r7
            if (r1 != r7) goto L_0x0058
            r1 = r7
            goto L_0x0059
        L_0x0058:
            r1 = r2
        L_0x0059:
            if (r1 == 0) goto L_0x005e
            if (r23 != 0) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r7 = r2
        L_0x005f:
            int r1 = r4.l
            int r1 = com.oplus.aiunit.vision.l22.h(r1, r7, r2)
            int r16 = com.oplus.aiunit.vision.l22.f(r1, r6)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 63487(0xf7ff, float:8.8964E-41)
            com.oplus.aiunit.vision.bge r1 = com.oplus.aiunit.vision.bge.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            com.oplus.aiunit.vision.k8i<com.oplus.aiunit.vision.bge> r0 = r0.j
            if (r0 == 0) goto L_0x008a
            r0.a(r1)
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.u(com.oplus.gallery.photoeditor.editingvvm.operating.f, int):void");
    }

    public final Object A(int i2, ContinuationImpl continuationImpl) {
        List list;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuationImpl));
        Set set = (Set) this.m0.get(Boxing.boxInt(i2));
        if (set == null || (list = CollectionsKt.toList(set)) == null) {
            list = CollectionsKt.emptyList();
        }
        ree ree = new ree(safeContinuation);
        see see = new see(safeContinuation);
        xfi xfi = xfi.INSTANCE;
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Intrinsics.checkNotNullParameter(ree, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(see, "onFailCallback");
        Intrinsics.checkNotNullParameter(xfi, "onProgressCallback");
        new Bundle();
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (list.size() <= 0) {
            Intrinsics.checkNotNullParameter(bundle, "param");
            ree.invoke((ree) bundle);
        } else {
            ((hca) list.get(0)).a(new zfi(list, 1, bundle, ree, see, xfi));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public final void B() {
        kg8.b("OperatingVM", 5, "[doRestoreUnchecked]");
        p pVar = new p(this);
        lee lee = this.f;
        lee.getClass();
        Intrinsics.checkNotNullParameter(pVar, "func");
        pVar.invoke((p) lee.f6730a.c());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x037f, code lost:
        if (com.oplus.aiunit.vision.gm4.b != 1) goto L_0x0383;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0384, code lost:
        if (r2 == 6) goto L_0x0386;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0386, code lost:
        r3.d = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0388, code lost:
        r12 = kotlinx.coroutines.Dispatchers.getIO();
        r14 = new com.oplus.aiunit.vision.fm4(r3, null);
        r3 = -1;
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r17, r12, null, r14, 2, null);
        r19.put(java.lang.Integer.valueOf(r24.z), java.lang.Integer.valueOf(r25 ? 1 : 0));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(boolean r25) {
        /*
        // Method dump skipped, instructions count: 945
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.C(boolean):void");
    }

    public final List<yde> D(x18 x18) {
        yde yde;
        List<yde> listOf;
        int[] iArr = c.c;
        RecordFindType recordFindType = x18.b;
        int i2 = iArr[recordFindType.ordinal()];
        lee lee = this.f;
        boolean z2 = true;
        if (i2 == 1 || i2 == 2) {
            if (recordFindType != RecordFindType.FIND_LAST_UNTIL_NON_PARAMETRIC) {
                z2 = false;
            }
            Function1<yde, Boolean> function1 = x18.c;
            int i3 = x18.f11932a;
            if (i3 == -1) {
                yde = lee.l(function1, z2);
            } else {
                lee.getClass();
                Intrinsics.checkNotNullParameter(function1, "predicate");
                yde = (yde) CollectionsKt.firstOrNull((List<? extends Object>) lee.o(lee, i3, true, function1, z2, true, 4));
            }
            if (yde == null || (listOf = CollectionsKt.listOf(yde)) == null) {
                return CollectionsKt.emptyList();
            }
            return listOf;
        } else if (i2 == 3) {
            return CollectionsKt.emptyList();
        } else {
            if (i2 == 4) {
                return lee.k(lee, x18.f11932a, x18.c, 1);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean E() {
        e eVar;
        boolean z2;
        e.b bVar = e.b.f14933a;
        xpa xpa = this.c;
        if (xpa == null || (eVar = (e) han.b(xpa, "OperatingVM/UpdateModifyStrategy")) == null) {
            eVar = bVar;
        }
        if (Intrinsics.areEqual(eVar, bVar)) {
            boolean F = F();
            lee lee = this.f;
            if (!F) {
                if (!lee.b()) {
                    return false;
                }
                yde p2 = lee.peek();
                if (p2 == null || !p2.f()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    return false;
                }
            } else if (!lee.b() && !this.s.f12068a) {
                return false;
            }
            return true;
        } else if (eVar instanceof e.a) {
            return ((e.a) eVar).f14932a;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean F() {
        e9a h2 = h();
        if (h2 == null || h2.u() != 0) {
            return false;
        }
        return true;
    }

    public final boolean H() {
        Boolean bool;
        xpa xpa = this.c;
        if (xpa == null || (bool = (Boolean) han.b(xpa, "InputArgumentsVM/VideoOliveFile")) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void I(jsn jsn) {
        w5f w5f;
        if (jsn != null && jsn.i()) {
            xpa xpa = this.c;
            if (xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null) {
                w5f = new w5f((String) null, false, false, false, false, 0, 127);
            }
            cwc<Bitmap> cwc = syn.n;
            syn a2 = syn.a.a(jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191), w5f, true);
            EditingVM editingVM = this.f9810a;
            yde component2 = editingVM.b.D(e0.INSTANCE).component2();
            if (component2 != null) {
                a0k a0k = editingVM.b;
                if (!a0k.C(a0k, component2, a2, false, 12)) {
                    component2 = null;
                }
                if (component2 != null) {
                    a0k.E(CollectionsKt.arrayListOf(component2));
                }
            }
        }
    }

    public final void J(int i2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new f0(this, i2, null), 2, null);
    }

    public final void K() {
        f2b.a aVar;
        Integer num;
        Integer num2;
        CancelOperation cancelOperation;
        w9a w9a;
        xpa xpa = this.c;
        gmd gmd = null;
        if (xpa != null) {
            aVar = (f2b.a) han.b(xpa, "InputArgumentsVM/Exit");
        } else {
            aVar = null;
        }
        e9a h2 = h();
        if (h2 != null) {
            num = Integer.valueOf(h2.e());
        } else {
            num = null;
        }
        if (xpa != null) {
            num2 = (Integer) han.b(xpa, "InputArgumentsVM/MenuAutoSelect");
        } else {
            num2 = null;
        }
        if (aVar == null || (w9a = aVar.b) == null) {
            cancelOperation = null;
        } else {
            cancelOperation = w9a.a(new h0(num, num2));
        }
        if (cancelOperation == CancelOperation.FINISH) {
            k8i<BackType> k8i = this.k;
            if (k8i != null) {
                k8i.a(BackType.FINISH_PAGE);
                return;
            }
            return;
        }
        if (xpa != null) {
            gmd = han.k(xpa, "OperatingAction/Cancel");
        }
        if (gmd == null) {
            C(false);
        } else {
            gmd.a(new g0(this, gmd));
        }
    }

    public final void M(yde yde, String str) {
        if (yde == null && (yde = this.f.l(n0.INSTANCE, false)) == null) {
            yde = hnd.i;
        }
        cee cee = new cee(yde, str);
        k8i<cee> k8i = this.o;
        if (k8i != null) {
            k8i.a(cee);
        }
    }

    public final void N(List<? extends yde> list, boolean z2) {
        if (t65.b(list)) {
            kg8.c("OperatingVM", 3, r0.INSTANCE);
            return;
        }
        t0 t0Var = new t0(list, new u0(this), this);
        if (z2) {
            a0k.L(this.f9810a.b, new s0(t0Var));
        } else {
            t0Var.invoke((t0) Boolean.FALSE);
        }
    }

    public final void O() {
        int i2;
        e9a h2 = h();
        int i3 = -1;
        if (h2 != null) {
            i2 = h2.e();
        } else {
            i2 = -1;
        }
        boolean z2 = false;
        if (i2 == R$id.strategy_editing_page) {
            i3 = 0;
        } else if (i2 == R$id.strategy_transform) {
            i3 = 1;
        } else if (i2 == R$id.strategy_adjustment) {
            i3 = 2;
        } else if (i2 == R$id.strategy_filter) {
            i3 = 3;
        } else if (i2 == R$id.strategy_olive) {
            i3 = 13;
        } else if (i2 == R$id.strategy_text) {
            i3 = 7;
        } else {
            if (i2 == R$id.strategy_watermark || i2 == R$id.strategy_watermark_master) {
                z2 = true;
            }
            if (z2) {
                i3 = 11;
            } else if (i2 == R$id.strategy_mosaic) {
                i3 = 8;
            } else if (i2 == R$id.strategy_beauty) {
                i3 = 6;
            } else if (i2 == R$id.strategy_image_quality_enhance) {
                i3 = 31;
            } else if (i2 == R$id.strategy_ai_eliminate) {
                i3 = 30;
            } else if (i2 == R$id.strategy_eliminate_pen) {
                i3 = 14;
            } else if (i2 == R$id.strategy_blur) {
                i3 = 9;
            } else if (i2 == R$id.strategy_sticker) {
                i3 = 4;
            } else if (i2 == R$id.strategy_doodle) {
                i3 = 5;
            } else if (i2 == R$id.strategy_border) {
                i3 = 12;
            } else if (i2 == R$id.strategy_pm_sticker) {
                i3 = 10;
            } else if (i2 == R$id.strategy_ai_dereflection) {
                i3 = 33;
            } else if (i2 == R$id.strategy_ai_deblur) {
                i3 = 32;
            } else if (i2 == R$id.strategy_ai_best_take) {
                i3 = 35;
            } else if (i2 == R$id.strategy_ai_composition) {
                i3 = 34;
            } else if (i2 == R$id.strategy_ai_lighting) {
                i3 = 36;
            } else if (i2 == R$id.strategy_portrait_blur) {
                i3 = 15;
            }
        }
        if (i3 > 0) {
            this.z = i3;
        }
    }

    public final void P(yde yde, boolean z2) {
        EditingVM editingVM;
        boolean z3;
        boolean z4;
        boolean z5;
        Iterator it = CollectionsKt.reversed(yde.m()).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            editingVM = this.f9810a;
            if (!hasNext) {
                break;
            }
            yde yde2 = (yde) it.next();
            if (!yde2.i()) {
                a0k.I(editingVM.b, yde2);
            } else {
                String e2 = yde2.e();
                AvEffect.k0.f14113a.getClass();
                if (Intrinsics.areEqual(e2, AvEffect.k0.b)) {
                    z3 = false;
                } else {
                    z3 = yde2.j();
                }
                yde l2 = this.f.l(new zfe(yde2), z3);
                if (l2 != null) {
                    if (l2.d().isEmpty()) {
                        a0k.I(editingVM.b, yde2);
                        S(l2);
                    } else {
                        d4a r2 = editingVM.b.r(yde2);
                        a0k a0k = editingVM.b;
                        d4a r3 = a0k.r(l2);
                        if (r2 == null) {
                            z4 = false;
                        } else {
                            if (r3 != null && !Intrinsics.areEqual(r3, r2)) {
                                Intrinsics.checkNotNullParameter(r3, "effectUsage");
                                if (a0k.q(r3) >= 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    z4 = a0k.I(a0k, yde2);
                                }
                            }
                            z4 = a0k.C(a0k, yde2, l2, false, 8);
                        }
                        if (z4) {
                            S(l2);
                        }
                    }
                }
                if (yde2.d().isEmpty()) {
                    if (l2 != null) {
                        if (!(true ^ l2.d().isEmpty())) {
                            l2 = null;
                        }
                        if (l2 != null) {
                            a0k.f(editingVM.b, l2, false, 2);
                            S(l2);
                        }
                    }
                    v(yde2, nee.INSTANCE);
                } else {
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    v(yde2, new yfe(this, yde2, booleanRef));
                    if (!booleanRef.element) {
                        a0k.H(editingVM.b, yde2, false, false, 10);
                    }
                }
            }
            U(yde2, false);
        }
        if (z2) {
            editingVM.b.z();
        }
    }

    public final void S(yde yde) {
        xpa xpa;
        z86 z86;
        nwn nwn;
        if ((yde instanceof syn) && (xpa = this.c) != null && (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) != null) {
            syn syn = (syn) yde;
            z86.b = syn.k;
            StringBuilder sb = new StringBuilder("[updateImagePackIfNeed] ");
            jsn jsn = syn.k;
            if (jsn != null) {
                nwn = jsn.b;
            } else {
                nwn = null;
            }
            sb.append(nwn);
            kg8.e("OperatingVM", sb.toString(), null);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:152:0x01f9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x01fe, code lost:
        if (r13 == false) goto L_0x0202;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0202, code lost:
        if (r3 != false) goto L_0x0206;
     */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x024d  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0258  */
    /* JADX WARNING: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0142  */
    /* JADX WARNING: Unknown variable types count: 5 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void T() {
        /*
        // Method dump skipped, instructions count: 608
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.T():void");
    }

    public final void U(yde yde, boolean z2) {
        xpa xpa;
        z86 z86;
        qjh qjh;
        Float f;
        opn opn;
        if ((yde instanceof qjh) && (xpa = this.c) != null && (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) != null && z86.b != null) {
            pjk pjk = null;
            if (z2) {
                qjh = (qjh) yde;
            } else {
                Object firstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) lee.k(this.f, 0, d1.INSTANCE, 3));
                if (firstOrNull instanceof qjh) {
                    qjh = (qjh) firstOrNull;
                } else {
                    qjh = null;
                }
            }
            if (qjh != null) {
                Object obj = qjh.d().get("key_aperture");
                if (obj instanceof Float) {
                    f = (Float) obj;
                } else {
                    f = null;
                }
                if (f != null) {
                    float floatValue = f.floatValue();
                    jsn jsn = z86.b;
                    if (!(jsn == null || (opn = jsn.e) == null)) {
                        pjk = opn.e;
                    }
                    if (pjk != null) {
                        pjk.c = String.valueOf(floatValue);
                    }
                    I(z86.b);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.u = xpa.j(null, "InputArgumentsVM/ParametricDataSource");
            han.l(xpa, "PreviewVM/CurrentTexture", this.f0);
            han.l(xpa, "InputArgumentsVM/DataSource", this.g0);
            han.l(xpa, "PageManagementVM/StrategyID", this.d0);
            han.l(xpa, "OutputVM/SaveResult", this.h0);
            han.j(xpa, "Pipeline/SessionCreated", this.l0);
            han.l(xpa, "PreviewVM/LongPressState", this.e0);
            han.l(xpa, "OperatingVM/RecoverWatermarkEffect", this.i0);
            han.l(xpa, "OperatingVM/UpdateWatermarkEffect", this.j0);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        RecoverPreviewManager recoverPreviewManager = this.C;
        recoverPreviewManager.p = false;
        recoverPreviewManager.g();
        for (kab kab : recoverPreviewManager.e.a()) {
            kab.release();
        }
        ((zfi) recoverPreviewManager.t.b).d();
        recoverPreviewManager.d();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "OperatingVM/CompareTarget", this.E, this.g);
            han.n(xpa, "OperatingVM/OperatingViewState", this.F, this.j);
            han.n(xpa, "OperatingVM/ImagePack", this.D, this.p);
            han.n(xpa, "OperatingVM/UpdateModifyStrategy", this.i, this.h);
            han.p(xpa, "OperatingVM/BackType", this.k);
            han.p(xpa, "OperatingVM/WatermarkRecordRecoverEffect", this.l);
            han.p(xpa, "OperatingVM/EffectUsage", this.m);
            han.p(xpa, "OperatingVM/ModifyState", this.n);
            han.p(xpa, "OperatingVM/Record", this.o);
            han.p(xpa, "OperatingVM/OperatingMemo", this.t);
            han.p(xpa, "OperatingAction/SaveStatus", this.q);
            han.p(xpa, "InputArgumentsVM/ParametricDataSource", this.u);
            xpa.b("OperatingVM/SetInterceptor", this.B);
            xpa.b("OperatingVM/Action", this.G);
            xpa.b("OperatingVM/EnterSub", this.H);
            xpa.b("OperatingVM/RecordStep", this.P);
            xpa.b("OperatingVM/CancelEffect", this.Q);
            xpa.b("OperatingVM/CancelEffectAndRecord", this.R);
            xpa.b("OperatingVM/UndoStackAndEffect", this.S);
            xpa.b("OperatingVM/UpdateRecoverBtn", this.O);
            xpa.b("OperatingVM/FindRecord", this.T);
            xpa.b("OperatingVM/FindTopRecord", this.V);
            xpa.b("OperatingVM/FindSpecificRecords", this.W);
            xpa.b("OperatingVM/FindRecordUntilNonParametric", this.X);
            xpa.b("OperatingVM/FindALLRecord", this.Y);
            xpa.b("OperatingVM/CollectContentEdit", this.Z);
            xpa.b("OperatingVM/FindALLOperatingRecords", this.a0);
            xpa.b("OperatingVM/FindRecordsAfterNonparametric", this.b0);
            xpa.b("OperatingVM/FindImportRecords", this.c0);
            xpa.b("Pipeline/EffectOnlyUndo", this.k0);
            xpa.b("OperatingVM/ExportData", this.U);
            xpa.h("Pipeline/SessionCreated", this.l0);
            xpa.h("OutputVM/SaveResult", this.h0);
            xpa.h("PageManagementVM/StrategyID", this.d0);
            xpa.h("PreviewVM/CurrentTexture", this.f0);
            xpa.h("InputArgumentsVM/DataSource", this.g0);
            xpa.h("PreviewVM/LongPressState", this.e0);
            xpa.h("OperatingVM/RecoverWatermarkEffect", this.i0);
            xpa.h("OperatingVM/UpdateWatermarkEffect", this.j0);
        }
    }

    public final void v(yde yde, Function0<Unit> function0) {
        boolean z2;
        jsn jsn;
        syn syn = null;
        jsn jsn2 = null;
        if (yde instanceof syn) {
            syn syn2 = (syn) yde;
            if (syn2.o()) {
                xpa xpa = this.c;
                if (xpa != null && (jsn = (jsn) han.b(xpa, "OperatingVM/UpdateWatermarkEffect")) != null) {
                    jsn2 = jsn;
                } else if (xpa != null) {
                    jsn2 = (jsn) han.b(xpa, "OperatingVM/RecoverWatermarkEffect");
                }
                kg8.c("OperatingVM", 3, new e(jsn2));
                cwc<Bitmap> cwc = syn.n;
                z2 = true;
                syn a2 = syn.a.a(jsn2, syn2.l, true);
                if (jsn2 == null || !jsn2.i()) {
                    z2 = false;
                }
                S(a2);
                syn = a2;
                if (z2 && syn != null) {
                    function0.invoke();
                    a0k.f(this.f9810a.b, syn, false, 6);
                    return;
                }
            }
        }
        z2 = false;
        if (z2) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x007f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b0 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(com.oplus.aiunit.vision.yde r10, com.oplus.aiunit.vision.yde r11, boolean r12) {
        /*
        // Method dump skipped, instructions count: 306
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.w(com.oplus.aiunit.vision.yde, com.oplus.aiunit.vision.yde, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.h() == true) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x() {
        /*
            r3 = this;
            java.lang.String r0 = "cancel"
            java.lang.String r1 = "OperatingVM"
            r2 = 5
            com.oplus.aiunit.vision.kg8.b(r1, r2, r0)
            boolean r0 = r3.F()
            if (r0 != 0) goto L_0x0011
            r3.O()
        L_0x0011:
            boolean r0 = r3.E()
            if (r0 == 0) goto L_0x0040
            com.oplus.aiunit.vision.e9a r0 = r3.h()
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.h()
            r1 = 1
            if (r0 != r1) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r1 = 0
        L_0x0026:
            if (r1 == 0) goto L_0x0040
            com.oplus.aiunit.vision.nk5 r0 = new com.oplus.aiunit.vision.nk5
            com.oplus.aiunit.vision.ife r1 = new com.oplus.aiunit.vision.ife
            r1.<init>(r3)
            r0.<init>(r1)
            com.oplus.aiunit.vision.xpa r3 = r3.c
            if (r3 == 0) goto L_0x0043
            java.lang.String r1 = "NotificationVM/NotificationAction"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.oplus.aiunit.vision.han.e(r3, r1, r0)
            goto L_0x0043
        L_0x0040:
            r3.K()
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.f.x():void");
    }

    public final FileSaveType y() {
        FileSaveType fileSaveType;
        boolean H = H();
        k kVar = k.INSTANCE;
        lee lee = this.f;
        lee.getClass();
        Intrinsics.checkNotNullParameter(kVar, "predicate");
        boolean z2 = !lee.o(lee, 0, false, kVar, false, false, 38).isEmpty();
        if (!H || !z2) {
            fileSaveType = FileSaveType.NORMAL;
        } else {
            fileSaveType = FileSaveType.SPECIALIZED_TO_NORMAL;
        }
        kg8.c("OperatingVM", 5, new j(fileSaveType, H, z2));
        return fileSaveType;
    }

    public final void z(Function1<? super Boolean, Unit> function1) {
        gmd gmd;
        xpa xpa = this.c;
        if (xpa != null) {
            gmd = han.k(xpa, "OperatingAction/Confirm");
        } else {
            gmd = null;
        }
        if (gmd == null) {
            e9a h2 = h();
            if (h2 != null) {
                h2.u();
                if (F()) {
                    this.w = false;
                    kg8.H("OperatingVM", 5, m.INSTANCE);
                    return;
                }
                function1.invoke(Boolean.TRUE);
                return;
            }
            this.w = false;
        } else if (((Unit) gmd.a(new n(this, gmd, function1))) == null) {
            function1.invoke(Boolean.TRUE);
        }
    }
}
