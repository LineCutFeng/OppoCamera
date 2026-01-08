package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import androidx.annotation.WorkerThread;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.aikit.base.utils.BitmapUtil;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.a4a;
import com.oplus.aiunit.vision.b42;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.bh1;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.c42;
import com.oplus.aiunit.vision.c5e;
import com.oplus.aiunit.vision.c6e;
import com.oplus.aiunit.vision.c9a;
import com.oplus.aiunit.vision.cwc;
import com.oplus.aiunit.vision.cyk;
import com.oplus.aiunit.vision.d6e;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.di1;
import com.oplus.aiunit.vision.dpd;
import com.oplus.aiunit.vision.e1b;
import com.oplus.aiunit.vision.e4a;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.eh1;
import com.oplus.aiunit.vision.epd;
import com.oplus.aiunit.vision.fgn;
import com.oplus.aiunit.vision.fhm;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.hvi;
import com.oplus.aiunit.vision.ie7;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.j0e;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.jxd;
import com.oplus.aiunit.vision.k3e;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kqa;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.l0e;
import com.oplus.aiunit.vision.l1e;
import com.oplus.aiunit.vision.l4e;
import com.oplus.aiunit.vision.laj;
import com.oplus.aiunit.vision.lh0;
import com.oplus.aiunit.vision.lsk;
import com.oplus.aiunit.vision.m16;
import com.oplus.aiunit.vision.m4e;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.mpa;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.msk;
import com.oplus.aiunit.vision.opd;
import com.oplus.aiunit.vision.osk;
import com.oplus.aiunit.vision.pqd;
import com.oplus.aiunit.vision.pwd;
import com.oplus.aiunit.vision.pyn;
import com.oplus.aiunit.vision.pzj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r96;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.sg1;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.t5e;
import com.oplus.aiunit.vision.t6e;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.tui;
import com.oplus.aiunit.vision.u5e;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.uui;
import com.oplus.aiunit.vision.v90;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vm1;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vod;
import com.oplus.aiunit.vision.w3e;
import com.oplus.aiunit.vision.w4e;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w5f;
import com.oplus.aiunit.vision.wod;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.x18;
import com.oplus.aiunit.vision.x4e;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.xsk;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.z3e;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.z8a;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveVM.kt */
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2607:1\n29#2:2608\n29#2:2617\n29#2:2619\n81#3:2609\n81#3:2618\n81#3:2620\n1#4:2610\n766#5:2611\n857#5,2:2612\n766#5:2614\n857#5,2:2615\n1549#5:2621\n1620#5,3:2622\n1549#5:2625\n1620#5,3:2626\n766#5:2629\n857#5,2:2630\n766#5:2632\n857#5,2:2633\n1655#5,8:2635\n1045#5:2643\n*S KotlinDebug\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM\n*L\n536#1:2608\n1080#1:2617\n1153#1:2619\n536#1:2609\n1080#1:2618\n1153#1:2620\n771#1:2611\n771#1:2612,2\n772#1:2614\n772#1:2615,2\n1258#1:2621\n1258#1:2622,3\n1267#1:2625\n1267#1:2626,3\n1966#1:2629\n1966#1:2630,2\n1968#1:2632\n1968#1:2633,2\n1979#1:2635,8\n1981#1:2643\n*E\n"})
/* loaded from: classes10.dex */
public final class h extends s96 {
    public static final List<String> Q;
    public Deferred<? extends Object> H;
    public boolean O;
    public b f;
    public j0e g;
    public k8i<w3e> h;
    public gmd<Unit> i;
    public k8i<a> j;
    public k8i<Boolean> k;
    public k8i<laj> l;
    public w3e m;
    public com.oplus.gallery.framework.abilities.editing.sink.f n;
    public boolean p;
    public boolean q;
    public qlc r;
    public Long s;
    public final Lazy o = LazyKt.lazy(new b0(this));
    public final cyk t = new cyk(this);
    public final LinkedHashMap u = new LinkedHashMap();
    public final a0 v = new a0(this);
    public final s0 w = new s0(this);
    public final t x = new t(this);
    public final r0 y = new r0(this);
    public final o0 z = new o0(this);
    public final p0 A = new p0(this);
    public final l0 B = new l0(this);
    public final d0 C = new d0(this);
    public final d D = new d(this);
    public final a E = new a(this);
    public final c0 F = new c0(this);
    public final q0 G = new q0(this);
    public final k0 P = new k0(this);

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14888a;

        public a(h hVar) {
            this.f14888a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            h hVar = this.f14888a;
            hVar.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(hVar, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new c5e(hVar, ie72, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends irk<w3e, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14889a;

        /* compiled from: OliveVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14890a;

            static {
                int[] iArr = new int[OliveBeanId.values().length];
                try {
                    iArr[OliveBeanId.RECOVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OliveBeanId.COVER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_ENABLE_STATUS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_SOUND_STATUS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_EXPORT_IMAGE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_SLOW_MOTION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_SLOW_MOTION_POSITION.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[OliveBeanId.TOTAL_DURATION.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f14890a = iArr;
            }
        }

        public a0(h hVar) {
            this.f14889a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:154:0x0427  */
        /* JADX WARNING: Removed duplicated region for block: B:155:0x042a  */
        /* JADX WARNING: Removed duplicated region for block: B:158:0x0430  */
        /* JADX WARNING: Removed duplicated region for block: B:159:0x0433  */
        /* JADX WARNING: Removed duplicated region for block: B:162:0x0439  */
        /* JADX WARNING: Removed duplicated region for block: B:163:0x043c  */
        /* JADX WARNING: Removed duplicated region for block: B:166:0x0442  */
        /* JADX WARNING: Removed duplicated region for block: B:167:0x0445  */
        /* JADX WARNING: Removed duplicated region for block: B:173:0x0454  */
        /* JADX WARNING: Removed duplicated region for block: B:174:0x0457  */
        /* JADX WARNING: Removed duplicated region for block: B:180:0x0466  */
        /* JADX WARNING: Removed duplicated region for block: B:195:0x04a8  */
        /* JADX WARNING: Removed duplicated region for block: B:196:0x04aa  */
        /* JADX WARNING: Removed duplicated region for block: B:199:0x04b6  */
        /* JADX WARNING: Removed duplicated region for block: B:201:0x04b9  */
        /* JADX WARNING: Removed duplicated region for block: B:205:0x04d2  */
        /* JADX WARNING: Removed duplicated region for block: B:216:0x0508  */
        /* JADX WARNING: Removed duplicated region for block: B:220:0x0514  */
        /* JADX WARNING: Removed duplicated region for block: B:221:0x0516  */
        /* JADX WARNING: Removed duplicated region for block: B:224:0x0522  */
        /* JADX WARNING: Removed duplicated region for block: B:226:0x0525  */
        /* JADX WARNING: Removed duplicated region for block: B:230:0x053e  */
        /* JADX WARNING: Removed duplicated region for block: B:235:0x0547  */
        /* JADX WARNING: Removed duplicated region for block: B:236:0x054a  */
        /* JADX WARNING: Removed duplicated region for block: B:239:0x0555  */
        /* JADX WARNING: Removed duplicated region for block: B:240:0x0558  */
        /* JADX WARNING: Removed duplicated region for block: B:243:0x055d  */
        /* JADX WARNING: Removed duplicated region for block: B:244:0x0560  */
        /* JADX WARNING: Removed duplicated region for block: B:247:0x0566  */
        /* JADX WARNING: Removed duplicated region for block: B:248:0x0569  */
        /* JADX WARNING: Removed duplicated region for block: B:251:0x056f  */
        /* JADX WARNING: Removed duplicated region for block: B:252:0x0572  */
        /* JADX WARNING: Removed duplicated region for block: B:255:0x0578  */
        /* JADX WARNING: Removed duplicated region for block: B:256:0x057b  */
        /* JADX WARNING: Removed duplicated region for block: B:259:0x0583  */
        /* JADX WARNING: Removed duplicated region for block: B:270:0x059a  */
        /* JADX WARNING: Removed duplicated region for block: B:274:0x0651  */
        /* JADX WARNING: Removed duplicated region for block: B:275:0x0663  */
        /* JADX WARNING: Removed duplicated region for block: B:278:0x0671  */
        /* JADX WARNING: Removed duplicated region for block: B:281:0x0681  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.w3e r64) {
            /*
            // Method dump skipped, instructions count: 1734
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.a0.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<yde, Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            return Boolean.valueOf(yde instanceof l0e);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function0<mpa> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final mpa invoke() {
            h hVar = this.this$0;
            List<String> list = h.Q;
            xpa xpa = hVar.c;
            if (xpa != null) {
                return (mpa) han.b(xpa, "VideoEditVM/OliveVideoEngine");
            }
            return null;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<yde, Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final Boolean invoke(yde yde) {
            Intrinsics.checkNotNullParameter(yde, "it");
            return Boolean.valueOf(yde instanceof t6e);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class c0 implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14891a;

        public c0(h hVar) {
            this.f14891a = hVar;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            kg8.b("OliveVM", 3, "onSaveRep");
            this.f14891a.E(null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14892a;

        public d(h hVar) {
            this.f14892a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            this.f14892a.E(ie72);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class d0 implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14893a;

        public d0(h hVar) {
            this.f14893a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Rect rect;
            h hVar;
            xpa xpa;
            a aVar;
            int i;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            OLiveSlowMotionState oLiveSlowMotionState = null;
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[1];
            if (obj instanceof Rect) {
                rect = (Rect) obj;
            } else {
                rect = null;
            }
            if (rect == null || (xpa = (hVar = this.f14893a).c) == null || (aVar = (a) han.b(xpa, "OliveVM/UiConfig")) == null) {
                return null;
            }
            w3e w3e = (w3e) han.b(hVar.c, "OliveVM/UiState");
            if (w3e != null) {
                oLiveSlowMotionState = w3e.u;
            }
            OLiveSlowMotionState oLiveSlowMotionState2 = OLiveSlowMotionState.CLOSED;
            Application application = hVar.d;
            if (oLiveSlowMotionState == oLiveSlowMotionState2) {
                Resources resources = application.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                i = aVar.d(resources);
            } else {
                Resources resources2 = application.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                i = aVar.i(resources2);
            }
            kg8.c("OliveVM", 3, new l(rect, i));
            rect.bottom -= i;
            return rect;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] imagePack is null, return null";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $removeWatermarkSessionId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(int i) {
            super(0);
            this.$removeWatermarkSessionId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] removeWatermarkSessionId=" + this.$removeWatermarkSessionId;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<mp6, Unit> {
        public static final f INSTANCE = new f();

        /* compiled from: OliveVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ mp6 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(mp6 mp6) {
                super(0);
                this.$it = mp6;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[createRemoveWatermarkSession] sessionEditingState = " + this.$it;
            }
        }

        public f() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            kg8.c("OliveVM", 3, new a(mp6));
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function1<b4a, Unit> {
        final /* synthetic */ IAvAsset $asset;
        final /* synthetic */ b4a $editor;
        final /* synthetic */ Function1<e4a, Unit> $effectUsageScope;
        final /* synthetic */ syn $record;
        final /* synthetic */ com.oplus.gallery.framework.abilities.editing.sink.b $removeWatermarkBitmapSink;
        final /* synthetic */ c9a $removeWatermarkSession;
        final /* synthetic */ IAvTrack $track;

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.e4a, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(b4a b4a, IAvTrack iAvTrack, IAvAsset iAvAsset, syn syn, Function1<? super e4a, Unit> function1, c9a c9a, com.oplus.gallery.framework.abilities.editing.sink.b bVar) {
            super(1);
            this.$editor = b4a;
            this.$track = iAvTrack;
            this.$asset = iAvAsset;
            this.$record = syn;
            this.$effectUsageScope = function1;
            this.$removeWatermarkSession = c9a;
            this.$removeWatermarkBitmapSink = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
            invoke(b4a);
            return Unit.INSTANCE;
        }

        public final void invoke(b4a b4a) {
            Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
            a4a a4a = this.$editor.c(this.$track, this.$asset, fhm.d, "");
            AvEffect a2 = AvEffect.r.a(this.$record.e());
            if (a2 != null) {
                b4a.a.c(this.$editor, a4a, a2, true, this.$effectUsageScope, 4);
                this.$removeWatermarkSession.X().f12982a.a(IAvSink.AvSinkType.BITMAP, this.$removeWatermarkBitmapSink, false);
            }
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<pzj, Unit> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(h hVar) {
            super(1);
            this.this$0 = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
            invoke(pzj);
            return Unit.INSTANCE;
        }

        public final void invoke(pzj pzj) {
            Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
            pzj.f("olive_remove_watermark_session");
            pzj.e();
            pzj.b((PipelineEditMode) this.this$0.f9810a.t.getValue());
            pzj.d();
            pzj.g(wp4.d.a());
        }
    }

    /* compiled from: OliveVM.kt */
    @SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$removeWatermark$effectUsageScope$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,2607:1\n1855#2:2608\n1856#2:2612\n1#3:2609\n215#4,2:2610\n*S KotlinDebug\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$removeWatermark$effectUsageScope$1\n*L\n1111#1:2608\n1111#1:2612\n1118#1:2610,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g0 extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ syn $record;
        final /* synthetic */ c9a $removeWatermarkSession;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(syn syn, c9a c9a) {
            super(1);
            this.$record = syn;
            this.$removeWatermarkSession = c9a;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            eh1 n0;
            List<com.oplus.gallery.framework.abilities.editing.effect.a> a2;
            Object obj;
            Intrinsics.checkNotNullParameter(e4a, "$this$null");
            c9a c9a = this.$removeWatermarkSession;
            for (yde yde : this.$record.m()) {
                ArrayList arrayList = null;
                if (!(c9a == null || (n0 = c9a.n0()) == null || (a2 = n0.a(false, false)) == null)) {
                    Iterator<T> it = a2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.areEqual(((com.oplus.gallery.framework.abilities.editing.effect.a) obj).c().b(), yde.e())) {
                            break;
                        }
                    }
                    com.oplus.gallery.framework.abilities.editing.effect.a aVar = (com.oplus.gallery.framework.abilities.editing.effect.a) obj;
                    if (aVar != null) {
                        arrayList = aVar.d();
                    }
                }
                for (Map.Entry<String, Object> entry : yde.a(arrayList).entrySet()) {
                    e4a.a(entry.getValue(), entry.getKey());
                }
            }
        }
    }

    /* compiled from: OliveVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.h$h  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0948h extends Lambda implements Function0<String> {
        public static final C0948h INSTANCE = new C0948h();

        public C0948h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cropBitmapFuzzyEdgeIfNeed] cropBitmap err. return inputBitmap bitmap";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ int $removeWatermarkSessionId;
        final /* synthetic */ Function2<Bitmap, rba, Unit> $resultBlock;
        final /* synthetic */ h this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(Function2<? super Bitmap, ? super rba, Unit> function2, h hVar, int i) {
            super(2);
            this.$resultBlock = function2;
            this.this$0 = hVar;
            this.$removeWatermarkSessionId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.$resultBlock.invoke(bitmap, rba);
            h hVar = this.this$0;
            int i = this.$removeWatermarkSessionId;
            List<String> list = h.Q;
            hVar.r(i);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cropFovFuzzyEdgeIfNeed] displayPercent is illegal. return inputBitmap bitmap";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(boolean z) {
            super(0);
            this.$isSuccess = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveExportStatusDisplay], isSuccess = " + this.$isSuccess;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNoWatermarkOriginalCoverBitmap start gainmap.";
        }
    }

    /* compiled from: OliveVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$saveExportStatusDisplay$2", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class j0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isSuccess;
        int label;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(h hVar, boolean z, Continuation<? super j0> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$isSuccess = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j0(this.this$0, this.$isSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            w3e w3e;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = this.this$0;
                List<String> list = h.Q;
                hVar.K(true);
                if (this.$isSuccess) {
                    xpa xpa = this.this$0.c;
                    if (!(xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null)) {
                        h hVar2 = this.this$0;
                        w3e.b(OliveBeanId.OLIVE_EXPORT_IMAGE);
                        k8i<w3e> k8i = hVar2.h;
                        if (k8i != null) {
                            k8i.a(w3e);
                        }
                    }
                } else {
                    kim.g(R$string.picture3d_editor_olive_export_fail);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasNoWatermarkOriginalBitmapFlag;
        final /* synthetic */ boolean $hasWatermark;
        final /* synthetic */ boolean $isCoverChanged;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, boolean z2, boolean z3, long j) {
            super(0);
            this.$hasNoWatermarkOriginalBitmapFlag = z;
            this.$hasWatermark = z2;
            this.$isCoverChanged = z3;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getNoWatermarkOriginalCoverBitmap] hasNoWatermarkOriginalBitmapFlag = ");
            sb.append(this.$hasNoWatermarkOriginalBitmapFlag);
            sb.append(", hasWatermark = ");
            sb.append(this.$hasWatermark);
            sb.append(", isCoverChanged = ");
            sb.append(this.$isCoverChanged);
            sb.append(", costTime = ");
            return lh0.a(System.currentTimeMillis(), this.$startTime, sb, "ms");
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            w3e w3e;
            h hVar = this.this$0;
            List<String> list = h.Q;
            xpa xpa = hVar.c;
            if (xpa != null && (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) != null) {
                h hVar2 = this.this$0;
                w3e.o = true;
                hVar2.K(false);
                w3e.o = false;
            }
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ Bitmap $originalCoverBitmap;
        final /* synthetic */ Gainmap $originalGainmap;
        final /* synthetic */ Function2<Bitmap, rba, Unit> $resultBlock;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Gainmap gainmap, Bitmap bitmap, Function2<? super Bitmap, ? super rba, Unit> function2) {
            super(2);
            this.$originalGainmap = gainmap;
            this.$originalCoverBitmap = bitmap;
            this.$resultBlock = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            Bitmap gainmapContents;
            Gainmap gainmap = this.$originalGainmap;
            if (!(gainmap == null || (gainmapContents = gainmap.getGainmapContents()) == null)) {
                gainmapContents.recycle();
            }
            this.$originalCoverBitmap.recycle();
            this.$resultBlock.invoke(bitmap, rba);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class l0 implements kui<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14894a;

        public l0(h hVar) {
            this.f14894a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Unit a(Object[] objArr) {
            pwd pwd;
            Function0 function0;
            w3e w3e;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                kg8.H("OliveVM", 5, m.INSTANCE);
            } else {
                Object obj = objArr[0];
                if (obj instanceof pwd) {
                    pwd = (pwd) obj;
                } else {
                    pwd = null;
                }
                if (pwd == null) {
                    kg8.H("OliveVM", 5, n.INSTANCE);
                } else {
                    Object obj2 = objArr[1];
                    if (TypeIntrinsics.isFunctionOfArity(obj2, 0)) {
                        function0 = (Function0) obj2;
                    } else {
                        function0 = null;
                    }
                    if (function0 == null) {
                        kg8.H("OliveVM", 5, o.INSTANCE);
                    } else {
                        Bitmap bitmap = pwd.f8722a;
                        Bitmap bitmap2 = pwd.b;
                        h hVar = this.f14894a;
                        xpa xpa = hVar.c;
                        if (!(xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null)) {
                            hVar.O = true;
                            hVar.f9810a.B(new z3e(bitmap, bitmap2, hVar, w3e, function0));
                        }
                    }
                }
            }
            return null;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ Bitmap $coverBitmap;
        final /* synthetic */ Bitmap $originalCoverBitmap;
        final /* synthetic */ Function2<Bitmap, rba, Unit> $resultBlock;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Bitmap bitmap, Function2<? super Bitmap, ? super rba, Unit> function2, Bitmap bitmap2) {
            super(2);
            this.$coverBitmap = bitmap;
            this.$resultBlock = function2;
            this.$originalCoverBitmap = bitmap2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            this.$coverBitmap.recycle();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.$resultBlock.invoke(this.$originalCoverBitmap, rba);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        final /* synthetic */ w3e $bean;
        final /* synthetic */ boolean $forceHiding;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(w3e w3e, boolean z) {
            super(0);
            this.$bean = w3e;
            this.$forceHiding = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[triggerLoadingDialogVisibilityUpdateIfNeed] bean.isCoverProcessing: ");
            sb.append(this.$bean.p);
            sb.append(", bean.isLongRunningCoverProcessor: ");
            sb.append(this.$bean.o);
            sb.append(",  bean.isExportProcessing: ");
            sb.append(this.$bean.q);
            sb.append(", forceHiding,not: ");
            sb.append(!this.$forceHiding);
            return sb.toString();
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNoWatermarkOriginalCoverBitmap] failed for coverBitmap is null.";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        public static final n0 INSTANCE = new n0();

        public n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] OliveUiBean is null. maybe a bug, return ";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNoWatermarkOriginalCoverBitmap] getOriginalCoverBitmap is null";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends irk<Float, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14895a;

        public o0(h hVar) {
            this.f14895a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Float f) {
            w3e w3e;
            boolean z;
            long j;
            w3e w3e2;
            float floatValue = f.floatValue();
            h hVar = this.f14895a;
            xpa xpa = hVar.c;
            if (xpa == null || (w3e2 = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
                w3e = new w3e(null, 0, false, false, null, 0, 0, -1);
            } else {
                w3e = w3e2;
            }
            Long valueOf = Long.valueOf(w3e.g);
            if (valueOf.longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                long roundToLong = MathKt.roundToLong(((float) valueOf.longValue()) * floatValue);
                AvEffect.a0.f14093a.getClass();
                t6e t6e = (t6e) hVar.y(AvEffect.a0.b);
                if (t6e == null) {
                    t6e = new t6e(0, 0, false, false, 0, 0, false, 0.0f, 0, 0, 0, 0, 0, BitmapUtil.kMaxChannelValue);
                }
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long micros = timeUnit.toMicros(roundToLong);
                long j2 = w3e.k;
                if (j2 == -1) {
                    j = timeUnit.toMicros(w3e.g);
                } else {
                    j = timeUnit.toMicros(j2);
                }
                s96.g(hVar, t6e.o(t6e, 0, 0, false, false, false, false, false, micros, j, false, null, 0.0f, 0, 0, 0, 0, 0, 130687), null, false, null, 14);
                kg8.c("OliveVM", 3, new t5e(roundToLong, floatValue));
                w3e.b(OliveBeanId.START_TIME);
                w3e.j = roundToLong;
                if (w3e.k == -1) {
                    w3e.k = w3e.g;
                }
                k8i<w3e> k8i = hVar.h;
                if (k8i != null) {
                    k8i.a(w3e);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNoWatermarkOriginalCoverBitmap] oliveUiBean is null";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class p0 extends irk<Float, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14896a;

        public p0(h hVar) {
            this.f14896a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Float f) {
            w3e w3e;
            boolean z;
            long j;
            w3e w3e2;
            float floatValue = f.floatValue();
            h hVar = this.f14896a;
            xpa xpa = hVar.c;
            if (xpa == null || (w3e2 = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
                w3e = new w3e(null, 0, false, false, null, 0, 0, -1);
            } else {
                w3e = w3e2;
            }
            Long valueOf = Long.valueOf(w3e.g);
            if (valueOf.longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                long roundToLong = MathKt.roundToLong(((float) valueOf.longValue()) * floatValue);
                AvEffect.a0.f14093a.getClass();
                t6e t6e = (t6e) hVar.y(AvEffect.a0.b);
                if (t6e == null) {
                    t6e = new t6e(0, 0, false, false, 0, 0, false, 0.0f, 0, 0, 0, 0, 0, BitmapUtil.kMaxChannelValue);
                }
                long j2 = w3e.j;
                if (j2 == -1) {
                    j = 0;
                } else {
                    j = TimeUnit.MILLISECONDS.toMicros(j2);
                }
                s96.g(hVar, t6e.o(t6e, 0, 0, false, false, false, false, false, j, TimeUnit.MILLISECONDS.toMicros(roundToLong), false, null, 0.0f, 0, 0, 0, 0, 0, 130687), null, false, null, 14);
                kg8.c("OliveVM", 3, new u5e(roundToLong, floatValue));
                w3e.b(OliveBeanId.END_TIME);
                w3e.k = roundToLong;
                if (w3e.j == -1) {
                    w3e.j = 0;
                }
                k8i<w3e> k8i = hVar.h;
                if (k8i != null) {
                    k8i.a(w3e);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNoWatermarkOriginalCoverBitmap] getOriginalCoverBitmap is null";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class q0 extends irk<Long, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14897a;

        public q0(h hVar) {
            this.f14897a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Long l) {
            w3e w3e;
            long longValue = l.longValue();
            h hVar = this.f14897a;
            xpa xpa = hVar.c;
            if (xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
                w3e = new w3e(null, 0, false, false, null, 0, 0, -1);
            }
            w3e.f = longValue;
            w3e.b(OliveBeanId.NONE);
            k8i<w3e> k8i = hVar.h;
            if (k8i != null) {
                k8i.a(w3e);
            }
            db1.a("notifyUpdateSlidingTimeMs timeMs = ", longValue, "OliveVM", null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNoWatermarkOriginalCoverBitmap] can not get watermarkInfo,return";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class r0 implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14898a;

        public r0(h hVar) {
            this.f14898a = hVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0065  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0069  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x006c  */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r20) {
            /*
                r19 = this;
                r0 = r20
                java.lang.String r1 = "args"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                r1 = 0
                r2 = r0[r1]
                boolean r3 = r2 instanceof java.lang.Float
                r4 = 0
                if (r3 == 0) goto L_0x0012
                java.lang.Float r2 = (java.lang.Float) r2
                goto L_0x0013
            L_0x0012:
                r2 = r4
            L_0x0013:
                if (r2 == 0) goto L_0x009b
                float r2 = r2.floatValue()
                int r3 = r0.length
                r5 = 1
                if (r3 <= r5) goto L_0x0030
                r0 = r0[r5]
                boolean r3 = r0 instanceof java.lang.Boolean
                if (r3 == 0) goto L_0x0026
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                goto L_0x0027
            L_0x0026:
                r0 = r4
            L_0x0027:
                if (r0 == 0) goto L_0x0030
                boolean r0 = r0.booleanValue()
                r3 = r19
                goto L_0x0033
            L_0x0030:
                r3 = r19
                r0 = r1
            L_0x0033:
                com.oplus.gallery.photoeditor.editingvvm.olive.h r3 = r3.f14898a
                com.oplus.aiunit.vision.xpa r6 = r3.c
                if (r6 == 0) goto L_0x0043
                java.lang.String r7 = "OliveVM/UiState"
                java.lang.Object r6 = com.oplus.aiunit.vision.han.b(r6, r7)
                com.oplus.aiunit.vision.w3e r6 = (com.oplus.aiunit.vision.w3e) r6
                if (r6 != 0) goto L_0x0055
            L_0x0043:
                com.oplus.aiunit.vision.w3e r6 = new com.oplus.aiunit.vision.w3e
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = 0
                r18 = -1
                r7 = r6
                r7.<init>(r8, r9, r11, r12, r13, r14, r16, r18)
            L_0x0055:
                long r7 = r6.g
                java.lang.Long r7 = java.lang.Long.valueOf(r7)
                long r8 = r7.longValue()
                r10 = 0
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 <= 0) goto L_0x0066
                r1 = r5
            L_0x0066:
                if (r1 == 0) goto L_0x0069
                goto L_0x006a
            L_0x0069:
                r7 = r4
            L_0x006a:
                if (r7 == 0) goto L_0x007a
                long r4 = r7.longValue()
                float r1 = (float) r4
                float r1 = r1 * r2
                long r1 = kotlin.math.MathKt.roundToLong(r1)
                java.lang.Long r4 = java.lang.Long.valueOf(r1)
            L_0x007a:
                if (r4 == 0) goto L_0x009b
                if (r0 != 0) goto L_0x0089
                long r0 = r6.f
                long r7 = r4.longValue()
                int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r0 != 0) goto L_0x0089
                goto L_0x009b
            L_0x0089:
                com.oplus.aiunit.vision.k8i<com.oplus.aiunit.vision.w3e> r0 = r3.h
                if (r0 == 0) goto L_0x009b
                com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId r1 = com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId.SLIDING
                r6.b(r1)
                long r1 = r4.longValue()
                r6.f = r1
                r0.a(r6)
            L_0x009b:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.r0.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ w3e $bean;
        final /* synthetic */ h this$0;

        /* compiled from: OliveVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$initCover$1$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ w3e $bean;
            int label;
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(w3e w3e, h hVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$bean = w3e;
                this.this$0 = hVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$bean, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$bean.b(OliveBeanId.INIT_COVER);
                    k8i<w3e> k8i = this.this$0.h;
                    if (k8i != null) {
                        k8i.a(this.$bean);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(w3e w3e, h hVar) {
            super(2);
            this.$bean = w3e;
            this.this$0 = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            boolean z;
            IHdrMetadataPack metadata;
            IHdrMetadataPack metadata2;
            w3e w3e = this.$bean;
            w3e.c = bitmap;
            w3e.d = rba != null ? rba.f() : null;
            this.$bean.D = (rba == null || (metadata2 = rba.getMetadata()) == null) ? null : metadata2.getMetadata();
            this.$bean.E = (rba == null || (metadata = rba.getMetadata()) == null) ? null : metadata.getHdrType();
            w3e w3e2 = this.$bean;
            j0e j0e = this.this$0.g;
            boolean z2 = false;
            if (j0e != null) {
                Iterator it = ((SingleThreadBlockingPipeline) j0e.d.getValue()).g.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((kqa) it.next()).a()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    z2 = true;
                }
            }
            w3e2.o = z2;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE), null, new a(this.$bean, this.this$0, null), 2, null);
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class s0 extends irk<AppUiResponder.b, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14899a;

        public s0(h hVar) {
            this.f14899a = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(AppUiResponder.b bVar) {
            a aVar;
            boolean z;
            AppUiResponder.b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, BusinessConstants.PARAM_ARG);
            h hVar = this.f14899a;
            xpa xpa = hVar.c;
            if (xpa != null) {
                aVar = (a) han.b(xpa, "OliveVM/UiConfig");
            } else {
                aVar = null;
            }
            if (aVar == null) {
                kg8.c("OliveVM", 3, c6e.INSTANCE);
                k8i<a> k8i = hVar.j;
                if (k8i != null) {
                    k8i.a(a.C0935a.a(bVar2));
                }
            } else if (bVar2.b()) {
                AppUiResponder.b j = aVar.j();
                if (j != null && bVar2.e.f14056a.intValue() == j.e.f14056a.intValue() && bVar2.f14055a.f14056a.intValue() == j.f14055a.f14056a.intValue() && bVar2.b.f14056a.intValue() == j.b.f14056a.intValue()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    kg8.c("OliveVM", 3, d6e.INSTANCE);
                    k8i<a> k8i2 = hVar.j;
                    if (k8i2 != null) {
                        k8i2.a(a.C0935a.a(bVar2));
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class t implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14900a;

        public t(h hVar) {
            this.f14900a = hVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0072  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0098  */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r25) {
            /*
                r24 = this;
                r0 = r25
                java.lang.String r1 = "args"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                r1 = 0
                r2 = r0[r1]
                boolean r3 = r2 instanceof java.lang.Long
                r4 = 0
                if (r3 == 0) goto L_0x0012
                java.lang.Long r2 = (java.lang.Long) r2
                goto L_0x0013
            L_0x0012:
                r2 = r4
            L_0x0013:
                if (r2 == 0) goto L_0x00a0
                long r8 = r2.longValue()
                int r2 = r0.length
                r3 = 1
                if (r2 <= r3) goto L_0x0031
                r0 = r0[r3]
                boolean r2 = r0 instanceof java.lang.Boolean
                if (r2 == 0) goto L_0x0026
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                goto L_0x0027
            L_0x0026:
                r0 = r4
            L_0x0027:
                if (r0 == 0) goto L_0x0031
                boolean r0 = r0.booleanValue()
                r11 = r0
                r0 = r24
                goto L_0x0034
            L_0x0031:
                r0 = r24
                r11 = r1
            L_0x0034:
                com.oplus.gallery.photoeditor.editingvvm.olive.h r0 = r0.f14900a
                com.oplus.aiunit.vision.xpa r2 = r0.c
                if (r2 == 0) goto L_0x0047
                java.lang.String r5 = "OliveVM/UiState"
                java.lang.Object r2 = com.oplus.aiunit.vision.han.b(r2, r5)
                com.oplus.aiunit.vision.w3e r2 = (com.oplus.aiunit.vision.w3e) r2
                if (r2 != 0) goto L_0x0045
                goto L_0x0047
            L_0x0045:
                r12 = r2
                goto L_0x005c
            L_0x0047:
                com.oplus.aiunit.vision.w3e r2 = new com.oplus.aiunit.vision.w3e
                r13 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r21 = 0
                r23 = -1
                r12 = r2
                r12.<init>(r13, r14, r16, r17, r18, r19, r21, r23)
            L_0x005c:
                long r5 = r12.g
                java.lang.Long r2 = java.lang.Long.valueOf(r5)
                long r5 = r2.longValue()
                r13 = 0
                int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                if (r5 <= 0) goto L_0x006d
                r1 = r3
            L_0x006d:
                if (r1 == 0) goto L_0x0070
                r4 = r2
            L_0x0070:
                if (r4 == 0) goto L_0x0098
                long r6 = r4.longValue()
                com.oplus.gallery.photoeditor.editingvvm.olive.b r13 = r0.f
                if (r13 != 0) goto L_0x007b
                goto L_0x00a0
            L_0x007b:
                int r14 = r13.X()
                kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                r2 = 0
                com.oplus.gallery.photoeditor.editingvvm.olive.i r3 = new com.oplus.gallery.photoeditor.editingvvm.olive.i
                r15 = 0
                r5 = r3
                r10 = r0
                r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15)
                r16 = 2
                r17 = 0
                r12 = r0
                r13 = r1
                r14 = r2
                r15 = r3
                kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
                goto L_0x00a0
            L_0x0098:
                com.oplus.aiunit.vision.g5e r0 = com.oplus.aiunit.vision.g5e.INSTANCE
                java.lang.String r1 = "OliveVM"
                r2 = 3
                com.oplus.aiunit.vision.kg8.H(r1, r2, r0)
            L_0x00a0:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.t.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[notifyConfirm] the cover is being processed(isCovertRendering = "), this.this$0.O, "). you need to wait for it to complete. return");
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasCoverChanged;
        final /* synthetic */ boolean $hasDurationChanged;
        final /* synthetic */ boolean $hasOliveEnableChanged;
        final /* synthetic */ boolean $hasOliveSoundEnableChanged;
        final /* synthetic */ boolean $hasSlowMotionChanged;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            super(0);
            this.$hasCoverChanged = z;
            this.$hasOliveEnableChanged = z2;
            this.$hasOliveSoundEnableChanged = z3;
            this.$hasDurationChanged = z4;
            this.$hasSlowMotionChanged = z5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] hasCoverChanged=" + this.$hasCoverChanged + ", hasOliveEnableChanged=" + this.$hasOliveEnableChanged + ", hasOliveSoundEnableChanged=" + this.$hasOliveSoundEnableChanged + ", hasDurationChanged=" + this.$hasDurationChanged + ", hasSlowMotionChanged=" + this.$hasSlowMotionChanged;
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<String> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] change cover";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] change other";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] no change";
        }
    }

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyConfirm] OliveUiBean is null. maybe a bug, exit olive page ";
        }
    }

    static {
        AvEffect.k0.f14113a.getClass();
        String str = AvEffect.k0.b;
        AvEffect.v.f14123a.getClass();
        String str2 = AvEffect.v.b;
        AvEffect.z.f14127a.getClass();
        String str3 = AvEffect.z.b;
        AvEffect.a0.f14093a.getClass();
        Q = CollectionsKt.listOf((Object[]) new String[]{str, str2, str3, AvEffect.a0.b});
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public static void L(w3e w3e) {
        ArrayList arrayList = new ArrayList();
        long j2 = w3e.b;
        if (j2 >= 0) {
            arrayList.add(Long.valueOf(j2));
        }
        long j3 = w3e.e;
        if (j3 >= 0) {
            arrayList.add(Long.valueOf(j3));
        }
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        w3e.i = arrayList;
    }

    public static final ArrayList o(h hVar, List list, int i2) {
        w3e w3e;
        Bitmap bitmap;
        hVar.getClass();
        List<pqd> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Bitmap bitmap2 = null;
        for (pqd pqd : list2) {
            Bitmap bitmap3 = pqd.f8614a;
            if (bitmap3 != null) {
                bitmap2 = bitmap3;
            }
            if (bitmap3 == null) {
                if (bitmap2 == null) {
                    xpa xpa = hVar.c;
                    if (xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null || (bitmap = w3e.c) == null) {
                        bitmap3 = null;
                    } else {
                        if (bitmap.isRecycled()) {
                            bitmap3 = null;
                        } else {
                            Bitmap copy = bitmap.copy(a42.f(bitmap), bitmap.isMutable());
                            Intrinsics.checkNotNullExpressionValue(copy, "copy(...)");
                            double c2 = ((double) i2) / ((double) xsk.c(a42.r(copy)));
                            Bitmap v2 = w52.v(copy, (int) (((double) copy.getWidth()) * c2), (int) (((double) copy.getHeight()) * c2));
                            Intrinsics.checkNotNullExpressionValue(v2, "resizeByLongSide(...)");
                            bitmap3 = v2;
                        }
                        bitmap2 = bitmap3;
                    }
                } else {
                    bitmap3 = bitmap2;
                }
            }
            arrayList.add(new pqd(bitmap3, pqd.b));
        }
        return arrayList;
    }

    public static final String p(h hVar, Bitmap bitmap) {
        hVar.getClass();
        if (bitmap == null) {
            return "";
        }
        return "size(" + bitmap.getWidth() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + bitmap.getHeight() + "), config:" + bitmap.getConfig();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r30v0, resolved type: com.oplus.gallery.photoeditor.editingvvm.olive.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0274  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x027f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01d1  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void q(com.oplus.gallery.photoeditor.editingvvm.olive.h r30, kotlin.jvm.functions.Function4 r31, com.oplus.aiunit.vision.w3e r32, long r33) {
        /*
        // Method dump skipped, instructions count: 649
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.q(com.oplus.gallery.photoeditor.editingvvm.olive.h, kotlin.jvm.functions.Function4, com.oplus.aiunit.vision.w3e, long):void");
    }

    public final qlc A(Uri uri) {
        qlc qlc;
        qlc qlc2 = this.r;
        if (qlc2 != null) {
            return qlc2;
        }
        qlc qlc3 = null;
        xpa xpa = this.c;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        this.r = qlc;
        if (qlc != null) {
            return qlc;
        }
        fue c2 = j45.c(uri, VideoUtils.IMAGE_UNSPECIFIED);
        if (c2 != null) {
            MediaObject g2 = j45.g(c2);
            if (g2 instanceof qlc) {
                qlc3 = (qlc) g2;
            }
        }
        this.r = qlc3;
        return qlc3;
    }

    public final vod B() {
        z86 z86;
        xpa xpa = this.c;
        if (xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null) {
            return null;
        }
        return z86.d;
    }

    public final List<yde> C(Function1<? super yde, Boolean> function1) {
        int i2;
        List<yde> list;
        e9a h = h();
        if (h != null) {
            i2 = h.u();
        } else {
            i2 = 1;
        }
        x18 x18 = new x18(i2, RecordFindType.FIND_LAST, function1);
        xpa xpa = this.c;
        if (xpa == null || (list = (List) han.d(xpa, "OperatingVM/FindSpecificRecords", x18)) == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x003f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(com.oplus.aiunit.vision.w3e r14) {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.D(com.oplus.aiunit.vision.w3e):void");
    }

    public final void E(ie7 ie7) {
        w3e w3e;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        w3e w3e2;
        w3e w3e3;
        w3e w3e4;
        w3e w3e5;
        w3e w3e6;
        xpa xpa = this.c;
        if (xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
            kg8.s("OliveVM", 3, null, z.INSTANCE, 4);
            K(true);
            if (ie7 != null) {
                ie7.a(false, true);
            }
        } else if (this.O || (w3e.p && w3e.o)) {
            this.p = true;
            K(false);
            kg8.c("OliveVM", 3, new u(this));
            if (ie7 != null) {
                ie7.a(false, false);
            }
        } else {
            this.p = false;
            w3e w3e7 = (w3e) han.b(xpa, "OliveVM/UiState");
            if (w3e7 != null && ((w3e6 = this.m) == null || w3e7.b != w3e6.b)) {
                z2 = true;
            } else {
                z2 = false;
            }
            w3e w3e8 = (w3e) han.b(xpa, "OliveVM/UiState");
            if (w3e8 != null && ((w3e5 = this.m) == null || w3e8.s != w3e5.s)) {
                z3 = true;
            } else {
                z3 = false;
            }
            w3e w3e9 = (w3e) han.b(xpa, "OliveVM/UiState");
            if (w3e9 != null && ((w3e4 = this.m) == null || w3e9.t != w3e4.t)) {
                z4 = true;
            } else {
                z4 = false;
            }
            w3e w3e10 = (w3e) han.b(xpa, "OliveVM/UiState");
            if (w3e10 == null || ((w3e3 = this.m) != null && w3e10.j == w3e3.j && w3e10.k == w3e3.k)) {
                z5 = false;
            } else {
                z5 = true;
            }
            w3e w3e11 = (w3e) han.b(xpa, "OliveVM/UiState");
            if (w3e11 == null || ((w3e2 = this.m) != null && w3e11.u == w3e2.u && w3e11.z == w3e2.z && w3e11.A == w3e2.A)) {
                z6 = false;
            } else {
                z6 = true;
            }
            Intrinsics.checkNotNullParameter(w3e, "bean");
            ExtraMap extraMap = new ExtraMap();
            if (z2) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            if (z5) {
                i2 |= 8;
            }
            if (z3) {
                i2 |= 1;
            }
            if (z4) {
                i2 |= 2;
            }
            extraMap.putLong("operation_type", (long) i2);
            if (!w3e.s) {
                extraMap.putInt("play_status", 0);
            } else if (w3e.u == OLiveSlowMotionState.OPEN) {
                extraMap.putInt("play_status", 2);
            } else {
                extraMap.putInt("play_status", 1);
            }
            if (w3e.t) {
                extraMap.putInt("sound_status", 1);
            } else {
                extraMap.putInt("sound_status", 0);
            }
            long j2 = w3e.b;
            if (j2 == -1 || j2 != w3e.e) {
                extraMap.putInt("cover_status", 1);
            } else {
                extraMap.putInt("cover_status", 0);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new dpd(extraMap, null), 3, null);
            kg8.c("OliveVM", 3, new v(z2, z3, z4, z5, z6));
            if (z2 && !z3 && !z4 && !z5) {
                kg8.c("OliveVM", 3, w.INSTANCE);
                t();
                F();
                if (ie7 != null) {
                    ie7.a(true, true);
                }
            } else if (z3 || z4 || z5 || z6) {
                kg8.c("OliveVM", 3, x.INSTANCE);
                t();
                F();
                if (ie7 != null) {
                    ie7.a(true, true);
                }
            } else {
                kg8.c("OliveVM", 3, y.INSTANCE);
                K(true);
                F();
                if (ie7 != null) {
                    ie7.a(false, true);
                }
            }
        }
    }

    public final void F() {
        gmd<Unit> gmd = this.i;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @WorkerThread
    public final synchronized void H(Bitmap bitmap, Pair<jsn, Bitmap> pair, Function2<? super Bitmap, ? super rba, Unit> function2) {
        w5f w5f;
        bh1 a2;
        int hashCode = function2.hashCode();
        kg8.c("OliveVM", 3, new e0(hashCode));
        xpa i2 = i();
        if (i2 == null || (w5f = (w5f) han.b(i2, "InputArgumentsVM/PhoneInfo")) == null) {
            w5f = new w5f((String) null, false, false, false, false, 0, 127);
        }
        cwc<Bitmap> cwc = syn.n;
        syn b2 = syn.a.b(jsn.a(pair.getFirst(), null, null, null, null, null, null, null, null, null, null, null, false, 8191), w5f, pair.getSecond());
        c9a w2 = w();
        g0 g0Var = new g0(b2, w2);
        if (!(w2 == null || (a2 = ((r96) w2).a()) == null)) {
            di1 n2 = a2.n("removeWatermark", IAvTrack.AvTrackType.VIDEO);
            sg1 a3 = a2.a(bitmap);
            if (h01.c() && bitmap.getGainmap() != null) {
                Gainmap gainmap = bitmap.getGainmap();
                Intrinsics.checkNotNull(gainmap);
                Bitmap gainmapContents = gainmap.getGainmapContents();
                Gainmap gainmap2 = bitmap.getGainmap();
                Intrinsics.checkNotNull(gainmap2);
                a3.b().e(MetadataType.EXTENDED, "ultra.hdr.info", new Pair(gainmapContents, com.oplus.gallery.addon.graphics.a.e(gainmap2)));
            }
            int i3 = wp4.b.d;
            com.oplus.gallery.framework.abilities.editing.sink.b bVar = new com.oplus.gallery.framework.abilities.editing.sink.b(i3, i3, new h0(function2, this, hashCode));
            a2.a1(bVar.b(), new f0(a2, n2, a3, b2, g0Var, w2, bVar));
            this.u.put(Integer.valueOf(hashCode), new Pair(w2, bVar));
        }
    }

    public final void I(boolean z2) {
        kg8.c("OliveVM", 3, new i0(z2));
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new j0(this, z2, null), 2, null);
    }

    public final void J(laj laj, Bitmap bitmap, Uri uri, Integer num) {
        String str;
        fgn fgn;
        int i2;
        Integer num2;
        mpa mpa;
        e1b k2;
        if (uri != null) {
            str = this.d.getContentResolver().getType(uri);
        } else {
            str = "";
        }
        rba rba = null;
        xpa xpa = this.c;
        if (xpa == null || (mpa = (mpa) han.b(xpa, "VideoEditVM/OliveVideoEngine")) == null || (k2 = mpa.k()) == null) {
            fgn = null;
        } else {
            fgn = k2.c.f4582a;
        }
        if (laj != null) {
            rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "OliveVM");
        }
        if (rba != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (uri != null) {
            num2 = 0;
        } else {
            num2 = num;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new epd(fgn, bitmap, str, i2, num2, null), 3, null);
    }

    public final boolean K(boolean z2) {
        w3e w3e;
        xpa xpa = this.c;
        if (xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
            kg8.s("OliveVM", 3, null, n0.INSTANCE, 4);
            return false;
        } else if ((w3e.p || w3e.o || w3e.q) && !z2) {
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, 0, 0, null, null, null, false, 4077));
            return true;
        } else {
            kg8.c("OliveVM", 3, new m0(w3e, z2));
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, 500, null, null, null, false, 4013));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate() {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.h.onCreate():void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        w3e w3e;
        Bitmap bitmap;
        Bitmap bitmap2;
        super.onDestroy();
        xpa xpa = this.c;
        if (!(xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null || (bitmap = w3e.c) == null)) {
            vod B = B();
            if (B != null) {
                bitmap2 = B.f11359a;
            } else {
                bitmap2 = null;
            }
            if (!Intrinsics.areEqual(bitmap, bitmap2)) {
                synchronized (bitmap) {
                    bitmap.recycle();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        com.oplus.gallery.framework.abilities.editing.sink.f fVar = this.n;
        if (fVar != null) {
            this.f9810a.b.K(fVar.c(), fVar);
            this.n = null;
        }
        b bVar = this.f;
        if (bVar != null) {
            bVar.close();
        }
        hca<Bundle, Unit> hca = jxd.f;
        if (hca != null) {
            hca.destroy();
        }
        j0e j0e = this.g;
        if (j0e != null) {
            hvi.b bVar2 = (hvi.b) j0e.b().b.getValue();
            synchronized (bVar2.c) {
                bVar2.b.clear();
                Unit unit2 = Unit.INSTANCE;
            }
            SingleThreadBlockingPipeline singleThreadBlockingPipeline = (SingleThreadBlockingPipeline) j0e.d.getValue();
            synchronized (singleThreadBlockingPipeline) {
                kg8.u("ProcessorPipeline", null, osk.INSTANCE, 2);
                synchronized (singleThreadBlockingPipeline) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new msk(null, new lsk(singleThreadBlockingPipeline), null, null), 2, null);
                }
            }
            SingleThreadBlockingPipeline.PipelineState pipelineState = SingleThreadBlockingPipeline.PipelineState.IDLE;
            SingleThreadBlockingPipeline.PipelineState pipelineState2 = singleThreadBlockingPipeline.e;
            if (pipelineState != pipelineState2) {
                singleThreadBlockingPipeline.e = pipelineState;
                SingleThreadBlockingPipeline.b bVar3 = singleThreadBlockingPipeline.f14872a;
                if (bVar3 != null) {
                    bVar3.b(pipelineState2, pipelineState);
                }
            }
        }
        xpa xpa2 = this.c;
        if (xpa2 != null) {
            han.n(xpa2, "OliveVM/UiState", this.v, this.h);
            han.p(xpa2, "OliveVM/UiConfig", this.j);
            han.p(xpa2, "InputArgumentsVM/OLivePhotoDataSource", this.j);
            han.p(xpa2, "OliveVM/IsOliveHdrVideo", this.k);
            han.p(xpa2, "OliveVM/ExportPhotoData", this.l);
            xpa2.b("OliveVM/UpdateUiConfig", this.w);
            xpa2.b("OliveVM/LoadThumbnailList", this.x);
            xpa2.b("OliveVM/UpdateSlidingTimeMsWithPercent", this.y);
            xpa2.b("OliveVM/UpdateLeftHandleTimeMsWithPercent", this.z);
            xpa2.b("OliveVM/UpdateRightHandleTimeMsWithPercent", this.A);
            xpa2.b("OliveVM/SubmitCoverToPipeline", this.B);
            xpa2.b("OliveVM/UpdateFixedSlidingTimeStamp", this.G);
            han.s(xpa2, "PreviewVM/ShowOliveVideo", this.i);
        }
        LinkedHashMap linkedHashMap = this.u;
        for (Number number : linkedHashMap.keySet()) {
            r(number.intValue());
        }
        linkedHashMap.clear();
        this.m = null;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("PreviewVM/ChangePreviewSize", this.C);
            xpa.b("OperatingAction/Confirm", this.D);
            xpa.b("OperatingAction/Cancel", this.E);
            if (h() instanceof k3e.a) {
                xpa.b("OperatingVM/OnSave", this.F);
            }
            this.q = false;
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("PreviewVM/ChangePreviewSize", this.C);
            xpa.o("OperatingAction/Confirm", this.D);
            xpa.o("OperatingAction/Cancel", this.E);
            if (h() instanceof k3e.a) {
                xpa.o("OperatingVM/OnSave", this.F);
            }
            this.q = true;
        }
    }

    public final void r(int i2) {
        c9a c9a;
        GalleryApplication galleryApplication;
        mq.b("closeRemoveWatermarkSession  removeWatermarkSessionId: ", i2, "OliveVM", 3);
        Pair pair = (Pair) this.u.remove(Integer.valueOf(i2));
        if (pair != null && (c9a = (c9a) pair.getFirst()) != null) {
            c9a.X().f12982a.d(IAvSink.AvSinkType.BITMAP, (IAvSink) pair.getSecond());
            Context applicationContext = this.d.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(c9a.m());
            }
        }
    }

    public final void t() {
        l1e l1e = new l1e();
        yde yde = (yde) CollectionsKt.firstOrNull((List<? extends Object>) C(c.INSTANCE));
        ArrayList arrayList = l1e.g;
        if (yde != null) {
            arrayList.add(yde);
        }
        yde yde2 = (yde) CollectionsKt.firstOrNull((List<? extends Object>) C(b.INSTANCE));
        if (yde2 != null) {
            arrayList.add(yde2);
        }
        s96.g(this, l1e, null, false, null, 14);
    }

    public final Pair u(Size size, String str, boolean z2) {
        jsn jsn;
        boolean z3;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap = null;
        if (z2) {
            if (str == null || str.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                kg8.s("OliveVM", 3, null, l4e.INSTANCE, 4);
                return null;
            }
            Application application = this.d;
            Context applicationContext = application.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = null;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a == null) {
                kg8.s("OliveVM", 3, null, w4e.INSTANCE, 4);
                return null;
            }
            c9a a2 = z8a.a.a(z8a, new vm1(), null, x4e.INSTANCE, 5);
            Uri z4 = new tt7(str).z();
            r96 r96 = (r96) a2;
            bh1 a3 = r96.a();
            Intrinsics.checkNotNull(z4);
            Pair d2 = new pyn(application).d(a3.k(z4, str, IAvAsset.AvAssetType.VIDEO).b(), size);
            z8a.r2(r96.c);
            return d2;
        }
        syn v2 = v(null);
        if (v2 == null || (jsn = v2.k) == null) {
            kg8.s("OliveVM", 3, null, m4e.INSTANCE, 4);
            return null;
        }
        cwc<Bitmap> cwc = syn.n;
        String str2 = v2.m;
        if (str2 != null) {
            bitmap = syn.n.a(str2);
        }
        return new Pair(jsn, bitmap);
    }

    public final syn v(RectF rectF) {
        z86 z86;
        RectF rectF2;
        xpa xpa = this.c;
        jsn jsn = null;
        v90 v90 = null;
        if (xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null) {
            kg8.s("OliveVM", 3, null, e.INSTANCE, 4);
            return null;
        }
        Object b2 = han.b(xpa, "OperatingVM/RecoverWatermarkEffect");
        if (rectF != null) {
            if (!rectF.isEmpty()) {
                rectF2 = rectF;
            } else {
                rectF2 = null;
            }
            if (rectF2 != null) {
                jsn jsn2 = (jsn) b2;
                if (jsn2 != null) {
                    v90 v902 = jsn2.k;
                    if (v902 != null) {
                        v90 = v90.a(v902, null, rectF, null, 95);
                    }
                    jsn = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, v90, false, 7167);
                }
                b2 = jsn;
            }
        }
        w5f w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo");
        if (w5f == null) {
            w5f = new w5f((String) null, false, false, false, false, 0, 127);
        }
        cwc<Bitmap> cwc = syn.n;
        return syn.a.b((jsn) b2, w5f, z86.f12888a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.c9a] */
    public final c9a w() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context applicationContext = this.d.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(z8a.class);
        } else {
            autoCloseable = th;
        }
        z8a z8a = (z8a) autoCloseable;
        if (z8a == null) {
            return th;
        }
        try {
            return z8a.a.a(z8a, new vm1(), f.INSTANCE, new g(this), 1);
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(z8a, th);
            }
        }
    }

    public final Bitmap x(Bitmap bitmap) {
        m16 s2;
        boolean z2;
        Object obj;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        mpa mpa = (mpa) this.o.getValue();
        if (!(mpa == null || (s2 = mpa.s()) == null)) {
            Float valueOf = Float.valueOf(s2.k().f4366a);
            boolean z8 = false;
            if (Float.compare(valueOf.floatValue(), 1.0f) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Bitmap bitmap2 = null;
            if (!z2) {
                valueOf = null;
            }
            if (valueOf != null) {
                Bitmap q2 = a42.q(bitmap, valueOf.floatValue());
                if (q2 != null) {
                    Rect rect = new Rect();
                    rect.left = RangesKt.coerceAtLeast((q2.getWidth() - bitmap.getWidth()) / 2, 0);
                    rect.top = RangesKt.coerceAtLeast((q2.getHeight() - bitmap.getHeight()) / 2, 0);
                    rect.right = bitmap.getWidth() + rect.left;
                    rect.bottom = bitmap.getHeight() + rect.top;
                    int coerceAtLeast = RangesKt.coerceAtLeast(rect.left, 0);
                    int coerceAtLeast2 = RangesKt.coerceAtLeast(rect.top, 0);
                    int width = rect.width();
                    int height = rect.height();
                    Intrinsics.checkNotNullParameter(q2, "<this>");
                    try {
                        Result.Companion companion = Result.Companion;
                        if (coerceAtLeast >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (z3) {
                        if (coerceAtLeast2 >= 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            if (width > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                if (height > 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    int i2 = coerceAtLeast + width;
                                    if (i2 <= q2.getWidth()) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        int i3 = coerceAtLeast2 + height;
                                        if (i3 <= q2.getHeight()) {
                                            z8 = true;
                                        }
                                        if (!z8) {
                                            throw new IllegalArgumentException("y + outHeight must be <= this.height".toString());
                                        } else if (true ^ q2.isRecycled()) {
                                            if (q2.isMutable() || coerceAtLeast != 0 || coerceAtLeast2 != 0 || width != q2.getWidth() || height != q2.getHeight()) {
                                                if (q2.getConfig() == Bitmap.Config.HARDWARE) {
                                                    kg8.c("BitmapExt", 3, b42.INSTANCE);
                                                    q2 = null;
                                                } else {
                                                    Bitmap.Config f2 = a42.f(q2);
                                                    boolean hasAlpha = q2.hasAlpha();
                                                    ColorSpace colorSpace = q2.getColorSpace();
                                                    if (colorSpace == null) {
                                                        colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                                                    }
                                                    Bitmap createBitmap = Bitmap.createBitmap(width, height, f2, hasAlpha, colorSpace);
                                                    createBitmap.setDensity(q2.getDensity());
                                                    createBitmap.setPremultiplied(q2.isPremultiplied());
                                                    Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
                                                    Rect rect2 = new Rect(coerceAtLeast, coerceAtLeast2, i2, i3);
                                                    RectF rectF = new RectF(0.0f, 0.0f, (float) width, (float) height);
                                                    Canvas canvas = new Canvas(createBitmap);
                                                    canvas.drawBitmap(q2, rect2, rectF, (Paint) null);
                                                    canvas.setBitmap(null);
                                                    q2.recycle();
                                                    q2 = createBitmap;
                                                }
                                            }
                                            obj = Result.m99constructorimpl(q2);
                                            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                                            if (r2 != null) {
                                                kg8.m("BitmapExt", 3, r2, c42.INSTANCE);
                                            }
                                            if (!Result.m105isFailureimpl(obj)) {
                                                bitmap2 = obj;
                                            }
                                            Bitmap bitmap3 = bitmap2;
                                            if (bitmap3 != null) {
                                                return bitmap3;
                                            }
                                        } else {
                                            throw new IllegalArgumentException("cannot use a recycled source in createBitmap".toString());
                                        }
                                    } else {
                                        throw new IllegalArgumentException("x + outWidth must be <= this.width".toString());
                                    }
                                } else {
                                    throw new IllegalArgumentException("outHeight must be > 0".toString());
                                }
                            } else {
                                throw new IllegalArgumentException("outWidth must be > 0".toString());
                            }
                        } else {
                            throw new IllegalArgumentException("y must be >= 0".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("x must be >= 0".toString());
                    }
                }
                kg8.c("OliveVM", 3, C0948h.INSTANCE);
                return bitmap;
            }
        }
        kg8.c("OliveVM", 3, i.INSTANCE);
        return bitmap;
    }

    public final <T extends yde> T y(String str) {
        Intrinsics.checkNotNullParameter(str, "effectName");
        xpa xpa = this.c;
        if (xpa != null) {
            return (T) ((yde) han.d(xpa, "OperatingVM/FindRecordUntilNonParametric", str));
        }
        return null;
    }

    @TargetApi(34)
    @WorkerThread
    public final synchronized void z(wod wod, boolean z2, String str, int i2, Function2<? super Bitmap, ? super rba, Unit> function2) {
        Pair pair;
        Gainmap gainmap;
        boolean z3;
        jsn jsn;
        w3e w3e;
        boolean z4;
        up9 up9;
        opd opd;
        UltraHdrInfo ultraHdrInfo;
        long currentTimeMillis = System.currentTimeMillis();
        b bVar = this.f;
        if (bVar == null) {
            function2.invoke(null, null);
            kg8.l("OliveVM", 3, "[getNoWatermarkOriginalCoverBitmap] loader is null", null);
            return;
        }
        Bitmap n2 = bVar.n(i2, wod);
        if (n2 == null) {
            function2.invoke(null, null);
            kg8.s("OliveVM", 3, null, q.INSTANCE, 4);
            return;
        }
        kg8.i("OliveVM", j.INSTANCE, 2);
        if (this.f != null) {
            pair = b.s(wod);
        } else {
            pair = null;
        }
        if (pair == null || (ultraHdrInfo = (UltraHdrInfo) pair.getSecond()) == null) {
            gainmap = null;
        } else {
            gainmap = com.oplus.gallery.addon.graphics.a.d((Bitmap) pair.getFirst(), ultraHdrInfo);
        }
        n2.setGainmap(gainmap);
        boolean a2 = wod.a();
        xpa i3 = i();
        if (i3 == null || (opd = (opd) han.b(i3, "InputArgumentsVM/OLivePhotoDataSource")) == null) {
            z3 = true;
        } else {
            z3 = opd.a();
        }
        Pair u2 = u(new Size(n2.getWidth(), n2.getHeight()), str, z2);
        if (!(u2 == null || (jsn = (jsn) u2.getFirst()) == null)) {
            boolean i4 = jsn.i();
            kg8.c("OliveVM", 3, new k(z3, i4, a2, currentTimeMillis));
            if (!i4) {
                if (pair != null) {
                    up9 = new up9((Bitmap) pair.getFirst(), new UHdrMetadataPack((UltraHdrInfo) pair.getSecond()));
                } else {
                    up9 = null;
                }
                function2.invoke(n2, up9);
            } else if (!a2) {
                H(n2, u2, new l(gainmap, n2, function2));
            } else if (!z3) {
                xpa i5 = i();
                if (!(i5 == null || (w3e = (w3e) han.b(i5, "OliveVM/UiState")) == null)) {
                    Bitmap k2 = bVar.k(wp4.b.d, w3e.a() * ((long) 1000), A(bVar.m().a()));
                    if (k2 == null) {
                        kg8.s("OliveVM", 3, null, o.INSTANCE, 4);
                        function2.invoke(null, null);
                        return;
                    }
                    j0e j0e = this.g;
                    if (j0e == null) {
                        function2.invoke(k2, null);
                        kg8.l("OliveVM", 3, "[getNoWatermarkOriginalCoverBitmap] downloadPreviewBitmap engine is null", null);
                        return;
                    }
                    long a3 = w3e.a();
                    tui.a aVar = new tui.a(n2, null, null);
                    Uri a4 = j0e.a();
                    qlc A = A(j0e.a());
                    if (A != null) {
                        z4 = vlc.w(A);
                    } else {
                        z4 = false;
                    }
                    j0e.c(tui.a(new tui(a3, new uui(k2, function2) { // from class: com.oplus.aiunit.vision.x3e

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Bitmap f11954a;
                        public final /* synthetic */ Function2 b;

                        {
                            this.f11954a = r1;
                            this.b = r2;
                        }

                        @Override // com.oplus.aiunit.vision.lui.a
                        public final void a(long j2, fme fme) {
                            Bitmap bitmap = this.f11954a;
                            Intrinsics.checkNotNullParameter(bitmap, "$inputVideoFrame");
                            Function2 function22 = this.b;
                            Intrinsics.checkNotNullParameter(function22, "$resultBlock");
                            Intrinsics.checkNotNullParameter(fme, "outputData");
                            Bitmap bitmap2 = fme.f4208a;
                            if (bitmap2 == null) {
                                bitmap2 = bitmap;
                            }
                            function22.invoke(bitmap2, null);
                            if (!Intrinsics.areEqual(bitmap2, bitmap)) {
                                bitmap.recycle();
                            }
                        }
                    }, aVar, k2, a4, z4, 2), this.P));
                }
                kg8.s("OliveVM", 3, null, p.INSTANCE, 4);
                function2.invoke(null, null);
                return;
            } else if (gainmap == null) {
                function2.invoke(n2, null);
                return;
            } else {
                Bitmap c2 = bVar.c(i2, wod);
                if (c2 == null) {
                    kg8.u("OliveVM", null, n.INSTANCE, 2);
                    function2.invoke(null, null);
                    return;
                }
                c2.setGainmap(gainmap);
                H(c2, u2, new m(c2, function2, n2));
            }
            return;
        }
        kg8.s("OliveVM", 3, null, r.INSTANCE, 4);
        function2.invoke(null, null);
    }
}
