package com.oplus.gallery.widgetpage.ui.cardwidget.item;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.c2o;
import com.oplus.aiunit.vision.cc5;
import com.oplus.aiunit.vision.cm5;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.eq4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.k3o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.loi;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.md5;
import com.oplus.aiunit.vision.n3o;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.r2o;
import com.oplus.aiunit.vision.s2o;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tya;
import com.oplus.aiunit.vision.tyb;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.vv7;
import com.oplus.aiunit.vision.x2o;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.widgetpage.R$dimen;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WidgetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/cardwidget/item/WidgetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWidgetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetViewModel.kt\ncom/oplus/gallery/widgetpage/ui/cardwidget/item/WidgetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,523:1\n1#2:524\n1549#3:525\n1620#3,3:526\n1864#3,3:529\n*S KotlinDebug\n*F\n+ 1 WidgetViewModel.kt\ncom/oplus/gallery/widgetpage/ui/cardwidget/item/WidgetViewModel\n*L\n340#1:525\n340#1:526,3\n342#1:529,3\n*E\n"})
/* loaded from: classes11.dex */
public final class WidgetViewModel extends BaseViewModel {
    public static final Map<Integer, a.C1049a> i;
    public x2o b;
    public final MutableLiveData<k3o> c;
    public long d;
    public final MutableLiveData e;
    public long h;

    /* renamed from: a  reason: collision with root package name */
    public String f15925a = "";
    public final int f = ((Number) md5.d.getValue()).intValue();
    public final AtomicBoolean g = new AtomicBoolean(false);

    /* compiled from: WidgetViewModel.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* compiled from: WidgetViewModel.kt */
        /* renamed from: com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1049a {

            /* renamed from: a  reason: collision with root package name */
            public final int f15926a;
            public final int b;

            public C1049a(int i, int i2) {
                this.f15926a = i;
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                C1049a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C1049a) && this.f15926a == (aVar = (C1049a) obj).f15926a && this.b == aVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f15926a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("WidgetConfig(widthDimenId=");
                sb.append(this.f15926a);
                sb.append(", heightDimenId=");
                return kj1.a(sb, this.b, ')');
            }
        }

        @VisibleForTesting(otherwise = 2)
        public static int a(int i, List list, List list2) {
            Intrinsics.checkNotNullParameter(list, "displayList");
            Intrinsics.checkNotNullParameter(list2, "localMediaFilePaths");
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = (i + i2) % size;
                if (((cm5) list.get(i3)).b == 0 && list2.contains(((cm5) list.get(i3)).f2893a)) {
                    return i3;
                }
            }
            return -1;
        }
    }

    /* compiled from: WidgetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetViewModel$checkAndLaunchUpdate$1", f = "WidgetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ long $time;
        int label;
        final /* synthetic */ WidgetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, WidgetViewModel widgetViewModel, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$time = j;
            this.this$0 = widgetViewModel;
            this.$forceUpdate = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$time, this.this$0, this.$forceUpdate, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d8, code lost:
            if (r0 == com.oplus.aiunit.vision.c2o.f) goto L_0x00da;
         */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00bf  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00c0 A[Catch: all -> 0x014f, TryCatch #0 {all -> 0x014f, blocks: (B:9:0x0056, B:11:0x006c, B:13:0x0071, B:15:0x007c, B:18:0x0082, B:20:0x0088, B:21:0x009b, B:23:0x00a2, B:26:0x00b4, B:33:0x00c0, B:36:0x00c5, B:42:0x00d1, B:45:0x00d6, B:50:0x00df, B:51:0x00eb, B:53:0x00f1, B:54:0x00f6, B:56:0x00fc, B:58:0x0105, B:60:0x010d, B:63:0x0113, B:64:0x0121, B:66:0x0125, B:67:0x0129, B:69:0x012e, B:73:0x0137, B:74:0x013d, B:75:0x0140, B:76:0x0147, B:77:0x014e), top: B:87:0x0056 }] */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00ce  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00d1 A[Catch: all -> 0x014f, TryCatch #0 {all -> 0x014f, blocks: (B:9:0x0056, B:11:0x006c, B:13:0x0071, B:15:0x007c, B:18:0x0082, B:20:0x0088, B:21:0x009b, B:23:0x00a2, B:26:0x00b4, B:33:0x00c0, B:36:0x00c5, B:42:0x00d1, B:45:0x00d6, B:50:0x00df, B:51:0x00eb, B:53:0x00f1, B:54:0x00f6, B:56:0x00fc, B:58:0x0105, B:60:0x010d, B:63:0x0113, B:64:0x0121, B:66:0x0125, B:67:0x0129, B:69:0x012e, B:73:0x0137, B:74:0x013d, B:75:0x0140, B:76:0x0147, B:77:0x014e), top: B:87:0x0056 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
            // Method dump skipped, instructions count: 368
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetViewModel.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Integer valueOf = Integer.valueOf(c2o.f2628a);
        int i2 = R$dimen.widget_size_2;
        Pair pair = TuplesKt.to(valueOf, new a.C1049a(i2, i2));
        Integer valueOf2 = Integer.valueOf(c2o.b);
        int i3 = R$dimen.widget_width_size_4;
        Pair pair2 = TuplesKt.to(valueOf2, new a.C1049a(i3, i2));
        Integer valueOf3 = Integer.valueOf(c2o.c);
        int i4 = R$dimen.widget_height_size_4;
        i = MapsKt.mapOf(pair, pair2, TuplesKt.to(valueOf3, new a.C1049a(i3, i4)), TuplesKt.to(Integer.valueOf(c2o.d), new a.C1049a(i2, i2)), TuplesKt.to(Integer.valueOf(c2o.e), new a.C1049a(i3, i2)), TuplesKt.to(Integer.valueOf(c2o.f), new a.C1049a(i3, i4)));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<k3o> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.e = mutableLiveData;
        getDecodeSession().e(1);
    }

    public static final void C(WidgetViewModel widgetViewModel, int i2, Uri uri, Uri uri2, String str, fue fue, fue fue2) {
        boolean z;
        String str2;
        boolean z2;
        qwb qwb;
        String str3;
        widgetViewModel.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("widgetWidth", i2);
        bundle.putString("widget_mode", String.valueOf(a65.c(widgetViewModel.f15925a)));
        boolean z3 = false;
        if (a65.c(widgetViewModel.f15925a) == 1) {
            MediaObject g = j45.g(fue);
            String str4 = null;
            if (g instanceof qwb) {
                qwb = (qwb) g;
            } else {
                qwb = null;
            }
            if (qwb != null) {
                str3 = new SimpleDateFormat("yyyy.MM.dd").format(Long.valueOf(qwb.q()));
            } else {
                str3 = null;
            }
            double[] dArr = new double[2];
            if (qwb != null) {
                qwb.B(dArr);
            }
            String str5 = "";
            if (str3 == null) {
                str3 = str5;
            }
            bundle.putString("time", str3);
            double d = ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d;
            dArr[0] = d;
            double d2 = ((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d;
            dArr[1] = d2;
            eq4 b2 = tyb.f10576a.b(d, d2, 3);
            if (b2 != null) {
                str4 = b2.e("·", 3, 4, true);
            }
            if (str4 != null) {
                str5 = str4;
            }
            bundle.putString("location", str5);
        }
        int cardType = CardDataTranslaterKt.getCardType(widgetViewModel.f15925a);
        if (cardType == c2o.f2628a || cardType == c2o.d) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (cardType == c2o.b || cardType == c2o.e) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str2 = "widget_image_4x2.json";
            } else {
                if (cardType == c2o.c || cardType == c2o.f) {
                    z3 = true;
                }
                if (z3) {
                    str2 = "widget_image_4x4.json";
                }
            }
            widgetViewModel.J(new tya(str2, uri, uri2, fue, fue2, bundle), str);
        }
        str2 = "widget_image_2x2.json";
        widgetViewModel.J(new tya(str2, uri, uri2, fue, fue2, bundle), str);
    }

    public static String E(String str) {
        int cardType = CardDataTranslaterKt.getCardType(str);
        if (cardType == c2o.f2628a) {
            return "widget_choice_empty_2x2.json";
        }
        if (cardType == c2o.b) {
            return "widget_choice_empty_4x2.json";
        }
        if (cardType == c2o.c) {
            return "widget_choice_empty_4x4.json";
        }
        if (cardType != c2o.d) {
            if (cardType == c2o.e) {
                return "widget_custom_empty_4x2.json";
            }
            if (cardType == c2o.f) {
                return "widget_custom_empty_4x4.json";
            }
        }
        return "widget_custom_empty_2x2.json";
    }

    public static /* synthetic */ void I(WidgetViewModel widgetViewModel, Context context, String str, int i2, int i3, a.C1050a aVar, int i4) {
        boolean z;
        if ((i4 & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i4 & 32) != 0) {
            aVar = null;
        }
        widgetViewModel.H(context, str, i2, i3, z, aVar);
    }

    public final void D(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        this.d = currentTimeMillis;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new b(currentTimeMillis, this, z, null), 2, null);
    }

    public final boolean F() {
        if (this.g.get() || SystemClock.elapsedRealtime() - this.h <= 500) {
            return true;
        }
        return false;
    }

    public final void H(Context context, String str, int i2, int i3, boolean z, Function1<? super Uri, Unit> function1) {
        s2o s2o = s2o.f9741a;
        iwh decodeSession = getDecodeSession();
        n3o n3o = new n3o(function1);
        s2o.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decodeSession, "session");
        Intrinsics.checkNotNullParameter(str, "filePath");
        fue k = fwb.k(str);
        qlc i4 = fwb.i(k, true, false);
        if (i4 == null) {
            kg8.G(3, "WidgetImageFileLoader", "loadImageFile: no media item, data=" + que.b.a(str) + " path=" + k);
            return;
        }
        String c = s2o.c(i2, i3, i4, true);
        StringBuilder sb = new StringBuilder("loadImageFile: mediaItem=");
        sb.append(i4);
        sb.append(" forceAutoCrop=");
        sb.append(z);
        sb.append(" autoCropKey=");
        t58.c(sb, c, "WidgetImageFileLoader", 3);
        r2o.b.a(context);
        Uri a2 = s2o.a(context, c);
        if (a2 != null) {
            kg8.b("WidgetImageFileLoader", 3, "loadImageFile: file exists");
            n3o.a(a2);
            return;
        }
        kg8.b("WidgetImageFileLoader", 3, "loadImageFile: file not exists");
        if (z) {
            s2o.b(context, decodeSession, new s2o.b(i4, i2, i3, n3o, c, true));
            return;
        }
        String c2 = s2o.c(i2, i3, i4, false);
        kg8.b("WidgetImageFileLoader", 3, "loadImageFile: mediaItem=" + i4 + " notAutoCropKey=" + c2);
        Uri a3 = s2o.a(context, c2);
        if (a3 != null) {
            kg8.b("WidgetImageFileLoader", 3, "loadImageFile: not-auto-crop file exists");
            n3o.a(a3);
            return;
        }
        kg8.b("WidgetImageFileLoader", 3, "loadImageFile: not-auto-crop file not exists");
        s2o.b(context, decodeSession, new s2o.b(i4, i2, i3, n3o, c, false));
    }

    public final void J(k3o k3o, String str) {
        v1o mediaSet;
        String str2;
        kg8.e("WidgetViewModel", "postUpdateData: " + k3o, null);
        this.c.postValue(k3o);
        x2o x2o = this.b;
        if (x2o != null && (mediaSet = x2o.getMediaSet()) != null) {
            mediaSet.C = str;
            IWidgetDM h = x2o.h();
            int i2 = mediaSet.B;
            String str3 = mediaSet.A;
            if (i2 == 1) {
                str2 = "recommended";
            } else {
                str2 = str3;
            }
            h.c(str3, str2, str);
        }
    }

    public final void K(String str) {
        if (a65.c(str) == 2) {
            kg8.e("WidgetViewModel", "setEmptyCardWedget: no custom list data", null);
            J(new cc5(E(str), str, "oplus.intent.action.WIDGET_CUSTOM_PICTURE_MANAGER"), null);
        } else if (a65.c(str) == 1) {
            kg8.e("WidgetViewModel", "setEmptyCardWedget: no recommended list data", null);
            J(new cc5(E(str), str, "oplus.intent.action.WIDGET_CHOICE_PICTURE_MANAGER"), null);
        }
    }

    public final void L() {
        boolean z;
        String str;
        boolean z2;
        int cardType = CardDataTranslaterKt.getCardType(this.f15925a);
        boolean z3 = false;
        if (cardType == c2o.f2628a || cardType == c2o.d) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (cardType == c2o.e || cardType == c2o.b) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str = "widget_no_data_4x2.json";
            } else {
                if (cardType == c2o.f || cardType == c2o.c) {
                    z3 = true;
                }
                if (z3) {
                    str = "widget_no_data_4x4.json";
                }
            }
            J(new cc5(str, this.f15925a, ""), null);
        }
        str = "widget_no_data_2x2.json";
        J(new cc5(str, this.f15925a, ""), null);
    }

    public final void M(List list, boolean z) {
        String str;
        int i2;
        boolean z2;
        Context context;
        int i3;
        String str2;
        a.C1049a aVar = i.get(Integer.valueOf(CardDataTranslaterKt.getCardType(this.f15925a)));
        if (aVar != null) {
            x2o x2o = this.b;
            if (x2o != null) {
                v1o mediaSet = x2o.getMediaSet();
                if (mediaSet != null) {
                    str2 = mediaSet.C;
                } else {
                    str2 = null;
                }
                str = str2;
            } else {
                str = null;
            }
            List<cm5> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (cm5 cm5 : list2) {
                arrayList.add(cm5.f2893a);
            }
            Intrinsics.checkNotNullParameter(arrayList, "includeFilePaths");
            ebi.a aVar2 = new ebi.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.f = new String[]{"_data"};
            aVar2.g = m65.G(arrayList.size(), "_data");
            aVar2.h = (String[]) arrayList.toArray(new String[0]);
            aVar2.m = new vv7();
            List list3 = (List) loi.a(aVar2, "exec(...)");
            int i4 = -1;
            if (str != null) {
                int i5 = 0;
                for (Object obj : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((cm5) obj).f2893a, str)) {
                        i4 = i5;
                    }
                    i5 = i6;
                }
                if (i4 < 0) {
                    i3 = 0;
                } else if (z) {
                    i3 = i4;
                } else {
                    i3 = i4 + 1;
                }
                i2 = a.a(i3, list, list3);
            } else {
                i2 = a.a(0, list, list3);
            }
            if (i2 < 0) {
                K(this.f15925a);
                return;
            }
            int a2 = a.a(i2 + 1, list, list3);
            String str3 = ((cm5) list.get(i2)).f2893a;
            String str4 = ((cm5) list.get(a2)).f2893a;
            StringBuilder a3 = bl2.a("updateWithDisplayList: previousIndex=", i4, " currentIndex=", i2, " nextIndex=");
            a3.append(a2);
            a3.append("\nprevious=");
            que que = que.b;
            a3.append(que.a(str));
            a3.append(" \ncurrent=");
            a3.append(que.a(str3));
            a3.append(" \nnext=");
            a3.append(que.a(str4));
            kg8.e("WidgetViewModel", a3.toString(), null);
            if (i4 < 0 || ((cm5) list.get(i4)).b != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!fwb.m()) {
                L();
                return;
            }
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            fue k = fwb.k(str3);
            if (k == null) {
                kg8.e("WidgetViewModel", "loadImageUriAndUpdate: path not match, do as default", null);
                K(this.f15925a);
                return;
            }
            fue e = t1l.K1.e(this.f15925a);
            boolean z3 = !Intrinsics.areEqual(str, str3);
            int i7 = context.getResources().getDisplayMetrics().densityDpi;
            float dimension = context.getResources().getDimension(aVar.f15926a);
            float f = (float) this.f;
            float f2 = (float) i7;
            int i8 = (int) ((dimension * f) / f2);
            int dimension2 = (int) ((context.getResources().getDimension(aVar.b) * f) / f2);
            if (str == null || !z3 || !z2) {
                H(context, str3, i8, dimension2, z2, new b(this, i8, str3, k, e, str, context, str4, dimension2));
            } else {
                H(context, str, i8, dimension2, false, new a(this, context, str3, i8, dimension2, k, e, str4));
            }
        } else {
            throw new IllegalStateException("widget type not supported!");
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "WidgetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        zr2.e(new StringBuilder("onPause: "), this.f15925a, "WidgetViewModel", null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        kg8.e("WidgetViewModel", "onResume: " + this.f15925a, null);
        D(false);
    }
}
