package com.oplus.aiunit.vision;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.nt5;
import com.oplus.aiunit.vision.o5n;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MateriaDownloadLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nMateriaDownloadLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoadingTemplate\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,226:1\n215#2,2:227\n37#3,2:229\n*S KotlinDebug\n*F\n+ 1 MateriaDownloadLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoadingTemplate\n*L\n164#1:227,2\n181#1:229,2\n*E\n"})
/* loaded from: classes9.dex */
public final class icc extends rn {
    public final Context c;
    public final f3j d;
    public final tt7 e;
    public final String f;
    public final String g;
    public w4i h;
    public ArrayList<tt7> i;
    public final Lazy j = LazyKt.lazy(new a(this));

    /* compiled from: MateriaDownloadLoadingTemplate.kt */
    @SourceDebugExtension({"SMAP\nMateriaDownloadLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoadingTemplate$downloadProcessors$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ArrayList<u5i>> {
        final /* synthetic */ icc this$0;

        /* compiled from: MateriaDownloadLoadingTemplate.kt */
        @SourceDebugExtension({"SMAP\nMateriaDownloadLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoadingTemplate$downloadProcessors$2$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1855#2,2:227\n*S KotlinDebug\n*F\n+ 1 MateriaDownloadLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoadingTemplate$downloadProcessors$2$3\n*L\n127#1:227,2\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.icc$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0252a implements p5n {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ icc f5444a;
            public final /* synthetic */ boolean b;

            public C0252a(icc icc, boolean z) {
                this.f5444a = icc;
                this.b = z;
            }

            @Override // com.oplus.aiunit.vision.b4j
            public final void a(c5i c5i) {
                ArrayList<tt7> arrayList;
                Intrinsics.checkNotNullParameter(c5i, "result");
                boolean z = c5i.b;
                icc icc = this.f5444a;
                if (z && (arrayList = icc.i) != null) {
                    for (tt7 tt7 : arrayList) {
                        icc.h(this.b, tt7);
                    }
                }
                icc.i = null;
            }

            @Override // com.oplus.aiunit.vision.p5n
            public final void b(ArrayList arrayList) {
                Intrinsics.checkNotNullParameter(arrayList, "fileList");
                this.f5444a.i = new ArrayList<>(arrayList);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(icc icc) {
            super(0);
            this.this$0 = icc;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2(icc icc, long j, long j2, boolean z) {
            float f;
            Intrinsics.checkNotNullParameter(icc, "this$0");
            if (j2 > 0) {
                f = (((float) j) * 100.0f) / ((float) j2);
            } else {
                f = 0.0f;
            }
            icc.getClass();
            icc.g(new tn((int) f));
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$3(boolean z, icc icc, tt7 tt7, c5i c5i) {
            Intrinsics.checkNotNullParameter(icc, "this$0");
            Intrinsics.checkNotNullParameter(tt7, "$file");
            Intrinsics.checkNotNullParameter(c5i, "result");
            if (c5i.b && !z) {
                if (StringsKt.isBlank(icc.d.e) || Intrinsics.areEqual(mhc.a(tt7), icc.d.e)) {
                    icc.h(false, tt7);
                } else if (tt7.e()) {
                    tt7.d();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<u5i> invoke() {
            ArrayList<u5i> arrayList = new ArrayList<>();
            String str = (String) CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(this.this$0.d.d, new String[]{"/"}, false, 0, 6, (Object) null));
            tt7 tt7 = new tt7(this.this$0.e, str);
            boolean e = tt7.e();
            boolean areEqual = Intrinsics.areEqual(CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null)), "zip");
            if (!e || areEqual) {
                f3j f3j = this.this$0.d;
                String str2 = f3j.f3952a;
                f3j f = str2 != null ? h2j.f(h2j.f4894a, f3j.e, str2, false, 4) : null;
                String str3 = f != null ? f.f : null;
                if (str3 != null) {
                    icc icc = this.this$0;
                    if ((str3.length() > 0) && !Intrinsics.areEqual(f.f3952a, icc.d.f3952a)) {
                        f3j a2 = f3j.a(icc.d, null, f.b, null, str3, 477);
                        h2j.f4894a.d(f3j.a(icc.d, null, f.b, null, str3, 477), false);
                        int value = RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue();
                        int i = a2.c;
                        if (i == value || i == RestrictWatermarkResourceType.ICON_IMAGE.getValue()) {
                            new xzi();
                            xzi.y(a2);
                        }
                        return null;
                    }
                }
                icc icc2 = this.this$0;
                Context context = icc2.c;
                nt5.a aVar = new nt5.a(tt7, icc2.f, icc2.d.d);
                icc icc3 = this.this$0;
                arrayList.add(new nt5(context, aVar, true, new gcc(icc3), new hcc(icc3, tt7, areEqual), icc3.g));
                if (areEqual) {
                    o5n.a aVar2 = new o5n.a(tt7);
                    icc icc4 = this.this$0;
                    String str4 = icc4.g;
                    String str5 = icc4.d.e;
                    arrayList.add(new o5n(aVar2, str4, new C0252a(this.this$0, areEqual), StringsKt.isBlank(str5) ? null : str5, 8));
                }
                return arrayList;
            }
            this.this$0.h(false, tt7);
            return null;
        }
    }

    /* compiled from: MateriaDownloadLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[load] failed! error=" + this.$it;
        }
    }

    /* compiled from: MateriaDownloadLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ c5i $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(c5i c5i) {
            super(0);
            this.$this_apply = c5i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[load] result=" + this.$this_apply;
        }
    }

    public icc(Context context, f3j f3j, tt7 tt7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(tt7, "directoryFile");
        this.c = context;
        this.d = f3j;
        this.e = tt7;
        this.f = String.valueOf(f3j.hashCode());
        this.g = "MateriaDownloadLoadingTemplate_" + f3j.b;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final void a() {
        g(sn.INSTANCE);
        w4i w4i = this.h;
        if (w4i != null) {
            w4i.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final c5i d() {
        c5i c5i;
        c5i c5i2;
        g(un.INSTANCE);
        Object obj = LongBgTaskQuotaManager.f13303a;
        StringBuilder sb = new StringBuilder();
        String str = this.g;
        String a2 = vdo.a(sb, str, ".load");
        Context context = this.c;
        LongBgTaskQuotaManager.a(context, a2);
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList = (ArrayList) this.j.getValue();
            if (arrayList != null) {
                w4i w4i = new w4i(arrayList, str);
                this.h = w4i;
                c5i2 = w4i.b();
            } else {
                c5i2 = new c5i(ProcessResultCode.SUCCESS);
            }
            c5i = Result.m99constructorimpl(c5i2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            c5i = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(c5i);
        if (r4 != null) {
            kg8.s(str, 3, null, new b(r4), 4);
        }
        c5i c5i3 = new c5i(ProcessResultCode.FAIL);
        if (Result.m105isFailureimpl(c5i)) {
            c5i = c5i3;
        }
        c5i c5i4 = (c5i) c5i;
        kg8.c(str, 3, new c(c5i4));
        if (c5i4.b) {
            g(vn.INSTANCE);
        } else {
            e(c5i4);
        }
        this.f9541a = false;
        Object obj2 = LongBgTaskQuotaManager.f13303a;
        LongBgTaskQuotaManager.d(context, str + ".load");
        return c5i4;
    }

    public final void h(boolean z, tt7 tt7) {
        boolean z2;
        f3j f3j;
        String str;
        String str2;
        String str3;
        if (this.d.b.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || z) {
            f3j f3j2 = this.d;
            String j = tt7.j();
            Intrinsics.checkNotNullExpressionValue(j, "getName(...)");
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            f3j = f3j.a(f3j2, null, j, null, f, 477);
        } else {
            f3j f3j3 = this.d;
            String f2 = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
            f3j = f3j.a(f3j3, null, null, null, f2, 479);
        }
        h2j.f4894a.d(f3j, false);
        int value = RestrictWatermarkResourceType.TRANS_FILE.getValue();
        int i = f3j.c;
        if (i == value || i == RestrictWatermarkResourceType.GREETING_TRANS_FILE.getValue()) {
            HashMap a2 = g1b.a(f3j.f);
            ArrayList arrayList = new ArrayList();
            Iterator it = a2.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                str = "";
                str2 = f3j.f3952a;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                t2j t2j = t2j.f10193a;
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                t2j.getClass();
                Intrinsics.checkNotNullParameter(f3j, "resourceEntry");
                Intrinsics.checkNotNullParameter(str4, "resourceLangCode");
                Intrinsics.checkNotNullParameter(str5, "resourceLangTextList");
                if (str2 != null) {
                    str = str2;
                }
                arrayList.add(new p3j(str, str4, str5));
            }
            if (!arrayList.isEmpty()) {
                t2j t2j2 = t2j.f10193a;
                if (str2 == null) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                if (!t2j2.d(str3).isEmpty()) {
                    if (str2 != null) {
                        str = str2;
                    }
                    t2j.b(str);
                }
                t2j.a((p3j[]) arrayList.toArray(new p3j[0]));
            }
        }
        if (i == RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue() || i == RestrictWatermarkResourceType.ICON_IMAGE.getValue()) {
            new xzi();
            xzi.y(f3j);
        }
    }
}
