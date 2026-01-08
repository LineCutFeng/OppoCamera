package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.olive_editor.OLiveCreator;
import com.oplus.gallery.olive_editor.OLiveEditor;
import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssembleOliveTask.kt */
/* loaded from: classes10.dex */
public final class z61 extends jv1 {
    public final String b = "AssembleOliveTask";

    /* compiled from: AssembleOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run mineType is null, assemble olive failed.";
        }
    }

    /* compiled from: AssembleOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run srcOLivePhoto is null, assemble olive failed.";
        }
    }

    /* compiled from: AssembleOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run videoIns is null, assemble olive failed.";
        }
    }

    /* compiled from: AssembleOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $oliveEnableResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$oliveEnableResult = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<run>, oliveEnableResult=" + this.$oliveEnableResult;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z61(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        Context context;
        m1e m1e;
        boolean z;
        String f;
        String str2;
        laj laj = this.f6060a;
        b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "AssembleOliveTask");
        if (b65 != null && (str = b65.b) != null && (context = (Context) laj.a("KEY_CONTEXT", "AssembleOliveTask")) != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "AssembleOliveTask")) != null && m1e.b != null) {
            m1e m1e2 = (m1e) laj.a("KEY_OLIVE_DATA", "AssembleOliveTask");
            if (m1e2 != null) {
                z = m1e2.f;
            } else {
                z = true;
            }
            m1e m1e3 = (m1e) laj.a("KEY_OLIVE_DATA", "AssembleOliveTask");
            tt7 tt7 = (tt7) laj.a("KEY_TEMP_FILE", "AssembleOliveTask");
            if (tt7 != null && (f = tt7.f()) != null) {
                OLiveCreator create = OLiveCreator.create(context, f);
                if (create != null) {
                    Intrinsics.checkNotNullParameter(str, "filePath");
                    xod xod = new xod(new tv7(str));
                    npd b2 = xod.b();
                    if (b2 == null) {
                        kg8.s("AssembleOliveTask", 3, null, b.INSTANCE, 4);
                    } else {
                        InputStream c2 = xod.c();
                        if (c2 == null) {
                            kg8.s("AssembleOliveTask", 3, null, c.INSTANCE, 4);
                        } else {
                            long j = b2.j;
                            if (j <= 0) {
                                j = b2.i;
                            }
                            i0d i0d = b2.h;
                            if (i0d == null || (str2 = i0d.f5307a) == null) {
                                kg8.s("AssembleOliveTask", 3, null, a.INSTANCE, 4);
                            } else {
                                String str3 = b2.b;
                                if (str3 == null) {
                                    str3 = "oplus";
                                }
                                create.setVideoData(c2, j, str2, str3);
                            }
                        }
                    }
                }
                OLiveEditor create2 = OLiveEditor.create(context, f);
                if (create2 != null) {
                    kg8.c("AssembleOliveTask", 5, new d(create2.setOLiveEnable(z)));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
