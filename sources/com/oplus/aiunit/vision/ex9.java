package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformState;
import com.oplus.gallery.framework.abilities.transform.TransformStorage;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifTransformChannel.kt */
/* loaded from: classes6.dex */
public final class ex9 extends wx1 {
    public final a m;
    public int n;
    public int p;
    public long q;
    public final HashMap<String, Pair<String, String>> i = new HashMap<>();
    public final LinkedHashMap j = new LinkedHashMap();
    public final ArrayList k = new ArrayList();
    public final AtomicInteger l = new AtomicInteger(0);
    public int o = 1;

    /* compiled from: HeifTransformChannel.kt */
    /* loaded from: classes6.dex */
    public final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ex9 f3883a;

        /* compiled from: HeifTransformChannel.kt */
        /* renamed from: com.oplus.aiunit.vision.ex9$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C0173a extends Lambda implements Function0<String> {
            final /* synthetic */ Message $msg;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0173a(Message message) {
                super(0);
                this.$msg = message;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "handleMessage, Unhandled message, what = " + this.$msg.what;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ex9 ex9, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f3883a = ex9;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            int i = message.what;
            int i2 = 1;
            ex9 ex9 = this.f3883a;
            switch (i) {
                case 10000:
                    ex9.getClass();
                    kg8.w("HeifTransformChannel", 3, "handleMessage. MSG_START");
                    ex9.q = System.currentTimeMillis();
                    ex9.p = 0;
                    ex9.o = 1;
                    opm opm = ex9.g;
                    if (opm != null) {
                        opm.onStart();
                    }
                    ex9.m.sendEmptyMessageDelayed(10001, 10);
                    return;
                case 10001:
                    if (ex9.o != 5) {
                        if (ex9.p >= (ex9.l.get() * 100) / ex9.n) {
                            i2 = 0;
                        }
                        ex9.o = i2;
                    }
                    int i3 = ex9.p + ex9.o;
                    ex9.p = i3;
                    opm opm2 = ex9.g;
                    if (opm2 != null) {
                        opm2.onProgress(i3);
                    }
                    int i4 = ex9.p;
                    a aVar = ex9.m;
                    if (i4 < 100) {
                        aVar.removeMessages(10001);
                        aVar.sendEmptyMessageDelayed(10001, 10);
                        return;
                    }
                    ex9.p = 100;
                    aVar.removeMessages(10002);
                    aVar.sendEmptyMessageDelayed(10002, 10);
                    return;
                case 10002:
                    ex9.getClass();
                    kg8.c("HeifTransformChannel", 3, new gx9(ex9));
                    long currentTimeMillis = System.currentTimeMillis();
                    a aVar2 = ex9.m;
                    aVar2.removeMessages(10002);
                    if (ex9.h == TransformState.START) {
                        if (currentTimeMillis - ex9.q <= 500 || ex9.p < 100) {
                            ex9.o = 5;
                            kg8.c("HeifTransformChannel", 3, new ix9(currentTimeMillis, ex9));
                            aVar2.sendEmptyMessageDelayed(10001, 10);
                            return;
                        }
                        kg8.x("HeifTransformChannel", 3, new hx9(currentTimeMillis, ex9));
                        TransformState transformState = TransformState.FINISHED;
                        Intrinsics.checkNotNullParameter(transformState, "<set-?>");
                        ex9.h = transformState;
                        opm opm3 = ex9.g;
                        if (opm3 != null) {
                            opm3.a(ex9.i, ex9.j);
                        }
                        opm opm4 = ex9.g;
                        if (opm4 != null) {
                            opm4.b(false);
                            return;
                        }
                        return;
                    }
                    return;
                case 10003:
                    ex9.m.removeMessages(10002);
                    LinkedHashMap linkedHashMap = ex9.j;
                    linkedHashMap.clear();
                    opm opm5 = ex9.g;
                    if (opm5 != null) {
                        opm5.a(ex9.i, linkedHashMap);
                    }
                    opm opm6 = ex9.g;
                    if (opm6 != null) {
                        opm6.b(true);
                        return;
                    }
                    return;
                case 10004:
                    opm opm7 = ex9.g;
                    if (opm7 != null) {
                        opm7.a(ex9.i, ex9.j);
                    }
                    opm opm8 = ex9.g;
                    if (opm8 != null) {
                        opm8.onError(message.arg1);
                        return;
                    }
                    return;
                default:
                    kg8.H("HeifTransformChannel", 3, new C0173a(message));
                    return;
            }
        }
    }

    /* compiled from: HeifTransformChannel.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3884a;

        static {
            int[] iArr = new int[TransformMode.values().length];
            try {
                iArr[TransformMode.APP_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransformMode.HIDDEN_DIR_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3884a = iArr;
        }
    }

    /* compiled from: HeifTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;
        final /* synthetic */ String $targetPackageName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z) {
            super(0);
            this.$targetPackageName = str;
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupport " + this.$targetPackageName + " is support result:" + this.$result;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ex9(Context context, t5o t5o, TransformMode transformMode) {
        super(context, t5o, j21.a(), transformMode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        Looper mainLooper = context.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        this.m = new a(this, mainLooper);
        transformMode.getStorage();
        TransformStorage transformStorage = TransformStorage.APP_PRIV_CACHE;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void a(opm opm) {
        TransformState transformState;
        mx9 mx9;
        int i;
        int i2;
        if (this.n > 0 && this.h != (transformState = TransformState.START)) {
            Intrinsics.checkNotNullParameter(transformState, "<set-?>");
            this.h = transformState;
            this.l.set(0);
            this.j.clear();
            ArrayList arrayList = this.k;
            arrayList.clear();
            this.g = opm;
            this.m.sendEmptyMessage(10000);
            Iterator it = this.d.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int i4 = i3 + 1;
                xx1 xx1 = (xx1) it.next();
                String str = xx1.f12307a;
                Integer num = null;
                if (xx1 instanceof mx9) {
                    mx9 = (mx9) xx1;
                } else {
                    mx9 = null;
                }
                if (mx9 != null) {
                    i = mx9.b;
                } else {
                    i = 0;
                }
                kg8.s("HeifTransformChannel", 3, null, new jx9(str, i3), 4);
                LinkedHashMap linkedHashMap = this.f;
                Object obj = linkedHashMap.get(IMediaFormat.KEY_QUALITY);
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                }
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 100;
                }
                arrayList.add(this.b.i(new om9(str, this.e, i2, i), new wd8(Intrinsics.areEqual(linkedHashMap.get("force_use_open_uri"), Boolean.TRUE), str) { // from class: com.oplus.aiunit.vision.dx9
                    public final /* synthetic */ boolean b;
                    public final /* synthetic */ String c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    /* JADX WARNING: Removed duplicated region for block: B:11:0x0046  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0058  */
                    /* JADX WARNING: Removed duplicated region for block: B:27:0x00bd  */
                    @Override // com.oplus.aiunit.vision.wd8
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final void a(java.util.concurrent.Future r13) {
                        /*
                        // Method dump skipped, instructions count: 271
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dx9.a(java.util.concurrent.Future):void");
                    }
                }));
                i3 = i4;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "targetPackageName");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> set = bx9.f2574a;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean contains = set.contains(lowerCase);
        kg8.D("HeifTransformChannel", new c(str, contains));
        return contains;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.uoa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.ax9.a()
            boolean r7 = com.oplus.aiunit.vision.ax9.b
            r0 = 0
            if (r7 != 0) goto L_0x0009
            goto L_0x005c
        L_0x0009:
            java.lang.String r7 = com.oplus.aiunit.vision.j21.a()
            if (r7 != 0) goto L_0x0010
            goto L_0x001a
        L_0x0010:
            java.lang.String r1 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.g()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x001c
        L_0x001a:
            r7 = r0
            goto L_0x0046
        L_0x001c:
            java.lang.String r7 = com.oplus.aiunit.vision.eq.a(r1, r7)
            com.oplus.aiunit.vision.tt7 r1 = new com.oplus.aiunit.vision.tt7
            r1.<init>(r7)
            java.lang.String r7 = r1.o()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "isCacheExist new fileDir: "
            r2.<init>(r3)
            com.oplus.aiunit.vision.que r3 = com.oplus.aiunit.vision.que.b
            java.lang.String r7 = r3.a(r7)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r2 = "TransformCacheTool"
            com.oplus.aiunit.vision.kg8.F(r2, r7)
            boolean r7 = r1.e()
        L_0x0046:
            if (r7 != 0) goto L_0x0049
            goto L_0x005c
        L_0x0049:
            com.oplus.aiunit.vision.y41 r1 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            r3 = 0
            com.oplus.aiunit.vision.kpm r4 = new com.oplus.aiunit.vision.kpm
            r7 = 0
            r4.<init>(r7)
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            r0 = 1
        L_0x005c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ex9.c():boolean");
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void cancel() {
        kg8.D("HeifTransformChannel", new fx9(this));
        TransformState transformState = this.h;
        TransformState transformState2 = TransformState.CANCEL;
        if (transformState != transformState2) {
            Intrinsics.checkNotNullParameter(transformState2, "<set-?>");
            this.h = transformState2;
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isDone()) {
                    future.cancel(false);
                }
            }
            this.m.sendEmptyMessage(10003);
        }
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void e(List<xx1> list) {
        Intrinsics.checkNotNullParameter(list, "infoList");
        this.n = list.size();
        ArrayList arrayList = this.d;
        arrayList.clear();
        arrayList.addAll(list);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final TransformType getType() {
        return TransformType.HEIF;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void release() {
    }
}
