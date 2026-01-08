package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.oplus.aiunit.vision.ai8;
import com.oplus.aiunit.vision.atn;
import com.oplus.aiunit.vision.b65;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bh1;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bvn;
import com.oplus.aiunit.vision.bwn;
import com.oplus.aiunit.vision.c0o;
import com.oplus.aiunit.vision.c4i;
import com.oplus.aiunit.vision.c9a;
import com.oplus.aiunit.vision.cee;
import com.oplus.aiunit.vision.con;
import com.oplus.aiunit.vision.cwc;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.f3j;
import com.oplus.aiunit.vision.fcc;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.gvn;
import com.oplus.aiunit.vision.h2j;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hqa;
import com.oplus.aiunit.vision.hvn;
import com.oplus.aiunit.vision.ie7;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.ion;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.ivn;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.jon;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.jvn;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lvn;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.mvn;
import com.oplus.aiunit.vision.n2j;
import com.oplus.aiunit.vision.n67;
import com.oplus.aiunit.vision.nvn;
import com.oplus.aiunit.vision.nwn;
import com.oplus.aiunit.vision.oon;
import com.oplus.aiunit.vision.opn;
import com.oplus.aiunit.vision.ovn;
import com.oplus.aiunit.vision.p2j;
import com.oplus.aiunit.vision.pgc;
import com.oplus.aiunit.vision.pjk;
import com.oplus.aiunit.vision.pon;
import com.oplus.aiunit.vision.pun;
import com.oplus.aiunit.vision.pvn;
import com.oplus.aiunit.vision.py1;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.q62;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.qun;
import com.oplus.aiunit.vision.qvn;
import com.oplus.aiunit.vision.r0o;
import com.oplus.aiunit.vision.ron;
import com.oplus.aiunit.vision.rpn;
import com.oplus.aiunit.vision.run;
import com.oplus.aiunit.vision.rx2;
import com.oplus.aiunit.vision.rzi;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.s9c;
import com.oplus.aiunit.vision.sun;
import com.oplus.aiunit.vision.svn;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.szn;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.tol;
import com.oplus.aiunit.vision.tvn;
import com.oplus.aiunit.vision.tzn;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.uun;
import com.oplus.aiunit.vision.v90;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vun;
import com.oplus.aiunit.vision.w5f;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.wzn;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.xvn;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.yun;
import com.oplus.aiunit.vision.yxb;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.zon;
import com.oplus.aiunit.vision.zt4;
import com.oplus.camera.watermark.GalleryConnection;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkBitmapUserConfig;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkElementUserConfig;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor;
import com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.watermark.PrivacyDataStatus;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.json.JSONObject;

/* compiled from: WatermarkMasterVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 9 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,3718:1\n1#2:3719\n1549#3:3720\n1620#3,3:3721\n1855#3,2:3732\n766#3:3734\n857#3,2:3735\n1855#3,2:3737\n288#3,2:3758\n1559#3:3760\n1590#3,3:3761\n1593#3:3771\n1549#3:3772\n1620#3,3:3773\n1549#3:3776\n1620#3,3:3777\n1549#3:3780\n1620#3,3:3781\n1549#3:3784\n1620#3,3:3785\n1549#3:3788\n1620#3,3:3789\n1549#3:3792\n1620#3,3:3793\n1549#3:3796\n1620#3,3:3797\n1549#3:3800\n1620#3,3:3801\n1549#3:3804\n1620#3,3:3805\n1549#3:3808\n1620#3,3:3809\n1549#3:3812\n1620#3,3:3813\n1549#3:3816\n1620#3,3:3817\n1549#3:3820\n1620#3,3:3821\n1549#3:3824\n1620#3,3:3825\n1549#3:3830\n1620#3,3:3831\n766#3:3834\n857#3,2:3835\n766#3:3837\n857#3,2:3838\n766#3:3840\n857#3,2:3841\n1194#3,2:3845\n1222#3,4:3847\n2624#3,3:3852\n288#3,2:3856\n288#3,2:3858\n1855#3,2:3862\n1855#3,2:3864\n1855#3,2:3866\n1855#3:3868\n1855#3,2:3869\n1856#3:3871\n1855#3,2:3872\n1855#3:3882\n1855#3,2:3883\n1856#3:3885\n1855#3,2:3888\n1549#3:3894\n1620#3,3:3895\n1549#3:3900\n1620#3,3:3901\n288#3,2:3906\n288#3,2:3908\n766#3:3910\n857#3,2:3911\n1549#3:3913\n1620#3,3:3914\n29#4:3724\n29#4:3726\n29#4:3728\n29#4:3730\n29#4:3739\n29#4:3752\n29#4:3754\n29#4:3756\n29#4:3828\n29#4:3843\n29#4:3860\n29#4:3874\n29#4:3876\n29#4:3878\n29#4:3880\n29#4:3886\n29#4:3890\n29#4:3892\n81#5:3725\n81#5:3727\n81#5:3729\n81#5:3731\n81#5:3740\n81#5:3753\n81#5:3755\n81#5:3757\n81#5:3829\n81#5:3844\n81#5:3861\n81#5:3875\n81#5:3877\n81#5:3879\n81#5:3881\n81#5:3887\n81#5:3891\n81#5:3893\n314#6,11:3741\n372#7,7:3764\n215#8:3851\n216#8:3855\n37#9,2:3898\n37#9,2:3904\n37#9,2:3917\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM\n*L\n856#1:3720\n856#1:3721,3\n1262#1:3732,2\n1282#1:3734\n1282#1:3735,2\n1326#1:3737,2\n1646#1:3758,2\n1697#1:3760\n1697#1:3761,3\n1697#1:3771\n1792#1:3772\n1792#1:3773,3\n1813#1:3776\n1813#1:3777,3\n1825#1:3780\n1825#1:3781,3\n1837#1:3784\n1837#1:3785,3\n1880#1:3788\n1880#1:3789,3\n1909#1:3792\n1909#1:3793,3\n1924#1:3796\n1924#1:3797,3\n1969#1:3800\n1969#1:3801,3\n2004#1:3804\n2004#1:3805,3\n2033#1:3808\n2033#1:3809,3\n2070#1:3812\n2070#1:3813,3\n2113#1:3816\n2113#1:3817,3\n2123#1:3820\n2123#1:3821,3\n2133#1:3824\n2133#1:3825,3\n2172#1:3830\n2172#1:3831,3\n2194#1:3834\n2194#1:3835,2\n2200#1:3837\n2200#1:3838,2\n2206#1:3840\n2206#1:3841,2\n2216#1:3845,2\n2216#1:3847,4\n2245#1:3852,3\n2280#1:3856,2\n2282#1:3858,2\n2443#1:3862,2\n2493#1:3864,2\n2508#1:3866,2\n2518#1:3868\n2523#1:3869,2\n2518#1:3871\n2626#1:3872,2\n2835#1:3882\n2836#1:3883,2\n2835#1:3885\n2967#1:3888,2\n3136#1:3894\n3136#1:3895,3\n3137#1:3900\n3137#1:3901,3\n3366#1:3906,2\n3378#1:3908,2\n3505#1:3910\n3505#1:3911,2\n3559#1:3913\n3559#1:3914,3\n869#1:3724\n952#1:3726\n967#1:3728\n1112#1:3730\n1417#1:3739\n1544#1:3752\n1551#1:3754\n1623#1:3756\n2151#1:3828\n2215#1:3843\n2307#1:3860\n2688#1:3874\n2710#1:3876\n2737#1:3878\n2757#1:3880\n2939#1:3886\n3071#1:3890\n3085#1:3892\n869#1:3725\n952#1:3727\n967#1:3729\n1112#1:3731\n1417#1:3740\n1544#1:3753\n1551#1:3755\n1623#1:3757\n2151#1:3829\n2215#1:3844\n2307#1:3861\n2688#1:3875\n2710#1:3877\n2737#1:3879\n2757#1:3881\n2939#1:3887\n3071#1:3891\n3085#1:3893\n1435#1:3741,11\n1698#1:3764,7\n2218#1:3851\n2218#1:3855\n3136#1:3898,2\n3137#1:3904,2\n3559#1:3917,2\n*E\n"})
/* loaded from: classes10.dex */
public final class g extends py1 {
    public static final int A0;
    public static final int B0;
    public static final List<Integer> D0;
    public static final int w0;
    public static final int x0;
    public static final int y0;
    public static final int z0;
    public k8i<String> A;
    public k8i<Pair<Boolean, Long>> B;
    public GalleryConnection C;
    public boolean E;
    public boolean F;
    public pon G;
    public String H;
    public String O;
    public iqa P;
    public WatermarkPattern V;
    public k8i<Boolean> b0;
    public k8i<Pair<Boolean, Boolean>> c0;
    public k8i<pun> l;
    public k8i<Map<String, Object>> m;
    public k8i<String> n;
    public k8i<String> o;
    public boolean r;
    public final fcc t;
    public boolean t0;
    public hqa y;
    public k8i<PrivacyDataStatus> z;
    public static final int v0 = R$id.picture3d_editor_id_watermark_master_none;
    public static final int C0 = R$id.picture3d_editor_id_watermark_master_restrict;
    public static final ArrayList E0 = new ArrayList();
    public static final ArrayList F0 = new ArrayList();
    public final Lazy p = LazyKt.lazy(new q(this));
    public final CopyOnWriteArrayList<pzn> q = new CopyOnWriteArrayList<>();
    public final ArrayList s = new ArrayList();
    public final pgc u = new pgc();
    public final wzn v = new wzn(false, false, false);
    public w5f w = new w5f((String) null, false, false, false, false, 0, 127);
    public WatermarkPattern x = WatermarkPattern.PATTERN_NO_WATERMARK;
    public final a D = new a();
    public String Q = "";
    public String R = "";
    public String S = "";
    public String T = "";
    public final ArrayList U = new ArrayList();
    public final LinkedHashMap W = new LinkedHashMap();
    public final Lazy X = LazyKt.lazy(new p(this));
    public final Lazy Y = LazyKt.lazy(new w(this));
    public final Lazy Z = LazyKt.lazy(new C0964g(this));
    public final Lazy a0 = LazyKt.lazy(new y(this));
    public final Lazy d0 = LazyKt.lazy(new o(this));
    public final Lazy e0 = LazyKt.lazy(new r(this));
    public final LinkedHashMap f0 = new LinkedHashMap();
    public final Lazy g0 = LazyKt.lazy(new j0(this));
    public final n h0 = new n(this);
    public final Lazy i0 = LazyKt.lazy(new v(this));
    public final qun j0 = new qun(this);
    public final d k0 = new d(this);
    public final z l0 = new z(this);
    public final a0 m0 = new a0(this);
    public final x n0 = new x(this);
    public final n0 o0 = new n0(this);
    public final j p0 = new j(this);
    public final i q0 = new i(this);
    public final h r0 = new h(this);
    public final LinkedHashMap s0 = new LinkedHashMap();
    public final q0 u0 = new q0(this);

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public final class a implements ServiceConnection {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            g.this.C = GalleryConnection.Stub.asInterface(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            g.this.C = null;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends n67<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15096a;

        public a0(g gVar) {
            this.f15096a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ((!r1.isEmpty()) == true) goto L_0x0014;
         */
        @Override // com.oplus.aiunit.vision.n67
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean b() {
            /*
                r1 = this;
                com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r1 = r1.f15096a
                java.util.List r1 = r1.q0()
                if (r1 == 0) goto L_0x0013
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                r0 = 1
                r1 = r1 ^ r0
                if (r1 != r0) goto L_0x0013
                goto L_0x0014
            L_0x0013:
                r0 = 0
            L_0x0014:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.a0.b():java.lang.Object");
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class b {
        public static int a() {
            if (bq4.e("is_region_cn", false, 6)) {
                return R$string.picture_editor_text_watermark_spring_festival_lots;
            }
            return R$string.photoeditorpage_water_random_bless;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$loadRestrictStyleListViewDataAsync$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1549#2:3719\n1620#2,3:3720\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$loadRestrictStyleListViewDataAsync$1$1\n*L\n2324#1:3719\n2324#1:3720,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function1<Map<WatermarkMasterStyle, iqa>, Unit> {
        final /* synthetic */ Function1<List<pzn>, Unit> $callback;
        final /* synthetic */ g this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.pzn>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(g gVar, Function1<? super List<pzn>, Unit> function1) {
            super(1);
            this.this$0 = gVar;
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<WatermarkMasterStyle, iqa> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<WatermarkMasterStyle, iqa> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (rzi.c()) {
                g gVar = this.this$0;
                int i = g.v0;
                gVar.o0(arrayList, arrayList2, false, map);
            } else {
                Set<WatermarkMasterStyle> keySet = map.keySet();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10));
                for (WatermarkMasterStyle watermarkMasterStyle : keySet) {
                    arrayList3.add(watermarkMasterStyle.getStyleId());
                }
                arrayList2.addAll(CollectionsKt.toMutableList((Collection) arrayList3));
            }
            g gVar2 = this.this$0;
            CopyOnWriteArrayList<pzn> copyOnWriteArrayList = gVar2.q;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(arrayList);
            gVar2.r = true;
            this.this$0.s.clear();
            this.this$0.s.addAll(arrayList2);
            kg8.w("WatermarkMasterVM", 3, "[loadRestrictStyleListViewDataAsync] dataListSize: " + arrayList.size());
            this.$callback.invoke(arrayList);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15097a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ItemStatus.values().length];
            try {
                iArr[ItemStatus.READY_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItemStatus.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15097a = iArr;
            int[] iArr2 = new int[WatermarkPattern.values().length];
            try {
                iArr2[WatermarkPattern.PATTERN_AI_MASTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadRestrictStyleListViewDataAsync] ability is null";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15098a;

        public d(g gVar) {
            this.f15098a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            g gVar = this.f15098a;
            if (booleanValue) {
                xpa xpa = gVar.c;
                if (xpa != null) {
                    xpa.o("OperatingAction/Confirm", gVar.p0);
                    xpa.o("OperatingAction/Cancel", gVar.q0);
                }
            } else {
                xpa xpa2 = gVar.c;
                if (xpa2 != null) {
                    xpa2.b("OperatingAction/Confirm", gVar.p0);
                    xpa2.b("OperatingAction/Cancel", gVar.q0);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$onCreate$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(g gVar, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d0(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.this$0;
                int i = g.v0;
                s9c.b(gVar.i0(), bq4.e("is_region_cn", false, 6));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g gVar) {
                super(0);
                this.this$0 = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                k8i<PrivacyDataStatus> k8i = this.this$0.z;
                if (k8i != null) {
                    k8i.a(PrivacyDataStatus.READY);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(g gVar) {
            super(1);
            this.this$0 = gVar;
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
            g gVar = this.this$0;
            WatermarkCode watermarkCode = WatermarkCode.ADD_WATERMARK;
            int i = g.v0;
            gVar.q(mp6, watermarkCode);
            g gVar2 = this.this$0;
            fw4.a(gVar2, new a(gVar2));
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            z86 z86;
            g gVar = this.this$0;
            int i = g.v0;
            gVar.v();
            xpa xpa = this.this$0.c;
            if (xpa != null && (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) != null) {
                jsn jsn = this.this$0.f;
                z86.b = jsn != null ? jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191) : null;
            }
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addWatermark]";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "has not get withoutWatermarkBitmap,send request to pipeline";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g$g  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0964g extends Lambda implements Function0<String> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0964g(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map map;
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            Object orDefault = (xpa == null || (map = (Map) han.b(xpa, "InputArgumentsVM/CameraWatermarkSetting")) == null) ? null : map.getOrDefault("ai_master_watermark_forbidden_styles", null);
            if (orDefault instanceof String) {
                return (String) orDefault;
            }
            return null;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            z86 z86;
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            if (xpa != null && (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) != null) {
                jsn jsn = this.this$0.f;
                z86.b = jsn != null ? jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191) : null;
            }
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15099a;

        public h(g gVar) {
            this.f15099a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(String str) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            g gVar = this.f15099a;
            oon oon = new oon(gVar.d);
            List<pzn> q0 = gVar.q0();
            if (q0 != null) {
                hqa hqa = gVar.y;
                boolean e0 = gVar.e0();
                List plus = CollectionsKt.plus((Collection) gVar.Y(), (Iterable) gVar.Z());
                h hVar = new h(oon, str2, gVar);
                Intrinsics.checkNotNullParameter(q0, "restrictStyleListViewData");
                Intrinsics.checkNotNullParameter(plus, "allVideoListViewData");
                Intrinsics.checkNotNullParameter(hVar, Constants.METHOD_CALLBACK);
                ArrayList arrayList = new ArrayList();
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(fqa.class);
                } else {
                    autoCloseable = th;
                }
                fqa fqa = (fqa) autoCloseable;
                if (fqa == null) {
                    kg8.s("WatermarkMasterVM", 3, th, jon.INSTANCE, 4);
                    hVar.invoke((h) new Pair(new ArrayList(), CollectionsKt.emptyList()));
                } else {
                    if (hqa == null) {
                        try {
                            hqa = fqa.m4();
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    boolean e = bq4.e("is_oppo_brand", false, 6);
                    boolean e2 = bq4.e("is_realme_brand", false, 6);
                    boolean e3 = bq4.e("is_oneplus_brand", false, 6);
                    boolean z = true;
                    boolean z2 = !bq4.e("is_region_cn", false, 6);
                    if (e0 || rzi.c()) {
                        z = false;
                    }
                    hqa.c(e0, e, e2, e3, z2, z, bq4.e("feature_is_support_lumo_watermark", false, 6), new ion(arrayList, q0, hVar, plus));
                    Unit unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ String $styleId;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(g gVar, String str) {
            super(1);
            this.this$0 = gVar;
            this.$styleId = str;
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
            k8i<Pair<Boolean, Long>> k8i = this.this$0.B;
            if (k8i != null) {
                k8i.a(new Pair<>(Boolean.FALSE, 200L));
            }
            k8i<String> k8i2 = this.this$0.A;
            if (k8i2 != null) {
                k8i2.a(this.$styleId);
            }
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15100a;

        public i(g gVar) {
            this.f15100a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            this.f15100a.B(ie72);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        public static final i0 INSTANCE = new i0();

        public i0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermark";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15101a;

        public j(g gVar) {
            this.f15101a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            z86 z86;
            jsn jsn;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            g gVar = this.f15101a;
            boolean z = false;
            gVar.B0(0);
            jsn jsn2 = gVar.f;
            if (jsn2 != null && !jsn2.i()) {
                z = true;
            }
            if (z) {
                HashMap<String, WatermarkStyleUserConfig> hashMap = tzn.h.a().e;
                WatermarkStyleUserConfig watermarkStyleUserConfig = new WatermarkStyleUserConfig();
                watermarkStyleUserConfig.setStyleId("none");
                hashMap.put("last_save_style_key", watermarkStyleUserConfig);
            }
            jsn.a aVar = jsn.n;
            jsn jsn3 = gVar.g;
            jsn jsn4 = gVar.f;
            aVar.getClass();
            if (jsn.a.c(jsn3, jsn4)) {
                xpa xpa = gVar.c;
                if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                    kg8.b("WatermarkMasterVM", 3, "[notifyConfirm] watermarkInfo contentChanged, exit true, currentWatermarkInfo:" + gVar.f);
                    jsn jsn5 = gVar.f;
                    if (jsn5 != null) {
                        jsn = jsn.a(jsn5, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
                    } else {
                        jsn = null;
                    }
                    z86.b = jsn;
                }
                ie72.a(true, true);
            } else {
                kg8.b("WatermarkMasterVM", 3, "[notifyConfirm] watermarkInfo not change, exit false");
                gVar.B(ie72);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            opn opn;
            jsn jsn = this.this$0.f;
            pjk pjk = (jsn == null || (opn = jsn.e) == null) ? null : opn.e;
            boolean z = false;
            if (pjk != null) {
                if (pjk.a().length() > 0) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$downloadAllMaterialAndWatermark$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,3718:1\n215#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$downloadAllMaterialAndWatermark$1\n*L\n1082#1:3719,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<Map<String, List<f3j>>, Unit> {
        final /* synthetic */ Pair<con, String> $locationParams;
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$downloadAllMaterialAndWatermark$1$2", f = "WatermarkMasterVM.kt", i = {}, l = {1096}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ g this$0;

            /* compiled from: WatermarkMasterVM.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$downloadAllMaterialAndWatermark$1$2$location$1", f = "WatermarkMasterVM.kt", i = {}, l = {1095}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g$k$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0965a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends con, ? extends String>>, Object> {
                int label;
                final /* synthetic */ g this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0965a(g gVar, Continuation<? super C0965a> continuation) {
                    super(2, continuation);
                    this.this$0 = gVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0965a(this.this$0, continuation);
                }

                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, ? extends String>> continuation) {
                    return invoke(coroutineScope, (Continuation<? super Pair<? extends con, String>>) continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        g gVar = this.this$0;
                        this.label = 1;
                        obj = g.r(gVar, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return obj;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, String>> continuation) {
                    return ((C0965a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                g gVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Deferred deferred = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new C0965a(this.this$0, null), 3, null);
                    g gVar2 = this.this$0;
                    this.L$0 = gVar2;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    gVar = gVar2;
                } else if (i == 1) {
                    gVar = (g) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.u((Pair) obj, gVar);
                g gVar3 = this.this$0;
                gVar3.getClass();
                gVar3.v.a(gVar3.d, new uun(gVar3), vun.INSTANCE);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends com.oplus.aiunit.vision.con, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Pair<? extends con, String> pair, g gVar) {
            super(1);
            this.$locationParams = pair;
            this.this$0 = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, List<f3j>> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<String, List<f3j>> map) {
            Intrinsics.checkNotNullParameter(map, "downloadMap");
            kg8.w("WatermarkMasterVM", 3, "[downloadAllMaterialAndWatermark] locationParams: " + this.$locationParams + ", downloadMapSize: " + map.size());
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            g gVar = this.this$0;
            for (Map.Entry<String, List<f3j>> entry : map.entrySet()) {
                String key = entry.getKey();
                int i = g.v0;
                List x0 = gVar.x0(key, concurrentHashMap, entry.getValue());
                if (!x0.isEmpty()) {
                    gVar.t.c(x0, new gvn(gVar, key, x0, concurrentHashMap, false));
                }
            }
            Pair<con, String> pair = this.$locationParams;
            if (pair == null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.this$0, null), 2, null);
                return;
            }
            g.u(pair, this.this$0);
            g gVar2 = this.this$0;
            gVar2.getClass();
            gVar2.v.a(gVar2.d, new uun(gVar2), vun.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$styleViewDataReq$1$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$styleViewDataReq$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1855#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$styleViewDataReq$1$1\n*L\n567#1:3719,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class k0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<pzn> $viewData;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(List<pzn> list, g gVar, Continuation<? super k0> continuation) {
            super(2, continuation);
            this.$viewData = list;
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k0(this.$viewData, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<pzn> list = this.$viewData;
                if (list != null) {
                    g gVar = this.this$0;
                    for (pzn pzn : list) {
                        String str = pzn.f8760a;
                        int i = g.v0;
                        gVar.F0(str, gVar.w(str, null));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ Function1<mp6, Unit> $listener;
        final /* synthetic */ g this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(g gVar, Function1<? super mp6, Unit> function1) {
            super(1);
            this.this$0 = gVar;
            this.$listener = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            z86 z86;
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                jsn jsn = this.this$0.f;
                z86.b = jsn != null ? jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191) : null;
            }
            if (d4a != null) {
                d4a.g(this.$listener);
            }
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        final /* synthetic */ ItemStatus $status;
        final /* synthetic */ String $styleId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(String str, ItemStatus itemStatus) {
            super(0);
            this.$styleId = str;
            this.$status = itemStatus;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateStyleItemStatus] styleId: " + this.$styleId + ", status: " + this.$status;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final m INSTANCE = new m();

        public m() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return Boolean.valueOf(entry.getKey() instanceof syn);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$updateStyleItemStatus$2", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class m0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ItemStatus $status;
        final /* synthetic */ String $styleId;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(g gVar, String str, ItemStatus itemStatus, Continuation<? super m0> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
            this.$styleId = str;
            this.$status = itemStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m0(this.this$0, this.$styleId, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            pun pun;
            pun pun2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.this$0;
                int i = g.v0;
                xpa xpa = gVar.c;
                if (xpa == null || (pun2 = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                    pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                } else {
                    pun = pun.a(pun2);
                }
                pun.b(WatermarkMasterUiBeanId.UPDATE_STYLE_ITEM_STATUS);
                pun.o = this.$styleId;
                ItemStatus itemStatus = this.$status;
                Intrinsics.checkNotNullParameter(itemStatus, "<set-?>");
                pun.r = itemStatus;
                k8i<pun> k8i = this.this$0.l;
                if (k8i != null) {
                    k8i.a(pun);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends irk<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15102a;

        public n0(g gVar) {
            this.f15102a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            this.f15102a.D0(str2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:48:0x0095  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00ab  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x00b0  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
            // Method dump skipped, instructions count: 248
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.o.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadRestrictWatermark] updateUIState: " + this.this$0.q.size();
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
            if (r2.this$0.f0(false) != false) goto L_0x0013;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r2 = this;
                com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r0 = r2.this$0
                int r1 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0
                boolean r0 = r0.e0()
                if (r0 != 0) goto L_0x0013
                com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r2 = r2.this$0
                r0 = 0
                boolean r2 = r2.f0(r0)
                if (r2 == 0) goto L_0x0014
            L_0x0013:
                r0 = 1
            L_0x0014:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.p.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$updateUIState$2", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class p0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(g gVar, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p0 p0Var = new p0(this.this$0, continuation);
            p0Var.L$0 = obj;
            return p0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            pun pun;
            b65 b65;
            String str;
            String str2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                g gVar = this.this$0;
                int i = g.v0;
                xpa xpa = gVar.c;
                if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                    pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                }
                pun.b(WatermarkMasterUiBeanId.REFRESH_WATERMARK_TYPE_STATE);
                g gVar2 = this.this$0;
                pun.g = gVar2.f;
                if (pun.f == null) {
                    qlc qlc = null;
                    xpa xpa2 = gVar2.c;
                    if (xpa2 != null) {
                        b65 = (b65) han.b(xpa2, "InputArgumentsVM/DataSource");
                    } else {
                        b65 = null;
                    }
                    if (b65 != null) {
                        str = b65.b;
                    } else {
                        str = null;
                    }
                    qlc i2 = fwb.i(fue.b(str), false, false);
                    if (i2 == null) {
                        StringBuilder sb = new StringBuilder("updateUIState getLocalMediaItem result is null,filePath=");
                        que que = que.b;
                        if (b65 != null) {
                            str2 = b65.b;
                        } else {
                            str2 = null;
                        }
                        sb.append(que.a(str2));
                        kg8.o("WatermarkMasterVM", sb.toString(), null);
                    } else {
                        qlc = i2;
                    }
                    pun.f = Boxing.boxBoolean(gVar2.l0(qlc));
                    Unit unit = Unit.INSTANCE;
                }
                g gVar3 = this.this$0;
                pun.C = gVar3.t0;
                k8i<pun> k8i = gVar3.l;
                if (k8i != null) {
                    k8i.a(pun);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.WATERMARK_CAMERA.getTag();
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            return Boolean.valueOf(Intrinsics.areEqual(tag, xpa != null ? (String) han.b(xpa, "InputArgumentsVM/EditType") : null));
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class q0 extends irk<pun, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15103a;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15104a;

            static {
                int[] iArr = new int[WatermarkMasterUiBeanId.values().length];
                try {
                    iArr[WatermarkMasterUiBeanId.CHECK_PRIVACY_AUTHORIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.PRIVACY_DIALOG_POSITIVE_CLICK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_EDITOR_CONFIG_CHANGE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.INIT_DATA.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_WATERMARK_TYPE_SELECTED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_SELECTED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_WATERMARK_STYLE_MASK_CLICK.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.WATERMARK_CAMERA_FINISH.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.UPDATE_CURRENT_WATERMARK_INFO.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.BROADCAST_CURRENT_SELECTED_STYLE.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.PERSONALIZED_EDIT_DONE.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.CAMERA_PREVIEW_SIZE_CHANGE.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[WatermarkMasterUiBeanId.REMOVE_WATERMARK.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                f15104a = iArr;
            }
        }

        public q0(g gVar) {
            this.f15103a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.lang.String, com.oplus.aiunit.vision.v90] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(pun pun) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            fqa fqa;
            pun pun2;
            pzn pzn;
            boolean z;
            Object obj;
            String str;
            pzn pzn2;
            boolean z2;
            k8i<String> k8i;
            jh2 jh2;
            boolean z3;
            Unit unit;
            g gVar;
            pon pon;
            c9a c9a;
            bh1 a2;
            String a3;
            GalleryApplication galleryApplication2;
            AutoCloseable autoCloseable2;
            jsn jsn;
            WatermarkMasterStyle watermarkMasterStyle;
            v90 v90;
            t90 t90;
            WatermarkMasterStyle watermarkMasterStyle2;
            GalleryApplication galleryApplication3;
            AutoCloseable autoCloseable3;
            WatermarkMasterStyle watermarkMasterStyle3;
            GalleryApplication galleryApplication4;
            AutoCloseable autoCloseable4;
            WatermarkMasterStyle watermarkMasterStyle4;
            WatermarkMasterStyle watermarkMasterStyle5;
            String str2;
            String b;
            WatermarkMasterStyle q;
            c4i c4i;
            jsn jsn2;
            c4i c4i2;
            String str3;
            c4i c4i3;
            jsn jsn3;
            GalleryApplication galleryApplication5;
            pun pun3;
            pun pun4 = pun;
            Intrinsics.checkNotNullParameter(pun4, BusinessConstants.PARAM_ARG);
            kg8.c("WatermarkMasterVM", 5, new j(pun4));
            int i = a.f15104a[pun4.f8696a.ordinal()];
            y41 y41 = y41.f12395a;
            String str4 = "";
            th = 0;
            g gVar2 = this.f15103a;
            switch (i) {
                case 1:
                    gVar2.x(true);
                    break;
                case 2:
                    gVar2.getClass();
                    kg8.c("WatermarkMasterVM", 3, hvn.INSTANCE);
                    Application application = gVar2.d;
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(bja.class);
                    } else {
                        autoCloseable = th;
                    }
                    fqa = (bja) autoCloseable;
                    if (fqa != null) {
                        try {
                            fqa.r8("authorize_location_resolve");
                            Unit unit2 = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(fqa, th);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                    vid.e(application);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getMain(), null, new ivn(gVar2, th), 2, null);
                    xpa xpa = gVar2.c;
                    if (xpa == null || (pun2 = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                        pun2 = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                    }
                    pun2.b = true ^ gVar2.g0();
                    break;
                case 3:
                    gVar2.t0 = false;
                    gVar2.H0();
                    break;
                case 4:
                    gVar2.getClass();
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(gVar2, Dispatchers.getMain(), null, new yun(gVar2, th), 2, null);
                    break;
                case 5:
                    gVar2.getClass();
                    ArrayList arrayList = g.F0;
                    int i2 = pun4.i;
                    boolean contains = arrayList.contains(Integer.valueOf(i2));
                    CopyOnWriteArrayList<pzn> copyOnWriteArrayList2 = gVar2.q;
                    if (!contains || !gVar2.d0()) {
                        if (i2 != R$id.picture3d_editor_id_watermark_master_none) {
                            if (i2 != R$id.picture3d_editor_id_watermark_master_frame) {
                                if (i2 != R$id.picture3d_editor_id_watermark_master_realme_brand) {
                                    if (i2 != R$id.picture3d_editor_id_watermark_master_hasselblad) {
                                        if (i2 != R$id.picture3d_editor_id_watermark_master_text) {
                                            if (i2 != R$id.picture3d_editor_id_watermark_master_privacy) {
                                                if (i2 == R$id.picture3d_editor_id_watermark_master_restrict) {
                                                    Iterator<pzn> it = copyOnWriteArrayList2.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            pzn = it.next();
                                                            pzn pzn3 = pzn;
                                                            if (pzn3.getImage() != null || pzn3.getIconResId() == 0) {
                                                                z = false;
                                                                continue;
                                                            } else {
                                                                z = true;
                                                                continue;
                                                            }
                                                            if (z) {
                                                            }
                                                        } else {
                                                            pzn = th;
                                                        }
                                                    }
                                                    if (pzn != null) {
                                                        gVar2.p0(new jvn(gVar2, th));
                                                    }
                                                    gVar2.G0(str4, copyOnWriteArrayList2);
                                                    break;
                                                }
                                            } else {
                                                gVar2.v();
                                                break;
                                            }
                                        } else {
                                            gVar2.G0(str4, gVar2.X());
                                            break;
                                        }
                                    } else {
                                        gVar2.G0(str4, gVar2.F(((Boolean) gVar2.a0.getValue()).booleanValue()));
                                        break;
                                    }
                                } else {
                                    gVar2.G0(str4, gVar2.K());
                                    break;
                                }
                            } else {
                                gVar2.G0(str4, gVar2.E());
                                break;
                            }
                        } else {
                            gVar2.y0();
                            break;
                        }
                    } else {
                        Iterator it2 = g.E0.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj = it2.next();
                                if (((r0o) obj).f9230a == i2) {
                                    z3 = true;
                                    continue;
                                } else {
                                    z3 = false;
                                    continue;
                                }
                                if (z3) {
                                }
                            } else {
                                obj = th;
                            }
                        }
                        r0o r0o = (r0o) obj;
                        if (r0o == null || (jh2 = r0o.d) == null) {
                            str = th;
                        } else {
                            str = jh2.c;
                        }
                        gVar2.O = str;
                        if (!(str == null || (k8i = gVar2.o) == null)) {
                            k8i.a(str);
                        }
                        Iterator<pzn> it3 = copyOnWriteArrayList2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                pzn2 = it3.next();
                                pzn pzn4 = pzn2;
                                if (pzn4.getImage() != null || pzn4.getIconResId() == 0) {
                                    z2 = false;
                                    continue;
                                } else {
                                    z2 = true;
                                    continue;
                                }
                                if (z2) {
                                }
                            } else {
                                pzn2 = th;
                            }
                        }
                        if (pzn2 != null) {
                            gVar2.p0(new jvn(gVar2, str));
                        }
                        gVar2.G0(str, copyOnWriteArrayList2);
                        break;
                    }
                    break;
                case 6:
                    String str5 = pun4.o;
                    gVar2.getClass();
                    bgi.b("AiMasterWaterMark");
                    kg8.c("WatermarkMasterVM", 5, new pvn(str5));
                    if (str5 != null) {
                        gVar = gVar2;
                        Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new i(str5, gVar2, th), 2, null);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = th;
                        }
                        Context applicationContext2 = context.getApplicationContext();
                        if (applicationContext2 instanceof GalleryApplication) {
                            galleryApplication2 = (GalleryApplication) applicationContext2;
                        } else {
                            galleryApplication2 = th;
                        }
                        if (galleryApplication2 != null) {
                            autoCloseable2 = galleryApplication2.a(fqa.class);
                        } else {
                            autoCloseable2 = th;
                        }
                        fqa = (fqa) autoCloseable2;
                        if (fqa != null) {
                            try {
                                szn e = WatermarkStyleDataProcessor.e(str5);
                                if (e == null) {
                                    kg8.l("WatermarkMasterVM", 3, "[addWatermarkForStyle] styleId:" + str5 + ", styleSource is null", th);
                                } else {
                                    hqa hqa = gVar.y;
                                    if (hqa == null) {
                                        hqa = fqa.m4();
                                    }
                                    run run = new run(gVar, str5, false);
                                    gVar.H = str5;
                                    String N = gVar.N(str5);
                                    gVar.O = N;
                                    k8i<String> k8i2 = gVar.o;
                                    if (k8i2 != null) {
                                        k8i2.a(N);
                                    }
                                    hqa.d(e, gVar.e0(), run, false);
                                }
                                Unit unit3 = Unit.INSTANCE;
                                AutoCloseableKt.closeFinally(fqa, th);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        gVar = gVar2;
                        unit = th;
                    }
                    if (!(unit != null || (pon = gVar.G) == null || (c9a = pon.c) == null || (a2 = c9a.a()) == null)) {
                        com.oplus.gallery.framework.abilities.editing.sink.a aVar = pon.h;
                        if (!(aVar == null || (a3 = IAvSink.a.a(aVar)) == null)) {
                            str4 = a3;
                        }
                        a2.a1(str4, new ron(pon));
                        break;
                    }
                    break;
                case 7:
                    String str6 = pun4.o;
                    ItemStatus itemStatus = pun4.r;
                    gVar2.getClass();
                    kg8.c("WatermarkMasterVM", 3, new mvn(str6, itemStatus));
                    if (!TextUtils.isEmpty(str6)) {
                        int i3 = c.f15097a[itemStatus.ordinal()];
                        if (i3 == 1) {
                            if (str6 != null) {
                                gVar2.z0(str6, false);
                                break;
                            }
                        } else if (i3 == 2) {
                            kg8.H("WatermarkMasterVM", 5, ovn.INSTANCE);
                            break;
                        } else {
                            if (gVar2.e0()) {
                                gVar2.D0(str6);
                                jsn = gVar2.v0(gVar2.P);
                                iqa iqa = gVar2.P;
                                if (iqa == null || (q = iqa.q()) == null) {
                                    t90 = th;
                                } else {
                                    t90 = q.exportExtInfo();
                                }
                                iqa iqa2 = gVar2.P;
                                if (iqa2 != null) {
                                    watermarkMasterStyle2 = iqa2.q();
                                } else {
                                    watermarkMasterStyle2 = th;
                                }
                                WatermarkStyleDataProcessor.b(iqa, t90, gVar2.k0(watermarkMasterStyle2));
                                iqa iqa3 = gVar2.P;
                                if (iqa3 != null) {
                                    iqa3.h(jsn);
                                }
                                Context context2 = zt4.f13129a;
                                if (context2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context2 = th;
                                }
                                Context applicationContext3 = context2.getApplicationContext();
                                if (applicationContext3 instanceof GalleryApplication) {
                                    galleryApplication3 = (GalleryApplication) applicationContext3;
                                } else {
                                    galleryApplication3 = th;
                                }
                                if (galleryApplication3 != null) {
                                    autoCloseable3 = galleryApplication3.a(fqa.class);
                                } else {
                                    autoCloseable3 = th;
                                }
                                fqa = (fqa) autoCloseable3;
                                if (fqa != null) {
                                    if (str6 != null) {
                                        try {
                                            gVar2.C0(gVar2.P, str6, true);
                                            Unit unit4 = Unit.INSTANCE;
                                        } finally {
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                                iqa iqa4 = gVar2.P;
                                if (iqa4 != null) {
                                    watermarkMasterStyle3 = iqa4.q();
                                } else {
                                    watermarkMasterStyle3 = th;
                                }
                                boolean k0 = gVar2.k0(watermarkMasterStyle3);
                                if (iqa4 != null) {
                                    iqa4.i(k0);
                                }
                                opn opn = jsn.e;
                                if (!(opn == null || (str2 = opn.b) == null || (b = atn.b(str2)) == null)) {
                                    WatermarkStyleDataProcessor.a(gVar2.P, b);
                                }
                                Context context3 = zt4.f13129a;
                                if (context3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context3 = th;
                                }
                                Context applicationContext4 = context3.getApplicationContext();
                                if (applicationContext4 instanceof GalleryApplication) {
                                    galleryApplication4 = (GalleryApplication) applicationContext4;
                                } else {
                                    galleryApplication4 = th;
                                }
                                if (galleryApplication4 != null) {
                                    autoCloseable4 = galleryApplication4.a(fqa.class);
                                } else {
                                    autoCloseable4 = th;
                                }
                                fqa = (fqa) autoCloseable4;
                                if (fqa != null) {
                                    try {
                                        hqa hqa2 = gVar2.y;
                                        if (hqa2 == null) {
                                            hqa2 = fqa.m4();
                                        }
                                        iqa iqa5 = gVar2.P;
                                        if (iqa5 != null) {
                                            watermarkMasterStyle4 = iqa5.q();
                                        } else {
                                            watermarkMasterStyle4 = th;
                                        }
                                        gVar2.I0(watermarkMasterStyle4, hqa2);
                                        Unit unit5 = Unit.INSTANCE;
                                        AutoCloseableKt.closeFinally(fqa, th);
                                    } finally {
                                        try {
                                            throw th;
                                        } finally {
                                        }
                                    }
                                }
                                v90 v902 = jsn.k;
                                if (!(v902 == null || (watermarkMasterStyle5 = v902.d) == null)) {
                                    watermarkMasterStyle5.updateStyleDefaultGreeting(true);
                                }
                            } else {
                                jsn = gVar2.f;
                            }
                            k8i<Map<String, Object>> k8i3 = gVar2.m;
                            if (k8i3 != null) {
                                Pair[] pairArr = new Pair[6];
                                pairArr[0] = TuplesKt.to("personalized_data_from_camera", Boolean.valueOf(gVar2.e0()));
                                pairArr[1] = TuplesKt.to("personalized_data_style", str6);
                                pairArr[2] = TuplesKt.to("personalized_data_watermark_info", jsn);
                                pairArr[3] = TuplesKt.to("personalized_data_greeting_title", gVar2.s0.get(str6));
                                if (jsn == null || (v90 = jsn.k) == null) {
                                    watermarkMasterStyle = th;
                                } else {
                                    watermarkMasterStyle = v90.d;
                                }
                                pairArr[4] = TuplesKt.to("personalized_data_p3_enabled", Boolean.valueOf(gVar2.k0(watermarkMasterStyle)));
                                pairArr[5] = TuplesKt.to("personalized_data_image_of_4k_live", Boolean.valueOf(gVar2.c0()));
                                k8i3.a(MapsKt.mutableMapOf(pairArr));
                            }
                            boolean e0 = gVar2.e0();
                            xpa xpa2 = gVar2.c;
                            if (!e0) {
                                if (xpa2 != null) {
                                    han.e(xpa2, "MenuVM/SelectMenu", Integer.valueOf(R$id.strategy_watermark_personalized_edit));
                                    break;
                                }
                            } else if (xpa2 != null) {
                                han.e(xpa2, "PageManagementVM/StrategyID", Integer.valueOf(R$id.strategy_watermark_personalized_edit));
                                break;
                            }
                        }
                    } else {
                        kg8.s("WatermarkMasterVM", 3, th, nvn.INSTANCE, 4);
                        break;
                    }
                    break;
                case 8:
                    xpa xpa3 = gVar2.c;
                    if (xpa3 != null) {
                        han.e(xpa3, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
                        break;
                    }
                    break;
                case 9:
                    gVar2.getClass();
                    gVar2.n0(WatermarkPattern.PATTERN_PRIVACY, gVar2.i, th);
                    jsn jsn4 = gVar2.f;
                    PrivacyWatermarkStyle privacyWatermarkStyle = PrivacyWatermarkStyle.values()[pun4.e];
                    if (jsn4 != null) {
                        c4i = jsn4.f;
                    } else {
                        c4i = th;
                    }
                    jsn jsn5 = gVar2.f;
                    if (jsn5 != null) {
                        if (c4i != null) {
                            int i4 = py1.a.f8739a[privacyWatermarkStyle.ordinal()];
                            Application application2 = gVar2.d;
                            if (i4 == 1) {
                                str3 = application2.getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                            } else if (i4 == 2) {
                                str3 = application2.getResources().getString(R$string.picture_editor_privacy_watermark_for_register);
                            } else if (i4 == 3) {
                                str3 = c4i.c;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            c4i2 = c4i.a(c4i, privacyWatermarkStyle, str3, th, 4);
                        } else {
                            c4i2 = th;
                        }
                        jsn2 = jsn.a(jsn5, null, null, null, null, null, c4i2, null, null, null, null, null, false, 8159);
                    } else {
                        jsn2 = th;
                    }
                    gVar2.f = jsn2;
                    py1.p(gVar2);
                    break;
                case 10:
                    gVar2.getClass();
                    gVar2.n0(WatermarkPattern.PATTERN_PRIVACY, gVar2.i, th);
                    jsn jsn6 = gVar2.f;
                    if (jsn6 == null || jsn6.f == null) {
                        c4i3 = th;
                    } else {
                        PrivacyWatermarkStyle privacyWatermarkStyle2 = PrivacyWatermarkStyle.CUSTOM;
                        Intrinsics.checkNotNullParameter(privacyWatermarkStyle2, TtmlNode.TAG_STYLE);
                        String str7 = pun4.d;
                        c4i3 = new c4i(privacyWatermarkStyle2, str7, str7);
                    }
                    jsn jsn7 = gVar2.f;
                    if (jsn7 != null) {
                        jsn3 = jsn.a(jsn7, null, null, null, null, null, c4i3, null, null, null, null, null, false, 8159);
                    } else {
                        jsn3 = th;
                    }
                    gVar2.f = jsn3;
                    py1.p(gVar2);
                    break;
                case 11:
                    gVar2.f = pun4.g;
                    break;
                case 12:
                    String str8 = pun4.o;
                    String str9 = pun4.t;
                    boolean z4 = pun4.D;
                    k8i<Boolean> k8i4 = gVar2.b0;
                    if (k8i4 != null) {
                        k8i4.a(Boolean.TRUE);
                    }
                    kg8.b("WatermarkMasterVM", 3, k03.b("[sendStyleDataToCameraIfNeed] photoStyleId:", str8, ", videoStyleId:", str9));
                    Context applicationContext5 = gVar2.d.getApplicationContext();
                    if (applicationContext5 instanceof GalleryApplication) {
                        galleryApplication5 = (GalleryApplication) applicationContext5;
                    } else {
                        galleryApplication5 = th;
                    }
                    if (!(galleryApplication5 == null || (fqa = (fqa) galleryApplication5.a(fqa.class)) == null)) {
                        try {
                            hqa hqa3 = gVar2.y;
                            if (hqa3 == null) {
                                hqa3 = fqa.m4();
                            }
                            Job unused4 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new xvn(gVar2, str8, str9, hqa3, z4, null), 2, null);
                            break;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    break;
                case 13:
                    String str10 = pun4.x;
                    xpa xpa4 = gVar2.c;
                    if (xpa4 == null || (pun3 = (pun) han.b(xpa4, "WatermarkMasterVM/UiBean")) == null) {
                        pun3 = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                    }
                    pun3.b(WatermarkMasterUiBeanId.PERSONALIZED_EDIT_DONE);
                    pun3.x = str10;
                    k8i<pun> k8i5 = gVar2.l;
                    if (k8i5 != null) {
                        k8i5.a(pun3);
                        break;
                    }
                    break;
                case 14:
                    gVar2.getClass();
                    if (pun4.v != null) {
                        Job unused5 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new lvn(gVar2, pun4.w, th), 2, null);
                        break;
                    }
                    break;
                case 15:
                    gVar2.y0();
                    break;
                default:
                    kg8.c("WatermarkMasterVM", 5, new k(pun4));
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Map map;
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            Boolean bool = null;
            Object orDefault = (xpa == null || (map = (Map) han.b(xpa, "InputArgumentsVM/CameraWatermarkSetting")) == null) ? null : map.getOrDefault("ai_master_watermark_high_pixel_4k_live", Boolean.FALSE);
            if (orDefault instanceof Boolean) {
                bool = (Boolean) orDefault;
            }
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $deviceNameValid;
        final /* synthetic */ boolean $isHasselType;
        final /* synthetic */ boolean $isHasselWatermarkEditable;
        final /* synthetic */ boolean $isSupportAddHasselOrFrame;
        final /* synthetic */ boolean $isSupportFormatForHassel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            super(0);
            this.$isHasselType = z;
            this.$deviceNameValid = z2;
            this.$isSupportFormatForHassel = z3;
            this.$isSupportAddHasselOrFrame = z4;
            this.$isHasselWatermarkEditable = z5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isPhotoSupportWatermark], isHasselType: " + this.$isHasselType + ", deviceNameValid: " + this.$deviceNameValid + ", isSupportFormatForHassel: " + this.$isSupportFormatForHassel + ", isSupportAddHasselOrFrame: " + this.$isSupportAddHasselOrFrame + ", isHasselWatermarkEditable: " + this.$isHasselWatermarkEditable;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ b65 $dataSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(b65 b65) {
            super(0);
            this.$dataSource = b65;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateUIState getLocalMediaItem result is null,filePath=");
            que que = que.b;
            b65 b65 = this.$dataSource;
            return q62.a(que, b65 != null ? b65.b : null, sb);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPrivacyAuthorized, isPrivacyAuthorized get null";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.PRIVACY_WATERMARK.getTag();
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            return Boolean.valueOf(Intrinsics.areEqual(tag, xpa != null ? (String) han.b(xpa, "InputArgumentsVM/EditType") : null));
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $photoBrand;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$photoBrand = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[isSameBrand] photoBrand: ");
                sb.append(this.$photoBrand);
                sb.append(", productBrand: ");
                boolean z = tol.f10448a;
                return vdo.a(sb, tol.g, ", brand is not same!");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            opn opn;
            g gVar = this.this$0;
            jsn jsn = gVar.g;
            String str = (jsn == null || (opn = jsn.e) == null) ? null : opn.f8158a;
            int i = g.v0;
            boolean z = true;
            if (!gVar.e0()) {
                if (str != null && (StringsKt.isBlank(str) ^ true)) {
                    boolean z2 = tol.f10448a;
                    String str2 = tol.g;
                    if ((str2 != null && (StringsKt.isBlank(str2) ^ true)) && !Intrinsics.areEqual(str, str2)) {
                        kg8.c("WatermarkMasterVM", 3, new a(str));
                        z = false;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$isStyleInvalidRep$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3718:1\n1#2:3719\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class x extends irk<String, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15105a;

        public x(g gVar) {
            this.f15105a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Boolean b(String str) {
            boolean z;
            pzn pzn;
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "styleId");
            g gVar = this.f15105a;
            if (gVar.s.contains(str2)) {
                kg8.G(3, "WatermarkMasterVM", "[isStyleInvalidRep] restrict is overdue");
            } else {
                if (gVar.r && WatermarkMasterStyle.Companion.isRestrictStyle(str2)) {
                    Iterator<pzn> it = gVar.q.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            pzn = null;
                            break;
                        }
                        pzn = it.next();
                        if (Intrinsics.areEqual(pzn.f8760a, str2)) {
                            break;
                        }
                    }
                    if (pzn == null) {
                        kg8.G(3, "WatermarkMasterVM", "[isStyleInvalidRep] restrictStyleListViewData not contains styleId");
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$isSupportHasselXPANWatermark$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3718:1\n1#2:3719\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<Boolean> {
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportHasselXPANWatermark] get imageRectF by wrapper";
            }
        }

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportHasselXPANWatermark] get imageRectF by recover watermark info";
            }
        }

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportHasselXPANWatermark] get imageRectF by previewSize";
            }
        }

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<RectF> $imageRectF;
            final /* synthetic */ Ref.BooleanRef $isXpanImage;
            final /* synthetic */ float $scale;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(Ref.ObjectRef<RectF> objectRef, float f, Ref.BooleanRef booleanRef) {
                super(0);
                this.$imageRectF = objectRef;
                this.$scale = f;
                this.$isXpanImage = booleanRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportHasselXPANWatermark] get image scale by imageDisplayRectF: " + this.$imageRectF.element + ", scale: " + this.$scale + ", isXpanImage: " + this.$isXpanImage.element;
            }
        }

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportHasselXPANWatermark] device or photo not support hassel";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0103 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r2v18, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r2v20, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r2v41, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r11v11, types: [android.graphics.RectF, T] */
        /* JADX WARN: Type inference failed for: r1v15, types: [android.graphics.RectF] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
            if ((r2 != null && r2.l()) != false) goto L_0x005b;
         */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x0172  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
            // Method dump skipped, instructions count: 382
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.y.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f15106a;

        public z(g gVar) {
            this.f15106a = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            this.f15106a.F = bool.booleanValue();
            return Unit.INSTANCE;
        }
    }

    static {
        int i2 = R$id.picture3d_editor_id_watermark_master_hasselblad;
        w0 = i2;
        int i3 = R$id.picture3d_editor_id_watermark_master_frame;
        x0 = i3;
        int i4 = R$id.picture3d_editor_id_watermark_master_realme_brand;
        y0 = i4;
        int i5 = R$id.picture3d_editor_id_watermark_master_text;
        z0 = i5;
        int i6 = R$id.picture3d_editor_id_watermark_master_privacy;
        A0 = i6;
        int i7 = R$id.picture_editor_privacy_watermark_custom;
        B0 = i7;
        D0 = CollectionsKt.mutableListOf(Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Context applicationContext = this.d.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.t = new fcc(applicationContext);
    }

    public static void A0(g gVar, String str, Map map, ItemStatus itemStatus, Integer num, int i2) {
        ArrayList<String> arrayList;
        if ((i2 & 4) != 0) {
            itemStatus = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        gVar.getClass();
        if (!(map == null || (arrayList = (ArrayList) map.get(str)) == null)) {
            for (String str2 : arrayList) {
                if (itemStatus != null) {
                    gVar.F0(str2, itemStatus);
                } else if (num != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, tfj.i(Dispatchers.INSTANCE), null, new bwn(gVar, str2, num.intValue(), null), 2, null);
                }
            }
        }
    }

    public static void O(WatermarkMasterStyle watermarkMasterStyle, ArrayList arrayList, String str) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z2;
        String backgroundResName;
        Object obj4;
        WatermarkMasterStyle.Background background = watermarkMasterStyle.getBackground();
        if (background != null) {
            if (background.getBackgroundType() != 3 || TextUtils.isEmpty(background.getBackgroundPath())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                background = null;
            }
            if (!(background == null || (backgroundResName = background.getBackgroundResName()) == null)) {
                String md5 = background.getMd5();
                String backgroundPath = background.getBackgroundPath();
                if (!(md5 == null || backgroundPath == null)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj4 = null;
                            break;
                        }
                        obj4 = it.next();
                        if (Intrinsics.areEqual(((f3j) obj4).f3952a, backgroundResName)) {
                            break;
                        }
                    }
                    if (obj4 == null) {
                        arrayList.add(T(RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue(), backgroundResName, backgroundPath, md5, watermarkMasterStyle.getStyleId(), str));
                    }
                }
            }
        }
        for (WatermarkMasterStyle.SupportBackground supportBackground : watermarkMasterStyle.getSupportBg()) {
            String backgroundResName2 = supportBackground.getBackgroundResName();
            if (backgroundResName2 != null) {
                String backgroundMd5 = supportBackground.getBackgroundMd5();
                String backgroundPath2 = supportBackground.getBackgroundPath();
                if (!(backgroundMd5 == null || backgroundPath2 == null)) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it2.next();
                        if (Intrinsics.areEqual(((f3j) obj3).f3952a, backgroundResName2)) {
                            break;
                        }
                    }
                    if (obj3 == null) {
                        arrayList.add(T(RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue(), backgroundResName2, backgroundPath2, backgroundMd5, watermarkMasterStyle.getStyleId(), str));
                    }
                }
                String titleId = supportBackground.getTitleId();
                if (titleId != null) {
                    String titleMd5 = supportBackground.getTitleMd5();
                    String titleUrl = supportBackground.getTitleUrl();
                    if (!(titleMd5 == null || titleUrl == null)) {
                        Iterator it3 = arrayList.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it3.next();
                            if (Intrinsics.areEqual(((f3j) obj2).e, titleMd5)) {
                                break;
                            }
                        }
                        if (obj2 == null) {
                            arrayList.add(T(RestrictWatermarkResourceType.TRANS_FILE.getValue(), titleId, titleUrl, titleMd5, watermarkMasterStyle.getStyleId(), str));
                        }
                    }
                    String thumbnailResName = supportBackground.getThumbnailResName();
                    if (thumbnailResName != null) {
                        String thumbnailMd5 = supportBackground.getThumbnailMd5();
                        String thumbnailPath = supportBackground.getThumbnailPath();
                        if (!(thumbnailMd5 == null || thumbnailPath == null)) {
                            Iterator it4 = arrayList.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it4.next();
                                if (Intrinsics.areEqual(((f3j) obj).f3952a, thumbnailResName)) {
                                    break;
                                }
                            }
                            if (obj == null) {
                                arrayList.add(T(RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue(), thumbnailResName, thumbnailPath, thumbnailMd5, watermarkMasterStyle.getStyleId(), str));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void P(WatermarkMasterStyle watermarkMasterStyle, ArrayList arrayList, String str) {
        String fontName;
        String str2;
        String str3;
        for (WatermarkElement watermarkElement : watermarkMasterStyle.getFontUrlElements()) {
            WatermarkElement.ElementPaint paint = watermarkElement.getPaint();
            if (!(paint == null || (fontName = paint.getFontName()) == null)) {
                WatermarkElement.ElementPaint paint2 = watermarkElement.getPaint();
                Object obj = null;
                if (paint2 != null) {
                    str2 = paint2.getFont();
                } else {
                    str2 = null;
                }
                WatermarkElement.ElementPaint paint3 = watermarkElement.getPaint();
                if (paint3 != null) {
                    str3 = paint3.getMd5();
                } else {
                    str3 = null;
                }
                if (!(str2 == null || str3 == null)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((f3j) next).e, str3)) {
                            obj = next;
                            break;
                        }
                    }
                    if (obj == null) {
                        arrayList.add(T(RestrictWatermarkResourceType.FONT.getValue(), fontName, str2, str3, watermarkMasterStyle.getStyleId(), str));
                    }
                }
            }
        }
    }

    public static void S(WatermarkMasterStyle watermarkMasterStyle, ArrayList arrayList, String str) {
        String bitmapResName;
        String str2;
        String str3;
        for (WatermarkElement watermarkElement : watermarkMasterStyle.getImageUrlElements()) {
            WatermarkElement.ElementContent content = watermarkElement.getContent();
            if (!(content == null || (bitmapResName = content.getBitmapResName()) == null)) {
                WatermarkElement.ElementContent content2 = watermarkElement.getContent();
                Object obj = null;
                if (content2 != null) {
                    str2 = content2.getBitmap();
                } else {
                    str2 = null;
                }
                WatermarkElement.ElementContent content3 = watermarkElement.getContent();
                if (content3 != null) {
                    str3 = content3.getMd5();
                } else {
                    str3 = null;
                }
                if (!(str2 == null || str3 == null)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((f3j) next).f3952a, bitmapResName)) {
                            obj = next;
                            break;
                        }
                    }
                    if (obj == null) {
                        arrayList.add(T(RestrictWatermarkResourceType.ICON_IMAGE.getValue(), bitmapResName, str2, str3, watermarkMasterStyle.getStyleId(), str));
                    }
                }
            }
        }
        for (WatermarkMasterStyle.StyleLogo styleLogo : watermarkMasterStyle.getSupportLogos()) {
            U(styleLogo, watermarkMasterStyle.getStyleId(), str, arrayList);
            List<WatermarkMasterStyle.StyleLogo> themeLogos = styleLogo.getThemeLogos();
            if (themeLogos != null) {
                for (WatermarkMasterStyle.StyleLogo styleLogo2 : themeLogos) {
                    U(styleLogo2, watermarkMasterStyle.getStyleId(), str, arrayList);
                }
            }
        }
    }

    public static f3j T(int i2, String str, String str2, String str3, String str4, String str5) {
        return new f3j(i2, 0, 162, str, null, str2, str3, null, str4, str5);
    }

    public static void U(WatermarkMasterStyle.StyleLogo styleLogo, String str, String str2, ArrayList arrayList) {
        Object obj;
        Object obj2;
        String bitmapResName = styleLogo.getBitmapResName();
        if (bitmapResName != null) {
            String bitmap = styleLogo.getBitmap();
            String bitmapMd5 = styleLogo.getBitmapMd5();
            Object obj3 = null;
            if (!(bitmap == null || bitmapMd5 == null)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((f3j) obj2).f3952a, bitmapResName)) {
                        break;
                    }
                }
                if (obj2 == null) {
                    arrayList.add(T(RestrictWatermarkResourceType.ICON_IMAGE.getValue(), bitmapResName, bitmap, bitmapMd5, str, str2));
                }
            }
            String titleId = styleLogo.getTitleId();
            String titleMd5 = styleLogo.getTitleMd5();
            String titleUrl = styleLogo.getTitleUrl();
            if (!(titleId == null || titleMd5 == null || titleUrl == null)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (Intrinsics.areEqual(((f3j) obj).e, titleMd5)) {
                        break;
                    }
                }
                if (obj == null) {
                    arrayList.add(T(RestrictWatermarkResourceType.TRANS_FILE.getValue(), titleId, titleUrl, titleMd5, str, str2));
                }
            }
            String thumbnailResName = styleLogo.getThumbnailResName();
            if (thumbnailResName != null) {
                String thumbnailPath = styleLogo.getThumbnailPath();
                String thumbnailMd5 = styleLogo.getThumbnailMd5();
                if (thumbnailPath != null && thumbnailMd5 != null) {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next = it3.next();
                        if (Intrinsics.areEqual(((f3j) next).f3952a, thumbnailResName)) {
                            obj3 = next;
                            break;
                        }
                    }
                    if (obj3 == null) {
                        arrayList.add(T(RestrictWatermarkResourceType.ICON_IMAGE.getValue(), thumbnailResName, thumbnailPath, thumbnailMd5, str, str2));
                    }
                }
            }
        }
    }

    public static void V(WatermarkMasterStyle watermarkMasterStyle, ArrayList arrayList, String str) {
        String bitmapResName;
        Object obj;
        WatermarkMasterStyle.Thumbnail previewImage = watermarkMasterStyle.getPreviewImage();
        if (previewImage != null && (bitmapResName = previewImage.getBitmapResName()) != null) {
            String bitmap = previewImage.getBitmap();
            String md5 = previewImage.getMd5();
            if (bitmap != null && md5 != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((f3j) obj).f3952a, bitmapResName)) {
                        break;
                    }
                }
                if (obj == null) {
                    arrayList.add(T(RestrictWatermarkResourceType.REVIEW_IMAGE.getValue(), bitmapResName, bitmap, md5, watermarkMasterStyle.getStyleId(), str));
                }
            }
        }
    }

    public static final Object r(g gVar, Continuation continuation) {
        double[] dArr;
        opn opn;
        gVar.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        jsn jsn = gVar.f;
        if (jsn == null || (opn = jsn.e) == null || (dArr = opn.f) == null) {
            dArr = new double[]{Double.NaN, Double.NaN};
        }
        if (ai8.e(dArr)) {
            rx2.b(gVar.d, dArr, bq4.e("feature_is_camera_config_new_project", false, 6), new bvn(cancellableContinuationImpl));
        } else if (cancellableContinuationImpl.isActive()) {
            Result.Companion companion = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(TuplesKt.to(null, "")));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final zon t(g gVar, String str, hqa hqa, boolean z2) {
        boolean z3;
        Boolean bool;
        gVar.getClass();
        szn e2 = WatermarkStyleDataProcessor.e(str);
        if (e2 == null) {
            kg8.l("WatermarkMasterVM", 3, if3.a("[loadStyleJson] styleId:", str, ", styleSource is null"), null);
            return null;
        }
        Pair a2 = hqa.a.a(hqa, e2, true, 4);
        if (a2 == null) {
            return null;
        }
        xpa xpa = gVar.c;
        if (xpa == null || (bool = (Boolean) han.b(xpa, "InputArgumentsVM/UseP3ColorGamut")) == null) {
            z3 = false;
        } else {
            z3 = bool.booleanValue();
        }
        return new zon(gVar.d, (WatermarkMasterStyle) a2.getFirst(), z3, z2);
    }

    public static final void u(Pair pair, g gVar) {
        String str;
        String str2;
        Pair<Integer, Integer> pair2;
        boolean z2;
        con con;
        con con2;
        gVar.getClass();
        Object obj = null;
        if (pair == null || (con2 = (con) pair.getFirst()) == null) {
            str = null;
        } else {
            str = con2.h;
        }
        if (pair == null || (con = (con) pair.getFirst()) == null) {
            str2 = null;
        } else {
            str2 = con.d;
        }
        if (str != null && str2 != null) {
            Pattern pattern = xxb.f12312a;
            Intrinsics.checkNotNullParameter(str, AreaHostServiceKt.COUNTRY_CODE);
            Intrinsics.checkNotNullParameter(str2, "localityName");
            Iterator<T> it = xxb.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                yxb yxb = (yxb) next;
                if (!Intrinsics.areEqual(yxb.f12759a, str) || !Intrinsics.areEqual(yxb.d, str2)) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    obj = next;
                    break;
                }
            }
            yxb yxb2 = (yxb) obj;
            if (yxb2 != null && (pair2 = yxb2.b) != null) {
                pair2.getFirst();
            }
        }
    }

    public static String w0(String str, boolean z2) {
        boolean z3;
        if (str != null) {
            f3j f2 = h2j.f(h2j.f4894a, str, null, z2, 2);
            if (f2 == null) {
                return null;
            }
            String str2 = f2.f;
            if (str2.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return null;
            }
            return str2;
        }
        kg8.l("WatermarkMasterVM", 3, "[queryPathByUrl] url is null", null);
        return null;
    }

    public final void A(boolean z2) {
        xpa xpa;
        if (this.f9810a.b.D(m.INSTANCE).component1().intValue() < 0 && (xpa = this.c) != null) {
            han.e(xpa, "WatermarkEditingVM/RemoveWatermarkIfNeed", Boolean.valueOf(z2));
        }
    }

    public final void B(ie7 ie7) {
        WatermarkPattern watermarkPattern;
        z86 z86;
        jsn jsn;
        jsn jsn2;
        nwn nwn;
        nwn nwn2;
        nwn nwn3;
        B0(1);
        WatermarkPattern watermarkPattern2 = this.V;
        jsn jsn3 = this.g;
        jsn jsn4 = null;
        if (jsn3 == null || (nwn3 = jsn3.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn3.f7819a;
        }
        if (watermarkPattern2 != watermarkPattern) {
            if (jsn3 != null) {
                if (watermarkPattern2 != null) {
                    nwn nwn4 = jsn3.b;
                    if (nwn4 != null) {
                        jsn2 = jsn3;
                        nwn2 = nwn.a(nwn4, watermarkPattern2, false, false, false, null, null, null, 0, 0.0d, 0.0d, 2046);
                    } else {
                        jsn2 = jsn3;
                        nwn2 = null;
                    }
                    nwn = nwn2;
                } else {
                    jsn2 = jsn3;
                    nwn = null;
                }
                jsn = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
            } else {
                jsn = null;
            }
            this.g = jsn;
        }
        xpa xpa = this.c;
        if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
            jsn jsn5 = this.g;
            if (jsn5 != null) {
                jsn4 = jsn.a(jsn5, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            }
            z86.b = jsn4;
        }
        ie7.a(false, true);
        if (xpa != null) {
            han.e(xpa, "WatermarkEditingVM/RestoreWatermarkIfNeed", Boolean.TRUE);
        }
    }

    public final void B0(int i2) {
        b65 b65;
        String str;
        xpa xpa = this.c;
        if (xpa != null) {
            b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource");
        } else {
            b65 = null;
        }
        jsn jsn = this.f;
        if (b65 == null || (str = b65.b) == null) {
            str = "";
        }
        c0o.b(i2, jsn, 0, str);
    }

    public final int[] C() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        if (i0()) {
            return new int[0];
        }
        boolean e02 = e0();
        Application application = this.d;
        if (e02) {
            if (m0()) {
                iArr3 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_brand_sketch_array_first, application);
            } else {
                iArr3 = new int[0];
            }
            int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_brand_sketch_array_last, application);
            Intrinsics.checkNotNull(iArr3);
            Intrinsics.checkNotNull(b2);
            return ArraysKt.plus(iArr3, b2);
        } else if (this.F) {
            if (m0()) {
                iArr2 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_brand_sketch_land_array_first, application);
            } else {
                iArr2 = new int[0];
            }
            int[] b3 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_brand_sketch_land_array_last, application);
            Intrinsics.checkNotNull(iArr2);
            Intrinsics.checkNotNull(b3);
            return ArraysKt.plus(iArr2, b3);
        } else {
            if (m0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_brand_sketch_array_first, application);
            } else {
                iArr = new int[0];
            }
            int[] b4 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_brand_sketch_array_last, application);
            Intrinsics.checkNotNull(iArr);
            Intrinsics.checkNotNull(b4);
            return ArraysKt.plus(iArr, b4);
        }
    }

    public final void C0(iqa iqa, String str, boolean z2) {
        List<WatermarkBitmapUserConfig> bitmapUserConfigs;
        boolean z3;
        WatermarkStyleUserConfig c2 = tzn.h.a().c(str, z2);
        boolean z4 = true;
        Lazy lazy = this.e0;
        if (c2 == null) {
            if ((!e0() || !((Boolean) lazy.getValue()).booleanValue()) && (e0() || !c0())) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                WatermarkStyleDataProcessor watermarkStyleDataProcessor = WatermarkStyleDataProcessor.f14241a;
                if (iqa != null) {
                    iqa.m();
                }
                if (iqa != null) {
                    iqa.f();
                    return;
                }
                return;
            }
        }
        if ((!e0() || !((Boolean) lazy.getValue()).booleanValue()) && (e0() || !c0())) {
            z4 = false;
        }
        if (!(z4 || c2 == null || (bitmapUserConfigs = c2.getBitmapUserConfigs()) == null)) {
            for (WatermarkBitmapUserConfig watermarkBitmapUserConfig : bitmapUserConfigs) {
                List<WatermarkElementUserConfig> elements = watermarkBitmapUserConfig.getElements();
                if (elements != null) {
                    for (WatermarkElementUserConfig watermarkElementUserConfig : elements) {
                        if (Intrinsics.areEqual(watermarkElementUserConfig.getBitmap(), "picture3d_ic_text_4k_live") && watermarkElementUserConfig.getVisible()) {
                            WatermarkStyleDataProcessor watermarkStyleDataProcessor2 = WatermarkStyleDataProcessor.f14241a;
                            if (iqa != null) {
                                iqa.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final int[] D() {
        int[] iArr;
        boolean i02 = i0();
        Application application = this.d;
        if (i02) {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_film_sketch_realme_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_film_sketch_realme_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_film_sketch_realme_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        } else {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_film_sketch_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_film_sketch_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_film_sketch_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        }
        return iArr;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.t90] */
    public final void D0(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        iqa iqa;
        WatermarkMasterStyle watermarkMasterStyle;
        iqa iqa2;
        WatermarkStyleOperatorImpl.a aVar;
        iqa iqa3;
        WatermarkMasterStyle watermarkMasterStyle2;
        iqa iqa4;
        WatermarkMasterStyle watermarkMasterStyle3;
        iqa iqa5;
        iqa iqa6;
        iqa iqa7;
        w8k.a("[updateOperatorByStyleId] styleId:", str, "WatermarkMasterVM", 3);
        if (str != null) {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(fqa.class);
            } else {
                autoCloseable = th;
            }
            fqa fqa = (fqa) autoCloseable;
            if (fqa != null) {
                try {
                    szn e2 = WatermarkStyleDataProcessor.e(str);
                    if (e2 == null) {
                        kg8.l("WatermarkMasterVM", 3, "[updateOperatorByStyleId] styleId:" + str + ", styleSource is null", th);
                    } else {
                        hqa hqa = this.y;
                        if (hqa == null) {
                            hqa = fqa.m4();
                        }
                        Pair a2 = hqa.a.a(hqa, e2, e0(), 4);
                        if (a2 != null) {
                            iqa = (iqa) a2.getSecond();
                        } else {
                            iqa = th;
                        }
                        this.P = iqa;
                        if (a2 != null) {
                            watermarkMasterStyle = (WatermarkMasterStyle) a2.getFirst();
                        } else {
                            watermarkMasterStyle = th;
                        }
                        if (a2 != null) {
                            iqa2 = (iqa) a2.getSecond();
                        } else {
                            iqa2 = th;
                        }
                        if (a2 == null || (iqa7 = (iqa) a2.getSecond()) == null) {
                            aVar = th;
                        } else {
                            aVar = iqa7.edit();
                        }
                        WatermarkStyleDataProcessor.g(watermarkMasterStyle, iqa2, aVar, e0());
                        if (a2 != null) {
                            iqa3 = (iqa) a2.getSecond();
                        } else {
                            iqa3 = th;
                        }
                        if (a2 == null || (iqa6 = (iqa) a2.getSecond()) == null) {
                            watermarkMasterStyle2 = th;
                        } else {
                            watermarkMasterStyle2 = iqa6.q();
                        }
                        WatermarkStyleDataProcessor.b(iqa3, th, k0(watermarkMasterStyle2));
                        if (a2 != null) {
                            iqa4 = (iqa) a2.getSecond();
                        } else {
                            iqa4 = th;
                        }
                        if (a2 == null || (iqa5 = (iqa) a2.getSecond()) == null) {
                            watermarkMasterStyle3 = th;
                        } else {
                            watermarkMasterStyle3 = iqa5.q();
                        }
                        boolean k02 = k0(watermarkMasterStyle3);
                        if (iqa4 != null) {
                            iqa4.i(k02);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(fqa, th);
                    }
                }
            }
        }
    }

    public final ArrayList E() {
        boolean m02 = m0();
        Lazy lazy = this.Y;
        List<Pair<String, String>> builtInPersonalStyles = WatermarkMasterStyle.Companion.getBuiltInPersonalStyles(bq4.e("is_oppo_brand", false, 6), i0(), bq4.e("is_oneplus_brand", false, 6), !bq4.e("is_region_cn", false, 6), m02, ((Boolean) lazy.getValue()).booleanValue());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInPersonalStyles, 10));
        Iterator<T> it = builtInPersonalStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        int[] plus = ArraysKt.plus(ArraysKt.plus(I(), M()), D());
        if (((Boolean) lazy.getValue()).booleanValue()) {
            plus = ArraysKt.plus(plus, C());
        }
        return a0(arrayList, plus);
    }

    public final void E0(jsn jsn) {
        WatermarkPattern watermarkPattern;
        boolean z2 = false;
        if (jsn != null && !jsn.i()) {
            z2 = true;
        }
        if (z2 || jsn == null) {
            watermarkPattern = WatermarkPattern.PATTERN_NO_WATERMARK;
        } else {
            nwn nwn = jsn.b;
            if (nwn != null) {
                watermarkPattern = nwn.f7819a;
            } else {
                watermarkPattern = null;
            }
        }
        this.x = watermarkPattern;
    }

    public final List<pzn> F(boolean z2) {
        int[] iArr;
        String str;
        v90 v90;
        List<Pair<String, String>> builtInHasselStyles = WatermarkMasterStyle.Companion.getBuiltInHasselStyles(false);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInHasselStyles, 10));
        Iterator<T> it = builtInHasselStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        boolean e02 = e0();
        Application application = this.d;
        if (e02) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_hassel_sketch_array, application);
        } else if (this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_sketch_land_array, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_sketch_array, application);
        }
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        jsn jsn = this.g;
        if (jsn == null || (v90 = jsn.k) == null) {
            str = null;
        } else {
            str = v90.b;
        }
        boolean isHasselXPANFrame = companion.isHasselXPANFrame(str);
        if (z2) {
            ArrayList H = H(false);
            Intrinsics.checkNotNull(iArr);
            return CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) H, (Iterable) a0(arrayList, iArr)));
        } else if (e0() || !isHasselXPANFrame) {
            Intrinsics.checkNotNull(iArr);
            return a0(arrayList, iArr);
        } else {
            ArrayList H2 = H(true);
            Intrinsics.checkNotNull(iArr);
            return CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) H2, (Iterable) a0(arrayList, iArr)));
        }
    }

    public final void F0(String str, ItemStatus itemStatus) {
        kg8.c("WatermarkMasterVM", 3, new l0(str, itemStatus));
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new m0(this, str, itemStatus, null), 2, null);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x006d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G0(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            com.oplus.aiunit.vision.xpa r0 = r12.c
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "WatermarkMasterVM/UiBean"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r1)
            com.oplus.aiunit.vision.pun r0 = (com.oplus.aiunit.vision.pun) r0
            if (r0 != 0) goto L_0x0020
        L_0x000e:
            com.oplus.aiunit.vision.pun r0 = new com.oplus.aiunit.vision.pun
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 1073741823(0x3fffffff, float:1.9999999)
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L_0x0020:
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId r1 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId.REFRESH_WATERMARK_STYLE_STATE
            r0.b(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 1
            if (r13 == 0) goto L_0x0036
            boolean r3 = kotlin.text.StringsKt.isBlank(r13)
            if (r3 == 0) goto L_0x0034
            goto L_0x0036
        L_0x0034:
            r3 = 0
            goto L_0x0037
        L_0x0036:
            r3 = r2
        L_0x0037:
            r2 = r2 ^ r3
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r2 = r2.booleanValue()
            r3 = 0
            if (r2 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r13 = r3
        L_0x0045:
            if (r13 == 0) goto L_0x006c
            r2 = r14
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0053:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x006d
            java.lang.Object r5 = r2.next()
            r6 = r5
            com.oplus.aiunit.vision.pzn r6 = (com.oplus.aiunit.vision.pzn) r6
            java.lang.String r6 = r6.g
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r13)
            if (r6 == 0) goto L_0x0053
            r4.add(r5)
            goto L_0x0053
        L_0x006c:
            r4 = r14
        L_0x006d:
            java.util.Collection r4 = (java.util.Collection) r4
            r1.addAll(r4)
            r0.l = r1
            com.oplus.aiunit.vision.k8i<com.oplus.aiunit.vision.pun> r13 = r12.l
            if (r13 == 0) goto L_0x007b
            r13.a(r0)
        L_0x007b:
            r5 = 0
            r6 = 0
            com.oplus.aiunit.vision.cwn r7 = new com.oplus.aiunit.vision.cwn
            r7.<init>(r14, r12, r3)
            r8 = 3
            r9 = 0
            r4 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.G0(java.lang.String, java.util.List):void");
    }

    public final ArrayList H(boolean z2) {
        int[] iArr;
        List<Pair<String, String>> hasselXpanStyles = WatermarkMasterStyle.Companion.getHasselXpanStyles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hasselXpanStyles, 10));
        Iterator<T> it = hasselXpanStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        Application application = this.d;
        if (z2 && this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_sketch_not_xpan_land_array, application);
        } else if (z2) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_sketch_not_xpan_array, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_sketch_xpan_land_array, application);
        }
        Intrinsics.checkNotNull(iArr);
        return a0(arrayList, iArr);
    }

    public final void H0() {
        kg8.x("WatermarkMasterVM", 3, new o0(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new p0(this, null), 2, null);
    }

    public final int[] I() {
        int[] iArr;
        boolean i02 = i0();
        Application application = this.d;
        if (i02) {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_master_sign_sketch_realme_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_master_sign_sketch_realme_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_master_sign_sketch_realme_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        } else {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_master_sign_sketch_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_master_sign_sketch_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_master_sign_sketch_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        }
        return iArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0042 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I0(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r13, com.oplus.aiunit.vision.hqa r14) {
        /*
        // Method dump skipped, instructions count: 324
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.I0(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, com.oplus.aiunit.vision.hqa):void");
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x00a7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final ArrayList J(String str) {
        GalleryApplication galleryApplication;
        fqa fqa;
        String str2;
        WatermarkMasterStyle watermarkMasterStyle;
        ArrayList arrayList = new ArrayList();
        Context applicationContext = this.d.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (!(galleryApplication == 0 || (fqa = (fqa) galleryApplication.a(fqa.class)) == null)) {
            try {
                if (WatermarkMasterStyle.Companion.isRemoteRestrictStyle(str)) {
                    p2j p2j = (p2j) CollectionsKt.firstOrNull((List<? extends Object>) n2j.f7416a.e(str));
                    if (p2j == null) {
                        Unit unit = Unit.INSTANCE;
                    } else {
                        str2 = p2j.j;
                        Result.Companion companion = Result.Companion;
                        String str3 = p2j.h;
                        Intrinsics.checkNotNullParameter(str3, "filePath");
                        FileInputStream fileInputStream = new FileInputStream(str3);
                        try {
                            WatermarkMasterStyle watermarkMasterStyle2 = (WatermarkMasterStyle) new Gson().fromJson((Reader) new InputStreamReader(fileInputStream), (Class<Object>) WatermarkMasterStyle.class);
                            CloseableKt.closeFinally(fileInputStream, th);
                            Object r3 = Result.m99constructorimpl(watermarkMasterStyle2);
                            Throwable r6 = Result.m102exceptionOrNullimpl(r3);
                            if (r6 != null) {
                                kg8.l("WatermarkMasterVM", 3, "[getMaterialEntitys] RemoteRestrictStyle：" + str + ", load style json failed. reason: " + r6, th);
                            }
                            if (Result.m105isFailureimpl(r3)) {
                                r3 = th;
                            }
                            watermarkMasterStyle = (WatermarkMasterStyle) r3;
                        } finally {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                            }
                        }
                    }
                } else {
                    str2 = "";
                    watermarkMasterStyle = th;
                }
                if (watermarkMasterStyle == 0) {
                    szn e2 = WatermarkStyleDataProcessor.e(str);
                    if (e2 != null) {
                        hqa hqa = this.y;
                        if (hqa == null) {
                            hqa = fqa.m4();
                        }
                        Pair a2 = hqa.a.a(hqa, e2, false, 6);
                        if (a2 != null) {
                            watermarkMasterStyle = (WatermarkMasterStyle) a2.getFirst();
                            if (watermarkMasterStyle == 0) {
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
                O(watermarkMasterStyle, arrayList, str2);
                P(watermarkMasterStyle, arrayList, str2);
                S(watermarkMasterStyle, arrayList, str2);
                V(watermarkMasterStyle, arrayList, str2);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public final ArrayList K() {
        int[] iArr;
        boolean d2 = bq4.d("feature_is_support_watermark_master", false, false);
        List<Pair<String, String>> builtInRealmeBrandStyles = WatermarkMasterStyle.Companion.getBuiltInRealmeBrandStyles(d2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInRealmeBrandStyles, 10));
        Iterator<T> it = builtInRealmeBrandStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        boolean e2 = bq4.e("is_region_cn", false, 6);
        Application application = this.d;
        if (e2) {
            if (d2) {
                if (e0()) {
                    iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_realme_brand_array, application);
                } else if (this.F) {
                    iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_brand_land_array, application);
                } else {
                    iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_brand_array, application);
                }
            } else if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_realme_brand_array_without_inspation, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_brand_land_array_without_inspation, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_brand_array_without_inspation, application);
            }
        } else if (d2) {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_camera_realme_brand_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_realme_brand_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_realme_brand_array, application);
            }
        } else if (e0()) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_camera_realme_brand_array_without_inspation, application);
        } else if (this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_realme_brand_land_array_without_inspation, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_realme_brand_array_without_inspation, application);
        }
        Intrinsics.checkNotNull(iArr);
        return a0(arrayList, iArr);
    }

    public final boolean L(WatermarkMasterStyle watermarkMasterStyle) {
        Unit unit;
        if (watermarkMasterStyle == null) {
            unit = null;
        } else if (!WatermarkMasterStyle.Companion.isRestrictStyle(watermarkMasterStyle.getStyleId())) {
            return true;
        } else {
            ArrayList J = J(watermarkMasterStyle.getStyleId());
            if (w(watermarkMasterStyle.getStyleId(), J) == ItemStatus.DEFAULT) {
                return true;
            }
            StringBuilder sb = new StringBuilder("[getRestrictWatermarkResourceIsComplete] restrict style resource is not complete, styleId:");
            sb.append(watermarkMasterStyle.getStyleId());
            sb.append(", unDownloadMaterial:");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(J, 10));
            Iterator it = J.iterator();
            while (it.hasNext()) {
                arrayList.add(((f3j) it.next()).toString());
            }
            sb.append(arrayList);
            kg8.b("WatermarkMasterVM", 3, sb.toString());
            unit = Unit.INSTANCE;
        }
        if (unit != null) {
            return false;
        }
        kg8.b("WatermarkMasterVM", 3, "[getRestrictWatermarkResourceIsComplete] restrict style is null");
        return false;
    }

    public final int[] M() {
        int[] iArr;
        boolean i02 = i0();
        Application application = this.d;
        if (i02) {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_retro_camera_sketch_realme_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_retro_camera_sketch_realme_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_retro_camera_sketch_realme_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        } else {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_retro_camera_sketch_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_retro_camera_sketch_land_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_retro_camera_sketch_array, application);
            }
            Intrinsics.checkNotNull(iArr);
        }
        return iArr;
    }

    public final String N(String str) {
        Object obj;
        String str2;
        String str3 = null;
        if (!WatermarkMasterStyle.Companion.isRestrictStyle(str)) {
            str = null;
        }
        if (str != null) {
            Iterator<T> it = this.q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((pzn) obj).f8760a, str)) {
                    break;
                }
            }
            pzn pzn = (pzn) obj;
            if (pzn == null || (str2 = pzn.g) == null) {
                p2j f2 = n2j.f7416a.f(str);
                if (f2 != null) {
                    str2 = f2.i;
                }
            }
            str3 = str2;
        }
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003e, code lost:
        if (r4 != false) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0094, code lost:
        if (r2 == false) goto L_0x0098;
     */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00a7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String W(java.lang.String r6, java.lang.String r7) {
        /*
        // Method dump skipped, instructions count: 248
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.W(java.lang.String, java.lang.String):java.lang.String");
    }

    public final ArrayList X() {
        int[] iArr;
        int i2;
        List<Pair<String, String>> builtInTextStyles = WatermarkMasterStyle.Companion.getBuiltInTextStyles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInTextStyles, 10));
        Iterator<T> it = builtInTextStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        boolean i02 = i0();
        Application application = this.d;
        if (!i02) {
            if (e0()) {
                if (((Boolean) this.e0.getValue()).booleanValue()) {
                    i2 = R$array.picture3d_editor_array_watermark_camera_section_text_icon_array_4k_live;
                } else {
                    i2 = R$array.picture3d_editor_array_watermark_camera_section_text_icon_array;
                }
            } else if (this.F) {
                if (c0()) {
                    i2 = R$array.picture3d_editor_array_watermark_camera_text_icon_land_array_4k_live;
                } else {
                    i2 = R$array.picture3d_editor_array_watermark_camera_text_icon_land_array;
                }
            } else if (c0()) {
                i2 = R$array.picture3d_editor_array_watermark_camera_text_icon_array_4k_live;
            } else {
                i2 = R$array.picture3d_editor_array_watermark_camera_text_icon_array;
            }
            iArr = ResourceUtils.b(i2, application);
        } else if (e0()) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_text_icon_realme_array, application);
        } else if (this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_land_realme_array, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_realme_array, application);
        }
        Intrinsics.checkNotNull(iArr);
        return a0(arrayList, iArr);
    }

    public final ArrayList Y() {
        int[] iArr;
        List<Pair<String, String>> builtInVideoHasselTextStyles = WatermarkMasterStyle.Companion.getBuiltInVideoHasselTextStyles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInVideoHasselTextStyles, 10));
        Iterator<T> it = builtInVideoHasselTextStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        boolean e02 = e0();
        Application application = this.d;
        if (e02) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_hassel_text_sketch_array, application);
        } else if (this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_text_sketch_land_array, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_hassel_text_sketch_array, application);
        }
        Intrinsics.checkNotNull(iArr);
        return a0(arrayList, iArr);
    }

    public final ArrayList Z() {
        int[] iArr;
        List<Pair<String, String>> builtInVideoTextStyles = WatermarkMasterStyle.Companion.getBuiltInVideoTextStyles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInVideoTextStyles, 10));
        Iterator<T> it = builtInVideoTextStyles.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        boolean i02 = i0();
        Application application = this.d;
        if (i02) {
            if (e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_text_icon_realme_array, application);
            } else if (this.F) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_land_realme_array, application);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_realme_array, application);
            }
        } else if (e0()) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_section_text_icon_array, application);
        } else if (this.F) {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_land_array, application);
        } else {
            iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_text_icon_array, application);
        }
        Intrinsics.checkNotNull(iArr);
        return a0(arrayList, iArr);
    }

    public final ArrayList a0(ArrayList arrayList, int[] iArr) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) arrayList.get(i2);
            pzn pzn = new pzn(str, null, null, 254);
            Integer orNull = ArraysKt.getOrNull(iArr, i2);
            if (orNull != null) {
                pzn.setIconResId(orNull.intValue());
            }
            pzn.h = j0(str);
            arrayList2.add(pzn);
        }
        return arrayList2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0094 A[LOOP:1: B:32:0x008e->B:34:0x0094, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0141  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList b0(boolean r21) {
        /*
        // Method dump skipped, instructions count: 522
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.b0(boolean):java.util.ArrayList");
    }

    public final boolean c0() {
        return ((Boolean) this.d0.getValue()).booleanValue();
    }

    public final boolean d0() {
        return ((Boolean) this.X.getValue()).booleanValue();
    }

    public final boolean e0() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final boolean f0(boolean z2) {
        boolean z3;
        b65 b65;
        String str;
        boolean z4;
        boolean z5;
        boolean z6;
        rpn rpn;
        String str2;
        jsn jsn = this.f;
        if (jsn == null || (rpn = jsn.f6031a) == null || (str2 = rpn.b) == null || !(!StringsKt.isBlank(str2))) {
            z3 = false;
        } else {
            z3 = true;
        }
        qlc qlc = null;
        xpa xpa = this.c;
        if (xpa != null) {
            b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource");
        } else {
            b65 = null;
        }
        if (b65 != null) {
            str = b65.b;
        } else {
            str = null;
        }
        qlc i2 = fwb.i(fue.b(str), false, false);
        if (i2 == null) {
            kg8.s("WatermarkMasterVM", 3, null, new t(b65), 4);
        } else {
            qlc = i2;
        }
        boolean l02 = l0(qlc);
        jsn jsn2 = this.f;
        if (jsn2 != null) {
            z4 = jsn2.m(this.d);
        } else {
            z4 = false;
        }
        jsn jsn3 = this.f;
        if (jsn3 != null) {
            z5 = jsn3.l();
        } else {
            z5 = false;
        }
        if (!z3 || !l02 || !z4) {
            z6 = false;
        } else {
            z6 = true;
        }
        kg8.c("WatermarkMasterVM", 3, new s(z2, z3, l02, z4, z5));
        if (!z2) {
            return z6;
        }
        if (!z6 || !z5) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final boolean g0() {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z2;
        Context applicationContext = this.d.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_location_resolve");
            if (A1 != null) {
                z2 = A1.booleanValue();
            } else {
                kg8.c("WatermarkMasterVM", 5, u.INSTANCE);
                z2 = false;
            }
            return z2;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean h0() {
        return ((Boolean) this.i0.getValue()).booleanValue();
    }

    public final boolean i0() {
        return bq4.e("is_realme_brand", false, 6);
    }

    public final boolean j0(String str) {
        boolean z2;
        Boolean bool = (Boolean) this.f0.get(str);
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            z2 = false;
        }
        if (e0() || !z2 || ((Boolean) this.g0.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean k0(WatermarkMasterStyle watermarkMasterStyle) {
        Boolean bool;
        xpa xpa = this.c;
        if (xpa == null || (bool = (Boolean) han.b(xpa, "InputArgumentsVM/UseP3ColorGamut")) == null) {
            return false;
        }
        boolean booleanValue = bool.booleanValue();
        if (watermarkMasterStyle != null) {
            return watermarkMasterStyle.isSupportP3ColorGamut(booleanValue);
        }
        return false;
    }

    public final boolean l0(qlc qlc) {
        if (qlc != null && (qlc.Q() & 4) == 4) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m0() {
        /*
            r3 = this;
            java.lang.String r0 = "feature_is_support_lumo_watermark"
            r1 = 0
            r2 = 6
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
            boolean r2 = r3.e0()
            if (r2 == 0) goto L_0x0010
        L_0x000e:
            r1 = r0
            goto L_0x002a
        L_0x0010:
            if (r0 == 0) goto L_0x002a
            com.oplus.aiunit.vision.jsn r3 = r3.f
            r0 = 1
            if (r3 == 0) goto L_0x0026
            com.oplus.aiunit.vision.rpn r3 = r3.f6031a
            if (r3 == 0) goto L_0x0021
            boolean r3 = r3.d
            if (r3 != r0) goto L_0x0021
            r3 = r0
            goto L_0x0022
        L_0x0021:
            r3 = r1
        L_0x0022:
            if (r3 != r0) goto L_0x0026
            r3 = r0
            goto L_0x0027
        L_0x0026:
            r3 = r1
        L_0x0027:
            if (r3 == 0) goto L_0x002a
            goto L_0x000e
        L_0x002a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.m0():boolean");
    }

    public final void n0(WatermarkPattern watermarkPattern, jsn jsn, v90 v90) {
        nwn nwn;
        nwn nwn2;
        nwn nwn3;
        c4i c4i;
        nwn nwn4;
        Intrinsics.checkNotNullParameter(watermarkPattern, "pattern");
        int i2 = c.b[watermarkPattern.ordinal()];
        jsn jsn2 = null;
        Context context = null;
        jsn jsn3 = null;
        if (i2 == 1) {
            jsn jsn4 = this.f;
            if (jsn4 != null) {
                if (jsn == null || (nwn2 = jsn.b) == null) {
                    nwn = new nwn(WatermarkPattern.PATTERN_AI_MASTER, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                } else {
                    nwn = nwn.a(nwn2, WatermarkPattern.PATTERN_AI_MASTER, false, false, false, null, null, null, 0, 0.0d, 0.0d, 1918);
                }
                jsn2 = jsn.a(jsn4, null, nwn, null, null, null, null, null, null, null, null, v90, false, 7165);
            }
            this.f = jsn2;
        } else if (i2 == 2) {
            jsn jsn5 = this.f;
            if (jsn5 != null) {
                if (jsn == null || (nwn4 = jsn.b) == null) {
                    nwn3 = new nwn(WatermarkPattern.PATTERN_PRIVACY, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                } else {
                    nwn3 = nwn.a(nwn4, null, false, false, false, null, null, null, 0, 0.0d, 0.0d, 1919);
                }
                if (jsn == null || (c4i = jsn.f) == null) {
                    PrivacyWatermarkStyle privacyWatermarkStyle = PrivacyWatermarkStyle.REGISTER;
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    c4i = new c4i(privacyWatermarkStyle, context.getResources().getString(R$string.picture_editor_privacy_watermark_for_register), "");
                }
                jsn3 = jsn.a(jsn5, null, nwn3, null, null, null, c4i, null, null, null, null, null, false, 7133);
            }
            this.f = jsn3;
        }
    }

    @Override // com.oplus.aiunit.vision.py1
    public final void o(Function1<? super mp6, Unit> function1) {
        String str;
        v90 v90;
        WatermarkMasterStyle watermarkMasterStyle;
        Intrinsics.checkNotNullParameter(function1, "listener");
        kg8.c("WatermarkMasterVM", 3, f.INSTANCE);
        jsn jsn = null;
        if (bi8.e()) {
            StringBuilder sb = new StringBuilder("MasterStyleDebug:[addWatermark] styleData:");
            jsn jsn2 = this.f;
            if (jsn2 == null || (v90 = jsn2.k) == null || (watermarkMasterStyle = v90.d) == null) {
                str = null;
            } else {
                str = WatermarkMasterStyleKt.toJsonString(watermarkMasterStyle);
            }
            t58.c(sb, str, "WatermarkMasterVM", 3);
        }
        cwc<Bitmap> cwc = syn.n;
        jsn jsn3 = this.f;
        if (jsn3 != null) {
            jsn = jsn.a(jsn3, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
        z(syn.a.a(jsn, this.w, false), function1);
        this.E = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0(java.util.ArrayList r26, java.util.ArrayList r27, boolean r28, java.util.Map r29) {
        /*
        // Method dump skipped, instructions count: 928
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.o0(java.util.ArrayList, java.util.ArrayList, boolean, java.util.Map):void");
    }

    @Override // com.oplus.aiunit.vision.py1, com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        z86 z86;
        super.onCreate();
        xpa xpa = this.c;
        jsn jsn = null;
        if (xpa != null) {
            this.l = xpa.k("WatermarkMasterVM/UiBean", this.u0);
            this.m = xpa.j(null, "WatermarkMasterVM/PersonalizedDataTransfer");
            xpa.o("WatermarkMasterVM/StyleViewData", this.j0);
            xpa.o("WatermarkMasterVM/CameraAutoTest", this.r0);
            this.z = xpa.j(null, "WatermarkMasterVM/PrivacyWatermarkDataStatus");
            xpa.o("WatermarkMasterVM/ActionTopics", this.k0);
            xpa.o("WatermarkMasterVM/LoadRestrictStyleList", this.m0);
            xpa.o("WatermarkMasterVM/IsStyleInvalid", this.n0);
            xpa.o("WatermarkMasterVM/UpdateOperatorByStyleId", this.o0);
            xpa.o("WatermarkEditingVM/WatermarkLayoutLandscape", this.l0);
            this.n = xpa.j(null, "WatermarkMasterVM/RestrictWatermarkSeriesStyleId");
            this.o = xpa.j(null, "WatermarkMasterVM/CurrentSeriesId");
            this.B = xpa.j(null, "WatermarkMasterVM/AddWatermarkLoading");
            this.c0 = xpa.j(null, "WatermarkMasterVM/ShowHasselXpanStyle");
            this.A = xpa.j(null, "WatermarkMasterVM/UpdateXpanTitleVisibility");
            this.b0 = xpa.j(null, "WatermarkMasterVM/IsSendingData");
        }
        if (e0()) {
            Intent intent = new Intent();
            intent.setAction("com.oplus.ai.master.watermark.aidl");
            intent.setPackage("com.oplus.camera");
            this.d.bindService(intent, this.D, 1);
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new qvn(this, null), 2, null);
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d0(this, null), 2, null);
        }
        if (xpa != null) {
            z86 = (z86) han.b(xpa, "OperatingVM/ImagePack");
        } else {
            z86 = null;
        }
        if (z86 != null) {
            jsn = z86.b;
        }
        if (jsn != null) {
            s0(z86);
        } else if (xpa != null) {
            han.l(xpa, "OperatingVM/ImagePack", this.h0);
        }
        if (!h0()) {
            x(false);
        }
    }

    @Override // com.oplus.aiunit.vision.py1, com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.y = null;
        this.u.destroy();
        this.v.destroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "WatermarkMasterVM/UiBean", this.u0, this.l);
            han.p(xpa, "WatermarkMasterVM/PersonalizedDataTransfer", this.m);
            xpa.b("WatermarkMasterVM/StyleViewData", this.j0);
            xpa.b("WatermarkMasterVM/CameraAutoTest", this.r0);
            han.p(xpa, "WatermarkMasterVM/PrivacyWatermarkDataStatus", this.z);
            xpa.b("WatermarkMasterVM/ActionTopics", this.k0);
            xpa.b("WatermarkMasterVM/LoadRestrictStyleList", this.m0);
            xpa.b("WatermarkMasterVM/IsStyleInvalid", this.n0);
            xpa.b("WatermarkMasterVM/UpdateOperatorByStyleId", this.o0);
            xpa.b("WatermarkEditingVM/WatermarkLayoutLandscape", this.l0);
            han.p(xpa, "WatermarkMasterVM/RestrictWatermarkSeriesStyleId", this.n);
            han.p(xpa, "WatermarkMasterVM/CurrentSeriesId", this.o);
            han.p(xpa, "WatermarkMasterVM/AddWatermarkLoading", this.B);
            han.p(xpa, "WatermarkMasterVM/ShowHasselXpanStyle", this.c0);
            han.p(xpa, "WatermarkMasterVM/UpdateXpanTitleVisibility", this.A);
            han.p(xpa, "WatermarkMasterVM/IsSendingData", this.b0);
        }
        pon pon = this.G;
        if (pon != null) {
            pon.a();
        }
        if (e0()) {
            this.d.unbindService(this.D);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        p0(new jvn(this, this.O));
    }

    public final void p0(Function1<? super List<pzn>, Unit> function1) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = null;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa == null) {
            kg8.s("WatermarkMasterVM", 3, null, c0.INSTANCE, 4);
            function1.invoke(null);
            return;
        }
        try {
            if (this.y == null) {
                this.y = fqa.m4();
            }
            hqa hqa = this.y;
            if (hqa != null) {
                hqa.b(e0(), new b0(this, function1));
                Unit unit = Unit.INSTANCE;
            }
            AutoCloseableKt.closeFinally(fqa, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(fqa, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.util.List<com.oplus.aiunit.vision.pzn>] */
    public final List<pzn> q0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        LinkedHashMap linkedHashMap;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = th;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa == null) {
            kg8.l("WatermarkMasterVM", 3, "[loadRestrictStyleListViewDataSync] ability is null", th);
            return th;
        }
        CopyOnWriteArrayList<pzn> copyOnWriteArrayList = this.q;
        if (!copyOnWriteArrayList.isEmpty()) {
            kg8.G(3, "WatermarkMasterVM", "[loadRestrictStyleListViewDataSync] restrictStyleListViewData is already added!");
            return copyOnWriteArrayList;
        }
        try {
            if (this.y == null) {
                this.y = fqa.m4();
            }
            hqa hqa = this.y;
            if (hqa != null) {
                linkedHashMap = hqa.e(e0());
            } else {
                linkedHashMap = th;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (linkedHashMap != null) {
                if (rzi.c()) {
                    o0(arrayList, arrayList2, true, linkedHashMap);
                } else {
                    Set<WatermarkMasterStyle> keySet = linkedHashMap.keySet();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10));
                    for (WatermarkMasterStyle watermarkMasterStyle : keySet) {
                        arrayList3.add(watermarkMasterStyle.getStyleId());
                    }
                    arrayList2.addAll(CollectionsKt.toMutableList((Collection) arrayList3));
                }
            }
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(arrayList);
            this.r = true;
            ArrayList arrayList4 = this.s;
            arrayList4.clear();
            arrayList4.addAll(arrayList2);
            kg8.w("WatermarkMasterVM", 3, "[loadRestrictStyleListViewDataSync] dataListSize: " + arrayList.size());
            return arrayList;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void r0(jsn jsn) {
        WatermarkPattern watermarkPattern;
        boolean z2;
        if (jsn != null) {
            nwn nwn = jsn.b;
            if (nwn != null) {
                watermarkPattern = nwn.f7819a;
            } else {
                watermarkPattern = null;
            }
            if (watermarkPattern == WatermarkPattern.PATTERN_PRIVACY) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.i = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x02c4, code lost:
        if (r4 != 6) goto L_0x03cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x03b8, code lost:
        if (r2 != false) goto L_0x03cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x03cc, code lost:
        if (r2 != false) goto L_0x03cf;
     */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x03d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s0(com.oplus.aiunit.vision.z86 r36) {
        /*
        // Method dump skipped, instructions count: 1171
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.s0(com.oplus.aiunit.vision.z86):void");
    }

    public final void t0(String str, boolean z2, WatermarkMasterStyle watermarkMasterStyle, iqa iqa) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        String str2;
        boolean z3;
        String str3;
        String str4;
        int i2;
        boolean z4;
        WatermarkStyleOperatorImpl.a aVar;
        t90 t90;
        WatermarkMasterStyle watermarkMasterStyle2;
        WatermarkMasterStyle watermarkMasterStyle3;
        String str5;
        WatermarkMasterStyle q2;
        WatermarkMasterStyle q3;
        WatermarkMasterStyle q4;
        String str6;
        WatermarkMasterStyle q5;
        String str7;
        t90 t902;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = null;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa != null) {
            try {
                jsn jsn = this.g;
                if (jsn == null || (t902 = jsn.j) == null) {
                    str2 = null;
                } else {
                    str2 = t902.b;
                }
                boolean areEqual = Intrinsics.areEqual(str2, str);
                if (bi8.e()) {
                    kg8.b("WatermarkMasterVM", 3, "MasterStyleDebug:[prepareAddWatermark] styleId: " + str + ", isSameToOriginalId: " + areEqual + ", forceUseUserConfig: " + z2 + ", hasStyleBeenOperated:" + fqa.T0(str));
                }
                if (watermarkMasterStyle != null) {
                    str3 = "MasterStyleDebug:[prepareAddWatermark] changeResourceNetUrlToFilePath StyleData:";
                    str4 = "WatermarkMasterVM";
                    i2 = 3;
                    z3 = areEqual;
                    z4 = watermarkMasterStyle.isStyleAvailable(bq4.e("is_oppo_brand", false, 6), tol.b, tol.c, tol.f, bq4.e("feature_is_support_lumo_watermark", false, 6));
                } else {
                    str4 = "WatermarkMasterVM";
                    z3 = areEqual;
                    str3 = "MasterStyleDebug:[prepareAddWatermark] changeResourceNetUrlToFilePath StyleData:";
                    i2 = 3;
                    z4 = true;
                }
                if ((z3 || fqa.T0(str)) && !z2 && z4) {
                    u0(iqa, str);
                } else {
                    if (bi8.e()) {
                        StringBuilder sb = new StringBuilder("MasterStyleDebug:[prepareAddWatermark] defaultStyleData:");
                        if (watermarkMasterStyle != null) {
                            str7 = WatermarkMasterStyleKt.toJsonString(watermarkMasterStyle);
                        } else {
                            str7 = null;
                        }
                        sb.append(str7);
                        kg8.b(str4, i2, sb.toString());
                    }
                    if (iqa != null) {
                        aVar = iqa.edit();
                    } else {
                        aVar = null;
                    }
                    WatermarkStyleDataProcessor.g(watermarkMasterStyle, iqa, aVar, e0());
                    if (bi8.e()) {
                        StringBuilder sb2 = new StringBuilder("MasterStyleDebug:[prepareAddWatermark] mergedStyleData:");
                        if (iqa == null || (q5 = iqa.q()) == null) {
                            str6 = null;
                        } else {
                            str6 = WatermarkMasterStyleKt.toJsonString(q5);
                        }
                        sb2.append(str6);
                        kg8.b(str4, i2, sb2.toString());
                    }
                    if (iqa == null || (q4 = iqa.q()) == null) {
                        t90 = null;
                    } else {
                        t90 = q4.exportExtInfo();
                    }
                    if (iqa != null) {
                        watermarkMasterStyle2 = iqa.q();
                    } else {
                        watermarkMasterStyle2 = null;
                    }
                    WatermarkStyleDataProcessor.b(iqa, t90, k0(watermarkMasterStyle2));
                    jsn jsn2 = this.f;
                    if (iqa != null) {
                        iqa.h(jsn2);
                    }
                    if (iqa != null) {
                        watermarkMasterStyle3 = iqa.q();
                    } else {
                        watermarkMasterStyle3 = null;
                    }
                    boolean k02 = k0(watermarkMasterStyle3);
                    if (iqa != null) {
                        iqa.i(k02);
                    }
                    C0(iqa, str, false);
                    if (!(iqa == null || (q3 = iqa.q()) == null)) {
                        WatermarkMasterStyle.updateStyleDefaultGreeting$default(q3, false, 1, null);
                    }
                    if (bi8.e()) {
                        StringBuilder sb3 = new StringBuilder(str3);
                        if (iqa == null || (q2 = iqa.q()) == null) {
                            str5 = null;
                        } else {
                            str5 = WatermarkMasterStyleKt.toJsonString(q2);
                        }
                        sb3.append(str5);
                        kg8.b(str4, i2, sb3.toString());
                    }
                    u0(iqa, str);
                }
                fqa.D8(str);
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(fqa, th);
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:134:0x00a3 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00da, code lost:
        if (r4 != true) goto L_0x00dd;
     */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u0(com.oplus.aiunit.vision.iqa r18, java.lang.String r19) {
        /*
        // Method dump skipped, instructions count: 437
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.u0(com.oplus.aiunit.vision.iqa, java.lang.String):void");
    }

    public final void v() {
        WatermarkPattern watermarkPattern;
        nwn nwn;
        jsn jsn = this.f;
        if (jsn == null || (nwn = jsn.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_PRIVACY;
        if (watermarkPattern != watermarkPattern2 && h0()) {
            n0(watermarkPattern2, this.i, null);
            o(new e(this));
        }
    }

    public final jsn v0(iqa iqa) {
        String str;
        WatermarkMasterStyle watermarkMasterStyle;
        String str2;
        JSONObject jSONObject;
        String string = this.d.getString(R$string.picture_editor_text_watermark_location);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = null;
        if (i0()) {
            str = s9c.a();
        } else {
            str = bq4.i("camera_watermark_preview_market_name", null);
            if (str == null) {
                str = Build.MODEL;
            }
        }
        if (iqa != null) {
            iqa.d(str);
        }
        if (iqa != null) {
            watermarkMasterStyle = iqa.q();
        } else {
            watermarkMasterStyle = null;
        }
        if (watermarkMasterStyle != null) {
            str2 = watermarkMasterStyle.getStyleId();
        } else {
            str2 = null;
        }
        if (watermarkMasterStyle != null) {
            jSONObject = watermarkMasterStyle.toJsonObject();
        } else {
            jSONObject = null;
        }
        v90 v90 = new v90(str2, jSONObject, watermarkMasterStyle, (RectF) null, (RectF) null, (RectF) null, 113);
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return new jsn(null, new nwn(WatermarkPattern.PATTERN_AI_MASTER, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 2046), null, null, new opn((String) null, str, string, uam.t(System.currentTimeMillis(), context), new pjk("67", "67", "2.6", "0.005", "500"), (double[]) null, 97), null, null, null, v90, false, 7149);
    }

    public final ItemStatus w(String str, List<f3j> list) {
        Object obj;
        boolean z2;
        if (list == null) {
            list = J(str);
        }
        if (list.isEmpty()) {
            return ItemStatus.DEFAULT;
        }
        ItemStatus itemStatus = ItemStatus.DEFAULT;
        List<f3j> k2 = h2j.f4894a.k(RestrictWatermarkResourceType.ICON_IMAGE, RestrictWatermarkResourceType.FONT, RestrictWatermarkResourceType.BACKGROUND_IMAGE, RestrictWatermarkResourceType.SMALL_THUMBNAIL, RestrictWatermarkResourceType.LARGE_THUMBNAIL, RestrictWatermarkResourceType.CAMERA_THUMBNAIL, RestrictWatermarkResourceType.REVIEW_IMAGE, RestrictWatermarkResourceType.BUTTON_FONT, RestrictWatermarkResourceType.TRANS_FILE);
        String str2 = "";
        for (f3j f3j : list) {
            str2 = str2 + '[' + f3j + ']';
            Iterator<T> it = k2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                f3j f3j2 = (f3j) obj;
                boolean z3 = false;
                if (Intrinsics.areEqual(f3j2.f3952a, f3j.f3952a) && Intrinsics.areEqual(f3j2.e, f3j.e)) {
                    if (f3j2.f.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = true;
                        continue;
                    } else {
                        continue;
                    }
                }
                if (z3) {
                    break;
                }
            }
            if (((f3j) obj) == null) {
                StringBuilder a2 = yxh.a("[checkMaterialDownloadedStatus] is entity not find, styleId: ", str, ", resName: ");
                a2.append(f3j.b);
                a2.append(" resUrl:");
                a2.append(f3j.d);
                a2.append(" filePath:");
                t58.c(a2, f3j.f, "WatermarkMasterVM", 3);
                itemStatus = ItemStatus.READY_LOAD;
            }
        }
        if (bi8.H()) {
            kg8.b("WatermarkMasterVM", 3, k03.b("[checkMaterialDownloadedStatus] styleId: ", str, ", entityList: ", str2));
        }
        if (itemStatus != ItemStatus.READY_LOAD || !this.t.b(str)) {
            return itemStatus;
        }
        return ItemStatus.LOADING;
    }

    public final void x(boolean z2) {
        pun pun;
        boolean z3;
        nwn nwn;
        xpa xpa = this.c;
        if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
            pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        }
        boolean z4 = true;
        if (z2) {
            pun.b = !g0();
            return;
        }
        jsn jsn = this.f;
        if (jsn == null || (nwn = jsn.b) == null || !nwn.c) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3 || g0()) {
            z4 = false;
        }
        pun.b = z4;
        if (z4) {
            pun.b(WatermarkMasterUiBeanId.CHECK_PRIVACY_AUTHORIZE);
            k8i<pun> k8i = this.l;
            if (k8i != null) {
                k8i.a(pun);
                return;
            }
            return;
        }
        y(null);
    }

    public final List x0(String str, Map map, List list) {
        ArrayList arrayList;
        Object obj;
        boolean z2;
        ArrayList arrayList2 = new ArrayList();
        Object obj2 = null;
        for (Object obj3 : list) {
            f3j f3j = (f3j) obj3;
            boolean z3 = true;
            if (f3j.c == RestrictWatermarkResourceType.FONT.getValue()) {
                ArrayList arrayList3 = this.U;
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Pair pair = (Pair) obj;
                    String str2 = f3j.e;
                    if ((!(!StringsKt.isBlank(str2)) || !Intrinsics.areEqual(((f3j) pair.getFirst()).e, str2)) && !Intrinsics.areEqual(((f3j) pair.getFirst()).f3952a, f3j.f3952a) && !Intrinsics.areEqual(((f3j) pair.getFirst()).d, f3j.d)) {
                        z2 = false;
                        continue;
                    } else {
                        z2 = true;
                        continue;
                    }
                    if (z2) {
                        break;
                    }
                }
                Pair pair2 = (Pair) obj;
                if (pair2 == null) {
                    arrayList3.add(new Pair(f3j, str));
                    if (map != null) {
                        ArrayList arrayList4 = (ArrayList) map.put(str, new ArrayList());
                    }
                } else {
                    obj2 = pair2.getSecond();
                    z3 = false;
                }
            }
            if (z3) {
                arrayList2.add(obj3);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        if (!(obj2 == null || !mutableList.isEmpty() || map == null || (arrayList = (ArrayList) map.get(obj2)) == null)) {
            arrayList.add(str);
        }
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public final void y(Pair<? extends con, String> pair) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z2;
        boolean z3;
        k kVar = new k(pair, this);
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(fqa.class);
        } else {
            autoCloseable = th;
        }
        fqa fqa = (fqa) autoCloseable;
        if (fqa != null) {
            try {
                hqa hqa = this.y;
                if (hqa == null) {
                    hqa = fqa.m4();
                }
                if (e0() || rzi.c()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean e02 = e0();
                boolean e2 = bq4.e("is_oppo_brand", false, 6);
                boolean i02 = i0();
                boolean e3 = bq4.e("is_oneplus_brand", false, 6);
                if (!bq4.e("is_region_cn", false, 6)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hqa.c(e02, e2, i02, e3, z3, z2, bq4.e("feature_is_support_lumo_watermark", false, 6), new sun(this, kVar));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(fqa, th);
                }
            }
        }
    }

    public final void y0() {
        boolean z2;
        jsn jsn;
        jsn jsn2;
        jsn jsn3;
        cee cee;
        yde yde;
        kg8.c("WatermarkMasterVM", 5, i0.INSTANCE);
        jsn jsn4 = this.f;
        boolean z3 = false;
        if (jsn4 == null || !jsn4.i()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            this.f9810a.b.z();
            r0(this.f);
            jsn jsn5 = this.f;
            if (jsn5 != null) {
                jsn = jsn.a(jsn5, null, null, null, null, null, null, null, null, null, null, null, false, 7161);
            } else {
                jsn = null;
            }
            this.f = jsn;
            svn svn = new svn(this);
            kg8.c("WatermarkVM", 3, tvn.INSTANCE);
            A(true);
            jsn jsn6 = this.f;
            if (jsn6 != null) {
                jsn2 = jsn.a(jsn6, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            } else {
                jsn2 = null;
            }
            syn syn = new syn(Const.CMD_WATERMARK_ADD, jsn2, this.w, null, false, 40);
            xpa xpa = this.c;
            if (!(xpa == null || (cee = (cee) han.b(xpa, "OperatingVM/Record")) == null || (yde = cee.f2759a) == null)) {
                String e2 = yde.e();
                AvEffect.k0.f14113a.getClass();
                if (Intrinsics.areEqual(e2, AvEffect.k0.b) && yde.d().isEmpty()) {
                    z3 = true;
                }
            }
            z(syn, svn);
            if (!this.E || z3) {
                jsn jsn7 = this.f;
                if (jsn7 != null) {
                    jsn3 = jsn.a(jsn7, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
                } else {
                    jsn3 = new jsn(null, null, null, null, null, null, null, null, null, false, 8191);
                }
                E0(jsn3);
            } else {
                k3c.a(new StringBuilder("[refreshNonWatermarkUI] withoutWatermarkBitmap is null or hasEmitWatermarkRecord="), this.E, "WatermarkVM", null);
            }
            this.E = true;
        }
    }

    public final void z(syn syn, Function1<? super mp6, Unit> function1) {
        WatermarkPattern watermarkPattern;
        pun pun;
        v90 v90;
        nwn nwn;
        A(false);
        jsn jsn = syn.k;
        String str = null;
        if (jsn == null || (nwn = jsn.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        kg8.b("WatermarkVM", 3, "[emitRecordInner] pattern:" + watermarkPattern);
        s96.g(this, syn, null, false, new l(this, function1), 6);
        E0(this.f);
        xpa xpa = this.c;
        if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
            pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        }
        pun.b(WatermarkMasterUiBeanId.CHANGE_SERIES_TITLE_VISIBILITY);
        jsn jsn2 = this.f;
        if (!(jsn2 == null || (v90 = jsn2.k) == null)) {
            str = v90.b;
        }
        pun.o = str;
        k8i<pun> k8i = this.l;
        if (k8i != null) {
            k8i.a(pun);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List, T] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z0(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            java.util.ArrayList r1 = r3.J(r4)
            r0.element = r1
            com.oplus.gallery.business_lib.template.editor.data.ItemStatus r1 = r3.w(r4, r1)
            com.oplus.gallery.business_lib.template.editor.data.ItemStatus r2 = com.oplus.gallery.business_lib.template.editor.data.ItemStatus.DEFAULT
            if (r1 != r2) goto L_0x0017
            r3.F0(r4, r2)
            return
        L_0x0017:
            T r1 = r0.element
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            java.util.List r1 = r3.x0(r4, r2, r1)
            r0.element = r1
            com.oplus.aiunit.vision.zvn r1 = new com.oplus.aiunit.vision.zvn
            r1.<init>(r3, r0, r5, r4)
            com.oplus.aiunit.vision.awn r4 = new com.oplus.aiunit.vision.awn
            r4.<init>(r5, r3)
            com.oplus.aiunit.vision.pgc r5 = r3.u
            android.app.Application r3 = r3.d
            r5.a(r3, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.z0(java.lang.String, boolean):void");
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<z86, Unit> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(g gVar) {
            super(1);
            this.this$0 = gVar;
        }

        public final void invoke(z86 z86) {
            Intrinsics.checkNotNullParameter(z86, "it");
            if (z86.b != null) {
                g gVar = this.this$0;
                int i = g.v0;
                gVar.s0(z86);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z86 z86) {
            invoke(z86);
            return Unit.INSTANCE;
        }
    }
}
