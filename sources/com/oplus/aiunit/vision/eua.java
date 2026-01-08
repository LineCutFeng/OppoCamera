package com.oplus.aiunit.vision;

import com.cv.imageapi.model.SelectionLabelInfo;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ImageLabelListConfig.kt */
@SourceDebugExtension({"SMAP\nImageLabelListConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLabelListConfig.kt\ncom/oplus/gallery/framework/abilities/scan/label/ImageLabelListConfig\n+ 2 Okio.kt\nokio/Okio__OkioKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n66#2:151\n52#2,5:152\n66#2:157\n52#2,21:158\n60#2,10:179\n57#2,2:189\n71#2,2:191\n66#2:193\n52#2,21:194\n66#2:215\n52#2,21:216\n66#2:237\n52#2,5:238\n60#2,10:244\n57#2,2:254\n71#2,2:256\n1#3:243\n*S KotlinDebug\n*F\n+ 1 ImageLabelListConfig.kt\ncom/oplus/gallery/framework/abilities/scan/label/ImageLabelListConfig\n*L\n58#1:151\n58#1:152,5\n60#1:157\n60#1:158,21\n58#1:179,10\n58#1:189,2\n58#1:191,2\n71#1:193\n71#1:194,21\n79#1:215\n79#1:216,21\n115#1:237\n115#1:238,5\n115#1:244,10\n115#1:254,2\n115#1:256,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eua extends rk {
    public static final eua j;
    public static final HashMap<Integer, SelectionLabelInfo> k = new HashMap<>();
    public static final ArrayList l = new ArrayList();

    /* compiled from: ImageLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadDefaultConfig result:" + this.$this_apply;
        }
    }

    /* compiled from: ImageLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadRemoteConfig result:" + this.$this_apply;
        }
    }

    /* compiled from: ImageLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$this_apply = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "parseBlock readLine:" + this.$this_apply;
        }
    }

    /* compiled from: ImageLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$this_apply = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "parseBlock readLine:" + this.$this_apply;
        }
    }

    /* compiled from: ImageLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("parseVersion onFailure throw:"));
        }
    }

    static {
        eua eua = new eua();
        j = eua;
        eua.e();
    }

    public eua() {
        super("app_gallery_image_label_lists_config", "default_image_label_lists_config.txt", "local_image_label_version");
    }

    public static SelectionLabelInfo q(String str) {
        boolean z;
        List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
        if (list.size() != 4) {
            return null;
        }
        boolean z2 = false;
        int parseInt = Integer.parseInt((String) list.get(0));
        int parseInt2 = Integer.parseInt((String) list.get(1));
        if (Integer.parseInt((String) list.get(2)) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (Integer.parseInt((String) list.get(3)) == 1) {
            z2 = true;
        }
        return new SelectionLabelInfo(parseInt2, parseInt, z, z2);
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "ImageLabelListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        Boolean bool;
        InputStream a2 = a();
        if (a2 == null) {
            return false;
        }
        Throwable th = null;
        try {
            boolean o = j.o(a2);
            kg8.i("ImageLabelListConfig", new a(o), 2);
            bool = Boolean.valueOf(o);
            try {
                a2.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                a2.close();
            } catch (Throwable th4) {
                ExceptionsKt.addSuppressed(th3, th4);
            }
            bool = null;
            th = th3;
        }
        if (th == null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        throw th;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        Boolean bool;
        ByteArrayInputStream b2 = b();
        if (b2 == null) {
            return false;
        }
        Throwable th = null;
        try {
            boolean o = j.o(b2);
            kg8.i("ImageLabelListConfig", new b(o), 2);
            bool = Boolean.valueOf(o);
            try {
                b2.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                b2.close();
            } catch (Throwable th4) {
                ExceptionsKt.addSuppressed(th3, th4);
            }
            bool = null;
            th = th3;
        }
        if (th == null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        throw th;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final int k(InputStream inputStream) {
        Result result;
        int i;
        Throwable th;
        if (inputStream != null) {
            Throwable th2 = null;
            try {
                Result.Companion companion = Result.Companion;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    Intrinsics.checkNotNull(readLine);
                    i = Integer.parseInt(readLine);
                } else {
                    i = -1;
                }
                Integer valueOf = Integer.valueOf(i);
                try {
                    bufferedReader.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (th == null) {
                    Intrinsics.checkNotNull(valueOf);
                    int intValue = valueOf.intValue();
                    try {
                        inputStream.close();
                    } catch (Throwable unused) {
                    }
                    return intValue;
                }
                throw th;
            } catch (Throwable th4) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    Object r1 = Result.m99constructorimpl(ResultKt.createFailure(th4));
                    Throwable r2 = Result.m102exceptionOrNullimpl(r1);
                    if (r2 != null) {
                        kg8.i("ImageLabelListConfig", new e(r2), 2);
                    }
                    result = Result.m98boximpl(r1);
                    try {
                        inputStream.close();
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                } catch (Throwable th6) {
                    try {
                        inputStream.close();
                    } catch (Throwable th7) {
                        ExceptionsKt.addSuppressed(th6, th7);
                    }
                    result = null;
                    th2 = th6;
                }
                if (th2 == null) {
                    Intrinsics.checkNotNull(result);
                } else {
                    throw th2;
                }
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean m() {
        return true;
    }

    public final boolean o(InputStream inputStream) {
        if ((!k.isEmpty()) && (!l.isEmpty())) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            p(inputStream);
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 == null) {
                return false;
            }
            kg8.K("ImageLabelListConfig", "loadLabelConfigIfNeed return null ", c2);
            return false;
        }
    }

    public final void p(InputStream inputStream) {
        Unit unit;
        HashMap<Integer, SelectionLabelInfo> hashMap = k;
        hashMap.clear();
        ArrayList arrayList = l;
        arrayList.clear();
        long currentTimeMillis = System.currentTimeMillis();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Throwable th = null;
        try {
            kg8.z("ImageLabelListConfig", null, new c(bufferedReader.readLine()));
            kg8.i("ImageLabelListConfig", new d(bufferedReader.readLine()), 2);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                eua eua = j;
                Intrinsics.checkNotNull(readLine);
                String obj = StringsKt.trim((CharSequence) readLine).toString();
                eua.getClass();
                SelectionLabelInfo q = q(obj);
                if (q != null) {
                    hashMap.put(Integer.valueOf(q.labelID), q);
                    if (q.isBlackLabel) {
                        arrayList.add(Integer.valueOf(q.labelID));
                    }
                }
            }
            kg8.e("ImageLabelListConfig", "parseBlock listLabelBlack.size:" + arrayList.size() + " cost=" + (System.currentTimeMillis() - currentTimeMillis), null);
            unit = Unit.INSTANCE;
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                bufferedReader.close();
            } catch (Throwable th4) {
                ExceptionsKt.addSuppressed(th3, th4);
            }
            th = th3;
            unit = null;
        }
        if (th == null) {
            Intrinsics.checkNotNull(unit);
            return;
        }
        throw th;
    }
}
