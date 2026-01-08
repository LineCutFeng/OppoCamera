package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.wp4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.EffectRequestType;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordType;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,1211:1\n29#2:1212\n29#2:1227\n81#3:1213\n81#3:1228\n46#4,3:1214\n46#4,3:1229\n46#4,3:1232\n46#4,3:1235\n46#4,3:1238\n46#4,3:1241\n46#4,3:1244\n46#4,3:1247\n46#4,3:1250\n46#4,3:1253\n46#4,3:1256\n46#4,3:1259\n46#4,3:1262\n45#4,4:1265\n45#4,4:1269\n46#4,3:1282\n46#4,3:1294\n46#4,3:1310\n46#4,3:1313\n46#4,3:1318\n46#4,3:1321\n46#4,3:1326\n46#4,3:1329\n46#4,3:1341\n46#4,3:1353\n46#4,3:1356\n46#4,3:1359\n46#4,3:1362\n46#4,3:1365\n45#4,4:1368\n46#4,3:1372\n46#4,3:1375\n46#4,3:1378\n46#4,3:1381\n46#4,3:1384\n46#4,3:1387\n46#4,3:1390\n46#4,3:1393\n46#4,3:1396\n46#4,3:1399\n46#4,3:1402\n46#4,3:1405\n46#4,3:1408\n46#4,3:1411\n46#4,3:1414\n46#4,3:1417\n46#4,3:1420\n46#4,3:1423\n46#4,3:1426\n46#4,3:1429\n46#4,3:1432\n1#5:1217\n526#6:1218\n511#6,6:1219\n526#6:1273\n511#6,6:1274\n526#6:1285\n511#6,6:1286\n526#6:1301\n511#6,6:1302\n526#6:1333\n511#6,6:1334\n215#7,2:1225\n215#7,2:1280\n215#7,2:1292\n215#7,2:1308\n1855#8,2:1297\n1855#8,2:1299\n1855#8,2:1316\n1855#8,2:1324\n1855#8:1332\n1856#8:1340\n87#9,9:1344\n68#9,6:1435\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy\n*L\n113#1:1212\n239#1:1227\n113#1:1213\n239#1:1228\n160#1:1214,3\n260#1:1229,3\n261#1:1232,3\n278#1:1235,3\n294#1:1238,3\n295#1:1241,3\n296#1:1244,3\n308#1:1247,3\n309#1:1250,3\n310#1:1253,3\n320#1:1256,3\n341#1:1259,3\n365#1:1262,3\n389#1:1265,4\n390#1:1269,4\n414#1:1282,3\n447#1:1294,3\n518#1:1310,3\n519#1:1313,3\n541#1:1318,3\n542#1:1321,3\n583#1:1326,3\n611#1:1329,3\n747#1:1341,3\n797#1:1353,3\n798#1:1356,3\n799#1:1359,3\n800#1:1362,3\n828#1:1365,3\n829#1:1368,4\n868#1:1372,3\n869#1:1375,3\n870#1:1378,3\n885#1:1381,3\n886#1:1384,3\n887#1:1387,3\n888#1:1390,3\n905#1:1393,3\n927#1:1396,3\n937#1:1399,3\n965#1:1402,3\n984#1:1405,3\n994#1:1408,3\n1003#1:1411,3\n1008#1:1414,3\n1017#1:1417,3\n1035#1:1420,3\n1047#1:1423,3\n1058#1:1426,3\n1067#1:1429,3\n1074#1:1432,3\n190#1:1218\n190#1:1219,6\n392#1:1273\n392#1:1274,6\n420#1:1285\n420#1:1286,6\n489#1:1301\n489#1:1302,6\n690#1:1333\n690#1:1334,6\n190#1:1225,2\n392#1:1280,2\n420#1:1292,2\n489#1:1308,2\n457#1:1297,2\n468#1:1299,2\n528#1:1316,2\n569#1:1324,2\n679#1:1332\n679#1:1340\n750#1:1344,9\n1147#1:1435,6\n*E\n"})
/* loaded from: classes10.dex */
public final class a0k {

    /* renamed from: a  reason: collision with root package name */
    public final Application f1742a;
    public c9a b;
    public IAvAsset c;
    public a4a d;
    public ook e;
    public final cik f = new cik();
    public final LinkedHashMap<yde, d4a> g = new LinkedHashMap<>(0);
    public List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> h;

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1743a;

        static {
            int[] iArr = new int[HdrImageType.values().length];
            try {
                iArr[HdrImageType.LHDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HdrImageType.UHDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1743a = iArr;
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ yde $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yde yde) {
            super(0);
            this.$record = yde;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addSingleEffect: effectName " + this.$record.e() + " no found.";
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$1$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$1$1\n*L\n697#1:1212,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ yde $it;
        final /* synthetic */ a0k this$0;

        /* compiled from: SessionProxy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;
            final /* synthetic */ Object $value;
            final /* synthetic */ a0k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a0k a0k, String str, Object obj) {
                super(0);
                this.this$0 = a0k;
                this.$key = str;
                this.$value = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "addMultiEffects.modify:  " + a0k.a(this.this$0, this.$key, this.$value);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(yde yde, a0k a0k) {
            super(1);
            this.$it = yde;
            this.this$0 = a0k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$modifyEffect");
            yde yde = this.$it;
            Map<String, Object> a2 = yde.a(this.this$0.p(yde.e()));
            a0k a0k = this.this$0;
            for (Map.Entry<String, Object> entry : a2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                kg8.c("SessionProxy", 5, new a(a0k, key, value));
                e4a.a(value, key);
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$2\n*L\n705#1:1212,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ yde $it;
        final /* synthetic */ a0k this$0;

        /* compiled from: SessionProxy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;
            final /* synthetic */ Object $value;
            final /* synthetic */ a0k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a0k a0k, String str, Object obj) {
                super(0);
                this.this$0 = a0k;
                this.$key = str;
                this.$value = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "addMultiEffects: " + a0k.a(this.this$0, this.$key, this.$value);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(yde yde, a0k a0k) {
            super(1);
            this.$it = yde;
            this.this$0 = a0k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$addEffect");
            yde yde = this.$it;
            Map<String, Object> a2 = yde.a(this.this$0.p(yde.e()));
            a0k a0k = this.this$0;
            for (Map.Entry<String, Object> entry : a2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                kg8.c("SessionProxy", 5, new a(a0k, key, value));
                e4a.a(value, key);
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $insertIndex;
        final /* synthetic */ yde $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(yde yde, Ref.IntRef intRef) {
            super(0);
            this.$it = yde;
            this.$insertIndex = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addMultiEffects: it.effectName= " + this.$it.e() + ", index = " + this.$insertIndex.element;
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$4\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addMultiEffects$1$effectUsage$4\n*L\n714#1:1212,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ yde $it;
        final /* synthetic */ a0k this$0;

        /* compiled from: SessionProxy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;
            final /* synthetic */ Object $value;
            final /* synthetic */ a0k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a0k a0k, String str, Object obj) {
                super(0);
                this.this$0 = a0k;
                this.$key = str;
                this.$value = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "inertMultiEffects: " + a0k.a(this.this$0, this.$key, this.$value);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(yde yde, a0k a0k) {
            super(1);
            this.$it = yde;
            this.this$0 = a0k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$addEffect");
            yde yde = this.$it;
            Map<String, Object> a2 = yde.a(this.this$0.p(yde.e()));
            a0k a0k = this.this$0;
            for (Map.Entry<String, Object> entry : a2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                kg8.c("SessionProxy", 5, new a(a0k, key, value));
                e4a.a(value, key);
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $effectUsage;
        final /* synthetic */ int $index;
        final /* synthetic */ yde $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(yde yde, d4a d4a, int i) {
            super(0);
            this.$record = yde;
            this.$effectUsage = d4a;
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addSingleEffect: record = " + this.$record + " effectUsage: " + this.$effectUsage + ", index = " + this.$index;
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ yde $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(yde yde) {
            super(0);
            this.$record = yde;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addSingleEffect: effectName " + this.$record.e() + " no found.";
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addSingleEffect$effectUsageScope$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n766#2:1212\n857#2,2:1213\n1855#2:1215\n1856#2:1218\n215#3,2:1216\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addSingleEffect$effectUsageScope$1\n*L\n641#1:1212\n641#1:1213,2\n641#1:1215\n641#1:1218\n642#1:1216,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ yde $record;
        final /* synthetic */ a0k this$0;

        /* compiled from: SessionProxy.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;
            final /* synthetic */ Object $value;
            final /* synthetic */ a0k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a0k a0k, String str, Object obj) {
                super(0);
                this.this$0 = a0k;
                this.$key = str;
                this.$value = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "addSingleEffect: setArg " + a0k.a(this.this$0, this.$key, this.$value);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(yde yde, a0k a0k) {
            super(1);
            this.$record = yde;
            this.this$0 = a0k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$null");
            yde yde = this.$record;
            ArrayList<yde> arrayList = new ArrayList();
            for (Object obj : this.$record.m()) {
                if (Intrinsics.areEqual(((yde) obj).e(), yde.e())) {
                    arrayList.add(obj);
                }
            }
            a0k a0k = this.this$0;
            yde yde2 = this.$record;
            for (yde yde3 : arrayList) {
                for (Map.Entry<String, Object> entry : yde3.a(a0k.p(yde2.e())).entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    kg8.c("SessionProxy", 3, new a(a0k, key, value));
                    e4a.a(value, key);
                }
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$batchAddEffect$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,1211:1\n1#2:1212\n1864#3,2:1213\n1866#3:1224\n87#4,9:1215\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$batchAddEffect$1\n*L\n545#1:1213,2\n545#1:1224\n549#1:1215,9\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<b4a, Unit> {
        final /* synthetic */ List<yde> $recordList;
        final /* synthetic */ boolean $render;
        final /* synthetic */ c9a $session;
        final /* synthetic */ IAvSink $sink;
        final /* synthetic */ a0k this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(IAvSink iAvSink, List<? extends yde> list, c9a c9a, a0k a0k, boolean z) {
            super(1);
            this.$sink = iAvSink;
            this.$recordList = list;
            this.$session = c9a;
            this.this$0 = a0k;
            this.$render = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
            invoke(b4a);
            return Unit.INSTANCE;
        }

        public final void invoke(b4a b4a) {
            boolean z;
            Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
            IAvSink iAvSink = this.$sink;
            if (iAvSink != null) {
                this.$session.X().f12982a.b(iAvSink.c(), iAvSink);
            }
            List<yde> list = this.$recordList;
            a0k a0k = this.this$0;
            boolean z2 = this.$render;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                yde yde = (yde) obj;
                boolean z3 = true;
                boolean z4 = i == list.size() - 1;
                Set<Map.Entry<yde, d4a>> entrySet = a0k.g.entrySet();
                Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
                for (Map.Entry entry : CollectionsKt.reversed(entrySet)) {
                    Intrinsics.checkNotNull(entry);
                    if (yde.j() && !((yde) entry.getKey()).j()) {
                        break;
                    }
                    if (!Intrinsics.areEqual(yde.e(), ((yde) entry.getKey()).e()) || !((yde) entry.getKey()).i()) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                entry = null;
                if (entry != null) {
                    yde yde2 = (yde) entry.getKey();
                    if (!z4 || !z2) {
                        z3 = false;
                    }
                    Intrinsics.checkNotNull(yde2);
                    a0k.C(a0k, yde2, yde, z3, 8);
                } else {
                    a0k.e(yde, true, z4 && z2);
                }
                i = i2;
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $usage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(d4a d4a) {
            super(0);
            this.$usage = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelEffect] cancel effect:" + this.$usage.c().b();
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[insertSingleEffect]: index is invalid, unable to insert into this position.";
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Object $data;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Object obj) {
            super(0);
            this.$data = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isUltraHdrImage] parse failed. data.class:" + Reflection.getOrCreateKotlinClass(this.$data.getClass());
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $usage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(d4a d4a) {
            super(0);
            this.$usage = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeAndCallback: usage = " + this.$usage + ", exist.";
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeEffect: is not iamge record.";
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ yde $record;
        final /* synthetic */ boolean $render;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(yde yde, boolean z) {
            super(0);
            this.$record = yde;
            this.$render = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeEffect: isModifiable = " + this.$record.i() + " render = " + this.$render;
        }
    }

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$removeEffect$2$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1211:1\n1855#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$removeEffect$2$3\n*L\n462#1:1212,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function1<a0k, Unit> {
        final /* synthetic */ b4a $editor;
        final /* synthetic */ a4a $it;
        final /* synthetic */ yde $record;
        final /* synthetic */ boolean $removeCache;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(yde yde, b4a b4a, a4a a4a, boolean z) {
            super(1);
            this.$record = yde;
            this.$editor = b4a;
            this.$it = a4a;
            this.$removeCache = z;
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
            b4a b4a = this.$editor;
            a4a a4a = this.$it;
            boolean z = this.$removeCache;
            for (yde yde : CollectionsKt.reversed(this.$record.m())) {
                a0k.J(yde, b4a, a4a, z, true);
            }
        }
    }

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ yde $record;
        final /* synthetic */ d4a $usage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(yde yde, d4a d4a) {
            super(0);
            this.$record = yde;
            this.$usage = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeSingleEffect: record = " + this.$record + ", usage = " + this.$usage;
        }
    }

    public a0k(EditingVM editingVM, Application application) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(application, "application");
        this.f1742a = application;
    }

    public static boolean C(a0k a0k, yde yde, yde yde2, boolean z, int i2) {
        boolean z2;
        bh1 bh1;
        boolean z3;
        boolean z4;
        boolean z5;
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a0k.getClass();
        Intrinsics.checkNotNullParameter(yde, "oldRecord");
        Intrinsics.checkNotNullParameter(yde2, "newRecord");
        if (yde2.g() != RecordType.IMAGE) {
            kg8.c("SessionProxy", 3, k0k.INSTANCE);
        } else {
            kg8.c("SessionProxy", 3, new l0k(z, yde, yde2));
            c9a c9a = a0k.b;
            d4a d4a = null;
            if (c9a != null) {
                bh1 = c9a.a();
            } else {
                bh1 = null;
            }
            if (bh1 == null) {
                kg8.K("SessionProxy", "getOrLog: modifyEffect is null.", null);
                bh1 = null;
            }
            if (bh1 != null) {
                LinkedHashMap<yde, d4a> linkedHashMap = a0k.g;
                Set<Map.Entry<yde, d4a>> entrySet = linkedHashMap.entrySet();
                Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
                for (Map.Entry entry : CollectionsKt.reversed(entrySet)) {
                    Intrinsics.checkNotNull(entry);
                    if (!yde2.j() || ((yde) entry.getKey()).j() || !z2) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        break;
                    }
                    if (!Intrinsics.areEqual(yde2.e(), ((yde) entry.getKey()).e()) || !((yde) entry.getKey()).i()) {
                        z5 = false;
                        continue;
                    } else {
                        z5 = true;
                        continue;
                    }
                    if (z5) {
                        break;
                    }
                }
                entry = null;
                if (entry != null) {
                    d4a = (d4a) entry.getValue();
                }
                if (d4a != null) {
                    Intrinsics.checkNotNullParameter(d4a, "effectUsage");
                    if (a0k.q(d4a) >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        b4a.a.d(bh1, d4a, z, new m0k(yde2, a0k), 2);
                        linkedHashMap.put(yde2, d4a);
                        if (!Intrinsics.areEqual(yde2, yde)) {
                            linkedHashMap.remove(yde);
                        }
                        ook ook = a0k.e;
                        if (ook == null) {
                            return true;
                        }
                        fa6.invokeSuspend$lambda$0((EditingVM) ook.f8142a, d4a, yde2, d4a.b(), EffectRequestType.MODIFY);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void H(a0k a0k, yde yde, boolean z, boolean z2, int i2) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        a0k.G(yde, z, z2, false);
    }

    public static boolean I(a0k a0k, yde yde) {
        bh1 bh1;
        a4a a4a;
        LinkedHashMap<yde, d4a> linkedHashMap;
        d4a remove;
        a0k.getClass();
        Intrinsics.checkNotNullParameter(yde, "record");
        if (yde.g() != RecordType.IMAGE) {
            kg8.c("SessionProxy", 3, o0k.INSTANCE);
        } else {
            c9a c9a = a0k.b;
            bh1 bh12 = null;
            if (c9a != null) {
                bh1 = c9a.a();
            } else {
                bh1 = null;
            }
            if (bh1 == null) {
                kg8.K("SessionProxy", "getOrLog: removeEffectDirectly is null.", null);
            } else {
                bh12 = bh1;
            }
            if (!(bh12 == null || (a4a = a0k.d) == null || (remove = (linkedHashMap = a0k.g).remove(yde)) == null)) {
                kg8.c("SessionProxy", 5, new p0k(yde, remove));
                Intrinsics.checkNotNull(remove);
                a0k.F(bh12, a4a, remove, yde, false, false);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<yde, d4a> entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), remove)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    linkedHashMap.remove(entry2.getKey());
                }
                return true;
            }
        }
        return false;
    }

    public static void L(a0k a0k, Function1 function1) {
        bh1 a2;
        a0k.getClass();
        Intrinsics.checkNotNullParameter("", "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "function");
        c9a c9a = a0k.b;
        if (c9a != null && (a2 = c9a.a()) != null) {
            a2.a1("", new q0k(function1, a0k));
        }
    }

    public static final String a(a0k a0k, String str, Object obj) {
        a0k.getClass();
        if (!bi8.t() && (Intrinsics.areEqual(str, Const.KEY_WATERMARK_PARAMS_INFO) || Intrinsics.areEqual(str, Const.KEY_WATERMARK_CONTENT_INFO))) {
            return "key = , value = ";
        }
        return "key = " + str + ", value = " + obj;
    }

    public static /* synthetic */ void f(a0k a0k, yde yde, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        a0k.e(yde, false, z);
    }

    public static void l(a0k a0k, List list, IAvSink iAvSink, boolean z, int i2) {
        String str;
        if ((i2 & 4) != 0) {
            iAvSink = null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        a0k.getClass();
        Intrinsics.checkNotNullParameter(list, "recordList");
        c9a c9a = a0k.b;
        if (c9a != null) {
            bh1 a2 = c9a.a();
            if (a2 == null) {
                kg8.K("SessionProxy", "getOrLog: batchRemoveEffect is null.", null);
                a2 = null;
            }
            if (a2 != null) {
                if (z) {
                    if (iAvSink == null || (str = iAvSink.b()) == null) {
                        str = "";
                    }
                    a2.a1(str, new f0k(iAvSink, list, c9a, a0k, false));
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    H(a0k, (yde) it.next(), false, false, 8);
                }
            }
        }
    }

    public final boolean A() {
        if (!h01.c()) {
            kg8.b("SessionProxy", 5, "[isUltraHdrImage] unsupported UralHdr, must at least android u");
            return false;
        }
        Object t = t(MetadataType.EXTENDED, "ultra.hdr.info");
        if (t == null) {
            return false;
        }
        if (t instanceof Pair) {
            Pair pair = (Pair) t;
            if ((pair.getFirst() instanceof Bitmap) && (pair.getSecond() instanceof UltraHdrInfo)) {
                return true;
            }
        }
        kg8.s("SessionProxy", 3, null, new m(t), 4);
        return false;
    }

    public final boolean B(long j2) {
        long w = w();
        if (w == -1 || (w & j2) != j2) {
            return false;
        }
        return true;
    }

    public final Triple<Integer, yde, d4a> D(Function1<? super Map.Entry<? extends yde, ? extends d4a>, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "predicate");
        LinkedHashMap<yde, d4a> linkedHashMap = this.g;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<yde, d4a> entry : linkedHashMap.entrySet()) {
            if (function1.invoke(entry).booleanValue()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            int q2 = q((d4a) entry2.getValue());
            if (q2 >= 0) {
                return new Triple<>(Integer.valueOf(q2), entry2.getKey(), entry2.getValue());
            }
        }
        return new Triple<>(-1, null, null);
    }

    public final void E(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "abandonedRecords");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.g.remove((yde) it.next());
        }
    }

    public final void F(b4a b4a, a4a a4a, d4a d4a, yde yde, boolean z, boolean z2) {
        if (b4a.m(a4a, d4a) >= 0) {
            kg8.c("SessionProxy", 3, new n(d4a));
            int e2 = b4a.a.e(b4a, a4a, d4a, z, z2, 8);
            ook ook = this.e;
            if (ook != null) {
                fa6.invokeSuspend$lambda$0((EditingVM) ook.f8142a, d4a, yde, e2, EffectRequestType.REMOVE);
            }
        }
    }

    @WorkerThread
    public final boolean G(yde yde, boolean z, boolean z2, boolean z3) {
        bh1 bh1;
        a4a a4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        if (yde.g() != RecordType.IMAGE) {
            kg8.c("SessionProxy", 3, o.INSTANCE);
            return false;
        }
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: removeEffect is null.", null);
            bh1 = null;
        }
        if (bh1 == null || (a4a = this.d) == null) {
            return false;
        }
        kg8.c("SessionProxy", 0, new p(yde, z2));
        if (yde.i()) {
            J(yde, bh1, a4a, z, z2);
        } else if (!z2) {
            for (yde yde2 : CollectionsKt.reversed(yde.m())) {
                J(yde2, bh1, a4a, z, false);
            }
        } else if (z3) {
            for (yde yde3 : CollectionsKt.reversed(yde.m())) {
                J(yde3, bh1, a4a, z, true);
            }
        } else {
            L(this, new q(yde, bh1, a4a, z));
        }
        return true;
    }

    public final void J(yde yde, b4a b4a, a4a a4a, boolean z, boolean z2) {
        LinkedHashMap<yde, d4a> linkedHashMap = this.g;
        d4a remove = linkedHashMap.remove(yde);
        if (remove != null) {
            kg8.c("SessionProxy", 5, new r(yde, remove));
            F(b4a, a4a, remove, yde, z, z2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<yde, d4a> entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), remove)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                linkedHashMap.remove(entry2.getKey());
            }
        }
    }

    public final void K(IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
        zg1 X;
        ai1 ai1;
        Intrinsics.checkNotNullParameter(avSinkType, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        c9a c9a = this.b;
        if (c9a != null && (X = c9a.X()) != null && (ai1 = X.f12982a) != null) {
            ai1.d(avSinkType, iAvSink);
        }
    }

    public final Integer b(IAvSink.AvSinkType avSinkType, IAvSink iAvSink, boolean z) {
        zg1 X;
        ai1 ai1;
        Intrinsics.checkNotNullParameter(avSinkType, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        c9a c9a = this.b;
        if (c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null) {
            return null;
        }
        return Integer.valueOf(ai1.a(avSinkType, iAvSink, z));
    }

    public final Integer c(IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
        zg1 X;
        ai1 ai1;
        Intrinsics.checkNotNullParameter(avSinkType, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        c9a c9a = this.b;
        if (c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null) {
            return null;
        }
        return Integer.valueOf(ai1.b(avSinkType, iAvSink));
    }

    public final d4a d(AvEffect.g gVar, ArrayMap arrayMap) {
        bh1 bh1;
        a4a a4a;
        Intrinsics.checkNotNullParameter(gVar, "effect");
        Intrinsics.checkNotNullParameter(arrayMap, "params");
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: addDisposableEffect is null.", null);
            bh1 = null;
        }
        if (bh1 == null || (a4a = this.d) == null) {
            return null;
        }
        d4a c2 = b4a.a.c(bh1, a4a, gVar, false, new b0k(arrayMap), 12);
        c0k c0k = new c0k(bh1, a4a, c2);
        fh1 fh1 = (fh1) c2;
        fh1.g(c0k);
        return fh1;
    }

    @WorkerThread
    public final void e(yde yde, boolean z, boolean z2) {
        bh1 bh1;
        bh1 bh12;
        a4a a4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: internalAddOrInsert is null.", null);
            bh12 = null;
        } else {
            bh12 = bh1;
        }
        if (bh12 != null && (a4a = this.d) != null) {
            if (yde.i()) {
                i(yde, bh12, a4a, -1, z2);
            } else if (z) {
                g(yde, bh12, a4a, -1, z2);
            } else {
                L(this, new j0k(yde, bh12, a4a, -1));
            }
        }
    }

    public final void g(yde yde, b4a b4a, a4a a4a, int i2, boolean z) {
        d4a d4a;
        boolean z2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i2;
        for (yde yde2 : yde.m()) {
            if (yde.g() == RecordType.IMAGE) {
                AvEffect a2 = AvEffect.r.a(yde2.e());
                if (a2 == null) {
                    kg8.c("SessionProxy", 3, new b(yde));
                } else {
                    boolean j2 = yde2.j();
                    LinkedHashMap<yde, d4a> linkedHashMap = this.g;
                    if (!j2 || !yde2.i()) {
                        d4a = null;
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<yde, d4a> entry : linkedHashMap.entrySet()) {
                            if (!Intrinsics.areEqual(entry.getKey().e(), yde2.e()) || !entry.getKey().i()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        d4a = (d4a) CollectionsKt.firstOrNull(linkedHashMap2.values());
                    }
                    if (d4a != null) {
                        b4a.a.d(b4a, d4a, z, new c(yde2, this), 2);
                    } else if (intRef.element < 0) {
                        d4a = b4a.a.c(b4a, a4a, a2, z, new d(yde2, this), 4);
                    } else {
                        kg8.c("SessionProxy", 5, new e(yde2, intRef));
                        int i3 = intRef.element;
                        intRef.element = i3 + 1;
                        d4a = b4a.Q(a4a, i3, a2, "", z, new f(yde2, this));
                    }
                    linkedHashMap.put(yde2, d4a);
                    ook ook = this.e;
                    if (ook != null) {
                        fa6.invokeSuspend$lambda$0((EditingVM) ook.f8142a, d4a, yde2, d4a.b(), EffectRequestType.MULTI_ADD);
                    }
                }
            }
        }
    }

    @WorkerThread
    public final void h(AvEffect.o oVar, ArrayMap arrayMap, tg5 tg5) {
        bh1 bh1;
        bh1 bh12;
        a4a a4a;
        Intrinsics.checkNotNullParameter(oVar, "avEffect");
        Intrinsics.checkNotNullParameter(arrayMap, "params");
        Intrinsics.checkNotNullParameter("key_face_detection", "key");
        Intrinsics.checkNotNullParameter(tg5, Constants.METHOD_CALLBACK);
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: addObservableEffect is null.", null);
            bh12 = null;
        } else {
            bh12 = bh1;
        }
        if (bh12 != null && (a4a = this.d) != null) {
            int i2 = wp4.b.d;
            com.oplus.gallery.framework.abilities.editing.sink.c a2 = b77.a(new wh1(i2, i2));
            bh12.a1(IAvSink.a.a(a2), new e0k(this, a2, bh12, a4a, oVar, "key_face_detection", arrayMap, tg5));
        }
    }

    public final d4a i(yde yde, b4a b4a, a4a a4a, int i2, boolean z) {
        d4a d4a;
        if (yde.g() != RecordType.IMAGE) {
            return null;
        }
        i iVar = new i(yde, this);
        AvEffect a2 = AvEffect.r.a(yde.e());
        if (a2 == null) {
            kg8.c("SessionProxy", 3, new h(yde));
            return null;
        }
        if (i2 < 0) {
            d4a = b4a.a.c(b4a, a4a, a2, z, iVar, 4);
        } else {
            d4a = b4a.Q(a4a, i2, a2, "", z, iVar);
        }
        kg8.c("SessionProxy", 3, new g(yde, d4a, i2));
        this.g.put(yde, d4a);
        ook ook = this.e;
        if (ook != null) {
            fa6.invokeSuspend$lambda$0((EditingVM) ook.f8142a, d4a, yde, ((fh1) d4a).k, EffectRequestType.SINGLE_ADD);
        }
        return d4a;
    }

    public final void j(yde yde, boolean z) {
        bh1 bh1;
        bh1 bh12;
        a4a a4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: addSingleEffect editor is null.", null);
            bh12 = null;
        } else {
            bh12 = bh1;
        }
        if (bh12 != null && (a4a = this.d) != null) {
            i(yde, bh12, a4a, -1, z);
        }
    }

    @WorkerThread
    public final void k(List<? extends yde> list, IAvSink iAvSink, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(list, "recordList");
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 a2 = c9a.a();
            if (a2 == null) {
                kg8.K("SessionProxy", "getOrLog: batchAddEffect is null.", null);
                a2 = null;
            }
            if (a2 != null) {
                if (iAvSink == null || (str = iAvSink.b()) == null) {
                    str = "";
                }
                a2.a1(str, new j(iAvSink, list, c9a, this, z));
            }
        }
    }

    public final void m(yde yde, boolean z) {
        bh1 a2;
        Intrinsics.checkNotNullParameter(yde, "record");
        d4a d4a = this.g.get(yde);
        if (d4a == null) {
            kg8.G(3, "SessionProxy", "[cancelEffect] can't not find usage");
            return;
        }
        a4a a4a = this.d;
        if (a4a != null) {
            kg8.c("SessionProxy", 3, new k(d4a));
            c9a c9a = this.b;
            if (!(c9a == null || (a2 = c9a.a()) == null)) {
                a2.X(a4a, d4a);
            }
        }
        H(this, yde, false, z, 10);
    }

    public final <T> Map<String, Object> n(HdrImageType hdrImageType, T t) {
        no9 n2;
        IAvSink.HdrFrameType hdrFrameType;
        Intrinsics.checkNotNullParameter(hdrImageType, "hdrImageType");
        c9a c9a = this.b;
        if (!(c9a == null || (n2 = c9a.n()) == null)) {
            int i2 = a.f1743a[hdrImageType.ordinal()];
            if (i2 == 1) {
                hdrFrameType = IAvSink.HdrFrameType.TYPE_LOCAL_HDR;
            } else if (i2 == 2) {
                hdrFrameType = IAvSink.HdrFrameType.TYPE_ULTRA_HDR;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Map<String, Object> a2 = n2.a(hdrFrameType, t);
            if (a2 != null) {
                return a2;
            }
        }
        return MapsKt.emptyMap();
    }

    public final com.oplus.gallery.framework.abilities.editing.effect.a o(AvEffect avEffect) {
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list = this.h;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((com.oplus.gallery.framework.abilities.editing.effect.a) next).c(), avEffect)) {
                obj = next;
                break;
            }
        }
        return (com.oplus.gallery.framework.abilities.editing.effect.a) obj;
    }

    @WorkerThread
    public final List<AvEffect.n> p(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "effectName");
        List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list = this.h;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((com.oplus.gallery.framework.abilities.editing.effect.a) obj).c().b(), str)) {
                break;
            }
        }
        com.oplus.gallery.framework.abilities.editing.effect.a aVar = (com.oplus.gallery.framework.abilities.editing.effect.a) obj;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public final int q(d4a d4a) {
        bh1 bh1;
        a4a a4a;
        c9a c9a = this.b;
        bh1 bh12 = null;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: getEffectIndexInClip is null.", null);
        } else {
            bh12 = bh1;
        }
        if (bh12 == null || (a4a = this.d) == null) {
            return -1;
        }
        return bh12.m(a4a, d4a);
    }

    public final d4a r(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        return this.g.get(yde);
    }

    public final String s() {
        Object t = t(MetadataType.EXIF, ExifInterface.TAG_MODEL);
        if (t instanceof String) {
            return (String) t;
        }
        return null;
    }

    public final Object t(MetadataType metadataType, String str) {
        z3a b2;
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        IAvAsset iAvAsset = this.c;
        if (iAvAsset == null || (b2 = iAvAsset.b()) == null) {
            return null;
        }
        return b2.c(metadataType, str);
    }

    public final Map<String, Object> u(Map<MetadataType, ? extends List<String>> map) {
        z3a b2;
        Intrinsics.checkNotNullParameter(map, "dataKeys");
        IAvAsset iAvAsset = this.c;
        if (iAvAsset == null || (b2 = iAvAsset.b()) == null) {
            return null;
        }
        return b2.d(map);
    }

    public final <T extends ExtendStruct<?>> T v(MetadataType metadataType, String str) {
        T t;
        z3a b2;
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "dataKey");
        IAvAsset iAvAsset = this.c;
        if (iAvAsset == null || (b2 = iAvAsset.b()) == null) {
            t = null;
        } else {
            t = (T) b2.a(metadataType, str);
        }
        if (t instanceof ExtendStruct) {
            return t;
        }
        return null;
    }

    public final long w() {
        String str;
        Object t = t(MetadataType.EXIF, ExifInterface.TAG_USER_COMMENT);
        if (t instanceof String) {
            str = (String) t;
        } else {
            str = null;
        }
        return ae7.c(str, pd7.f8442a);
    }

    public final boolean x(yde yde, int i2, boolean z) {
        bh1 bh1;
        bh1 bh12;
        a4a a4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        if (i2 < 0) {
            kg8.H("SessionProxy", 3, l.INSTANCE);
            return false;
        }
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: insertSingleEffect is null.", null);
            bh12 = null;
        } else {
            bh12 = bh1;
        }
        if (bh12 == null || (a4a = this.d) == null) {
            return false;
        }
        i(yde, bh12, a4a, i2, z);
        return true;
    }

    public final boolean y(yde yde, yde yde2, boolean z) {
        bh1 bh1;
        a4a a4a;
        Intrinsics.checkNotNullParameter(yde, "record");
        Intrinsics.checkNotNullParameter(yde2, "nextRecord");
        d4a d4a = this.g.get(yde2);
        bh1 bh12 = null;
        if (d4a == null) {
            kg8.K("SessionProxy", "getOrLog: insertSingleEffect nextUsage is null.", null);
            d4a = null;
        }
        d4a d4a2 = d4a;
        if (d4a2 == null) {
            return false;
        }
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("SessionProxy", "getOrLog: insertSingleEffect editor is null.", null);
        } else {
            bh12 = bh1;
        }
        if (bh12 == null || (a4a = this.d) == null) {
            return false;
        }
        return x(yde, bh12.m(a4a, d4a2), z);
    }

    public final int z() {
        bh1 a2;
        c9a c9a = this.b;
        if (c9a == null || (a2 = c9a.a()) == null) {
            return -1;
        }
        return a2.G0("");
    }
}
