package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.tzn;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkBitmap;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.ChangeBackgroundType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.EditAction;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.json.JSONObject;

/* compiled from: WatermarkPersonalizedEditVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,2220:1\n1#2:2221\n766#3:2222\n857#3,2:2223\n1726#3,3:2225\n1855#3:2228\n1864#3,3:2229\n1856#3:2232\n288#3,2:2233\n1855#3:2235\n1864#3,3:2236\n1856#3:2239\n1864#3,3:2240\n1864#3,3:2243\n1864#3,3:2246\n1855#3,2:2249\n1855#3,2:2251\n1864#3,3:2256\n1864#3,3:2259\n1855#3,2:2262\n1855#3,2:2264\n1855#3,2:2266\n1549#3:2268\n1620#3,3:2269\n1855#3,2:2272\n1855#3,2:2274\n1855#3,2:2276\n13404#4,3:2253\n68#5,6:2278\n*S KotlinDebug\n*F\n+ 1 WatermarkPersonalizedEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditVM\n*L\n733#1:2222\n733#1:2223,2\n755#1:2225,3\n763#1:2228\n766#1:2229,3\n763#1:2232\n784#1:2233,2\n788#1:2235\n792#1:2236,3\n788#1:2239\n825#1:2240,3\n831#1:2243,3\n943#1:2246,3\n981#1:2249,2\n991#1:2251,2\n1091#1:2256,3\n1146#1:2259,3\n1161#1:2262,2\n1510#1:2264,2\n1582#1:2266,2\n1612#1:2268\n1612#1:2269,3\n1629#1:2272,2\n1812#1:2274,2\n1937#1:2276,2\n1021#1:2253,3\n266#1:2278,6\n*E\n"})
/* loaded from: classes10.dex */
public final class vxn extends s96 {
    public final uxn A;
    public final Map<Integer, Pair<String, String>> B;
    public final l C;
    public final Lazy D;
    public final Lazy E;
    public final b F;
    public final f G;
    public final e H;
    public final o O;
    public final Lazy P;
    public k8i<rxn> f;
    public gmd<Unit> g;
    public gmd<Unit> h;
    public k8i<Boolean> i;
    public ie7 l;
    public boolean m;
    public volatile boolean n;
    public jsn q;
    public iqa r;
    public jsn s;
    public jsn t;
    public final Lazy u;
    public final Lazy v;
    public final boolean w;
    public final Lazy x;
    public final Lazy y;
    public final txn z;
    public int j = 1;
    public int k = 3;
    public final sxn o = new sxn(this);
    public final Lazy p = LazyKt.lazy(new q(this));

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11459a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EditAction.values().length];
            try {
                iArr[EditAction.CHANGE_COMPOSITE_TEXT_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditAction.CHANGE_LOGO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EditAction.CHANGE_LOGO_REMOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EditAction.CHANGE_LOGO_VISIBILITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EditAction.CHANGE_TEXT_SOURCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EditAction.CHANGE_COMPOSITE_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EditAction.CHANGE_BACKGROUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EditAction.CHANGE_BITMAP_COLORS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EditAction.CHANGE_COLOR_CRAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EditAction.CHANGE_TEXT_COLORS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f11459a = iArr;
            int[] iArr2 = new int[ChangeBackgroundType.values().length];
            try {
                iArr2[ChangeBackgroundType.REMOTE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ChangeBackgroundType.TEXTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ChangeBackgroundType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            b = iArr2;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vxn f11460a;

        public b(vxn vxn) {
            this.f11460a = vxn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            vxn vxn = this.f11460a;
            if (booleanValue) {
                xpa xpa = vxn.c;
                if (xpa != null) {
                    xpa.o("OperatingAction/Confirm", vxn.G);
                    xpa.o("OperatingAction/Cancel", vxn.H);
                    xpa.o("OperatingAction/Restore", vxn.O);
                }
            } else {
                xpa xpa2 = vxn.c;
                if (xpa2 != null) {
                    xpa2.b("OperatingAction/Confirm", vxn.G);
                    xpa2.b("OperatingAction/Cancel", vxn.H);
                    xpa2.b("OperatingAction/Restore", vxn.O);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditVM$addWatermark$1$1", f = "WatermarkPersonalizedEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ w5f $info;
        int label;
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vxn vxn, w5f w5f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = vxn;
            this.$info = w5f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$info, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pon pon = (pon) this.this$0.P.getValue();
                if (pon != null) {
                    cwc<Bitmap> cwc = syn.n;
                    pon.b(syn.a.a(this.this$0.t, this.$info, false));
                }
                this.this$0.n = false;
                vxn vxn = this.this$0;
                k8i<Boolean> k8i = vxn.i;
                if (k8i != null) {
                    k8i.a(Boxing.boxBoolean(vxn.n));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.n = false;
            vxn vxn = this.this$0;
            k8i<Boolean> k8i = vxn.i;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(vxn.n));
            }
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vxn f11461a;

        public e(vxn vxn) {
            this.f11461a = vxn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            v90 v90;
            WatermarkMasterStyle watermarkMasterStyle;
            iqa iqa;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            vxn vxn = this.f11461a;
            jsn jsn = vxn.s;
            if (!(jsn == null || (v90 = jsn.k) == null || (watermarkMasterStyle = v90.d) == null || (iqa = vxn.r) == null)) {
                iqa.u(watermarkMasterStyle, vxn.w);
            }
            vxn.B(vxn.s);
            ie72.a(false, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vxn f11462a;

        public f(vxn vxn) {
            this.f11462a = vxn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            rxn rxn;
            WatermarkStyleUserConfig watermarkStyleUserConfig;
            v90 v90;
            WatermarkMasterStyle watermarkMasterStyle;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            vxn vxn = this.f11462a;
            vxn.getClass();
            jsn.a aVar = jsn.n;
            jsn jsn = vxn.s;
            jsn jsn2 = vxn.q;
            aVar.getClass();
            vxn.m = jsn.a.c(jsn, jsn2);
            kg8.c("WatermarkPersonalizedEditVM", 3, new byn(vxn));
            boolean z = vxn.m;
            tzn.a aVar2 = tzn.h;
            boolean z2 = vxn.w;
            if (z) {
                vxn.B(vxn.q);
                String w = vxn.w();
                if (w != null) {
                    tzn a2 = aVar2.a();
                    jsn jsn3 = vxn.q;
                    if (jsn3 == null || (v90 = jsn3.k) == null || (watermarkMasterStyle = v90.d) == null) {
                        watermarkStyleUserConfig = null;
                    } else {
                        watermarkStyleUserConfig = watermarkMasterStyle.exportWatermarkStyleUserConfig();
                    }
                    if (watermarkStyleUserConfig != null) {
                        if (z2) {
                            a2.f.put(w, watermarkStyleUserConfig);
                        } else {
                            a2.e.put(w, watermarkStyleUserConfig);
                        }
                        if (z2) {
                            a2.d.put(w, watermarkStyleUserConfig);
                        } else {
                            a2.c.put(w, watermarkStyleUserConfig);
                        }
                    }
                }
            }
            if (z2) {
                String w2 = vxn.w();
                if (w2 != null) {
                    aVar2.a().d(w2, true);
                }
                gmd<Unit> gmd = vxn.g;
                if (gmd != null) {
                    gmd.a(new pun(WatermarkMasterUiBeanId.PERSONALIZED_EDIT_DONE, null, 0, 0, null, null, null, vxn.w(), false, 1065353214));
                }
                vxn.l = ie72;
                xpa xpa = vxn.c;
                if (xpa == null || (rxn = (rxn) han.b(xpa, "WatermarkPersonalizedEditVM/UiBean")) == null) {
                    rxn = new rxn(null, 67108863);
                }
                rxn.a(WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_SEND_DATA_START);
                rxn.y = true;
                k8i<rxn> k8i = vxn.f;
                if (k8i != null) {
                    k8i.a(rxn);
                }
            } else {
                ie72.a(vxn.m, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ f3j $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(f3j f3j) {
            super(0);
            this.$entity = f3j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeBitmapByResourceEntry] bitmapPath is not exits, entity: " + this.$entity;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Map map;
            xpa xpa = this.this$0.c;
            Boolean bool = null;
            Object obj = (xpa == null || (map = (Map) han.b(xpa, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) ? null : map.get("personalized_data_image_of_4k_live");
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            }
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Map map;
            xpa xpa = this.this$0.c;
            Boolean bool = null;
            Object orDefault = (xpa == null || (map = (Map) han.b(xpa, "InputArgumentsVM/CameraWatermarkSetting")) == null) ? null : map.getOrDefault("ai_master_watermark_high_pixel_4k_live", Boolean.FALSE);
            if (orDefault instanceof Boolean) {
                bool = (Boolean) orDefault;
            }
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Map map;
            xpa xpa = this.this$0.c;
            Boolean bool = null;
            Object obj = (xpa == null || (map = (Map) han.b(xpa, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) ? null : map.get("personalized_data_p3_enabled");
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            }
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditVM$onCreate$2", f = "WatermarkPersonalizedEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(vxn vxn, Continuation<? super k> continuation) {
            super(2, continuation);
            this.this$0 = vxn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WatermarkMasterStyle watermarkMasterStyle;
            String str;
            WatermarkMasterStyle watermarkMasterStyle2;
            JSONObject jSONObject;
            jsn jsn;
            WatermarkMasterStyle watermarkMasterStyle3;
            String str2;
            WatermarkMasterStyle watermarkMasterStyle4;
            JSONObject jSONObject2;
            v90 v90;
            v90 v902;
            pon pon;
            v90 v903;
            v90 v904;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                vxn vxn = this.this$0;
                jsn jsn2 = vxn.q;
                jsn jsn3 = null;
                if (jsn2 == null || (v904 = jsn2.k) == null) {
                    watermarkMasterStyle = null;
                } else {
                    watermarkMasterStyle = v904.d;
                }
                if (jsn2 == null || (v903 = jsn2.k) == null) {
                    str = null;
                } else {
                    str = v903.b;
                }
                if (watermarkMasterStyle != null) {
                    watermarkMasterStyle2 = watermarkMasterStyle.deepCopy();
                } else {
                    watermarkMasterStyle2 = null;
                }
                if (watermarkMasterStyle2 != null) {
                    jSONObject = watermarkMasterStyle2.toJsonObject();
                } else {
                    jSONObject = null;
                }
                v90 v905 = new v90(str, jSONObject, watermarkMasterStyle2, (RectF) null, (RectF) null, (RectF) null, 113);
                jsn jsn4 = vxn.q;
                if (jsn4 != null) {
                    jsn = jsn.a(jsn4, null, null, null, null, null, null, null, null, null, null, v905, false, 7167);
                } else {
                    jsn = null;
                }
                vxn.t = jsn;
                vxn vxn2 = this.this$0;
                if (vxn2.w) {
                    vxn2.p();
                    w5f w5f = (w5f) vxn2.x.getValue();
                    if (!(w5f == null || (pon = (pon) vxn2.P.getValue()) == null)) {
                        cwc<Bitmap> cwc = syn.n;
                        pon.b(syn.a.a(vxn2.t, w5f, false));
                    }
                }
                vxn vxn3 = this.this$0;
                jsn jsn5 = vxn3.q;
                if (jsn5 == null || (v902 = jsn5.k) == null) {
                    watermarkMasterStyle3 = null;
                } else {
                    watermarkMasterStyle3 = v902.d;
                }
                if (jsn5 == null || (v90 = jsn5.k) == null) {
                    str2 = null;
                } else {
                    str2 = v90.b;
                }
                if (watermarkMasterStyle3 != null) {
                    watermarkMasterStyle4 = watermarkMasterStyle3.deepCopy();
                } else {
                    watermarkMasterStyle4 = null;
                }
                if (watermarkMasterStyle4 != null) {
                    jSONObject2 = watermarkMasterStyle4.toJsonObject();
                } else {
                    jSONObject2 = null;
                }
                v90 v906 = new v90(str2, jSONObject2, watermarkMasterStyle4, (RectF) null, (RectF) null, (RectF) null, 113);
                jsn jsn6 = vxn3.q;
                if (jsn6 != null) {
                    jsn3 = jsn.a(jsn6, null, null, null, null, null, null, null, null, null, null, v906, false, 7167);
                }
                vxn3.s = jsn3;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends irk<rxn, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vxn f11463a;

        /* compiled from: WatermarkPersonalizedEditVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f11464a;

            static {
                int[] iArr = new int[WatermarkPersonalizedEditUiBeanId.values().length];
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.PICTURE_ADD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.PICTURE_DELETE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.RESET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.OPERATING_ANIMATOR_UPDATE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_SEND_DATA_FINISH.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f11464a = iArr;
            }
        }

        public l(vxn vxn) {
            this.f11463a = vxn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0074, code lost:
            if (r5 == false) goto L_0x0593;
         */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.rxn r33) {
            /*
            // Method dump skipped, instructions count: 1980
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxn.l.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<w5f> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w5f invoke() {
            w5f w5f;
            xpa xpa = this.this$0.c;
            return (xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null) ? new w5f((String) null, false, false, false, false, 0, 127) : w5f;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            int i;
            v90 v90;
            WatermarkMasterStyle watermarkMasterStyle;
            WatermarkMasterStyle.Thumbnail previewImage;
            String md5;
            f3j f;
            WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
            boolean z = false;
            if (companion.isRestrictStyle(this.this$0.w())) {
                vxn vxn = this.this$0;
                String w = vxn.w();
                Application application = vxn.d;
                if (w == null) {
                    Bitmap decodeResource = BitmapFactory.decodeResource(application.getResources(), R$drawable.watermark_camera_retro_camera_preview);
                    Intrinsics.checkNotNullExpressionValue(decodeResource, "decodeResource(...)");
                    return decodeResource;
                }
                jsn jsn = vxn.q;
                if (jsn == null || (v90 = jsn.k) == null || (watermarkMasterStyle = v90.d) == null || (previewImage = watermarkMasterStyle.getPreviewImage()) == null || (md5 = previewImage.getMd5()) == null || (f = h2j.f(h2j.f4894a, md5, null, false, 6)) == null) {
                    Bitmap decodeResource2 = BitmapFactory.decodeResource(application.getResources(), R$drawable.watermark_camera_retro_camera_preview);
                    Intrinsics.checkNotNullExpressionValue(decodeResource2, "decodeResource(...)");
                    return decodeResource2;
                }
                String str = f.f;
                if (str.length() > 0) {
                    z = true;
                }
                Bitmap decodeFile = (!z || !d61.c(str)) ? null : BitmapFactory.decodeFile(str);
                if (decodeFile != null) {
                    return decodeFile;
                }
                Bitmap decodeResource3 = BitmapFactory.decodeResource(application.getResources(), R$drawable.watermark_camera_retro_camera_preview);
                Intrinsics.checkNotNullExpressionValue(decodeResource3, "decodeResource(...)");
                return decodeResource3;
            }
            Resources resources = this.this$0.d.getResources();
            vxn vxn2 = this.this$0;
            String w2 = vxn2.w();
            if (w2 == null) {
                i = R$drawable.watermark_camera_personalized_preview;
            } else if (companion.isHasselXPANFrame(w2)) {
                i = R$drawable.watermark_camera_xpan_preview;
            } else if (companion.isHasselFrame(w2) || companion.isHasselText(w2) || companion.isHasselVideoStyle(w2)) {
                i = R$drawable.watermark_camera_hassel_preview;
            } else if (companion.isTextStyle(w2) || (companion.isVideoStyle(vxn2.w()) && !companion.isHasselVideoStyle(w2))) {
                if (bq4.e("is_realme_brand", false, 6)) {
                    i = R$drawable.realme_watermark_camera_text_preview;
                } else {
                    i = R$drawable.watermark_camera_text_preview;
                }
            } else if (companion.isMasterSignSeriesStyle(w2)) {
                if (bq4.e("is_realme_brand", false, 6)) {
                    i = R$drawable.realme_watermark_camera_master_sign_preview;
                } else {
                    i = R$drawable.watermark_camera_master_sign_preview;
                }
            } else if (companion.isRetroCameraStyle(w2)) {
                if (bq4.e("is_realme_brand", false, 6)) {
                    i = R$drawable.realme_watermark_camera_retro_camera_preview;
                } else {
                    i = R$drawable.watermark_camera_retro_camera_preview;
                }
            } else if (companion.isBrandSeriesStyle(w2)) {
                i = R$drawable.watermark_camera_brand_preview;
            } else if (companion.isFilmSeriesStyle(w2)) {
                if (bq4.e("is_realme_brand", false, 6)) {
                    i = R$drawable.realme_watermark_camera_film_preview;
                } else {
                    i = R$drawable.watermark_camera_film_preview;
                }
            } else if (companion.isRestrictStyle(w2)) {
                i = R$drawable.watermark_camera_retro_camera_preview;
            } else if (companion.isRealmeMoment(w2)) {
                i = R$drawable.watermark_camera_realme_brand_preview;
            } else if (companion.isRealmeInspiration(w2)) {
                i = R$drawable.watermark_camera_realme_inspiration;
            } else if (companion.isRealmeMemory(w2)) {
                i = R$drawable.watermark_camera_realme_memory;
            } else {
                i = R$drawable.watermark_camera_personalized_preview;
            }
            return BitmapFactory.decodeResource(resources, i);
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class o implements kui<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vxn f11465a;

        public o(vxn vxn) {
            this.f11465a = vxn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Unit a(Object[] objArr) {
            dee dee;
            rxn rxn;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof dee) {
                    dee = (dee) obj;
                } else {
                    dee = null;
                }
                if (dee != null) {
                    vxn vxn = this.f11465a;
                    xpa xpa = vxn.c;
                    if (xpa == null || (rxn = (rxn) han.b(xpa, "WatermarkPersonalizedEditVM/UiBean")) == null) {
                        rxn = new rxn(null, 67108863);
                    }
                    rxn.a(WatermarkPersonalizedEditUiBeanId.RESET);
                    k8i<rxn> k8i = vxn.f;
                    if (k8i != null) {
                        k8i.a(rxn);
                    }
                    dee.onResult(false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map map;
            xpa xpa = this.this$0.c;
            String str = null;
            Object obj = (xpa == null || (map = (Map) han.b(xpa, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) ? null : map.get("personalized_data_greeting_title");
            if (obj instanceof String) {
                str = (String) obj;
            }
            if (str != null) {
                return str;
            }
            Resources resources = this.this$0.d.getResources();
            int i = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0;
            String string = resources.getString(g.b.a());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map map;
            xpa xpa = this.this$0.c;
            Object obj = (xpa == null || (map = (Map) han.b(xpa, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) ? null : map.get("personalized_data_style");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOperatingViewState] can't update because can't find OperatingViewState";
        }
    }

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<pon> {
        final /* synthetic */ vxn this$0;

        /* compiled from: WatermarkPersonalizedEditVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<Bitmap, Unit> {
            final /* synthetic */ vxn this$0;

            /* compiled from: WatermarkPersonalizedEditVM.kt */
            /* renamed from: com.oplus.aiunit.vision.vxn$s$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0519a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Bitmap $it;
                final /* synthetic */ vxn this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0519a(vxn vxn, Bitmap bitmap) {
                    super(0);
                    this.this$0 = vxn;
                    this.$it = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    rxn rxn;
                    kg8.b("WatermarkPersonalizedEditVM", 3, "WatermarkCameraPreviewDrawer callback send WATERMARK_CAMERA_GET_BITMAP");
                    xpa xpa = this.this$0.c;
                    if (xpa == null || (rxn = (rxn) han.b(xpa, "WatermarkPersonalizedEditVM/UiBean")) == null) {
                        rxn = new rxn(null, 67108863);
                    }
                    rxn.a(WatermarkPersonalizedEditUiBeanId.WATERMARK_CAMERA_GET_BITMAP);
                    rxn.u = this.$it;
                    k8i<rxn> k8i = this.this$0.f;
                    if (k8i != null) {
                        k8i.a(rxn);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(vxn vxn) {
                super(1);
                this.this$0 = vxn;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                invoke(bitmap);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "it");
                vxn vxn = this.this$0;
                fw4.a(vxn, new C0519a(vxn, bitmap));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(vxn vxn) {
            super(0);
            this.this$0 = vxn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pon invoke() {
            vxn vxn = this.this$0;
            if (!vxn.w) {
                return null;
            }
            Object value = vxn.D.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            vxn vxn2 = this.this$0;
            return new pon(vxn2.d, (Bitmap) value, new a(vxn2));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxn(EditingVM editingVM) {
        super(editingVM);
        Object obj;
        jsn jsn;
        Object obj2;
        boolean z;
        boolean z2;
        String str;
        opn opn;
        String str2;
        opn opn2;
        opn opn3;
        opn opn4;
        String str3;
        opn opn5;
        pjk pjk;
        String str4;
        opn opn6;
        Map map;
        Map map2;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        boolean z3 = true;
        xpa xpa = this.c;
        Boolean bool = null;
        if (xpa == null || (map2 = (Map) han.b(xpa, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) {
            obj = null;
        } else {
            obj = map2.get("personalized_data_watermark_info");
        }
        if (obj instanceof jsn) {
            jsn = (jsn) obj;
        } else {
            jsn = null;
        }
        this.q = jsn;
        this.u = LazyKt.lazy(new j(this));
        this.v = LazyKt.lazy(new h(this));
        xpa xpa2 = this.c;
        if (xpa2 == null || (map = (Map) han.b(xpa2, "WatermarkMasterVM/PersonalizedDataTransfer")) == null) {
            obj2 = null;
        } else {
            obj2 = map.get("personalized_data_from_camera");
        }
        bool = obj2 instanceof Boolean ? (Boolean) obj2 : bool;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        this.w = z;
        this.x = LazyKt.lazy(new m(this));
        Lazy lazy = LazyKt.lazy(new p(this));
        this.y = lazy;
        this.z = new txn(this);
        this.A = new uxn(this);
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to(-1, new Pair(this.d.getResources().getString(R$string.picture_editor_text_watermark_none), ""));
        String string = this.d.getResources().getString(R$string.picture_editor_text_watermark_model);
        jsn jsn2 = this.q;
        pairArr[1] = TuplesKt.to(0, new Pair(string, (jsn2 == null || (opn6 = jsn2.e) == null || (str4 = opn6.b) == null) ? "" : str4));
        String string2 = this.d.getResources().getString(R$string.picture_editor_text_watermark_image_parameters);
        jsn jsn3 = this.q;
        pairArr[2] = TuplesKt.to(1, new Pair(string2, (jsn3 == null || (opn5 = jsn3.e) == null || (pjk = opn5.e) == null || (str3 = pjk.a()) == null) ? "" : str3));
        String string3 = this.d.getResources().getString(R$string.picture_editor_text_watermark_time_and_site);
        jsn jsn4 = this.q;
        String str5 = (jsn4 == null || (opn4 = jsn4.e) == null || (str5 = opn4.d) == null) ? "" : str5;
        String str6 = (jsn4 == null || (opn3 = jsn4.e) == null || (str6 = opn3.c) == null) ? "" : str6;
        if (str5.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            str5 = str6;
        } else {
            if (!(str6.length() != 0 ? false : z3)) {
                str5 = fq.a(str5, "  ", str6);
            }
        }
        pairArr[3] = TuplesKt.to(2, new Pair(string3, str5));
        String string4 = this.d.getResources().getString(R$string.picture_editor_text_watermark_time);
        jsn jsn5 = this.q;
        pairArr[4] = TuplesKt.to(3, new Pair(string4, (jsn5 == null || (opn2 = jsn5.e) == null || (str2 = opn2.d) == null) ? "" : str2));
        String string5 = this.d.getResources().getString(R$string.picture_editor_text_watermark_site);
        jsn jsn6 = this.q;
        pairArr[5] = TuplesKt.to(4, new Pair(string5, (jsn6 == null || (opn = jsn6.e) == null || (str = opn.c) == null) ? "" : str));
        pairArr[6] = TuplesKt.to(6, new Pair(this.d.getResources().getString(R$string.picture_editor_text_watermark_custom), ""));
        pairArr[7] = TuplesKt.to(5, new Pair((String) lazy.getValue(), ""));
        this.B = MapsKt.mutableMapOf(pairArr);
        this.C = new l(this);
        this.D = LazyKt.lazy(new n(this));
        this.E = LazyKt.lazy(new i(this));
        this.F = new b(this);
        this.G = new f(this);
        this.H = new e(this);
        this.O = new o(this);
        this.P = LazyKt.lazy(new s(this));
    }

    public static f3j C(String str) {
        if (str != null) {
            return h2j.f4894a.g(str);
        }
        kg8.l("WatermarkPersonalizedEditVM", 3, "[queryPathByMd5] url is null", null);
        return null;
    }

    public static Bitmap v(f3j f3j) {
        String str;
        if (!(f3j == null || (str = f3j.f) == null)) {
            if (!d61.c(str)) {
                str = null;
            }
            if (str != null) {
                return BitmapFactory.decodeFile(str);
            }
        }
        kg8.c("WatermarkPersonalizedEditVM", 3, new g(f3j));
        return null;
    }

    public static String x(String str) {
        if (str == null) {
            return null;
        }
        t2j.f10193a.getClass();
        return t2j.c(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v41, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v42, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v69, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x033d, code lost:
        if (r10.isEmpty() == false) goto L_0x0340;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:410:0x084e, code lost:
        if (r6 != false) goto L_0x0852;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:531:0x0a1c, code lost:
        if ((!r2.isEmpty()) == true) goto L_0x0a20;
     */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x02a3  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0312  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x0418  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x06ab  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x06c5  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x07e4  */
    /* JADX WARNING: Removed duplicated region for block: B:393:0x0810 A[EDGE_INSN: B:393:0x0810->B:394:0x0811 ?: BREAK  ] */
    /* JADX WARNING: Removed duplicated region for block: B:396:0x081f  */
    /* JADX WARNING: Removed duplicated region for block: B:448:0x08c4  */
    /* JADX WARNING: Removed duplicated region for block: B:517:0x09e6  */
    /* JADX WARNING: Removed duplicated region for block: B:560:0x0142 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:569:0x06f8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0145  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r43, java.lang.String r44) {
        /*
        // Method dump skipped, instructions count: 2648
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxn.A(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, java.lang.String):void");
    }

    public final void B(jsn jsn) {
        pun pun;
        xpa xpa = this.c;
        if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
            pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        }
        pun.b(WatermarkMasterUiBeanId.UPDATE_CURRENT_WATERMARK_INFO);
        pun.g = jsn;
        gmd<Unit> gmd = this.g;
        if (gmd != null) {
            gmd.a(pun);
        }
    }

    public final String D(String str) {
        if (str != null) {
            f3j f2 = h2j.f(h2j.f4894a, str, null, y(), 2);
            if (f2 == null) {
                return null;
            }
            return f2.f;
        }
        kg8.l("WatermarkPersonalizedEditVM", 3, "[queryPathByMd5] url is null", null);
        return null;
    }

    public final boolean E() {
        boolean z = this.w;
        if ((!z || !((Boolean) this.E.getValue()).booleanValue()) && (z || !((Boolean) this.v.getValue()).booleanValue())) {
            return false;
        }
        return true;
    }

    public final void F(boolean z, boolean z2) {
        bge bge;
        boolean z3;
        int i2;
        xpa xpa = this.c;
        if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
            kg8.s("WatermarkPersonalizedEditVM", 3, null, r.INSTANCE, 4);
            return;
        }
        boolean z4 = this.w;
        int i3 = bge.g;
        if (z4) {
            z3 = l22.c(i3);
        } else {
            z3 = z;
        }
        if (!z2) {
            i2 = R$string.picture3d_aiidphoto_done;
        } else if (z4) {
            i2 = R$string.pitcure_edtior_text_watermark_use;
        } else {
            i2 = com.oplus.gallery.basebiz.R$string.common_save;
        }
        han.e(xpa, "OperatingVM/OperatingViewState", bge.a(bge, 0, 0, 0, 0, 0, i2, l22.g(i3, z3, false), 0, 0, 0, l22.h(l22.g(bge.k, z, false), z2, false), 0, 0, 0, 0, 0, 64415));
    }

    public final void o() {
        xpa xpa;
        w5f w5f = (w5f) this.x.getValue();
        if (w5f != null) {
            if (this.f9810a.b.D(yxn.INSTANCE).component1().intValue() < 0 && (xpa = this.c) != null) {
                han.e(xpa, "WatermarkEditingVM/RemoveWatermarkIfNeed", Boolean.FALSE);
            }
            if (this.w) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, w5f, null), 2, null);
                return;
            }
            cwc<Bitmap> cwc = syn.n;
            d(syn.a.a(this.t, w5f, false), OperatingType.RECORD_AND_EFFECT, null, new d(this));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = xpa.k("WatermarkPersonalizedEditVM/UiBean", this.C);
            this.g = han.k(xpa, "WatermarkMasterVM/UiBean");
            this.h = han.k(xpa, "OperatingVM/OperatingAnimatorUpdate");
            xpa.o("WatermarkMasterVM/TextSourceMap", this.z);
            xpa.o("WatermarkPersonalizedEditVM/styleData", this.o);
            xpa.o("WatermarkPersonalizedEditVM/ActionTopics", this.F);
            xpa.o("WatermarkMasterVM/StyleGreetingTitle", this.A);
            this.i = xpa.j(null, "WatermarkPersonalizedEditVM/AddWatermarkUnderway");
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new k(this, null), 2, null);
        F(false, true);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.l = null;
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "WatermarkPersonalizedEditVM/UiBean", this.C, this.f);
            han.s(xpa, "WatermarkMasterVM/UiBean", this.g);
            han.s(xpa, "OperatingVM/OperatingAnimatorUpdate", this.h);
            xpa.b("WatermarkMasterVM/TextSourceMap", this.z);
            xpa.b("WatermarkPersonalizedEditVM/styleData", this.o);
            xpa.b("WatermarkPersonalizedEditVM/ActionTopics", this.F);
            xpa.b("WatermarkMasterVM/StyleGreetingTitle", this.A);
            han.p(xpa, "WatermarkPersonalizedEditVM/AddWatermarkUnderway", this.i);
        }
        pon pon = (pon) this.P.getValue();
        if (pon != null) {
            pon.a();
        }
        F(true, false);
    }

    public final void p() {
        WatermarkMasterStyle watermarkMasterStyle;
        JSONObject jSONObject;
        v90 v90;
        WatermarkMasterStyle watermarkMasterStyle2;
        jsn jsn = this.t;
        jsn jsn2 = null;
        if (jsn == null || (v90 = jsn.k) == null || (watermarkMasterStyle2 = v90.d) == null) {
            watermarkMasterStyle = null;
        } else {
            String string = this.d.getString(R$string.picture_editor_text_watermark_location);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            watermarkMasterStyle = watermarkMasterStyle2.updateStyleIfFromCamera(string);
        }
        String w = w();
        if (watermarkMasterStyle != null) {
            jSONObject = watermarkMasterStyle.toJsonObject();
        } else {
            jSONObject = null;
        }
        v90 v902 = new v90(w, jSONObject, watermarkMasterStyle, (RectF) null, (RectF) null, (RectF) null, 113);
        jsn jsn3 = this.t;
        if (jsn3 != null) {
            jsn2 = jsn.a(jsn3, null, null, null, null, null, null, null, null, null, null, v902, false, 7167);
        }
        this.t = jsn2;
    }

    public final void q(vsn vsn, iqa.a aVar) {
        String str;
        String str2;
        boolean z;
        Integer num = vsn.f11405a;
        if (num != null && num.intValue() > 0 && (str = vsn.f) != null) {
            String c2 = ooe.c(str, y());
            if (c2 != null) {
                f3j j2 = h2j.f4894a.j(c2);
                if (!(j2 == null && (j2 = C(c2)) == null)) {
                    str2 = j2.f;
                    if (str2 != null || str2.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z || !d61.c(str2)) {
                        kg8.l("WatermarkPersonalizedEditVM", 3, "[changeWatermarkLogoRemote] elementId: " + num + " filePath is null", null);
                    }
                    aVar.a(num.intValue(), 1, MasterWatermarkJsonReader.ElementContentChild.BITMAP_SOURCE_TYPE);
                    aVar.e(num.intValue(), "visible", true);
                    aVar.f(num.intValue(), MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, c2);
                    if (str2 != null) {
                        aVar.f(num.intValue(), "bitmap", str2);
                        return;
                    }
                    return;
                }
            } else {
                kg8.l("WatermarkPersonalizedEditVM", 3, "[queryPathByResName] url is null", null);
            }
            str2 = null;
            if (str2 != null) {
            }
            z = true;
            if (!z) {
            }
            kg8.l("WatermarkPersonalizedEditVM", 3, "[changeWatermarkLogoRemote] elementId: " + num + " filePath is null", null);
        }
    }

    public final void r(List<rxn> list, iqa iqa, iqa.a aVar) {
        Integer num;
        List<String> list2;
        if (list != null) {
            for (rxn rxn : list) {
                vsn vsn = rxn.t;
                if (vsn != null) {
                    int i2 = a.f11459a[vsn.b.ordinal()];
                    if (i2 == 3) {
                        q(vsn, aVar);
                    } else if (i2 == 10 && (num = vsn.f11405a) != null && num.intValue() > 0 && (list2 = vsn.p) != null) {
                        iqa.g(num.intValue(), list2);
                    }
                }
            }
        }
    }

    public final ArrayList t(WatermarkMasterStyle watermarkMasterStyle) {
        Integer num;
        Integer num2;
        Bitmap bitmap;
        boolean z;
        List<WatermarkBitmap> bitmaps;
        WatermarkBitmap watermarkBitmap;
        WatermarkBitmap.Composite composite;
        List<WatermarkBitmap> bitmaps2;
        WatermarkBitmap watermarkBitmap2;
        WatermarkBitmap.Composite composite2;
        if (watermarkMasterStyle == null || (bitmaps2 = watermarkMasterStyle.getBitmaps()) == null || (watermarkBitmap2 = (WatermarkBitmap) CollectionsKt.getOrNull(bitmaps2, 0)) == null || (composite2 = watermarkBitmap2.getComposite()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(composite2.getPosition());
        }
        if (watermarkMasterStyle == null || (bitmaps = watermarkMasterStyle.getBitmaps()) == null || (watermarkBitmap = (WatermarkBitmap) CollectionsKt.getOrNull(bitmaps, 0)) == null || (composite = watermarkBitmap.getComposite()) == null) {
            num2 = null;
        } else {
            num2 = Integer.valueOf(composite.getTextSize());
        }
        if (num2 != null) {
            this.j = num2.intValue();
        }
        if (num != null) {
            this.k = num.intValue();
        }
        ArrayList arrayList = new ArrayList();
        List<Integer> overlayStyleSupportCompositePosition = WatermarkMasterStyle.Companion.getOverlayStyleSupportCompositePosition(w());
        ArrayList arrayList2 = new ArrayList();
        for (Number number : overlayStyleSupportCompositePosition) {
            switch (number.intValue()) {
                case 0:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_left_top));
                    break;
                case 1:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_left_bottom));
                    break;
                case 2:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_center));
                    break;
                case 3:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_bottom_center));
                    break;
                case 4:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_right_top));
                    break;
                case 5:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_right_bottom));
                    break;
                case 7:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_one_line_bottom));
                    break;
                case 8:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_one_line_top));
                    break;
                case 9:
                    arrayList2.add(Integer.valueOf(R$drawable.picture3d_editor_ic_watermark_position_one_line_center));
                    break;
            }
        }
        Iterator it = arrayList2.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int intValue = ((Number) next).intValue();
            int intValue2 = overlayStyleSupportCompositePosition.get(i2).intValue();
            Drawable drawable = this.d.getResources().getDrawable(intValue, null);
            if (drawable instanceof VectorDrawable) {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            } else {
                bitmap = null;
            }
            pwn pwn = new pwn(intValue2, bitmap);
            int intValue3 = overlayStyleSupportCompositePosition.get(i2).intValue();
            if (num != null && num.intValue() == intValue3) {
                z = true;
            } else {
                z = false;
            }
            pwn.setSelected(z);
            arrayList.add(pwn);
            i2 = i3;
        }
        return arrayList;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0270, code lost:
        if (r8.equals("text_style_1") == false) goto L_0x02c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x048f, code lost:
        if (r3.equals(r21) == false) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0499, code lost:
        if (r3.equals(r20) == false) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x04a3, code lost:
        if (r3.equals(r19) != false) goto L_0x050a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x04ac, code lost:
        if (r3.equals(r18) == false) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x04b4, code lost:
        if (E() == false) goto L_0x04ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x04b6, code lost:
        r1 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_text_4k_live, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getResourceIdArrays(...)");
        r2 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_three_logo_text, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getResourceIdArrays(...)");
        r0 = kotlin.collections.ArraysKt.plus(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x04ce, code lost:
        r0 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_three_logo_text, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x04da, code lost:
        if (r3.equals("text_style_2") == false) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x04e1, code lost:
        if (E() == false) goto L_0x04fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x04e3, code lost:
        r1 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_text_4k_live, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getResourceIdArrays(...)");
        r2 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_two_logo_text, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getResourceIdArrays(...)");
        r0 = kotlin.collections.ArraysKt.plus(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x04fb, code lost:
        r0 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_two_logo_text, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0507, code lost:
        if (r3.equals("text_style_1") == false) goto L_0x0530;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x050e, code lost:
        if (E() == false) goto L_0x0528;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0510, code lost:
        r1 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_text_4k_live, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getResourceIdArrays(...)");
        r2 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_one_logo_text, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getResourceIdArrays(...)");
        r0 = kotlin.collections.ArraysKt.plus(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0528, code lost:
        r0 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_one_logo_text, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3 != null ? r3.getColor() : null, "#FFFFFF") != false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0604, code lost:
        if (kotlin.text.StringsKt__StringsJVMKt.endsWith$default(r3, "1", false, 2, null) == true) goto L_0x0608;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018a, code lost:
        if (r8.equals("video_text_style_3") == false) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b4, code lost:
        if (r8.equals("text_style_3") == false) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01bc, code lost:
        if (E() == false) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01be, code lost:
        r18 = "text_style_3";
        r11 = com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_logo_4k_live;
        r19 = "video_text_style_1";
        r5 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r11, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "getResourceIdArrays(...)");
        r20 = "video_text_style_2";
        r3 = com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_three_logo;
        r21 = "video_text_style_3";
        r6 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r3, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "getResourceIdArrays(...)");
        r5 = kotlin.collections.ArraysKt.plus(r5, r6);
        r6 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r11, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "getResourceIdArrays(...)");
        r3 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r3, r15);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getResourceIdArrays(...)");
        r8 = new kotlin.Pair(r5, kotlin.collections.ArraysKt.plus(r6, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01f5, code lost:
        r20 = "video_text_style_2";
        r19 = "video_text_style_1";
        r21 = "video_text_style_3";
        r18 = "text_style_3";
        r3 = com.oplus.gallery.photoeditor.R$array.picture3d_editor_array_text_style_three_logo;
        r8 = new kotlin.Pair(com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r3, r15), com.oplus.gallery.foundation.util.systemcore.ResourceUtils.b(r3, r15));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x021a, code lost:
        if (r8.equals("text_style_2") == false) goto L_0x02c1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x047d  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0536  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x058d  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0594  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x05ff  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x060a  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0611  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x061f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0143  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.rwn> u(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r33, java.util.List<com.oplus.aiunit.vision.qxn> r34, int r35) {
        /*
        // Method dump skipped, instructions count: 1788
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxn.u(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle, java.util.List, int):java.util.List");
    }

    public final String w() {
        return (String) this.p.getValue();
    }

    public final boolean y() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z() {
        /*
            r3 = this;
            java.lang.String r0 = "feature_is_support_lumo_watermark"
            r1 = 0
            r2 = 6
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
            boolean r2 = r3.w
            if (r2 == 0) goto L_0x000e
        L_0x000c:
            r1 = r0
            goto L_0x0028
        L_0x000e:
            if (r0 == 0) goto L_0x0028
            com.oplus.aiunit.vision.jsn r3 = r3.q
            r0 = 1
            if (r3 == 0) goto L_0x0024
            com.oplus.aiunit.vision.rpn r3 = r3.f6031a
            if (r3 == 0) goto L_0x001f
            boolean r3 = r3.d
            if (r3 != r0) goto L_0x001f
            r3 = r0
            goto L_0x0020
        L_0x001f:
            r3 = r1
        L_0x0020:
            if (r3 != r0) goto L_0x0024
            r3 = r0
            goto L_0x0025
        L_0x0024:
            r3 = r1
        L_0x0025:
            if (r3 == 0) goto L_0x0028
            goto L_0x000c
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vxn.z():boolean");
    }
}
